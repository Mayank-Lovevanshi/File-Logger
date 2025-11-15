package com.fastLearner.backend;


import com.fastLearner.userInterface.UserInterface;
import java.awt.Color;
import javax.swing.JLabel;

public class Task
{
JLabel result;
public void performOperation(int opr,UserInterface ui)
{
ui.outputPanel.removeAll();
switch(opr)
{
case 0:
result = new JLabel("Please Provide Path");
result.setForeground(Color.RED);
result.setBounds(10,10,150,50);
ui.outputPanel.add(result);
System.out.println("reached");
break;
}


ui.outputPanel.revalidate();
ui.outputPanel.repaint();

}
}
