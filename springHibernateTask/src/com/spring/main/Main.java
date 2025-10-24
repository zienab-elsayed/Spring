package com.spring.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.modelTask1.Player;
import com.hibernate.modelTask2.Doctor;
import com.hibernate.modelTask2.DoctorDetails;
import com.hibernate.modelTask2.Hospital;
import com.hibernate.modelTask2.Patient;
import com.hibernate.modelTask3.Author_1;
import com.hibernate.modelTask3.Book_1;
import com.hibernate.modelTask3.Car;
import com.hibernate.modelTask3.Customer_1;
import com.hibernate.modelTask3.Department_2;
import com.hibernate.modelTask3.Driver;
import com.hibernate.modelTask3.Employee_2;
import com.hibernate.modelTask3.Hotel;
import com.hibernate.modelTask3.Order_1;
import com.hibernate.modelTask3.Passport;
import com.hibernate.modelTask3.Room;
import com.hibernate.modelTask3.Subject;
import com.hibernate.modelTask3.Teacher;
import com.hibernate.modelTask3.User_1;

public class Main {

	public static void main(String[] args) {
		
		Configuration configuration = new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Player.class)
				.addAnnotatedClass(Hospital.class)
				.addAnnotatedClass(Doctor.class)
				.addAnnotatedClass(DoctorDetails.class)
				.addAnnotatedClass(Patient.class)
				.addAnnotatedClass(User_1.class)
				.addAnnotatedClass(Passport.class)
				.addAnnotatedClass(Employee_2.class)
				.addAnnotatedClass(Department_2.class)
				.addAnnotatedClass(Order_1.class)
				.addAnnotatedClass(Customer_1.class)
				.addAnnotatedClass(Author_1.class)
				.addAnnotatedClass(Book_1.class)
				.addAnnotatedClass(Teacher.class)
				.addAnnotatedClass(Subject.class)
				.addAnnotatedClass(Room.class)
				.addAnnotatedClass(Hotel.class)
				.addAnnotatedClass(Car.class)
				.addAnnotatedClass(Driver.class);
			     
			       
			  SessionFactory factory = configuration.buildSessionFactory();	
			  Session session = factory.openSession();
			  
			  
			  //Transaction transaction=  session.beginTransaction();
			// task_1
			  /*
			  Player p1 = new Player("Ahmed",9,true);
			  Player p2 = new Player("mohamed",8,true);
			  Player p3 = new Player("Ali",10,true);
 
			  session.save(p1);
			  session.save(p2);
			  session.save(p3);
			   
			  transaction.commit();
			  
			  System.out.println(p2.toString());
			  System.out.println("============================================");
			  Player player=session.get(Player.class, 2);
			  player.setStatus(false);
			  player.setName("Osama");
			  session.update(player);
			  System.out.println(p2.toString());
			  
			  //session.delete(player);
			  */
			  session.close();
			  factory.close();
			  
	}

}
