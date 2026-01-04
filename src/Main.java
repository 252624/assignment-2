import people.Employee;
import people.Person;
import people.Students;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Person> list = new ArrayList<>();
        File file1 = new File("/Users/kamosyam/IdeaProjects/assignment 2/src/employees");
        File file2 = new File("/Users/kamosyam/IdeaProjects/assignment 2/src/students");
        Scanner sc1 = new Scanner(file1);
        Scanner sc2 = new Scanner(file2);

        while(sc1.hasNext()) {
            list.add(new Employee(sc1.next(), sc1.next(), sc1.next(), sc1.nextDouble(), sc1.nextInt()));
        }
        while(sc2.hasNext()) {
            list.add(new Students(sc2.next(), sc2.next(), sc2.nextDouble(), sc2.nextInt()));
        }

        Collections.sort(list);

        printData(list);
    }
    public static void printData(Iterable<Person> p){
        for(Person person : p){
            System.out.println(person);
        }
    }
}
