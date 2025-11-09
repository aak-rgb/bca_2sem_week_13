
package q3II;
import java.io.*;
public class q3II {
    public static void main(String[] args) throws Exception {
        FileInputStream f1= new FileInputStream("C:\\Users\\hp\\OneDrive\\Desktop\\abc.txt");
        FileOutputStream f2= new FileOutputStream("C:\\Users\\hp\\OneDrive\\Desktop\\pqr.txt");
        int c= f1.read();
        while(c!=-1){
            f2.write(c);
            c= f1.read();
        }
        f1.close();
        f2.close();
    }
    
}
