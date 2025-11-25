# Microservicios de Videojuegos

Sistema de ejemplo que expone tres microservicios dentro de un mismo proyecto Spring Boot:

- **Games API**: Gestión de videojuegos.
- **Players API**: Gestión de jugadores.
- **Inventory API**: Gestión del backlog de juegos por jugador.

Cada microservicio está desacoplado por paquetes, capas y almacena los datos en memoria mediante `ConcurrentHashMap`, ideal para demostraciones.

## Requisitos previos

- Java 17
- Maven 3.9+

## Ejecutar el proyecto

```powershell
./mvnw spring-boot:run
```

La aplicación arranca en `http://localhost:8080` y expone los endpoints bajo `/api/v1/*`.

## Endpoints principales

| Dominio   | Método | Ruta                         | Descripción                |
|-----------|--------|------------------------------|----------------------------|
| Juegos    | POST   | `/api/v1/games`              | Crear juego                |
| Juegos    | GET    | `/api/v1/games`              | Listar juegos              |
| Juegos    | GET    | `/api/v1/games/{id}`         | Obtener juego por id       |
| Juegos    | PUT    | `/api/v1/games/{id}`         | Actualizar juego           |
| Juegos    | DELETE | `/api/v1/games/{id}`         | Eliminar juego             |
| Jugadores | POST   | `/api/v1/players`            | Crear jugador              |
| Jugadores | GET    | `/api/v1/players`            | Listar jugadores           |
| Jugadores | GET    | `/api/v1/players/{id}`       | Obtener jugador por id     |
| Jugadores | PUT    | `/api/v1/players/{id}`       | Actualizar jugador         |
| Jugadores | DELETE | `/api/v1/players/{id}`       | Eliminar jugador           |
| Inventario| POST   | `/api/v1/inventory`          | Registrar juego en backlog |
| Inventario| GET    | `/api/v1/inventory`          | Listar backlog completo    |
| Inventario| GET    | `/api/v1/inventory/{id}`     | Obtener item               |
| Inventario| GET    | `/api/v1/inventory/player/{playerId}` | Ver backlog por jugador |
| Inventario| PUT    | `/api/v1/inventory/{id}`     | Actualizar estado          |
| Inventario| DELETE | `/api/v1/inventory/{id}`     | Eliminar registro          |

## Ejemplos de requests

### Crear juego
```bash
curl -X POST http://localhost:8080/api/v1/games \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Hades",
    "genre": "Roguelike",
    "platform": "PC",
    "releaseDate": "2020-09-17"
  }'
```

### Crear jugador
```bash
curl -X POST http://localhost:8080/api/v1/players \
  -H "Content-Type: application/json" \
  -d '{
    "username": "maho",
    "email": "maho@example.com",
    "favoritePlatform": "PC"
  }'
```

### Crear item de inventario
```bash
curl -X POST http://localhost:8080/api/v1/inventory \
  -H "Content-Type: application/json" \
  -d '{
    "playerId": "<player-uuid>",
    "gameId": "<game-uuid>",
    "status": "PLAYING"
  }'
```

Reemplaza `<player-uuid>` y `<game-uuid>` con los identificadores devueltos por las APIs anteriores.

## Actuadores

- `/actuator/health`
- `/actuator/info`

Estos endpoints ayudan a mostrar que cada microservicio está expuesto y saludable.

## Despliegue en Render

### 1. Preparar el artefacto

```powershell
./mvnw clean package -DskipTests
```

El JAR se genera en `target/Microservicios_Despliegue-0.0.1-SNAPSHOT.jar`.

### 2. Variables de entorno sugeridas

| Variable               | Valor                           | Descripción                                    |
|------------------------|---------------------------------|------------------------------------------------|
| `PORT`                 | (Render la asigna automáticamente) | No modificar, el `server.port` ya la usa.      |
| `SPRING_PROFILES_ACTIVE` | `render` (opcional)            | Si deseas un perfil dedicado para Render.      |
| `JAVA_OPTS`            | `-XX:+UseContainerSupport` (ej.) | Ajustes de JVM opcionales.                     |

### 3. Procfile

Render lee el archivo `Procfile` ya incluido con:

```
web: java $JAVA_OPTS -jar target/Microservicios_Despliegue-0.0.1-SNAPSHOT.jar
```

### 4. Crear servicio Web en Render

1. Conecta tu repo de GitHub/GitLab en Render.
2. Elige **New > Web Service > Build & Deploy from a Git repository**.
3. Selecciona la rama principal y región más cercana.
4. Build command: `./mvnw clean package -DskipTests`
5. Start command: `java $JAVA_OPTS -jar target/Microservicios_Despliegue-0.0.1-SNAPSHOT.jar`
6. Revisa y guarda. Render hará el primer deploy automáticamente.

### 5. Verificación

- Sigue los deploy logs hasta ver `Tomcat started on port ...`.
- Abre la URL pública de Render y prueba `GET /api/v1/games` o `/actuator/health`.
- Configura auto-deploy para futuros pushes y, si lo deseas, alertas en la pestaña **Metrics**.
