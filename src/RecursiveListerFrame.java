import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveListerFrame extends JFrame {
    JTextArea fileArea = new JTextArea();
    JButton btnStart = new JButton("Start");
    JButton btnQuit = new JButton("Quit");

    public RecursiveListerFrame(){
        setTitle("RecursiveLister");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800,600);
        setLayout(new BorderLayout());


        JLabel  title = new JLabel("RecursiveLister", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif",Font.BOLD,26));
        JPanel panel = new JPanel();
        panel.add(btnStart);
        panel.add(btnQuit);



       fileArea.setEditable(false);


        add(title,BorderLayout.NORTH);
        add(new JScrollPane(fileArea),BorderLayout.CENTER);
        add(panel,BorderLayout.SOUTH);

        btnQuit.addActionListener( e -> System.exit(0));
        btnStart.addActionListener(e -> chooseFolder());



    }

    private void chooseFolder()
    {
        JFileChooser chooser = new JFileChooser(System.getProperty("user.dir"));
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION){
           File folder  = chooser.getSelectedFile();
            fileArea.setText(folder.getAbsolutePath());
            listFiles(folder, 1);
        }


    }
    private void listFiles(File folder, int depth) {
        File[] items = folder.listFiles();
        if (items == null) {
            return;
        }
        String indent = "    ".repeat(depth);
        for (File item : items) {
            if (item.isDirectory()) {
                fileArea.append(indent + "[" + item.getName() + "]\n");
                listFiles(item, depth + 1);
            } else {
                fileArea.append(indent + item.getName() + "\n");
            }
        }
    }



}
