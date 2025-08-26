package CSE;
import java.io.*;
public class Statickeyword {
  
  
    private static String str = "java programming";
    // Static class
    static class MyNestedClass {
      // non-static method
      public void disp(){
      System.out.println(str);
      }
    }
    public static void main(String args[])
    {
      Statickeyword.MyNestedClass obj= new Statickeyword.MyNestedClass();
      obj.disp();
    
  }

}