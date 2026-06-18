# notificaciones-service
Microservicio encargado de registrar y listar notificaciones internas del sistema. Recibe alertas desde otros microservicios, por ejemplo desde inventario cuando un producto queda con stock crítico.
## Puerto
```
8089
```
## Tecnologías
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Eureka Client
- Swagger/OpenAPI
- HATEOAS
- Mockito/JUnit
- Docker
- Railway

## Base de datos
```
db_minimarket
```
## Endpoints V1
```
GET /api/v1/notificaciones
POST /api/v1/notificaciones
```
## Endpoints V2 HATEOAS
```
GET /api/v2/notificaciones
GET /api/v2/notificaciones/{id}
POST /api/v2/notificaciones
```
## Swagger
```
http://localhost:8089/swagger-ui.html
```
## Ejemplo JSON
```json
{
  "tipo": "STOCK_CRITICO",
  "mensaje": "El producto con ID 1 tiene stock bajo"
}
```
## Ejecutar pruebas
```bash
mvn test
```
## Ejecutar localmente
```bash
mvn spring-boot:run
```
## Configuración Railway
```properties
server.port=${PORT:8089}
```
Variables recomendadas:

```properties
SPRING_DATASOURCE_URL=jdbc:mysql://HOST:PORT/railway?serverTimezone=UTC&allowPublicKeyRetrieval=true&useSSL=false
SPRING_DATASOURCE_USERNAME=TU_USUARIO
SPRING_DATASOURCE_PASSWORD=TU_PASSWORD
EUREKA_CLIENT_ENABLED=false
```
