import java.io.*;
import java.util.*;

public class Main{

    public static void main(String[] args)throws Exception{
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter role (admin/user):");

        String role=sc.nextLine();

        File file=new File("../data/Permissions.json");
        Scanner reader=new Scanner(file);

        String data="";
        while(reader.hasNextLine()){
            data+=reader.nextLine();
        }

        System.out.println("\nPermissions for"+role+":");

        if(role.equals("admin")){
            System.out.println("view,edit,delete");
        }
        else if(role.equals("user")){
            System.out.println("view");
        }
        else{
            System.out.println("No role found");
        }
    }
}