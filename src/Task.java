package com.fastLearner.backend;

import javax.swing.JCheckBox;
import com.fastLearner.userInterface.UserInterface;
import javax.swing.*;
import java.awt.*;
import javax.swing.JLabel;
import com.fastLearner.Exceptions.*;
import com.fastLearner.backend.Result;
import javax.swing.BorderFactory;
import java.util.ArrayList;
public class Task
{
JLabel result;
public void performOperation(int opr,UserInterface ui)
{
ui.outputPanel.removeAll();
JLabel showMessage = new JLabel();
showMessage.setForeground(Color.RED);
showMessage.setBounds(150,10,150,50);
if(opr<=1)
{
ui.outputPanel.add(showMessage);
}
switch(opr)
{
case 0:
showMessage.setText("Please Provide path!!!");
System.out.println("reached");
break;
case 1:
showMessage.setText("Provide File Extension!!");
System.out.println("Case 1");
break;
case 2:
Result s = new Result();
String path = ui.pathToFolder.getText().trim();
String extension = ui.fileExtension.getText().trim();
ArrayList<String> data = null;
try
{
data = s.getData(path,extension);
}
catch(Exception e)
{
System.out.println(e);
}
ArrayList<JCheckBox> boxList = new ArrayList<>();
for (String file : data)
{
JCheckBox checkBox = new JCheckBox(file);
checkBox.setFont(new Font("Arial", Font.BOLD, 18));
checkBox.setBackground(new Color(220, 240, 255));
checkBox.setOpaque(true);
checkBox.setBorderPainted(false);

JPanel rowPanel = new JPanel(new BorderLayout());
rowPanel.setBackground(new Color(220, 240, 255));
rowPanel.add(checkBox, BorderLayout.CENTER);
rowPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
rowPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
ui.outputPanel.add(rowPanel);
ui.outputPanel.add(Box.createRigidArea(new Dimension(0, 8)));
}


ui.outputPanel.revalidate();
ui.outputPanel.repaint();

}
}
}
