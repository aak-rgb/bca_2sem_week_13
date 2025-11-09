
package q3III;
import java.io.*;
public class q3III {
    public static void main(String[] args) throws Exception {
        FileReader f1= new FileReader("C:\\Users\\hp\\OneDrive\\Desktop\\abc.txt");
        BufferedReader br= new BufferedReader(f1);
        FileWriter f2= new FileWriter("C:\\Users\\hp\\OneDrive\\Desktop\\pqr.txt");
        BufferedWriter bw= new BufferedWriter(f2);
        String c= br.readLine();
        while(c!=null){
            bw.write(c);
            c= br.readLine();
        }
        br.close();
        bw.close();
        f1.close();
        f2.close();
    }
    
}

