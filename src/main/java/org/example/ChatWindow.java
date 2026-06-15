package org.example;

import javax.crypto.DecapsulateException;
import javax.print.attribute.standard.JobKOctets;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class ChatWindow extends JFrame {

        private JTextArea chatArea;
        private JTextField messageField;
        private JList<String> usersList;
        private JButton sendButton;

        private DefaultListModel<String> listmodel;

        private HashMap<String,Integer> activeusers;

        private ChatWindow() throws HeadlessException
        {
            int windowwidth = 600;
            int windowheit = 400;

            double rightpanelWidth = 0.9;
            double rightpanelHeit = 0.3;

            setSize(windowwidth,windowheit);
            setTitle("Czat");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            activeusers = new HashMap<>();
            chatArea = new JTextArea();
            listmodel= new DefaultListModel<>();
            chatArea.setEditable(true);
            chatArea.setPreferredSize(new Dimension((int) ((1-rightpanelWidth)*windowwidth),(int) ((1-rightpanelHeit)*windowheit)));
            messageField = new JTextField(46);
            usersList = new JList<>(listmodel);
            sendButton = new JButton("Send");
            JPanel bottomPanel = new JPanel();
            bottomPanel.add(messageField,BorderLayout.CENTER);
            bottomPanel.add(sendButton,BorderLayout.EAST);
            sendButton.addActionListener( e -> sendAndClear());
            JPanel leftpanel = new JPanel();
            leftpanel.add(chatArea);
            leftpanel.setBackground(Color.YELLOW);

            JPanel rightpanel = new JPanel();
            rightpanel.add(usersList);
            rightpanel.setBackground(Color.BLUE);

            this.add(bottomPanel,BorderLayout.SOUTH);
            this.add(rightpanel,BorderLayout.EAST);
            this.add(leftpanel,BorderLayout.WEST);

            this.getContentPane().setBackground(Color.red);
            rightpanel.setPreferredSize(new Dimension((int) (rightpanelWidth*windowwidth),(int) (rightpanelHeit*windowheit)));
            addusertoTheLsit("jacek");
            addusertoTheLsit("baczxzxqweqwis213");
            addusertoTheLsit("baczxzxis213");;
            addusertoTheLsit("baiqqwes213");
            addusertoTheLsit("baisads213");
            addusertoTheLsit("baisads123213");
            addusertoTheLsit("bairezs213");
            addusertoTheLsit("bagfwis213312");

        }

        private void addusertoTheLsit(String username)
        {
            listmodel.add(activeusers.size(),username);
            activeusers.put(username,activeusers.size());

        }

        private void removeUser(String username) {
            listmodel.remove(activeusers.get(username)) ;
            activeusers.remove(username);
        }


        private void sendAndClear()
        {
            String message = messageField.getText();
            //client.send();
            messageField.setText("");
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater( () ->
            {
                org.example.ChatWindow window = new org.example.ChatWindow();
                window.setVisible(true);
            });
        }
    }

