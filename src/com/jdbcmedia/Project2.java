package com.jdbcmedia;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Properties;
import java.util.Scanner;

public class Project2 {
	public static Connection myCon() {
		Connection con=null;
		try {
			FileInputStream fis=new FileInputStream("C:\\Users\\suchitra\\OneDrive\\Pictures\\Documents\\FullStack_Java\\Java_Pratice\\JavaJBDC3\\src\\com\\jdbcmedia\\media.properties");
			Properties p=new Properties();
			p.load(fis);
			
			Class.forName(p.getProperty("jdbc.driver"));
			
			con=DriverManager.getConnection(p.getProperty("jdbc.url"),p.getProperty("jdbc.user"), p.getProperty("jdbc.password"));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
	public static int insert() {
		int res=0;
		try {
			
			String path="C:\\Users\\suchitra\\OneDrive\\Pictures\\Documents\\pypdf_Images\\extracted_images\\image_3.jpg";
			FileInputStream fis=new FileInputStream(path);
			InputStreamReader irs=new InputStreamReader(System.in);
			BufferedReader br=new BufferedReader(irs);
			System.out.println("enter sport id");
			int sp_id=Integer.parseInt(br.readLine());
			System.out.println("enter sport player name");
			String sp_playname=br.readLine();
			
			Connection con=Project2.myCon();
			String sql="insert into sports(sp_id,sp_playname,sp_img) values(?,?,?)";
			PreparedStatement pst=con.prepareStatement(sql);
			pst.setInt(1, sp_id);
			pst.setString(2, sp_playname);
			pst.setBinaryStream(3, fis);
			
			res=pst.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	public static int update() {
		int res=0;
		try {
			
			String path="C:\\Users\\suchitra\\OneDrive\\Pictures\\Documents\\pypdf_Images\\extracted_images\\image_3.jpg";
			FileInputStream fis=new FileInputStream(path);
			InputStreamReader irs=new InputStreamReader(System.in);
			BufferedReader br=new BufferedReader(irs);
			System.out.println("enter sport id");
			int sp_id=Integer.parseInt(br.readLine());
			System.out.println("enter new sports player name");
			String sp_playname=br.readLine();
			System.out.println("enter new sports player img");
			String sp_img=br.readLine();
			
			Connection con=Project2.myCon();
			String sql="update sports set sp_playname=?,sp_img=? where sp_id=?";
			PreparedStatement pst=con.prepareStatement(sql);
			pst.setString(1, sp_playname);
			pst.setBinaryStream(2, fis);
			pst.setInt(3, sp_id);

			
			res=pst.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	public static int delete() {
		int res=0;
		try {
			
			String path="C:\\Users\\suchitra\\OneDrive\\Pictures\\Documents\\pypdf_Images\\extracted_images\\image_3.jpg";
			FileInputStream fis=new FileInputStream(path);
			InputStreamReader irs=new InputStreamReader(System.in);
			BufferedReader br=new BufferedReader(irs);
			System.out.println("enter sport id");
			int sp_id=Integer.parseInt(br.readLine());
			
			Connection con=Project2.myCon();
			String sql="delete from sports where sp_id=? ";
			PreparedStatement pst=con.prepareStatement(sql);
			pst.setInt(1, sp_id);

		
			res=pst.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	public static void main(String[] args) {
//		Connection con=Project2.myCon();
//		System.out.println(con);
		Scanner sc=new Scanner(System.in);
		System.out.println("click 1 for insert");
		System.out.println("click 2 for update");
		System.out.println("click 3 for delete");
		System.out.println("click 4 for fetch");
		switch(sc.nextInt()) {
		case 1 -> {
			System.out.println("Inserting records");
			int res=Project2.insert();
			if(res>0)
				System.out.println("Inserted records successfully");
			else
				System.out.println("something went wrong");
		}
		case 2 -> {
			System.out.println("Updating records");
			int res=Project2.update();
			if(res>0)
				System.out.println("Updated  records successfully");
			else
				System.out.println("something went wrong");
		}
		case 3 -> {
			System.out.println("Deleting records");
			int res=Project2.delete();
			if(res>0)
				System.out.println("Deleted records successfully");
			else
				System.out.println("something went wrong");
			
		}
		case 4 -> {
			
		}
		default -> System.out.println("invalid option");
		}
		
	}

}
