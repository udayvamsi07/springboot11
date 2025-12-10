package com.students.school;
import com.students.school.Snames;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SchoolApplication {

	public static void main(String[] args) {
		 ApplicationContext con=SpringApplication.run(SchoolApplication.class, args);
		Snames ob=con.getBean(Snames.class);
		ob.showAge();
	}

}
