package service;

import database.DBConnector;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
   public void addStudent(Student student){
       String q="INSERT INTO student VALUES (?,?,?,?)";
       try(Connection con= DBConnector.getConnection()){
           PreparedStatement ps= con.prepareStatement(q);
           ps.setInt(1,student.getId());
           ps.setString(2,student.getName());
           ps.setString(3,student.getEmail());
           ps.setString(4,student.getBranch());
           int rows= ps.executeUpdate();

//           if(rows>0)
//                System.out.println("Record Inserted Successfully!");

       } catch (SQLException e) {
           e.printStackTrace();
       }
   }

   public List<Student> getAllStudents() {
       List<Student> students= new ArrayList<>();
       String q="SELECT * FROM student";
       try(Connection con= DBConnector.getConnection()){
           PreparedStatement ps= con.prepareStatement(q);
           ResultSet rs= ps.executeQuery();
           while(rs.next()){
               students.add(new Student(rs.getInt("id"),rs.getString("name"),rs.getString("email"),rs.getString("branch")));
           }

       }catch (SQLException e) {
           e.printStackTrace();
       }
       return students;
   }

   public Student getStudentById(int id){
       Student student= null;
       String q= "SELECT * FROM student WHERE id=?";
       try(Connection con= DBConnector.getConnection()){
           PreparedStatement ps= con.prepareStatement(q);
           ps.setInt(1,id);
           ResultSet rs= ps.executeQuery();
           while(rs.next()){
               student=new Student(rs.getInt("id"),rs.getString("name"),rs.getString("email"),rs.getString("branch"));
           }
       } catch (Exception e) {
           e.printStackTrace();
       }
       return student;
   }

   public String deleteStudent(int id){
       String q= "DELETE FROM student WHERE id=?";
       int rows=0;
       try(Connection con= DBConnector.getConnection()){
           PreparedStatement ps= con.prepareStatement(q);
           ps.setInt(1,id);
           rows=ps.executeUpdate();
       }catch(Exception e){
           e.printStackTrace();
       }
       if(rows>0)
           return "Student deleted successfully of id= "+id;
       else
           return "Student not found!";
   }

   public void updateDetails(Student student){

       String q= "UPDATE student SET name=?, email=?, branch=? WHERE id=?";
       try(Connection con= DBConnector.getConnection()){
           PreparedStatement ps= con.prepareStatement(q);
           ps.setString(1,student.getName());
           ps.setString(2,student.getEmail());
           ps.setString(3,student.getBranch());
           ps.setInt(4,student.getId());
           ps.executeUpdate();
       }catch (Exception e){
           e.printStackTrace();
       }
   }

   public boolean studentFound(int id){
       String q="SELECT id FROM student WHERE id= ?";
       boolean found=false;
       try(Connection con= DBConnector.getConnection()){
           PreparedStatement ps= con.prepareStatement(q);
           ps.setInt(1,id);
           ResultSet rs= ps.executeQuery();
           if(rs.next())
               found=true;
       }catch(Exception e){
           e.printStackTrace();
       }
       return found;
   }
}
