package practical2;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.FileDialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Panel;
import java.awt.TextArea;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SimpleTextEditorAWT extends Frame implements ActionListener {

    private final TextArea textArea;
    private final Button openButton;
    private final Button saveButton;
    private final Button clearButton;

    public SimpleTextEditorAWT() {
        setTitle("Simple Text Editor");
        setSize(700, 450);
        setLayout(new BorderLayout());

        textArea = new TextArea();
        openButton = new Button("Open");
        saveButton = new Button("Save");
        clearButton = new Button("Clear");

        Panel buttonPanel = new Panel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(openButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.NORTH);
        add(textArea, BorderLayout.CENTER);

        openButton.addActionListener(this);
        saveButton.addActionListener(this);
        clearButton.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        Object source = event.getSource();

        if (source == openButton) {
            openFile();
        } else if (source == saveButton) {
            saveFile();
        } else if (source == clearButton) {
            textArea.setText("");
        }
    }

    private void openFile() {
        FileDialog dialog = new FileDialog(this, "Open File", FileDialog.LOAD);
        dialog.setVisible(true);

        if (dialog.getFile() == null) {
            return;
        }

        String filePath = dialog.getDirectory() + dialog.getFile();
        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
            textArea.setText(content.toString());
        } catch (IOException exception) {
            textArea.setText("Unable to open file: " + exception.getMessage());
        }
    }

    private void saveFile() {
        FileDialog dialog = new FileDialog(this, "Save File", FileDialog.SAVE);
        dialog.setVisible(true);

        if (dialog.getFile() == null) {
            return;
        }

        String filePath = dialog.getDirectory() + dialog.getFile();

        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(textArea.getText());
        } catch (IOException exception) {
            textArea.setText("Unable to save file: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        SimpleTextEditorAWT editor = new SimpleTextEditorAWT();
        editor.setVisible(true);
    }
}
