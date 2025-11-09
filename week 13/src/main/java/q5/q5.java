
package q5;
import java.io.*;
public class q5 {
    public static void main(String[] args) throws Exception {
        FileReader f1= new FileReader("C:\\Users\\hp\\OneDrive\\Desktop\\abc.txt");
        BufferedReader br= new BufferedReader(f1);
        String c= br.readLine();
        int line=0;
        while(c!=null){
            line++;
            c= br.readLine();
        }
        br.close();
        f1.close();
        System.out.println(line);
    }
    
}

