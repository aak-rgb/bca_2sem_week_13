
package q4;
import java.io.*;
public class q4 {
    public static void main(String[] args) throws Exception {
        FileReader f1= new FileReader("C:\\Users\\hp\\OneDrive\\Desktop\\abc.txt");
        int c= f1.read();
        int count=0;
        while(c!=-1){
            c= f1.read();
            count++;
        }
        f1.close();
        System.out.println(count);
    }
    
}

