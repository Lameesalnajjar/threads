package filedownloade;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class DownloadTask implements Runnable {
    private final ProgressBar progressBar;
    private final Label statusLabel;

    public DownloadTask(ProgressBar progressBar, Label statusLabel) {
        this.progressBar = progressBar;
        this.statusLabel = statusLabel;
    }

    @Override
    public void run() {
        Platform.runLater(() -> statusLabel.setText("Downloading..."));

        for (int i = 0; i <= 100; i += 10) {
            try {
                Thread.sleep(300); 
                final double progress = i / 100.0;
                final int percent = i;
                
                Platform.runLater(() -> {
                    progressBar.setProgress(progress);
                    statusLabel.setText("Downloading... " + percent + "%");
                });
            } catch (InterruptedException e) {
                return;
            }
        }
        Platform.runLater(() -> statusLabel.setText("Done"));
    }
}