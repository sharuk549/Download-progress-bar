// File Name: DownloadProgressBar.java
import javax.swing.*;
import java.awt.*;

public class DownloadProgressBar extends JFrame {
    private JProgressBar progressBar;
    private JLabel statusLabel;

    public DownloadProgressBar() {
        setTitle("Download Simulator");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create progress bar
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);

        // Label
        statusLabel = new JLabel("Downloading...", SwingConstants.CENTER);

        add(statusLabel, BorderLayout.NORTH);
        add(progressBar, BorderLayout.CENTER);

        setVisible(true);
        startDownload();
    }

    private void startDownload() {
        // Thread to simulate download progress
        new Thread(() -> {
            for (int i = 0; i <= 100; i++) {
                try {
                    Thread.sleep(100); // simulate time delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                progressBar.setValue(i);
            }
            statusLabel.setText("Download Complete!");
        }).start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DownloadProgressBar::new);
    }
}
