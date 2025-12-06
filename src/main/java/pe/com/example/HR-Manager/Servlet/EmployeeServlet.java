package pe.com.lab6.lab6iweb_20202132.Servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pe.com.lab6.lab6iweb_20202132.Beans.Department;
import pe.com.lab6.lab6iweb_20202132.Beans.Employees;
import pe.com.lab6.lab6iweb_20202132.Beans.Job;
import pe.com.lab6.lab6iweb_20202132.Daos.DaoEmployee;
import pe.com.lab6.lab6iweb_20202132.Daos.DaoJobs;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;

@WebServlet(name = "EmployeeServlet", urlPatterns = { "/home", "/EmployeeServlet" })
public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action") == null ? "listar" : request.getParameter("action");

        DaoEmployee daoEmployee = new DaoEmployee();
        DaoJobs daoJobs = new DaoJobs();

        switch (action) {
            case "listar":
                ArrayList<Employees> lista = daoEmployee.listarempleados();
                request.setAttribute("listaEmpleados", lista);
                RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
                rd.forward(request, response);
                break;

            case "crear":
                ArrayList<Job> listaJobs = daoJobs.listar();
                request.setAttribute("listaJobs", listaJobs);
                RequestDispatcher rd2 = request.getRequestDispatcher("formEmployee.jsp");
                rd2.forward(request, response);
                break;

            case "editar":
                if (request.getParameter("id") != null) {
                    int id = Integer.parseInt(request.getParameter("id"));
                    Employees employee = daoEmployee.getEmployeeById(id);
                    ArrayList<Job> listaJobs2 = daoJobs.listar();
                    request.setAttribute("employee", employee);
                    request.setAttribute("listaJobs", listaJobs2);
                    RequestDispatcher rd3 = request.getRequestDispatcher("formEmployee.jsp");
                    rd3.forward(request, response);
                }
                break;

            case "borrar":
                if (request.getParameter("id") != null) {
                    String id = request.getParameter("id");
                    try {
                        daoEmployee.borrar(id);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                response.sendRedirect(request.getContextPath() + "/home");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DaoEmployee daoEmployee = new DaoEmployee();
        String action = request.getParameter("action");

        switch (action) {
            case "guardar":
                Employees employee = new Employees();
                employee.setEmployee_id(Integer.parseInt(request.getParameter("employee_id")));
                employee.setFullNameEmployee(request.getParameter("fullNameEmployee"));
                employee.setEmail(request.getParameter("email"));
                employee.setPhone_number(request.getParameter("phone_number"));
                employee.setHire_date(Date.valueOf(request.getParameter("hire_date")));

                Job job = new Job();
                job.setJob_id(request.getParameter("job_id"));
                employee.setJob_id(job);

                employee.setSalary(new BigDecimal(request.getParameter("salary")));

                String commissionPct = request.getParameter("commission_pct");
                if (commissionPct != null && !commissionPct.isEmpty()) {
                    employee.setCommission_pct(new BigDecimal(commissionPct));
                }

                String departmentId = request.getParameter("department_id");
                if (departmentId != null && !departmentId.isEmpty()) {
                    Department department = new Department();
                    department.setDepartment_id(Integer.parseInt(departmentId));
                    employee.setDepartment_id(department);
                }

                String managerId = request.getParameter("manager_id");
                if (managerId != null && !managerId.isEmpty()) {
                    Employees manager = new Employees();
                    manager.setEmployee_id(Integer.parseInt(managerId));
                    employee.setManager_id(manager);
                }

                daoEmployee.crear(employee);
                response.sendRedirect(request.getContextPath() + "/home");
                break;

            case "actualizar":
                Employees employeeUpdate = new Employees();
                employeeUpdate.setEmployee_id(Integer.parseInt(request.getParameter("employee_id")));
                employeeUpdate.setEmail(request.getParameter("email"));
                employeeUpdate.setHire_date(Date.valueOf(request.getParameter("hire_date")));

                Job job2 = new Job();
                job2.setJob_id(request.getParameter("job_id"));
                employeeUpdate.setJob_id(job2);

                employeeUpdate.setSalary(new BigDecimal(request.getParameter("salary")));

                daoEmployee.actualizar(employeeUpdate);
                response.sendRedirect(request.getContextPath() + "/home");
                break;
        }
    }
}
