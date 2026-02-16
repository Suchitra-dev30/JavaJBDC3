package com.jdbccurd;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Properties;
import java.util.Scanner;

import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class ProjectCurd {
	public static Connection myCon() {
		Connection con=null;
		try {
			FileInputStream fis=new FileInputStream("C:\\Users\\suchitra\\OneDrive\\Pictures\\Documents\\FullStack_Java\\Java_Pratice\\JavaJBDC3\\src\\com\\jdbccurd\\jdbc.properties");
			Properties p=new Properties();
			p.load(fis);
			
			Class.forName(p.getProperty("jdbc.driver"));
			
			con=DriverManager.getConnection(p.getProperty("jdbc.url"),p.getProperty("jdbc.user"), p.getProperty("jdbc.password"));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
	public static int insert(){
		int res=0;
		try {
			Connection con=ProjectCurd.myCon();
			
			InputStreamReader isr=new InputStreamReader(System.in);
			BufferedReader bis=new BufferedReader(isr);
			System.out.println("enter student id");
			int stdid=Integer.parseInt(bis.readLine());
			System.out.println("enter student name");
			String stdname=(bis.readLine());
			System.out.println("enter student email");
			String stdemail=(bis.readLine());
			System.out.println("enter student course");
			String stdcourse=(bis.readLine());
			System.out.println("enter student gender");
			String stdgen=(bis.readLine());
			System.out.println("enter student age");
			int stdage=Integer.parseInt(bis.readLine());
			
			String sql1="insert into student values(?,?,?,?,?,?)";
			PreparedStatement pst=con.prepareStatement(sql1);
			pst.setInt(1, stdid);
			pst.setString(2, stdname);
			pst.setString(3, stdemail);
			pst.setString(4, stdcourse);
			pst.setString(5, stdgen);
			pst.setInt(6, stdage);
			res=pst.executeUpdate();
			}
			catch(Exception e) {
			e.printStackTrace();
			}
		return res;
	}
	public static int update(){
		int res=0;
		try {
			Connection con=ProjectCurd.myCon();
			
			InputStreamReader isr=new InputStreamReader(System.in);
			BufferedReader bis=new BufferedReader(isr);
			System.out.println("enter student id");
			int stdid=Integer.parseInt(bis.readLine());
			System.out.println("enter student name");
			String stdname=(bis.readLine());
			System.out.println("enter student email");
			String stdemail=(bis.readLine());
			System.out.println("enter student course");
			String stdcourse=(bis.readLine());
			System.out.println("enter student gender");
			String stdgen=(bis.readLine());
			System.out.println("enter student age");
			int stdage=Integer.parseInt(bis.readLine());
			
			String sql1="update student set std_name=?,std_email=?,std_course=?,gender=?,std_age=? where std_id=?";
			PreparedStatement pst=con.prepareStatement(sql1);
			pst.setString(1, stdname);
			pst.setString(2, stdemail);
			pst.setString(3, stdcourse);
			pst.setString(4, stdgen);
			pst.setInt(5, stdage);
			pst.setInt(6, stdid);
			res=pst.executeUpdate();
			}
			catch(Exception e) {
			e.printStackTrace();
			}
		return res;
	}
	public static int delete(){
		int res=0;
		try {
			Connection con=ProjectCurd.myCon();
			
			InputStreamReader isr=new InputStreamReader(System.in);
			BufferedReader bis=new BufferedReader(isr);
			System.out.println("enter student id");
			int stdid=Integer.parseInt(bis.readLine());
			
			String sql1="delete from student where std_id=?";
			PreparedStatement pst=con.prepareStatement(sql1);
			pst.setInt(1, stdid);
			res=pst.executeUpdate();
			}
			catch(Exception e) {
			e.printStackTrace();
			}
		return res;
	}
	public static void select() {
		try {
			FileInputStream fis=new FileInputStream("C:\\Users\\suchitra\\OneDrive\\Pictures\\Documents\\FullStack_Java\\Java_Pratice\\JavaJBDC3\\src\\com\\jdbccurd\\jdbc.properties");
			
			Properties p=new Properties();
			p.load(fis);
			InputStreamReader isr=new InputStreamReader(System.in);
			BufferedReader br=new BufferedReader(isr);
			System.out.println("Enter Student Id: ");
			int stdId=Integer.parseInt(br.readLine());
				
			Class.forName(p.getProperty("jdbc.driver"));
			
			RowSetFactory rsf=RowSetProvider.newFactory();
			JdbcRowSet jrs=rsf.createJdbcRowSet();
			jrs.setUrl(p.getProperty("jdbc.url"));
			jrs.setUsername(p.getProperty("jdbc.user"));
			jrs.setPassword(p.getProperty("jdbc.password"));
			jrs.setCommand("select * from student where std_id=?");
			jrs.setInt(1,stdId);
			jrs.execute();
			
			while(jrs.next()) {
				System.out.println(jrs.getInt("std_id"));
				System.out.println(jrs.getString("std_name"));
				System.out.println(jrs.getString("std_email"));
				System.out.println(jrs.getString("std_course"));
				System.out.println(jrs.getString("gender"));
				System.out.println(jrs.getString("std_age"));
			}
			
					
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public static void main(String[] args) {
//		Connection con=ProjectCurd.myCon();
//		System.out.println(con);
		Scanner sc=new Scanner(System.in);
		System.out.println("click 1 for insert");
		System.out.println("click 2 for update");
		System.out.println("click 3 for delete");
		System.out.println("click 4 for retrive");
		switch(sc.nextInt()) {
		case 1 -> {
			System.out.println("Insert Records");
			int res=ProjectCurd.insert();
			if (res>0) {
				System.out.println("record inserted successfully" +res);
			}else {
				System.out.println("Something went wrong");
			}
		}
		case 2 ->{
			System.out.println("Updating Records");
			int res=ProjectCurd.update();
			if (res>0) {
				System.out.println("record updated successfully" +res);
			}else {
				System.out.println("Something went wrong");
			}
			
		}
		case 3 ->{
			System.out.println("Deleted Records");
			int res=ProjectCurd.delete();
			if (res>0) {
				System.out.println("record deleted successfully" +res);
			}else {
				System.out.println("Something went wrong");
			}
			
		}
		case 4 ->{
			ProjectCurd.select();
			
		}
		default ->{
			System.out.println("Invalid Input");
		}
		}
	}

}
