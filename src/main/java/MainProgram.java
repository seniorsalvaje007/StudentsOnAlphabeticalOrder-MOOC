
import java.util.ArrayList;
import java.util.Collections;

public class MainProgram {

    public static void main(String[] args) {
        
        ArrayList<Student> lista = new ArrayList<>();
        
        Student first = new Student("Anan");
        Student second = new Student("Luis");
        Student third = new Student("Zecarias");
        
        lista.add(first);
        lista.add(second);
        lista.add(third);
        
        Collections.sort(lista);
        
        for (Student student : lista) {
            System.out.println(student.getName());
        }
        
        System.out.println(first.compareTo(second));
   }
}
