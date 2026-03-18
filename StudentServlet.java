package servlet;

import dao.StudentDao;
import model.Address;
import model.Student;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class StudentServlet extends HttpServlet {

    StudentDao dao = new StudentDao();

    protected void doPost(HttpServletRequest request,HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if(action.equals("add")){

            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String city = request.getParameter("city");
            String state = request.getParameter("state");
            String pincode = request.getParameter("pincode");

            Address address = new Address();
            address.setCity(city);
            address.setState(state);
            address.setPincode(pincode);

            Student student = new Student();
            student.setName(name);
            student.setEmail(email);
            student.setAddress(address);

            dao.saveStudent(student);

            response.sendRedirect("student?action=view");

        }

        else if(action.equals("update")){

            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String email = request.getParameter("email");

            Student student = dao.getStudentById(id);

            student.setName(name);
            student.setEmail(email);

            dao.updateStudent(student);

            response.sendRedirect("student?action=view");

        }

    }

    protected void doGet(HttpServletRequest request,HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if(action.equals("view")){

            List<Student> list = dao.getAllStudents();

            request.setAttribute("students",list);

            RequestDispatcher rd = request.getRequestDispatcher("viewStudent.jsp");
            rd.forward(request,response);
        }

        else if(action.equals("delete")){

            int id = Integer.parseInt(request.getParameter("id"));

            dao.deleteStudent(id);

            response.sendRedirect("student?action=view");

        }

        else if(action.equals("edit")){

            int id = Integer.parseInt(request.getParameter("id"));

            Student s = dao.getStudentById(id);

            request.setAttribute("student",s);

            RequestDispatcher rd = request.getRequestDispatcher("editStudent.jsp");
            rd.forward(request,response);
        }

    }
}