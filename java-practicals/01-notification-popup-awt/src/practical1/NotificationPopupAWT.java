package practical1;

import java.awt.Button;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class NotificationPopupAWT extends Frame implements ActionListener {

    private final Label statusLabel;

    public NotificationPopupAWT() {
        setTitle("Notification Popup System");
        setSize(420, 180);
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));
        setBackground(new Color(240, 248, 255));

        statusLabel = new Label("Click the button to show a notification.");
        Button notifyButton = new Button("Show Notification");

        Panel panel = new Panel(new FlowLayout());
        panel.add(notifyButton);

        add(statusLabel);
        add(panel);

        notifyButton.addActionListener(this);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        Frame popup = new Frame("Notification");
        popup.setSize(320, 120);
        popup.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));
        popup.setBackground(new Color(255, 250, 205));

        Label message = new Label("Assignment submitted successfully.");
        Button closeButton = new Button("Close");
        closeButton.addActionListener(e -> popup.dispose());

        popup.add(message);
        popup.add(closeButton);
        popup.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                popup.dispose();
            }
        });

        popup.setVisible(true);
        statusLabel.setText("Notification displayed.");
    }

    public static void main(String[] args) {
        NotificationPopupAWT app = new NotificationPopupAWT();
        app.setVisible(true);
    }
}
