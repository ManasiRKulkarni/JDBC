package com.example;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class DemoApplication {
    static void main(String[] args) {
        try(StudentDao dao = new StudentDaoImpl()){
            List<Student> list = dao.findAll();
            for(Student s : list){
                System.out.println(s);
            }
        }catch (Exception ex){
            ex.printStackTrace();
        }

        try(StudentDao dao = new StudentDaoImpl()){
            Student s = new Student(6,"Elon",97.2);
            int count = dao.save(s);
            System.out.println("Inserted records : "+count);
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
