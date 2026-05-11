/**
 * The `Client` class in Java represents a chat client GUI with message formatting and interaction
 * functionalities.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.net.Socket;
import javax.swing.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;


public class Client extends JFrame implements ActionListener{

    private int WIDTH = 370;
    private int HEIGHT = 600;

    JTextField text; 
    JPanel textPanel;

    private Socket socket;
    private DataInputStream in;
    private DataOutputStream out;

    Box textBox = Box.createVerticalBox();  

    Client(String userName)
    {
        setSize(WIDTH, HEIGHT);
        setResizable(false);
        getContentPane().setBackground(Color.BLACK);
        setLocation(650,50);
        setLayout(null);

        JPanel settingJPanel = new JPanel();
        settingJPanel.setSize(WIDTH, 50);
        settingJPanel.setBackground(Color.BLACK);
        settingJPanel.setLayout(null);
        add(settingJPanel);

        ImageIcon dummy_dp = new ImageIcon(ClassLoader.getSystemResource("Icon/Contacts.jpg"));
        Image dummImage = dummy_dp.getImage().getScaledInstance(40,40, Image.SCALE_SMOOTH);
        ImageIcon dp = new ImageIcon(dummImage);
        JLabel profile = new JLabel(dp);
        profile.setBounds(10, 6,40,40);
        settingJPanel.add(profile);

        JLabel name = new JLabel(userName);
        name.setBounds(53, 10, 100, 20);
        name.setForeground(new Color(245, 245, 245, 255));
        name.setFont(new Font("Times new roman", Font.BOLD,15));
        settingJPanel.add(name);

        JLabel status = new JLabel("Active now");
        status.setBounds(53, 25, 100, 20);
        status.setForeground(new Color(245, 245, 245, 255));
        status.setFont(new Font("Times new roman", Font.PLAIN,10));
        settingJPanel.add(status);


        ImageIcon dummy_status = new ImageIcon(ClassLoader.getSystemResource("Icon/status.jpg"));
        Image dummStatusImage = dummy_status.getImage().getScaledInstance(10,10, Image.SCALE_SMOOTH);
        ImageIcon statusIcon = new ImageIcon(dummStatusImage);
        JLabel greenDot = new JLabel(statusIcon);
        greenDot.setBounds(100, 31,10,10);
        settingJPanel.add(greenDot);


        ImageIcon dummy_ph = new ImageIcon(ClassLoader.getSystemResource("Icon/phone.jpg"));
        Image dummPhone = dummy_ph.getImage().getScaledInstance(40,40, Image.SCALE_SMOOTH);
        ImageIcon phoneIcon = new ImageIcon(dummPhone);
        JLabel phone = new JLabel(phoneIcon);
        phone.setBounds(250, 6,40,40);
        settingJPanel.add(phone);


        ImageIcon dummy_vd = new ImageIcon(ClassLoader.getSystemResource("Icon/video.jpg"));
        Image dummVideo = dummy_vd.getImage().getScaledInstance(40,40, Image.SCALE_SMOOTH);
        ImageIcon videoIcon = new ImageIcon(dummVideo);
        JLabel video = new JLabel(videoIcon);
        video.setBounds(290, 6,40,40);
        settingJPanel.add(video);


        ImageIcon dummy_d = new ImageIcon(ClassLoader.getSystemResource("Icon/dot.jpg"));
        Image dummD = dummy_d.getImage().getScaledInstance(50,50, Image.SCALE_SMOOTH);
        ImageIcon DotIcon = new ImageIcon(dummD);
        JLabel Dot = new JLabel(DotIcon);
        Dot.setBounds(335, 15,20,20);
        settingJPanel.add(Dot);

        textPanel = new JPanel();
        textPanel.setBounds(0,51,WIDTH,HEIGHT-100);
        textPanel.setBackground(new Color(245, 245, 245, 255));
        add(textPanel);

        JPanel buttomJPanel = new JPanel();
        buttomJPanel.setBounds(0,501,WIDTH,HEIGHT);
        buttomJPanel.setBackground(Color.black);
        buttomJPanel.setLayout(null);
        add(buttomJPanel);

        ImageIcon dummy_GalaryIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/Galary.jpg"));
        Image dummGal = dummy_GalaryIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        ImageIcon galaryIcon = new ImageIcon(dummGal);
        JLabel galary = new JLabel(galaryIcon);
        galary.setBounds(65, 52, 40, 40);
        buttomJPanel.add(galary);

        galary.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showOpenDialog(null);
                if (result == JFileChooser.APPROVE_OPTION){
                    File selectedFile = fileChooser.getSelectedFile();
                    String path = selectedFile.getAbsolutePath();
                    String msg = text.getText();
                    if(!msg.equals("Enter Text"))
                        text.setText(msg+path);
                    else
                        text.setText(path);
                    System.out.println("Selected file: " + selectedFile.getAbsolutePath());
                } 
                else 
                {
                    System.out.println("No file selected.");
                }
            }
        });

        ImageIcon dummy_HomeIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/home.jpg"));
        Image dummHome = dummy_HomeIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ImageIcon HomeIcon = new ImageIcon(dummHome);
        JLabel home = new JLabel(HomeIcon);
        home.setBounds(10, 43, 60, 60);
        buttomJPanel.add(home);

        home.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                setVisible(false);
            }
        });


        text = new JTextField("Enter Text");
        text.setBounds(120, 56, WIDTH - 200, 35);
        text.setBackground(Color.DARK_GRAY);
        text.setForeground(new Color(245, 245, 245, 255));
        text.setFont(new Font("Times New Roman", Font.PLAIN, 12 ));
        
        text.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                String msg = text.getText();
                if(msg.equals("Enter Text"))
                    text.setText("");
            }
        });


        buttomJPanel.add(text);

        JButton send = new JButton("Send");
        send.setFocusable(false);
        send.setBounds(295,56,69,35);
        send.setForeground(new Color(245, 245, 245, 255));
        send.setBackground(Color.DARK_GRAY);
        send.setFont(new Font("Times New Roman",Font.BOLD,12));
        send.addActionListener(this);
        buttomJPanel.add(send);

        send.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("ENTER"), "enterPressed");
        send.getActionMap().put("enterPressed", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                send.doClick(); // Simulates a physical click
            }
        });

        setUndecorated(true);
        setVisible(true);
    }
    
    public JPanel messageFormat(String msg){

        JTextArea outputText = new JTextArea(msg);
        outputText.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        outputText.setEditable(false);
        outputText.setLineWrap(true); // The "line breaker"
        outputText.setWrapStyleWord(true); // Breaks at words, not in the middle of words
        outputText.setBackground(new Color(220, 248, 198));
        outputText.setOpaque(true);

        // Limit the width to half of the textPanel
        int maxWidth = textPanel.getWidth() / 2;
        outputText.setMaximumSize(new Dimension(maxWidth, Integer.MAX_VALUE));
        outputText.setColumns(12); // Initial suggested width

        JPanel outputPanel = new JPanel();
        outputPanel.setLayout(new BoxLayout(outputPanel, BoxLayout.Y_AXIS));
        outputPanel.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        outputPanel.setBackground(new Color(220, 248, 198));
        outputText.setAlignmentX(Component.RIGHT_ALIGNMENT);
        outputPanel.add(outputText);

        LocalTime time = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mma");

        JLabel timeLabel = new JLabel();
        timeLabel.setFont(new Font("SAN_SERIF", Font.PLAIN, 8));
        timeLabel.setText(time.format(formatter));

        timeLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        outputPanel.add(timeLabel, BorderLayout.PAGE_END);

        return outputPanel;
    }

    public void actionPerformed(ActionEvent e){

        try{
            String msg = text.getText();
            JPanel outputPanel = messageFormat(msg);

            JPanel rightTextPanel = new JPanel(new BorderLayout());
            rightTextPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
            rightTextPanel.setBackground(new Color(245, 245, 245, 255));
            rightTextPanel.add(outputPanel,BorderLayout.LINE_END);

            textBox.add(rightTextPanel);

            textBox.add(Box.createVerticalStrut(10));
            textBox.setOpaque(true);

            textPanel.setLayout(new BorderLayout());
            textPanel.add(textBox, BorderLayout.PAGE_END);

            out.writeUTF(msg);

        }catch(Exception ex){
            ex.printStackTrace();
        }

        text.setText("Enter Text");

        repaint();
        revalidate();
    }
    // The code below is creating a method `joinServer()` that establishes a socket connection to a
    // server running on localhost at port 12346. It then continuously reads messages from the server
    // using a DataInputStream, formats the messages into a JPanel using the `messageFormat()` method,
    // and displays the formatted message in a GUI text panel. The code runs in a separate thread to
    // avoid blocking the main application thread.
    public void joinServer(){

        new Thread(() -> {
            try{
                socket = new Socket("localhost", 12346);
               
                while(true){
                    in = new DataInputStream(socket.getInputStream());
                    out = new DataOutputStream(socket.getOutputStream());

                    while(true){
                        String msg = in.readUTF();
                        JPanel outputPanel = messageFormat(msg);

                        JPanel rightTextPanel = new JPanel(new BorderLayout());
                        rightTextPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
                        rightTextPanel.setBackground(new Color(245, 245, 245, 255));
                        rightTextPanel.add(outputPanel, BorderLayout.LINE_START);

                        textBox.add(rightTextPanel);

                        textBox.add(Box.createVerticalStrut(10));
                        textBox.setOpaque(true);

                        textPanel.setLayout(new BorderLayout());
                        textPanel.add(textBox, BorderLayout.PAGE_END);

                        repaint();
                        revalidate();
                    }
                }
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }).start();
    }
}
