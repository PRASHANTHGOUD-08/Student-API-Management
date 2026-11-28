package servlet;

import java.util.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;
import service.StudentService;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/students")
public class studentServlet extends HttpServlet {
    StudentService service= new StudentService();
    //Insert records to Database
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
        int id= Integer.parseInt(request.getParameter("id"));
        String name= request.getParameter("name");
        String email= request.getParameter("email");
        String branch= request.getParameter("branch");

        Student student= new Student(id,name,email,branch);
        service.addStudent(student);
        response.setContentType("text/plain");
        PrintWriter out= response.getWriter();
        out.println("Student added Successfully");
    }

    //Display Details
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException,IOException {

        String id= request.getParameter("id");
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        StringBuilder json= new StringBuilder();
        json.append("[");
        if(id==null) {  //Display all Students
            List<Student> students = service.getAllStudents();

            for(int i=0;i<students.size();i++){
                Student student= students.get(i);
                json.append("{")
                        .append("\"id\":").append(student.getId()).append(",")
                        .append("\"name\":").append(student.getName()).append(",")
                        .append("\"email\":").append(student.getEmail()).append(",")
                        .append("\"branch\":").append(student.getBranch()).append(",")
                        .append("}");
                if(i<students.size()-1)
                    json.append(",");
            }
            json.append("]");
            out.println(json);
//            for (Student student : students) {
//                out.println(student.getId() + ", " + student.getName() + ", " + student.getEmail() + ", " + student.getBranch());
//            }

        }
        else{   //Display Student by Id
            int Id= Integer.parseInt(id);
            Student student = service.getStudentById(Id);
            if(!service.studentFound(Id)){
                out.println("Student not Found!");
                return;
            }
            json.append("{")
                    .append("\"id\":").append(student.getId()).append(",")
                    .append("\"name\":").append(student.getName()).append(",")
                    .append("\"email\":").append(student.getEmail()).append(",")
                    .append("\"branch\":").append(student.getBranch()).append(",")
                    .append("}");
            json.append("]");
            out.println(json);
//            out.println(student.getId()+ ", " + student.getName() + ", " + student.getEmail() + ", " + student.getBranch());
        }
    }

    //Update Details
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
        response.setContentType("application/json");
        PrintWriter out= response.getWriter();
        String id= request.getParameter("id");
        if(id==null || !service.studentFound(Integer.parseInt(id))){
            out.println("Student not found!");
            return;
        }
        int Id= Integer.parseInt(id);
        String name= request.getParameter("name");
        String email= request.getParameter("email");
        String branch= request.getParameter("branch");
        Student student= new Student(Id,name,email,branch);

        service.updateDetails(student);
        out.println("Record Updated Successfully!");
    }

    //Delete by Id
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
        String id= request.getParameter("id");
        PrintWriter out= response.getWriter();
        if(id==null || !service.studentFound(Integer.parseInt(id))) {
            out.println("Student not found!");
            return;
        }
        out.println(service.deleteStudent(Integer.parseInt(id)));
    }
}
