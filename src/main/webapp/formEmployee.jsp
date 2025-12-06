<%@ page import="pe.com.lab6.lab6iweb_20202132.Beans.Employees" %>
    <%@ page import="pe.com.lab6.lab6iweb_20202132.Beans.Job" %>
        <%@ page import="java.util.ArrayList" %>
            <%@ page contentType="text/html;charset=UTF-8" language="java" %>
                <% Employees employee=(Employees) request.getAttribute("employee"); ArrayList<Job> listaJobs =
                    (ArrayList<Job>) request.getAttribute("listaJobs");
                        boolean isEditing = (employee != null);
                        %>
                        <!DOCTYPE html>
                        <html>

                        <head>
                            <meta charset="UTF-8">
                            <meta name="viewport" content="width=device-width, initial-scale=1.0">
                            <title>
                                <%= isEditing ? "Editar Empleado" : "Crear Empleado" %>
                            </title>
                            <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
                                rel="stylesheet">
                        </head>

                        <body>
                            <div class="container mt-5">
                                <div class="row justify-content-center">
                                    <div class="col-md-8">
                                        <div class="card">
                                            <div class="card-header bg-primary text-white">
                                                <h3>
                                                    <%= isEditing ? "Editar Empleado" : "Crear Nuevo Empleado" %>
                                                </h3>
                                            </div>
                                            <div class="card-body">
                                                <form method="post"
                                                    action="<%=request.getContextPath()%>/EmployeeServlet">
                                                    <input type="hidden" name="action" value="<%= isEditing ? "
                                                        actualizar" : "guardar" %>">

                                                    <div class="mb-3">
                                                        <label for="employee_id" class="form-label">ID Empleado <span
                                                                class="text-danger">*</span></label>
                                                        <input type="number" class="form-control" id="employee_id"
                                                            name="employee_id"
                                                            value="<%= isEditing ? employee.getEmployee_id() : "" %>"
                                                            <%=isEditing ? "readonly" : "required" %>>
                                                    </div>

                                                    <% if (!isEditing) { %>
                                                        <div class="mb-3">
                                                            <label for="fullNameEmployee" class="form-label">Nombre
                                                                Completo <span class="text-danger">*</span></label>
                                                            <input type="text" class="form-control"
                                                                id="fullNameEmployee" name="fullNameEmployee"
                                                                placeholder="Ej: Juan Pérez" required>
                                                            <small class="form-text text-muted">Ingrese el nombre y
                                                                apellido separados por espacio</small>
                                                        </div>
                                                        <% } else { %>
                                                            <div class="mb-3">
                                                                <label for="fullNameEmployee" class="form-label">Nombre
                                                                    Completo</label>
                                                                <input type="text" class="form-control"
                                                                    id="fullNameEmployee" name="fullNameEmployee"
                                                                    value="<%= employee.getFullNameEmployee() != null ? employee.getFullNameEmployee() : "" %>"
                                                                    readonly>
                                                            </div>
                                                            <% } %>

                                                                <div class="mb-3">
                                                                    <label for="email" class="form-label">Email <span
                                                                            class="text-danger">*</span></label>
                                                                    <input type="email" class="form-control" id="email"
                                                                        name="email"
                                                                        value="<%= isEditing && employee.getEmail() != null ? employee.getEmail() : "" %>"
                                                                        required>
                                                                </div>

                                                                <% if (!isEditing) { %>
                                                                    <div class="mb-3">
                                                                        <label for="phone_number"
                                                                            class="form-label">Teléfono</label>
                                                                        <input type="text" class="form-control"
                                                                            id="phone_number" name="phone_number"
                                                                            placeholder="Ej: 123.456.7890">
                                                                    </div>
                                                                    <% } %>

                                                                        <div class="mb-3">
                                                                            <label for="hire_date"
                                                                                class="form-label">Fecha de Contratación
                                                                                <span
                                                                                    class="text-danger">*</span></label>
                                                                            <input type="date" class="form-control"
                                                                                id="hire_date" name="hire_date"
                                                                                value="<%= isEditing && employee.getHire_date() != null ? employee.getHire_date() : "" %>"
                                                                                required>
                                                                        </div>

                                                                        <div class="mb-3">
                                                                            <label for="job_id"
                                                                                class="form-label">Puesto de Trabajo
                                                                                <span
                                                                                    class="text-danger">*</span></label>
                                                                            <select class="form-select" id="job_id"
                                                                                name="job_id" required>
                                                                                <option value="">Seleccione un puesto
                                                                                </option>
                                                                                <% if (listaJobs !=null) { for (Job job
                                                                                    : listaJobs) { String selected="" ;
                                                                                    if (isEditing &&
                                                                                    employee.getJob_id() !=null &&
                                                                                    employee.getJob_id().getJob_id().equals(job.getJob_id()))
                                                                                    { selected="selected" ; } %>
                                                                                    <option
                                                                                        value="<%= job.getJob_id() %>"
                                                                                        <%=selected %>>
                                                                                        <%= job.getJob_id() %> - <%=
                                                                                                job.getJob_title() %>
                                                                                    </option>
                                                                                    <% } } %>
                                                                            </select>
                                                                        </div>

                                                                        <div class="mb-3">
                                                                            <label for="salary"
                                                                                class="form-label">Salario <span
                                                                                    class="text-danger">*</span></label>
                                                                            <input type="number" step="0.01"
                                                                                class="form-control" id="salary"
                                                                                name="salary"
                                                                                value="<%= isEditing && employee.getSalary() != null ? employee.getSalary() : "" %>"
                                                                                required>
                                                                        </div>

                                                                        <% if (!isEditing) { %>
                                                                            <div class="mb-3">
                                                                                <label for="commission_pct"
                                                                                    class="form-label">Comisión
                                                                                    (%)</label>
                                                                                <input type="number" step="0.01"
                                                                                    class="form-control"
                                                                                    id="commission_pct"
                                                                                    name="commission_pct"
                                                                                    placeholder="Ej: 0.15">
                                                                            </div>

                                                                            <div class="mb-3">
                                                                                <label for="manager_id"
                                                                                    class="form-label">ID
                                                                                    Manager</label>
                                                                                <input type="number"
                                                                                    class="form-control" id="manager_id"
                                                                                    name="manager_id"
                                                                                    placeholder="Ej: 100">
                                                                            </div>

                                                                            <div class="mb-3">
                                                                                <label for="department_id"
                                                                                    class="form-label">ID
                                                                                    Departamento</label>
                                                                                <input type="number"
                                                                                    class="form-control"
                                                                                    id="department_id"
                                                                                    name="department_id"
                                                                                    placeholder="Ej: 10">
                                                                            </div>
                                                                            <% } %>

                                                                                <div
                                                                                    class="d-grid gap-2 d-md-flex justify-content-md-end">
                                                                                    <a href="<%=request.getContextPath()%>/home"
                                                                                        class="btn btn-secondary me-md-2">
                                                                                        Cancelar
                                                                                    </a>
                                                                                    <button type="submit"
                                                                                        class="btn btn-primary">
                                                                                        <%= isEditing ? "Actualizar"
                                                                                            : "Guardar" %>
                                                                                    </button>
                                                                                </div>
                                                </form>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <script
                                src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
                        </body>

                        </html>