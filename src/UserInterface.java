package com.fastLearner.userInterface;

import com.fastLearner.backend.Task;
import com.fastLearner.backend.ValidateData;

import javax.swing.JScrollPane;
import java.awt.Dimension;
import javax.swing.JLabel;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.BoxLayout;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class UserInterface implements ActionListener
{
public JFrame jf;
public JLabel labelPathToFolder;
public JLabel labelFileExtension;
public JTextField pathToFolder;
public JTextField fileExtension;
public JButton startButton;
public JPanel outputPanel;
public JScrollPane scrollPane;
public JComboBox<String> fieldsToSelect;
public UserInterface()
{
jf = new JFrame("File Logger");
jf.setLayout(null);
jf.setSize(700,700);
jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

labelPathToFolder = new JLabel("Enter the Path to Folder : ");
labelPathToFolder.setFont(new Font("Arial",Font.PLAIN,14));
labelPathToFolder.setBounds(20,50,200,50);
jf.add(labelPathToFolder);

labelFileExtension = new JLabel("Enter the File Extension : ");
labelFileExtension.setFont(new Font("Arial",Font.PLAIN,14));
labelFileExtension.setBounds(20,120,200,50);
jf.add(labelFileExtension);

pathToFolder = new JTextField();
pathToFolder.setBounds(200,50,300,50);
jf.add(pathToFolder);

fileExtension = new JTextField();
fileExtension.setBounds(200,120,300,50);
jf.add(fileExtension);

outputPanel = new JPanel();
outputPanel.setBackground(Color.LIGHT_GRAY); 
outputPanel.setLayout(new BoxLayout(outputPanel,BoxLayout.Y_AXIS));
outputPanel.setPreferredSize(new Dimension(450,800));

scrollPane = new JScrollPane(outputPanel);
scrollPane.setBounds(20,200,450,450);
scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

jf.add(scrollPane);

startButton = new JButton("Find");
startButton.setBounds(510,120,100,50);
startButton.addActionListener(this);
jf.add(startButton);

String []options = {"Delete","Hide","Read Only","Unhide"};

fieldsToSelect = new JComboBox(options);
fieldsToSelect.setBounds(510,500,150,100);
jf.add(fieldsToSelect);

jf.setVisible(true);
}

public void actionPerformed(ActionEvent e)
{
System.out.println("Button Clicked");
int output = new ValidateData().valid(this);
Task t = new Task();
t.performOperation(output,this);
}
}
