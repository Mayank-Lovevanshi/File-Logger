package com.fastLearner.userInterface;

import com.fastLearner.backend.Task;

import javax.swing.JLabel;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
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
outputPanel.setLayout(null);
outputPanel.setBackground(Color.LIGHT_GRAY); 
outputPanel.setBounds(20,200,450,450);
jf.add(outputPanel);

startButton = new JButton("Find");
startButton.setBounds(510,120,100,50);
startButton.addActionListener(this);
jf.add(startButton);

jf.setVisible(true);
}

public void actionPerformed(ActionEvent e)
{
System.out.println("Button Clicked");
String path = pathToFolder.getText().trim();
String extension = fileExtension.getText().trim();

Task t = new Task();

if(path.length()==0)
{
t.performOperation(0,this);
}
//if(extension.length()==0)
//{
//t.performOperation(1,this);
//}

System.out.println(path);
}
}
