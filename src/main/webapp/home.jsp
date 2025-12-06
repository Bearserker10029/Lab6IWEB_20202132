<%@ page import="pe.com.lab6.lab6iweb_20202132.Beans.Employees" %>
    <%@ page import="java.util.ArrayList" %>
        <%@ page contentType="text/html;charset=UTF-8" language="java" %>
            <% ArrayList<Employees> listaEmpleados = (ArrayList<Employees>) request.getAttribute("listaEmpleados");
                    %>
                    <!DOCTYPE html>
                    <html>

                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Gestión de Empleados</title>
                        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
                            rel="stylesheet">
                    </head>

                    <body>
                        <div class="container mt-5">
                            <h1 class="mb-4">Lista de Empleados</h1>

                            <div class="mb-3">
                                <a href="<%=request.getContextPath()%>/home?action=crear" class="btn btn-success">
                                    <i class="bi bi-plus-circle"></i> Crear Nuevo Empleado
                                </a>
                            </div>

                            <div class="table-responsive">
                                <table class="table table-striped table-bordered table-hover">
                                    <thead class="table-dark">
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre Completo</th>
                                            <th>Email</th>
                                            <th>Teléfono</th>
                                            <th>Fecha de Contratación</th>
                                            <th>Puesto</th>
                                            <th>Salario</th>
                                            <th>Departamento</th>
                                            <th>Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (listaEmpleados !=null && !listaEmpleados.isEmpty()) { for (Employees emp
                                            : listaEmpleados) { %>
                                            <tr>
                                                <td>
                                                    <%= emp.getEmployee_id() %>
                                                </td>
                                                <td>
                                                    <%= emp.getFullNameEmployee() !=null ? emp.getFullNameEmployee()
                                                        : "" %>
                                                </td>
                                                <td>
                                                    <%= emp.getEmail() !=null ? emp.getEmail() : "" %>
                                                </td>
                                                <td>
                                                    <%= emp.getPhone_number() !=null ? emp.getPhone_number() : "" %>
                                                </td>
                                                <td>
                                                    <%= emp.getHire_date() !=null ? emp.getHire_date() : "" %>
                                                </td>
                                                <td>
                                                    <%= emp.getJob_id() !=null ? emp.getJob_id().getJob_id() : "" %>
                                                </td>
                                                <td>
                                                    <%= emp.getSalary() !=null ? "$" + emp.getSalary() : "" %>
                                                </td>
                                                <td>
                                                    <%= emp.getDepartment_id() !=null ?
                                                        emp.getDepartment_id().getDepartment_id() : "" %>
                                                </td>
                                                <td>
                                                    <a href="<%=request.getContextPath()%>/home?action=editar&id=<%= emp.getEmployee_id() %>"
                                                        class="btn btn-warning btn-sm">
                                                        Editar
                                                    </a>
                                                    <a href="<%=request.getContextPath()%>/home?action=borrar&id=<%= emp.getEmployee_id() %>"
                                                        class="btn btn-danger btn-sm"
                                                        onclick="return confirm('¿Está seguro de borrar este empleado?')">
                                                        Borrar
                                                    </a>
                                                </td>
                                            </tr>
                                            <% } } else { %>
                                                <tr>
                                                    <td colspan="9" class="text-center">No hay empleados registrados
                                                    </td>
                                                </tr>
                                                <% } %>
                                    </tbody>
                                </table>
                            </div>
                        </div>

                        <script
                            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
                    </body>

                    </html>