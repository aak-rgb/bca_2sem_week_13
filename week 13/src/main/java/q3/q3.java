
package q3;
import java.io.*;
public class q3 {
    public static void main(String[] args) throws Exception {
        FileReader f1= new FileReader("C:\\Users\\hp\\OneDrive\\Desktop\\abc.txt");
        FileWriter f2= new FileWriter("C:\\Users\\hp\\OneDrive\\Desktop\\pqr.txt");
        int c= f1.read();
        while(c!=-1){
            f2.write(c);
            c= f1.read();
        }
        f1.close();
        f2.close();
    }
    
}
