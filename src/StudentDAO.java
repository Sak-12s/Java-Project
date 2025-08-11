import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;



public class StudentDAO {

	Connection con;
	PreparedStatement pst;
	ResultSet rs;
	
	final String url="jdbc:mysql://localhost:3306/mydb";
	final String uname="root";
	final String password ="root";
	
	public StudentDAO() {
		try{Class.forName("com.msql.cj.jdbc.Driver");}
	catch(ClassNotFoundException c) {}

	}
	
	public void storeStudent(Student st) {
		String sql = "insert into StudentInfo(sno,regno,name,city,dob,course,percentage)"+"values(?,?,?,?,?,?,?)";
		try (Connection con=DriverManager.getConnection(url,uname,password)){
			pst=con.prepareStatement(sql);
			pst.setInt(1, st.getRegno());
			pst.setString(2, st.getName());
			pst.setString(3, st.getCity());
			
			pst.setDate(4, Date.valueOf(st.getDob()));
			pst.setString(5, st.getCourse());
			pst.setFloat(6, st.getPercentage());
			
			int res=pst.executeUpdate();
			
			if(res>0)
				System.out.println(res+"data inserted...");
		 
		}catch(SQLException e) {
	
			
		}
				
		
	}
	public void updateStudent(Student st) {
		String sql="update StudentInfo set city=?,course=?,percentage=? where regno=?";
		try(Connection con=DriverManager.getConnection(url,uname,password)){
			pst=con.prepareStatement(sql);
			pst.setString(1, st.getCity());
			pst.setString(2, st.getCourse());
			pst.setFloat(3, st.getPercentage());
			pst.setInt(4, st.getRegno());
			
            int res=pst.executeUpdate();
			
			if(res>0)
				System.out.println(res+"data inserted...");
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}
	public void deleteStudent(int regno) {
		String sql="delete from StudentInfo where regno=?";
		try(Connection con=DriverManager.getConnection(url,uname,password)){
			pst=con.prepareStatement(sql);
			pst.setInt(1, regno);
			int res=pst.executeUpdate();
			if(res>0)
				System.out.println(res+"data deleted...");
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		}
		
	
	public void retrieveStudent() {
		String sql="select sno,name,regno,city,course,dob,percentage from StudentInfo";
		try(Connection con=DriverManager.getConnection(url,uname,password)){
			pst=con.prepareStatement(sql);
			rs=pst.executeQuery();
			System.err.println("SNO \t REGNO \t NAME \t CITY \t COURSE \t DOB \t PERCENTAGE");
			while(rs.next()) {
				System.out.println(rs.getInt("sno")+"\t"+rs.getInt("regno")+"\t"+rs.getString("name")+"\t"+rs.getString("city")+"\t"+rs.getString("course")+"\t"+rs.getDate("dob")+"\t"+rs.getFloat("percentage"));
			
		}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		}
	}

		
		
	
		
	
