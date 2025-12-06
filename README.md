# HR-Manager

## Ejercicio 1:

Crear los Beans necesarios para poder Crear, Actualizar y Borrar las entradas de la tabla **Employees**, de acuerdo con la base de datos presentada.

Al momento de crear el bean "Employees", deberá considerar un atributo **"fullNameEmployee"** el cual sea la concatenación de "first_name" y "last_name" (no deberá incluir estos últimos como atributos aparte).

## Ejercicio 2:

Crear el "DaoEmployee" y el "DaoJobs". Estos DAOs deberán permitir el listado, creación, actualización y borrado de un Empleado o de un Puesto de Trabajo.

### El DaoEmployee deberá contener sólo métodos relacionados a los empleados:

- Deberá incluir un método que liste a los empleados y los almacene en una lista.
- Deberá incluir un método que devuelva un solo empleado dado su respectivo ID.
- Deberá incluir un método que dado un ID, permita editar a este empleado. Cree los beans necesarios para este punto. Solo es necesario poder registrar a un empleado con sus atributos obligatorios, según base de datos.
- Deberá incluir un método que dado un ID, permita borrar a este empleado.

### El DaoJobs deberá contener métodos relacionados a los puestos de trabajo:

- Deberá incluir un método que liste los puestos de trabajo disponibles.
- Deberá incluir un método que permita añadir un nuevo puesto de trabajo.
- Deberá incluir un método que dado un ID devuelva el puesto de trabajo correspondiente.

## Ejercicio 3:

Deberá crear los controladores y las vistas correspondientes para poder realizar la gestión de empleados:

- Deberá crear una vista en la ruta `http://localhost:8080/home` que incluya una tabla con una lista de empleados (1 empleado por fila) y que al final de cada fila, incluya botones de **Editar** y **Borrar** de ese empleado.
- La vista home también deberá incluir un botón que permita crear nuevos empleados. Este botón deberá redirigir a otra vista con el formulario necesario para esta gestión.
- La vista de crear empleados deberá servir como plantilla para el botón de editar empleado, con la diferencia que, al editar un empleado, la plantilla tiene que estar pre-llenada con la información del empleado a editar. Para lograr esto, se debe pasar el ID del empleado al controlador vía la URL.
- Los controladores a crear serán a criterio del alumno, teniendo en cuenta que el resultado final deberá ser la correcta gestión de los empleados de la empresa.
