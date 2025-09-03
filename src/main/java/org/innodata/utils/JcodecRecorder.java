package org.innodata.utils;

import org.jcodec.api.awt.AWTSequenceEncoder;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class JcodecRecorder {

    private static AWTSequenceEncoder encoder;
    private static File lastRecordedFile;
    private static ScheduledExecutorService recordingExecutor;
    private static final AtomicBoolean isRecording = new AtomicBoolean(false);
    private static final Object encoderLock = new Object();
    private static final String BASE_VIDEO_PATH = "target/videos";
    private static final int FRAME_RATE_FPS = 3;
    private static final long FRAME_INTERVAL_MS = 1000 / FRAME_RATE_FPS; // 333ms for 3 FPS

    public static void startRecording(String scenarioName) throws IOException, AWTException {
        // Stop any existing recording first
        if (isRecording.get()) {
            stopRecording();
        }

        File videoDir = new File(BASE_VIDEO_PATH);
        if (!videoDir.exists() && !videoDir.mkdirs()) {
            throw new IOException("Failed to create directory for video recording: " + BASE_VIDEO_PATH);
        }

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String sanitizedScenarioName = scenarioName.replaceAll("[^a-zA-Z0-9_-]", "_");
        String fileName = String.format("%s_%s.mp4", sanitizedScenarioName, timestamp);

        lastRecordedFile = new File(videoDir, fileName);

        synchronized (encoderLock) {
            encoder = AWTSequenceEncoder.createSequenceEncoder(lastRecordedFile, FRAME_RATE_FPS);
        }

        // Initialize screen capture components
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int captureWidth = (screenSize.width % 2 == 0) ? screenSize.width : screenSize.width - 1;
        int captureHeight = (screenSize.height % 2 == 0) ? screenSize.height : screenSize.height - 1;

        Rectangle captureSize = new Rectangle(0, 0, captureWidth, captureHeight);

        Robot robot = new Robot();

        isRecording.set(true);

        // Use ScheduledExecutorService for precise timing instead of Thread.sleep() in loop
        recordingExecutor = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "ScreenRecordingThread");
            t.setDaemon(true);
            return t;
        });

        // Schedule frame capture at fixed intervals
        recordingExecutor.scheduleAtFixedRate(() -> {
            if (!isRecording.get()) {
                return; // Stop if recording was stopped
            }

            try {
                BufferedImage screenCapture = robot.createScreenCapture(captureSize);
                
                synchronized (encoderLock) {
                    if (isRecording.get() && encoder != null) {
                        encoder.encodeImage(screenCapture);
                    }
                }
            } catch (Exception e) {
                if (isRecording.get()) {
                    System.err.println("Error during screen capture: " + e.getMessage());
                    // Stop recording on critical errors
                    isRecording.set(false);
                }
            }
        }, 0, FRAME_INTERVAL_MS, TimeUnit.MILLISECONDS);
        
        System.out.println("Started recording: " + fileName + " at " + FRAME_RATE_FPS + " FPS");
    }

    public static void stopRecording() throws IOException {
        if (!isRecording.get()) {
            return; // Already stopped
        }

        System.out.println("Stopping video recording...");
        
        // Signal to stop recording
        isRecording.set(false);

        // Shutdown the executor service gracefully
        if (recordingExecutor != null) {
            recordingExecutor.shutdown();
            try {
                // Wait for current tasks to complete
                if (!recordingExecutor.awaitTermination(3, TimeUnit.SECONDS)) {
                    System.err.println("Recording tasks did not complete within timeout, forcing shutdown");
                    recordingExecutor.shutdownNow();
                    
                    // Wait a bit more for tasks to respond to being cancelled
                    if (!recordingExecutor.awaitTermination(2, TimeUnit.SECONDS)) {
                        System.err.println("Recording tasks did not respond to shutdown");
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                recordingExecutor.shutdownNow();
                System.err.println("Interrupted while waiting for recording to stop");
            }
            recordingExecutor = null;
        }

        // Finalize the encoder
        synchronized (encoderLock) {
            if (encoder != null) {
                try {
                    encoder.finish();
                    System.out.println("Video recording finalized: " + 
                        (lastRecordedFile != null ? lastRecordedFile.getName() : "unknown"));
                } catch (Exception e) {
                    System.err.println("Error finalizing video encoding: " + e.getMessage());
                    throw new IOException("Error finalizing video encoding", e);
                } finally {
                    encoder = null;
                }
            }
        }
    }

    public static String getLastRecordedFilePath() {
        return lastRecordedFile != null ? lastRecordedFile.getAbsolutePath() : null;
    }

    public static boolean isCurrentlyRecording() {
        return isRecording.get();
    }

    // Cleanup method to ensure resources are released
    public static void cleanup() {
        try {
            stopRecording();
        } catch (IOException e) {
            System.err.println("Error during cleanup: " + e.getMessage());
        }
    }
}