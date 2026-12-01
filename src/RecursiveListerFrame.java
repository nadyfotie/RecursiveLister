import javax.swing.*;
import java.awt.*;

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



    }



}
