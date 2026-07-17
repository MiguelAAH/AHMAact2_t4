# 2. Act2. Spring MVC - Vistas con Thymeleaf, DTOs y Manejo de Peticiones

**Institución:** Instituto Tecnológico de Oaxaca 
**Carrera:** Ingeniería en Sistemas Computacionales  
**Materia:** Programación Web  
**Profesor:** Martinez Nieto Adelina
**Alumno:** Miguel Alberto Alonso Heredia  
**Semestre:** 7mo Semestre  
**Grupo:** 7SC

 Actividad 2, donde se implementa una arquitectura Spring Boot MVC con Thymeleaf, uso de Data Transfer Objects y endpoints REST.


## Evidencias de Funcionamiento

### 1. Listado de Productos
Muestra la lista de productos simulados inyectados en la vista y el título dinámico extraído de `application.properties`.
* **Ruta local:** `http://localhost:8084/productos/lista`
* **Ruta VPS:** `http://66.179.80.246:8084/productos/lista`
<img width="1107" height="492" alt="image" src="https://github.com/user-attachments/assets/e90e9df1-bfc6-44b5-b108-2e8ef8f210f1" />


### 2. Formulario de Productos
Formulario HTML enlazado al DTO para capturar y enviar nuevos registros al servidor.
* **Ruta local:** `http://localhost:8084/productos/formulario`
* **Ruta VPS:** `http://66.179.80.246:8084/productos/formulario`
<img width="457" height="310" alt="image" src="https://github.com/user-attachments/assets/bac6750b-5f7a-4d15-a190-3a78f6c2128d" />


### 3. Filtro por Categoría
Evidencia del filtrado de la tabla al pasar parámetros en la URL.
* **Ejemplo:** `http://66.179.80.246:8084/productos/lista?categoria=Electronica`
<img width="743" height="412" alt="image" src="https://github.com/user-attachments/assets/01c76228-f665-4181-bde2-441239eac547" />



### 4. Detalle de un Producto
Consulta individualizada de un recurso utilizando variables de ruta dinámicas.
* **Ejemplo:** `http://66.179.80.246:8084/productos/detalle/2`

<img width="681" height="390" alt="image" src="https://github.com/user-attachments/assets/34f9510f-2998-4cd1-a4c6-8c3a386f1577" />


### 5. Consumo de Endpoint POST en Postman
Petición HTTP POST enviando un formato JSON hacia el controlador REST y obteniendo una respuesta exitosa.
* **Endpoint:** `http://66.179.80.246:8084/api/v1/productos/crear`

<img width="875" height="785" alt="image" src="https://github.com/user-attachments/assets/771793a6-f652-478b-9dd9-6d7a99729d42" />





