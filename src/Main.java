import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    List<Person> people= new ArrayList<>();
    Employees person1 = new Employees("Arsen ",1,"Arsenov ",500, "'CEO'");
    Students person2 = new Students("Erasyl ", 2,"Erasylov" , 3.99);
    Students person3 = new Students ("Alan ",3,"Alanov" ,2.69);
    Employees person4 = new Employees ("Temirlan ",4,"Temirlanov ",480, " 'translator'");

    people.add(person1);
    people.add(person2);
    people.add(person3);
    people.add(person4);
    Collections.sort(people);
        for (Person person : people) {
            System.out.println(person + " earns " + person.getPaymentAmount()+"$" );
        }
    }

}