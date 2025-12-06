package pe.com.lab6.lab6iweb_20202132.Daos;

import pe.com.lab6.lab6iweb_20202132.Beans.Department;
import pe.com.lab6.lab6iweb_20202132.Beans.Employees;
import pe.com.lab6.lab6iweb_20202132.Beans.Job;

import java.sql.*;
import java.util.ArrayList;

public class DaoEmployee {

    // Deberá incluir un método que liste a los empleados y los almacene en
    // una lista.
    public ArrayList<Employees> listarempleados() {
        ArrayList<Employees> lista = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        String url = "jdbc:mysql://localhost:3306/hr";
        String username = "root";
        String password = "root";

        String sql = "select * from employees";

        try (Connection conn = DriverManager.getConnection(url, username, password);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Employees employees = new Employees();
                employees.setEmployee_id(rs.getInt("employee_id"));

                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                employees.setFullNameEmployee(firstName + " " + lastName);

                employees.setEmail(rs.getString("email"));
                employees.setPhone_number(rs.getString("phone_number"));
                employees.setHire_date(rs.getDate("hire_date"));

                Job job = new Job();
                job.setJob_id(rs.getString("job_id"));
                employees.setJob_id(job);
                employees.setSalary(rs.getBigDecimal("salary"));
                employees.setCommission_pct(rs.getBigDecimal("commission_pct"));

                Employees employees1 = new Employees();
                employees1.setEmployee_id(rs.getInt("manager_id"));
                employees.setManager_id(employees1);

                Department department = new Department();
                department.setDepartment_id(rs.getInt("department_id"));
                employees.setDepartment_id(department);

                lista.add(employees);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    // Deberá incluir un método que devuelva un solo empleado dado su
    // respectivo ID.

    public Employees getEmployeeById(Integer employee_id) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        String url = "jdbc:mysql://localhost:3306/hr";
        String username = "root";
        String password = "root";
        String sql = "select * from employees where employee_id = ?";
        Employees employees1 = null;
        try (Connection conn = DriverManager.getConnection(url, username, password);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, employee_id);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    employees1 = new Employees();
                    employees1.setEmployee_id(rs.getInt("employee_id"));

                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    employees1.setFullNameEmployee(firstName + " " + lastName);

                    employees1.setEmail(rs.getString("email"));
                    employees1.setPhone_number(rs.getString("phone_number"));
                    employees1.setHire_date(rs.getDate("hire_date"));
                    Job job = new Job();
                    job.setJob_id(rs.getString("job_id"));
                    employees1.setJob_id(job);

                    employees1.setSalary(rs.getBigDecimal("salary"));
                    employees1.setCommission_pct(rs.getBigDecimal("commission_pct"));

                    Department department = new Department();
                    department.setDepartment_id(rs.getInt("department_id"));
                    employees1.setDepartment_id(department);

                    Employees employees2 = new Employees();
                    employees2.setEmployee_id(rs.getInt("manager_id"));

                    employees1.setManager_id(employees2);

                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return employees1;

    }

    // Deberá incluir un método que dado un ID, permita editar a este
    // empleado. Cree los beans necesarios para este punto. Solo es necesario
    // poder registrar a un empleado con sus atributos obligatorios, según base
    // de datos.

    public void actualizar(Employees employees) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        String url = "jdbc:mysql://localhost:3306/hr";
        String username = "root";
        String password = "root";

        String sql = "update employees set email = ?, hire_date = ?, job_id=?, salary=? where employee_id = ?";

        try (Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, employees.getEmail());
            pstmt.setDate(2, employees.getHire_date());
            pstmt.setString(3, employees.getJob_id().getJob_id());
            pstmt.setBigDecimal(4, employees.getSalary());
            pstmt.setInt(5, employees.getEmployee_id());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Deberá incluir un método que dado un ID, permita borrar a este
    // empleado.

    public void borrar(String employee_id) throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        String url = "jdbc:mysql://localhost:3306/hr";
        String username = "root";
        String password = "root";

        String sql = "delete from employees where employee_id = ?";

        try (Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, employee_id);
            pstmt.executeUpdate();

        }
    }

    // Método para crear un nuevo empleado
    public void crear(Employees employees) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        String url = "jdbc:mysql://localhost:3306/hr";
        String username = "root";
        String password = "root";

        String sql = "insert into employees (employee_id, first_name, last_name, email, phone_number, hire_date, job_id, salary, commission_pct, manager_id, department_id) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, employees.getEmployee_id());

            // Separar el nombre completo en first_name y last_name
            String[] names = employees.getFullNameEmployee().split(" ", 2);
            pstmt.setString(2, names[0]); // first_name
            pstmt.setString(3, names.length > 1 ? names[1] : ""); // last_name

            pstmt.setString(4, employees.getEmail());
            pstmt.setString(5, employees.getPhone_number());
            pstmt.setDate(6, employees.getHire_date());
            pstmt.setString(7, employees.getJob_id().getJob_id());
            pstmt.setBigDecimal(8, employees.getSalary());
            pstmt.setBigDecimal(9, employees.getCommission_pct());

            if (employees.getManager_id() != null) {
                pstmt.setInt(10, employees.getManager_id().getEmployee_id());
            } else {
                pstmt.setNull(10, java.sql.Types.INTEGER);
            }

            if (employees.getDepartment_id() != null) {
                pstmt.setInt(11, employees.getDepartment_id().getDepartment_id());
            } else {
                pstmt.setNull(11, java.sql.Types.INTEGER);
            }

            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
