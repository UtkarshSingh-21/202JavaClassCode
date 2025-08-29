import java.util.*;

public class employee {
    int salary;
String name;
public void getdetails(){
    System.out.println("Details are: " +salary+ " "+ name);
}
public static void main(String[] args){
    employee m1=new employee();
    m1.salary=20000;
    m1.name="Gill";
    m1.getdetails();  
}
}