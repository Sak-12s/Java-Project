import java.time.LocalDate;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student st1=new Student();
		st1.setSno(1);
		st1.setRegno(100);
		st1.setName("Sakthi");
		st1.setCity("Chennai");
		st1.setCourse("B.Tech");
		st1.setDob(LocalDate.now());
		st1.setPercentage(95f);
		
		StudentDAO sd=new StudentDAO();
		sd.storeStudent(st1);
		
		sd.retrieveStudent();
		st1.setCity("Erode");
		sd.updateStudent(st1);
		sd.retrieveStudent();
		//sd.deleteStudent(100);
		//sd.retrieveStudent();

	}

}
