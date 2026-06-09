package com.school;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
	private static String user="postgres";
	private static String pswd="123";
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static Connection connection;
	static {
		try {
			Class.forName("org.postgresql.Driver");
			connection=DriverManager.getConnection(url,user,pswd);
		}catch(SQLException e) {
			e.printStackTrace();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	public int save(student student) {
		int res=0;
		String sql="insert into student values(?,?,?)";
		try {
			PreparedStatement pstmt=connection.prepareStatement(sql);
			pstmt.setInt(1, student.getId());
			pstmt.setString(2,student.getName());
			pstmt.setInt(3,student.getAge());
			
			
			res=pstmt.executeUpdate();
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
		
	}

	public int update(student student) {
		int res=0;
		String sql="update student set age=?,name=? where id=?";
		try {
			PreparedStatement pstmt=connection.prepareStatement(sql);
			pstmt.setInt(1,student.getAge());
			pstmt.setString(2,student.getName());
			pstmt.setInt(3,student.getId());
			
			res=pstmt.executeUpdate();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public List<student>fetchall(){
		String sql="select * from student";
		List<student>list=new ArrayList<student>();
		try {
			PreparedStatement pstmt=connection.prepareStatement(sql);
			
			ResultSet rs=pstmt.executeQuery();
			while(rs.next()) {
				list.add(new student(rs.getInt(1),rs.getString(2),rs.getInt(3)));
			}
		}
		catch(SQLException e){
			e.printStackTrace();
		}
		return list;
	}
	
	public int delete(int id) {
		int res=0;
		String sql="delete from student where id=?";
		try {
			PreparedStatement pstmt=connection.prepareStatement(sql);
			pstmt.setInt(1,id);
			res=pstmt.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public boolean exitt() {
		boolean flag=false;
		try {
			connection.close();
			flag=true;
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}

}