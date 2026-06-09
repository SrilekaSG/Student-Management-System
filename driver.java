package com.school;
import java.util.List;
import java.util.Scanner;

public class driver {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		StudentService service=new StudentService();
		boolean flag=true;
		while(flag) {
			System.out.println("Enter 1 to save");
			System.out.println("Enter 2 to update");
			System.out.println("Enter 3 to fetch");
			System.out.println("Enter 4 to delete");
			System.out.println("Enter 5 to exit");
			
			int choice =sc.nextInt();
			switch(choice) {
			
			case 1:
				student student=new student();
				System.out.println("Enter id:");
				int id=sc.nextInt();
				System.out.println("Enter name:");
				String name=sc.next();
				System.out.println("Enter age:");
				int age=sc.nextInt();
				student.setId(id);
				student.setAge(age);
				student.setName(name);
				int result=service.save(student);
				if(result!=0) {
					System.out.println("Data saved");
				}
				else {
					System.out.println("Data not saved");
				}
				break;
				
			case 2:
				student student1=new student();
				System.out.println("Enter id:");
				int id1=sc.nextInt();
				System.out.println("Enter name:");
				String name1=sc.next();
				System.out.println("Enter age:");
				int age1=sc.nextInt();
				student1.setId(id1);
				student1.setAge(age1);
				student1.setName(name1);
				int res1=service.update(student1);
				if(res1!=0) {
					System.out.println("Data updated");
				}
				else {
					System.out.println("Data not updated");
				}
				break;
				
			case 3:
				List<student>list=service.fetchall();
				for(student student2:list) {
					System.out.println(student2.getName());
				}
				break;
				
			case 4:
				System.out.println("Enter id to delete");
				int id2=sc.nextInt();
				
				int res2=service.delete(id2);
				
				if(res2!=0) {
					System.out.println("Data deleted");
				}
				else {
					System.out.println("Data not deleted");
				}
				break;
				
			case 5:
				if(service.exitt()) {
					flag=false;
				}
				break;
			default:
				System.out.println("Inalid input");
			}
			
		}
	}

}