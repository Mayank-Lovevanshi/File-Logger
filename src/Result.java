package com.fastLearner.backend;
import com.fastLearner.Exceptions.StatusNotSetException;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.io.File;
import java.io.FilenameFilter;

class MyFilter implements FilenameFilter
{
String n;
public MyFilter(String n)
{
this.n = n;
}
public boolean accept(File dir,String name)
{
return name.endsWith(n);
}
}

public class Result
{
private String [] data=null;
public ArrayList<String> getData(String path,String extension) throws FileNotFoundException
{
ArrayList<String> item;
try
{
File f = new File(path);
MyFilter mf = new MyFilter(extension);
data = f.list(mf);
item = new ArrayList<>();
if(data!=null)
{
for(String s : data)
{
item.add(s);
}
}
else throw new FileNotFoundException("No file with this extension");
}
catch(Exception e)
{
throw new FileNotFoundException("Wrong path Provided");
}
return item;
}
}
