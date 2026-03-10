# 🗨️ Foro Hub API REST

API REST desarrollada con **Spring Boot** para gestionar los tópicos de un foro de aprendizaje. Proyecto Challenge de Alura LATAM.

---

## 🚀 Funcionalidades

- ✅ **Crear tópico** — POST `/topicos`
- ✅ **Listar tópicos** — GET `/topicos` (con paginación y filtros)
- ✅ **Detalle de tópico** — GET `/topicos/{id}`
- ✅ **Actualizar tópico** — PUT `/topicos/{id}`
- ✅ **Eliminar tópico** — DELETE `/topicos/{id}` (soft delete)
- ✅ **Autenticación JWT** — POST `/login`
- ✅ **Documentación Swagger UI** — `/swagger-ui.html`

---

## 🛠️ Tecnologías

| Tecnología | Versión |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Security | 6.x |
| Spring Data JPA | 3.x |
| MySQL | 8.x |
| Flyway | Migrations |
| JWT (Auth0) | 4.4.0 |
| Lombok | Latest |
| SpringDoc OpenAPI | 2.3.0 |

---

## ⚙️ Configuración

### Variables de entorno (`.env` o sistema)

```properties
DB_HOST=localhost
DB_PORT=3306
DB_NAME=forohub
DB_USER=root
DB_PASSWORD=tu_password
JWT_SECRET=tu_secreto_super_seguro
```

### `application.properties`

```properties
spring.datasource.url=jdbc:mysql://${DB_HOST}:${DB_PORT}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
api.security.token.secret=${JWT_SECRET}
```

---

## 📦 Cómo ejecutar

```bash
# Clonar el repositorio
git clone https://github.com/tu-usuario/forohub.git
cd forohub

# Compilar y ejecutar
./mvnw spring-boot:run
```

La API estará disponible en `http://localhost:8080`

---

## 🔐 Autenticación

Todos los endpoints (excepto `/login`) requieren autenticación.

### 1. Obtener token

```http
POST /login
Content-Type: application/json

{
  "email": "admin@forohub.com",
  "contrasena": "123456"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR...",
  "type": "Bearer"
}
```

### 2. Usar el token

Agrega el header en cada solicitud:
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR...
```

---

## 📋 Endpoints

### POST `/topicos` — Crear tópico

```json
{
  "titulo": "¿Cómo implementar JWT en Spring Boot?",
  "mensaje": "Estoy teniendo problemas con la configuración...",
  "autorId": 1,
  "cursoId": 1
}
```

### GET `/topicos` — Listar tópicos

Parámetros opcionales:
- `?curso=Java y Spring Boot`
- `?anio=2024`
- `?page=0&size=10`

### GET `/topicos/{id}` — Detalle

### PUT `/topicos/{id}` — Actualizar

```json
{
  "titulo": "Nuevo título (opcional)",
  "mensaje": "Nuevo mensaje (opcional)",
  "status": "RESPONDIDO"
}
```

Status válidos: `ABIERTO`, `RESPONDIDO`, `NO_RESPONDIDO`, `CERRADO`

### DELETE `/topicos/{id}` — Eliminar (lógico)

---

## 🗃️ Modelo de datos

```
usuarios         cursos
--------         ------
id               id
nombre           nombre
email            categoria
contrasena

topicos
-------
id
titulo
mensaje
fecha_creacion
status
autor_id (FK → usuarios)
curso_id (FK → cursos)
activo
```

---

## 📖 Documentación Swagger

Con la aplicación corriendo, visita:

```
http://localhost:8080/swagger-ui.html
```

---

## 🧪 Usuarios de prueba

| Email | Contraseña |
|---|---|
| admin@forohub.com | 123456 |
| juan@example.com | 123456 |
| maria@example.com | 123456 |

---

## 📌 Reglas de negocio

- Todos los campos del tópico son **obligatorios** al crear
- No se permiten **tópicos duplicados** (mismo título y mensaje)
- La **eliminación es lógica** (campo `activo = false`)
- Los endpoints protegidos requieren **token JWT válido**

---

*Challenge Back End — Alura LATAM 🟡*
