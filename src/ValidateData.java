package com.fastLearner.backend;

import com.fastLearner.userInterface.UserInterface;

public class ValidateData
{
public int valid(UserInterface ui)
{
String path = ui.pathToFolder.getText().trim();
String extension = ui.fileExtension.getText().trim();
if(path.length()==0) return 0;
else if(extension.length()==0) return 1;
else return 2; 
}
}
