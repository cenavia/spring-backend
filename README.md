# Spring Boot - Sistema de Gestión de Libros

API REST para gestionar un catálogo de libros utilizando Spring Boot, JPA y base de datos H2.

## 📋 Características

- ✅ Entidad `Book` con validaciones Bean Validation
- ✅ CRUD completo para libros (Crear, Leer, Actualizar, Eliminar)
- ✅ Repositorio JPA con método personalizado `findByIsbn`
- ✅ Capa de servicio con transacciones
- ✅ Manejo global de excepciones con `@ControllerAdvice`
- ✅ Respuestas HTTP apropiadas (201, 404, 204, 400)
- ✅ Base de datos H2 en memoria para desarrollo

## 🏗️ Estructura del Proyecto

```
src/main/java/com/company/
├── SpringBackendApplication.java
├── config/
├── controller/
│   └── BookController.java       # Endpoints REST
├── exception/
│   └── GlobalExceptionHandler.java  # Manejo centralizado de errores
├── model/
│   └── Book.java                 # Entidad JPA con validaciones
├── repository/
│   └── BookRepository.java       # Repositorio JPA
└── service/
    └── BookService.java          # Lógica de negocio
```

## 📦 Modelo de Datos

### Entidad Book

| Campo | Tipo | Validaciones | Descripción |
|-------|------|--------------|-------------|
| id | Long | @Id, @GeneratedValue | Identificador único (auto-generado) |
| title | String | @NotNull, @Size(1-255), @Column(nullable=false) | Título del libro |
| author | String | @NotNull, @Size(1-255), @Column(nullable=false) | Autor del libro |
| isbn | String | @NotNull, @Size(10-13), @Column(nullable=false, unique=true) | ISBN único |
| publishedYear | Integer | @NotNull, @Positive, @Column(nullable=false) | Año de publicación |
| price | Double | @NotNull, @Positive, @Column(nullable=false) | Precio del libro |

## 🚀 Endpoints API

### 1. Crear un libro
```http
POST /books
Content-Type: application/json

{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "publishedYear": 2008,
  "price": 45.99
}
```
**Respuesta:** `201 Created` con el libro creado

### 2. Obtener un libro por ID
```http
GET /books/{id}
```
**Respuesta:** `200 OK` con el libro o `404 Not Found`

### 3. Listar todos los libros
```http
GET /books
```
**Respuesta:** `200 OK` con array de libros

### 4. Actualizar un libro
```http
PUT /books/{id}
Content-Type: application/json

{
  "title": "Clean Code - Updated",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "publishedYear": 2008,
  "price": 49.99
}
```
**Respuesta:** `200 OK` con el libro actualizado o `404 Not Found`

### 5. Eliminar un libro
```http
DELETE /books/{id}
```
**Respuesta:** `204 No Content` o `404 Not Found`

## 🛡️ Validaciones

El sistema valida automáticamente:
- Campos obligatorios no nulos
- Longitud de cadenas (título, autor, ISBN)
- ISBN entre 10 y 13 caracteres
- Año de publicación y precio positivos
- ISBN único en la base de datos

**Ejemplo de error de validación:**
```json
{
  "title": "El título no puede ser nulo",
  "price": "El precio debe ser un número positivo"
}
```

## 🛠️ Tecnologías

- **Spring Boot 3.2.3**
- **Spring Data JPA** - Persistencia de datos
- **Spring Web** - API REST
- **Spring Validation** - Validaciones Bean Validation
- **H2 Database** - Base de datos en memoria
- **Java 17**
- **Maven** - Gestión de dependencias

## ▶️ Cómo ejecutar

### Prerrequisitos
- Java 17 o superior
- Maven 3.6+

### Ejecutar la aplicación
```bash
# Desde la raíz del proyecto
./mvnw spring-boot:run

# O en Windows
mvnw.cmd spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

### Acceder a la consola H2
```
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (dejar vacío)
```

## 🧪 Probar la API

### Usando curl
```bash
# Crear un libro
curl -X POST http://localhost:8080/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Effective Java",
    "author": "Joshua Bloch",
    "isbn": "9780134685991",
    "publishedYear": 2018,
    "price": 54.99
  }'

# Obtener todos los libros
curl http://localhost:8080/books

# Obtener un libro específico
curl http://localhost:8080/books/1
```

## 📝 Mejoras Implementadas

✅ **Validaciones Bean Validation** (@NotNull, @Size, @Positive)  
✅ **Capa de servicio** con lógica de negocio separada del controlador  
✅ **Manejo global de excepciones** con @ControllerAdvice  
✅ **Método personalizado** findByIsbn en el repositorio  
✅ **Transacciones** con @Transactional  
✅ **Respuestas HTTP apropiadas** (201, 204, 404, 400)  
✅ **Inyección de dependencias** por constructor  

## 📄 Configuración

`src/main/resources/application.properties`:
```properties
# Configuración H2
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.h2.console.enabled=true

# Configuración JPA
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=create-drop
```

## 👥 Autor

Proyecto desarrollado para SENA - Curso Spring Boot

## 📜 Licencia

Este proyecto es de código abierto para fines educativos.
