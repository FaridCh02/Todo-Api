# 📝 Todo API — REST con Spring Boot y MySQL

API REST para gestión de tareas personales desarrollada con **Spring Boot 3**, **Spring Data JPA** y **MySQL**.

Proyecto personal de **Farid Chalan Anzualdo** para demostrar conocimientos en desarrollo backend.

---

## 🛠️ Tecnologías usadas

| Tecnología | Versión |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Data JPA | 3.2.0 |
| MySQL | 8.0+ |
| Lombok | 1.18+ |
| Maven | 3.8+ |

---

## ⚙️ Requisitos previos

- Java 17 instalado
- MySQL 8.0 instalado y corriendo
- Maven instalado (o usar el wrapper incluido)
- STS (Spring Tool Suite) o IntelliJ IDEA

---

## 🚀 Cómo ejecutar el proyecto

### 1. Clonar el repositorio
```bash
git clone https://github.com/tu-usuario/todo-api.git
cd todo-api
```

### 2. Crear la base de datos en MySQL
```sql
CREATE DATABASE todo_db;
```

### 3. Configurar credenciales
Edita el archivo `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
```

### 4. Ejecutar la aplicación
```bash
mvn spring-boot:run
```

La API estará disponible en: `http://localhost:8080`

---

## 📌 Endpoints disponibles

### Tareas

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/tareas` | Obtener todas las tareas |
| GET | `/api/tareas/{id}` | Obtener tarea por ID |
| POST | `/api/tareas` | Crear nueva tarea |
| PUT | `/api/tareas/{id}` | Actualizar tarea |
| PATCH | `/api/tareas/{id}/completar` | Marcar como completada |
| DELETE | `/api/tareas/{id}` | Eliminar tarea |
| GET | `/api/tareas/estado?completada=false` | Filtrar por estado |
| GET | `/api/tareas/prioridad?nivel=ALTA` | Filtrar por prioridad |
| GET | `/api/tareas/buscar?titulo=texto` | Buscar por título |

---

## 📨 Ejemplo de uso

### Crear una tarea (POST)
```json
POST /api/tareas
Content-Type: application/json

{
  "titulo": "Estudiar Spring Boot",
  "descripcion": "Revisar capítulo de JPA y repositorios",
  "prioridad": "ALTA"
}
```

### Respuesta esperada
```json
{
  "id": 1,
  "titulo": "Estudiar Spring Boot",
  "descripcion": "Revisar capítulo de JPA y repositorios",
  "completada": false,
  "prioridad": "ALTA",
  "fechaCreacion": "2024-01-15T10:30:00",
  "fechaActualizacion": "2024-01-15T10:30:00"
}
```

### Marcar como completada (PATCH)
```
PATCH /api/tareas/1/completar
```

### Filtrar pendientes (GET)
```
GET /api/tareas/estado?completada=false
```

---

## 📁 Estructura del proyecto

```
todo-api/
├── src/main/java/com/farid/todoapi/
│   ├── TodoApiApplication.java       ← Clase principal
│   ├── controller/
│   │   └── TareaController.java      ← Endpoints REST
│   ├── model/
│   │   └── Tarea.java                ← Entidad / tabla en BD
│   ├── repository/
│   │   └── TareaRepository.java      ← Acceso a datos
│   └── service/
│       └── TareaService.java         ← Lógica de negocio
├── src/main/resources/
│   └── application.properties        ← Configuración
└── pom.xml                           ← Dependencias Maven
```

---

## 👤 Autor

**Farid Chalan Anzualdo**  
📧 faridchalan02@gmail.com  
🔗 [LinkedIn](https://linkedin.com/in/farid-chalan-anzualdo-659955244)

**Git hub**  
Frontend - https://github.com/FaridCh02/Todo-frontend

