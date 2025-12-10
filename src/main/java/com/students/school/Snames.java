package com.students.school;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.students.school.Age;


import org.springframework.stereotype.Component;

@Component
public class Snames {
    @Autowired
    private Age a;

    public void showAge( )
    {
        a.displayAge();
    }

    

}
