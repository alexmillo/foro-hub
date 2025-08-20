# 📌 Foro Hub API

Foro Hub es una API REST construida con **Spring Boot 3** que permite gestionar tópicos de un foro (CRUD completo), con **persistencia en H2** y **autenticación JWT**.

## 🚀 Tecnologías
- Java 17
- Spring Boot 3
- Spring Data JPA
- Spring Security + JWT
- H2 Database
- Maven

## ⚙️ Endpoints principales
- `POST /auth/login` → Autenticación (JWT)
- `POST /usuarios/registro` → Registro de usuario
- `GET /topicos` → Listar
- `GET /topicos/{id}` → Detalle
- `POST /topicos` → Crear
- `PUT /topicos/{id}` → Actualizar
- `DELETE /topicos/{id}` → Eliminar

> Excepto `/auth/**` y `/usuarios/registro`, los endpoints requieren **Bearer Token**.

## ▶️ Ejecución
```bash
mvn spring-boot:run
```

## 🔑 Cómo autenticarse
1. Registra un usuario:
```http
POST /usuarios/registro
Content-Type: application/json

{
  "nombre": "Millo",
  "email": "millo@example.com",
  "password": "123456"
}
```
2. Inicia sesión para obtener el token:
```http
POST /auth/login
Content-Type: application/json

{
  "email": "millo@example.com",
  "password": "123456"
}
```
Respuesta:
```json
{ "token": "<JWT>" }
```
3. Usa el token:
```
Authorization: Bearer <JWT>
```

## 🗄️ Base de datos
- H2 en memoria (dev). Consola en `/h2-console` (JDBC: `jdbc:h2:mem:forohubdb`, user: `sa`)

## 📂 Estructura
```
src/main/java/com/millo/forohub
 ├── ForoHubApplication.java
 ├── controller
 │   ├── AuthController.java
 │   ├── TopicoController.java
 │   └── UsuarioController.java
 ├── dto
 │   ├── AuthRequest.java
 │   ├── AuthResponse.java
 │   └── UsuarioRegistroDTO.java
 ├── model
 │   ├── Topico.java
 │   └── Usuario.java
 ├── repository
 │   ├── TopicoRepository.java
 │   └── UsuarioRepository.java
 ├── security
 │   ├── JwtAuthenticationFilter.java
 │   ├── JwtService.java
 │   ├── SecurityConfig.java
 │   └── CustomUserDetailsService.java
 └── service
     └── UsuarioService.java
```

## 🧪 Ejemplo de creación de tópico (requiere token)
```http
POST /topicos
Authorization: Bearer <JWT>
Content-Type: application/json

{
  "titulo": "Duda con Spring Security",
  "mensaje": "No me valida el token en el filtro",
  "autorId": 1
}
```

¡Listo para usar y desplegar! ✨
