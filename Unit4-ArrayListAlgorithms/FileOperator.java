import java.util.*;
import java.io.*;
public class FileOperator{
  private static File myFile;
  private static Scanner fileReader;

  public static ArrayList<String> getStringData(String fileName){
    ArrayList<String> list = new ArrayList<>();
    try{
      myFile = new File(fileName);
      fileReader = new Scanner(myFile);
      while(fileReader.hasNextLine()){
          list.add(fileReader.nextLine());
    }
    fileReader.close();
    } catch(Exception e){
        System.out.println(e.getMessage());
  }
  return list;
    }
}