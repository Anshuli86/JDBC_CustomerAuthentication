package com.user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

import com.repo.DbConnection;

public class Test {
	public static void main(String[] args) throws Exception {
		Scanner s=new Scanner(System.in);
		Connection con=DbConnection.getConnection();
		
		while(true) {
			System.out.println("1.Register user\n2.Login\n3.Logout");
			int ch=s.nextInt();
			
			switch (ch) {
			case 1: 
				String insertData="insert into customer values (?,?,?,?)";  
				PreparedStatement psi=con.prepareStatement(insertData);
				System.out.println("Enter id:");
				psi.setInt(1, s.nextInt());
				System.out.println("Enter name:");
				psi.setString(2, s.next());
				System.out.println("Enter username:");
				psi.setString(3, s.next());
				System.out.println("Enter password:");
				psi.setString(4, s.next());
				
				psi.execute();
				psi.close();
				System.out.println("Customer Registered");
				break;
			case 2:
				System.out.println("Welcome to Customer_Auth");
				System.out.println("Enter Username:");
				String un=s.next();
				String retreiveData="select username from customer";
				Statement smt=con.createStatement();
				ResultSet rs=smt.executeQuery(retreiveData);
				boolean isPresent=false;
				while(rs.next()) {
					if(un.equals(rs.getString(1))) {
						isPresent=true;
						break;
					}
				}
				if(isPresent) {
					System.out.println("Enter Password:");
					String paas=s.next();
					
					String getPass="select * from customer";
					PreparedStatement psl=con.prepareStatement(getPass);
					ResultSet rs2=psl.executeQuery();
					boolean isValid=false;
					while(rs2.next()) {
						if(un.equals(rs2.getString(3)) && paas.equals(rs2.getString(4))){
							isValid=true;
							break;
						}
					}
					if(isValid) {
						System.out.println("Login Successfull........");
					}else {
						System.out.println("Password Incorrect");
					}
					psl.close();
				}else {
					System.out.println("Username not found");
				}
				
				smt.close();
				
				break;
			case 3:
				System.out.println("Logout");
			    System.exit(0);
				break;
			default:
				System.out.println("Wrong Input");
			}
		}
	}
}

