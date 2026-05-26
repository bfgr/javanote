import javax.swing.*;
import java.awt.*;
import java.io.*;

public class JavaNote {

    JFrame frame;
    JTextArea textArea;

    public JavaNote() {

        frame = new JFrame("JavaNote");
        frame.setSize(600,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(textArea);

        JPanel panel = new JPanel();

        JButton saveButton = new JButton("Save");
        JButton clearButton = new JButton("Clear");
        JButton openButton = new JButton("Open");

        saveButton.addActionListener(e -> saveNote());
        clearButton.addActionListener(e -> textArea.setText(""));
        openButton.addActionListener(e -> openNote());

        panel.add(saveButton);
        panel.add(openButton);
        panel.add(clearButton);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void saveNote() {

        JFileChooser fileChooser = new JFileChooser();

        int option = fileChooser.showSaveDialog(frame);

        if(option == JFileChooser.APPROVE_OPTION){

            File file = fileChooser.getSelectedFile();

            try{
                BufferedWriter writer =
                        new BufferedWriter(
                                new FileWriter(file)
                        );

                writer.write(textArea.getText());
                writer.close();

                JOptionPane.showMessageDialog(
                        frame,
                        "Note saved!"
                );

            }catch(Exception e){
                JOptionPane.showMessageDialog(
                        frame,
                        "Error!"
                );
            }
        }
    }

    private void openNote() {

        JFileChooser fileChooser = new JFileChooser();

        int option = fileChooser.showOpenDialog(frame);

        if(option == JFileChooser.APPROVE_OPTION){

            File file = fileChooser.getSelectedFile();

            try{
                BufferedReader reader =
                        new BufferedReader(
                                new FileReader(file)
                        );

                textArea.read(reader,null);

                reader.close();

            }catch(Exception e){
                JOptionPane.showMessageDialog(
                        frame,
                        "Error!"
                );
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new JavaNote()
        );
    }
}