package com.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.model.Batch;
import com.model.Course;
import com.model.Faculty;
import com.model.Student;

public class Servicecmsimpl implements ServiceCms{

	List<Course> clist = new ArrayList<Course>();
	List<Faculty> flist = new ArrayList<Faculty>();
	List<Batch>blist = new ArrayList<Batch>();
	List<Student> slist = new ArrayList<Student>();
	Scanner sc = new Scanner(System.in);
	
	@Override
	public void addCourse() {
		// TODO Auto-generated method stub
		System.out.println("Enter how many courses you want to add");
		int n = sc.nextInt();
		for(int i=0;i<n;i++) {
		Course c = new Course();
		System.out.println("Enter Course id");
		int  cid = sc.nextInt();
		c.setCid(cid);
		System.out.println("Enter Course name");
		String cName = sc.next();
		c.setName(cName);
		clist.add(c);
		
		}
		System.out.println("Courses added Successfully");
	}

	@Override
	public void displayCourse() {
		// TODO Auto-generated method stub
	System.out.println("Course Details");
	for(Course course : clist) {
		System.out.println(course);
	}
	}

	@Override
	public void addFaculty() {
		// TODO Auto-generated method stub
		
		System.out.println("Enter the number of faculties you want to add");
		int n = sc.nextInt();
		for(int i=0;i<n;i++) {
		Faculty f = new Faculty();
		System.out.println("Enter Faculty Id");
		int fid = sc.nextInt();
		f.setFid(fid);
		System.out.println("Enter Faculty fname");
		String fname = sc.next();
		f.setFname(fname);
		flist.add(f);
		System.out.println("Enter the cid from below mentioned course list that will get added successfully!!!");
		displayCourse();
		int cidIn = sc.nextInt();
		for(Course c:clist) {
			if(cidIn == c.getCid()) {
				f.setC(c);
				break;
			}else {
				continue;
			}
		}
		}
		
	}

	@Override
	public void displayFaculty() {
		// TODO Auto-generated method stub
	System.out.println("Faculty Details");
	for(Faculty f:flist) {
		System.out.println(f);
	}
		
	}

	@Override
	public void addBatch() {
		// TODO Auto-generated method stub
	System.out.println("Enter the Number of batches you want to add");
	int n = sc.nextInt();
	for(int i =0;i<n;i++) {
		Batch b = new Batch();
		System.out.println("Enter Batch id");
		int bid = sc.nextInt();
		b.setBid(bid);
		System.out.println("Enter Batch Name");
		String bname = sc.next();
		b.setBname(bname);
		blist.add(b);
		System.out.println("Enter the fid from below mentioned faculty list that will get added successfully!!!");
		displayFaculty();
		int fidIn = sc.nextInt();
		for(Faculty f:flist) {
			if(fidIn == f.getFid()) {
				b.setF(f);
				break;
			}else {
				continue;
			}
		}
		}
	}
	

	@Override
	public void DisplayBatch() {
		// TODO Auto-generated method stub
		System.out.println("------Batch Details-------");
		for(Batch b1:blist) {
			System.out.println(b1);
		}
		
	}

	@Override
	public void addStudent() {
		// TODO Auto-generated method stub
		System.out.println("Enter the Number of Students you want to add");
		int n = sc.nextInt();
		for(int i =0;i<n;i++) {
			Student s = new Student();
			System.out.println("Enter Student id");
			int sid = sc.nextInt();
			s.setSid(sid);
			System.out.println("Enter Student Name");
			String sname = sc.next();
			s.setSname(sname);
			slist.add(s);
			System.out.println("Enter the bid from below mentioned batch list that will get added successfully!!!");
			DisplayBatch();
			int bidIn = sc.nextInt();
			for(Batch b:blist) {
				if(bidIn == b.getBid()){
					s.setB(b);
					break;
				}else {
					continue;
				}
			}
			}
		
	}

	@Override
	public void displayStudent() {
		// TODO Auto-generated method stub
		for(Student s1:slist) {
			System.out.println(s1);
		}
		
	}

	@Override
	public void updateFunctions() {
		// TODO Auto-generated method stub
		boolean flag = true;
		System.out.println("Enter Student Id you want to Update");
		int stud_id = sc.nextInt();
		while(flag) {
			System.out.println("---Update Details---");
			System.out.println("1.Update Student Details");
			System.out.println("2.Update Batch Details");
			System.out.println("3.Update Faculty Details");
			System.out.println("4.Update Course Details");
			System.out.println("---5.Exit---");
			System.out.println("Enter your choice");
			int ch = sc.nextInt();
			switch(ch) {
			case 1:
				for(Student s:slist)
				if(slist!=null && s.getSid() == stud_id ) {
					System.out.println("Enter the name of the student which you want to update");
					s.setSname(sc.next());
					System.out.println("Student name updated successfully");
				}
				break;
			case 2:
				for(Student s:slist)
					if(slist!=null && s.getSid() == stud_id ) {
						System.out.println("Enter the name of the Batch which you want to update");
						s.getB().setBname(sc.next());
						System.out.println("Batch name updated successfully");
					}
				break;
			case 3:
				for(Student s:slist)
					if(slist!=null && s.getSid() == stud_id ) {
						System.out.println("Enter the name of the Faculty which you want to update");
						s.getB().getF().setFname(sc.next());
						System.out.println("Batch name updated successfully");
					}
				
				break;
			case 4:
				for(Student s:slist)
					if(slist!=null && s.getSid() == stud_id ) {
						System.out.println("Enter the name of the Course which you want to update");
						s.getB().getF().getC().setName(sc.next());
						System.out.println("Batch name updated successfully");
					}	
				break;
			case 5:
				flag = false;
				break;
			default:
				System.out.println("Invalid choice");
			}
		}
		
		
	}

	@Override
	public void deleteFunctions() {
		// TODO Auto-generated method stub
		System.out.println("Enter student Id which you want to delete");
		int stdid= sc.nextInt();
		Student delete_student = null;
		for(Student s1:slist) {
			if(slist!=null && stdid == s1.getSid()) {
				delete_student = s1;
			}
		}
		slist.remove(delete_student);
		System.out.println("Student Deleted Successfully");
		
		
	}

}
