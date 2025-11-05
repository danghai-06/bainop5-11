import java.util.ArrayList;
import java.util.Collections;

public class ListSortable <Student> {
    private ArrayList<Student> list;
    public ListSortable(ArrayList<Student> list){
        this.list = list;
    }
    public void add(Student student){
        this.list.add(student);
    }
    public void print() {
        Collections.sort(this.list.getName());

        for(Student student : this.list){
            System.out.println(student.toString());
        }
    }

}
