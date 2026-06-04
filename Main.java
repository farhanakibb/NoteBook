import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.Keymap;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.*;

class myGame extends JFrame implements ActionListener , ChangeListener {
    JLabel label;
    JButton openButton,modeButton, saveButton;
    JPanel topPanel, bottomPanel, middlePanel, leftPanel, rightPanel;
    JTextArea tf;

    // save things
    JFrame savewindow;
    JTextField file_name_save;
    JLabel save_label;
    JButton savedButton;

    ImageIcon topImage;
    JLabel imagelabel;
    Image resizedImage;
    ImageIcon resizedIcon;

    JSlider slider;
    JLabel slider_label;

    myGame(){
        tf = new JTextArea();
        slider = new JSlider(1,50,17);
        slider.setBounds(255,11,70,10);
        slider.setPaintLabels(true);
        slider.setBackground(new Color(255,255,180));
        tf.setFont(new Font("Dialog", Font.PLAIN, slider.getValue()));
        tf.setBackground(new Color(230,225,211));
        tf.setForeground(Color.black);

        topImage = new ImageIcon("C:\\Users\\LENOVO-THNNKPAD\\IdeaProjects\\swing_game\\src\\174314.png");

        resizedImage = topImage.getImage().getScaledInstance(37, 25, Image.SCALE_SMOOTH);
         resizedIcon = new ImageIcon(resizedImage);

        slider_label = new JLabel();
        slider_label.setBounds(265,22,70,10);
        slider_label.setFont(new Font("Arial", Font.BOLD, 8));
        slider.addChangeListener(this);
        slider_label.setText("Font Size = "+ slider.getValue());




        buttons();
        panels();







        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.setSize(450,500);
        this.setVisible(true);
        this.setTitle("NOTEs");


        this.add(topPanel, BorderLayout.NORTH);
        this.add(bottomPanel, BorderLayout.SOUTH);
        this.add(middlePanel, BorderLayout.CENTER);
        this.add(leftPanel, BorderLayout.WEST);
        this.add(rightPanel, BorderLayout.EAST);



    }

   public void buttons(){
       openButton = new JButton("Open");
       openButton.setBounds(20,7, 65,25);
       openButton.addActionListener(this);
       openButton.setFont(new Font("Arial", Font.BOLD, 11));
       openButton.setFocusable(false);


       modeButton = new JButton();
       modeButton.setFocusable(false);
       modeButton.setBounds(90,7,90,25);
       modeButton.setText("DarkMode");
       modeButton.addActionListener(this);
       modeButton.setFont(new Font("Arial", Font.BOLD, 9));

       saveButton = new JButton();
       saveButton.setFocusable(false);
       saveButton.setBounds(185,7,60,25);
       saveButton.addActionListener(this);
       saveButton.setText("Save");
       saveButton.setFont(new Font("Arial", Font.BOLD, 11));
   
   }
   public void panels(){

       topPanel = new JPanel();
       topPanel.setBackground(new Color(255,255,180));
       topPanel.setLayout(null);


       bottomPanel = new JPanel();
       bottomPanel.setBackground(new Color(255,255,180));

       rightPanel = new JPanel();
       rightPanel.setBackground(new Color(200,200,180));

       leftPanel = new JPanel();
       leftPanel.setBackground(new Color(200,200,180));

       middlePanel = new JPanel();
       middlePanel.setBackground(Color.pink);
       middlePanel.setLayout(new BorderLayout());

       topPanel.setPreferredSize(new Dimension(100, 40));
       bottomPanel.setPreferredSize(new Dimension(100, 10));
       middlePanel.setPreferredSize(new Dimension(100, 100));
       rightPanel.setPreferredSize(new Dimension(5, 100));
       leftPanel.setPreferredSize(new Dimension(5, 100));

       middlePanel.add(tf, BorderLayout.CENTER);

       topPanel.add(openButton);
       topPanel.add(modeButton);
       topPanel.add(saveButton);
       topPanel.add(slider);
       topPanel.add(slider_label);


   }

    public void saveWindow(){
        savewindow = new JFrame();

        savewindow.setLayout(null);
        savewindow.setSize(250,190);
        savewindow.setVisible(true);

        savewindow.setTitle("Save");

        file_name_save = new JTextField();
        file_name_save.setBounds(20,35,200, 40);

        save_label = new JLabel();
        save_label.setBounds(65,10,150,20);
        save_label.setText("Enter File Name");

        savedButton = new JButton();
        savedButton.setBounds(68,85, 90, 40);

        savedButton.setText("SAVE");
        savedButton.setFocusable(false);
        savedButton.addActionListener(this);



        savewindow.add(file_name_save);
        savewindow.add(savedButton);
        savewindow.add(save_label);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
            if(e.getSource() == openButton){
                JFileChooser fileChooser = new JFileChooser();
                int response = fileChooser.showOpenDialog(null);
                if(response == JFileChooser.APPROVE_OPTION){
                    try {
                        BufferedReader reader = new BufferedReader(new FileReader(fileChooser.getSelectedFile().getAbsolutePath()));
                        String line;
                        while((line = reader.readLine()) != null){
                            tf.setText(tf.getText()+"\n"+line);
                            System.out.println(fileChooser.getSelectedFile());
                        }
                        reader.close();
                    } catch (FileNotFoundException ex) {
                        throw new RuntimeException(ex);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                // saveWindow();
            }
            if(e.getSource() == savedButton){
                try {

                    BufferedWriter writer = new BufferedWriter(new FileWriter(file_name_save.getText()));
                    String inp = tf.getText();
                    writer.write(inp);
                    writer.close();
                    System.out.println("succesfully done");
                    System.out.println(inp);
                } catch (IOException ex) {

                }
            }
            if(e.getSource() == modeButton){
                if(modeButton.getText() == "DarkMode"){
                    darkMode();
                }
                else{
                    lightMode();
                }
            }
            if(e.getSource() == saveButton){
                JFileChooser fileChooser = new JFileChooser();
                int response = fileChooser.showSaveDialog(null);
                if(response == JFileChooser.APPROVE_OPTION){
                    try {
                        BufferedWriter writer = new BufferedWriter(new FileWriter(fileChooser.getSelectedFile()));
                        writer.write(tf.getText());
                        writer.close();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }

            }

    }
    public void darkMode(){
        tf.setBackground(Color.black);
        tf.setForeground(Color.white);
        modeButton.setText("LightMode");
        topPanel.setBackground(Color.LIGHT_GRAY);
        bottomPanel.setBackground(Color.lightGray);
        leftPanel.setBackground(Color.BLACK);
        rightPanel.setBackground(Color.black);
        slider.setBackground(Color.LIGHT_GRAY);


    }
    public void lightMode(){
        tf.setBackground(new Color(230,225,211));
        tf.setForeground(Color.black);
        topPanel.setBackground(new Color(255,255,180));
        bottomPanel.setBackground(new Color(255,255,180));
        rightPanel.setBackground(new Color(200,200,180));
        leftPanel.setBackground(new Color(200,200,180));
        modeButton.setText("DarkMode");
        slider.setBackground(new Color(255,255,180));
    }


    @Override
    public void stateChanged(ChangeEvent e) {
        slider_label.setText("Font Size = "+ slider.getValue());
        tf.setFont(new Font("Dialog", Font.PLAIN, slider.getValue()));

    }
}



public class Main {
    public static void main(String[] args) {
          new myGame();
    }
}