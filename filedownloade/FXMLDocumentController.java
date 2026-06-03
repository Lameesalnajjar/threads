package filedownloade;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class FXMLDocumentController implements Initializable {

    @FXML private ProgressBar progressBar1;
    @FXML private ProgressBar progressBar2;
    @FXML private ProgressBar progressBar3;

    @FXML private Label status1;
    @FXML private Label status2;
    @FXML private Label status3;

    @FXML private Button startButton;

    @FXML
    private void handleStartDownload() {
        startButton.setDisable(true);
        startButton.setText("Downloading...");
        //تصفيرهم قبل البدء
        progressBar1.setProgress(0);
        progressBar2.setProgress(0);
        progressBar3.setProgress(0);
        status1.setText("Queued");
        status2.setText("Queued");
        status3.setText("Queued");

        //3ملفات
        DownloadTask task1 = new DownloadTask(progressBar1, status1);
        DownloadTask task2 = new DownloadTask(progressBar2, status2);
        DownloadTask task3 = new DownloadTask(progressBar3, status3);

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);
        Thread thread3 = new Thread(task3);

        thread1.start();
        thread2.start();
        thread3.start();

        new Thread(() -> {
            try {
                thread1.join();
                thread2.join();
                thread3.join();
                
                // تحديث الزر بعد انتهاء التحميل للجميع
                Platform.runLater(() -> {
                    startButton.setDisable(false);
                    startButton.setText("Start Again");
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }    
}