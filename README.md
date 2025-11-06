# Sistema CRUD de Productos

Sistema completo de gestión de productos desarrollado con Spring Boot siguiendo el patrón MVC y arquitectura por capas.

## Estructura del Proyecto

```
src/main/java/com/example/demo/
├── entity/           # Entidades JPA
├── repository/       # Interfaces de repositorio (Spring Data JPA)
├── dao/             # Interfaces de acceso a datos
├── dao/impl/        # Implementaciones de DAOs
├── service/         # Interfaces de servicios de negocio
├── service/impl/    # Implementaciones de servicios
├── controller/      # Controladores REST
├── dto/             # Objetos de transferencia de datos
├── mapper/          # Mapeadores entre DTOs y entidades
├── exception/       # Manejadores de excepciones
└── ProductoApplication.java
```

## Tecnologías Utilizadas

- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **Spring Web**
- **Spring Validation**
- **MySQL** (Base de datos principal)
- **H2** (Base de datos para testing)
- **Lombok** (Reducir código boilerplate)
- **Maven** (Gestión de dependencias)

## Configuración de Base de Datos

### MySQL
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/productos_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
```

## API Endpoints

### Productos CRUD

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/productos` | Crear producto |
| GET | `/api/productos` | Listar productos (paginado) |
| GET | `/api/productos/{id}` | Obtener producto por ID |
| PUT | `/api/productos/{id}` | Actualizar producto |
| DELETE | `/api/productos/{id}` | Eliminar producto |

### Endpoints Especializados

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/productos/activos` | Productos activos (paginado) |
| GET | `/api/productos/buscar?nombre={nombre}` | Buscar por nombre |
| POST | `/api/productos/filtrar` | Búsqueda avanzada con filtros |
| PATCH | `/api/productos/{id}/stock?stock={cantidad}` | Actualizar stock |
| PATCH | `/api/productos/{id}/activar` | Activar producto |
| PATCH | `/api/productos/{id}/desactivar` | Desactivar producto |
| GET | `/api/productos/stock-bajo?minStock={cantidad}` | Productos con stock bajo |
| GET | `/api/productos/estadisticas` | Estadísticas generales |

## Ejemplos de Uso

### Crear Producto
```bash
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop Dell",
    "descripcion": "Laptop Dell Inspiron 15",
    "precio": 15999.99,
    "stock": 50,
    "activo": true
  }'
```

### Listar Productos con Paginación
```bash
curl "http://localhost:8080/api/productos?page=0&size=10&sortBy=nombre&sortDirection=asc"
```

### Búsqueda Avanzada
```bash
curl -X POST http://localhost:8080/api/productos/filtrar \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Dell",
    "precioMin": 10000,
    "precioMax": 20000,
    "activo": true,
    "page": 0,
    "size": 10,
    "sortBy": "precio",
    "sortDirection": "desc"
  }'
```

## Modelo de Datos

### Entidad Producto
```java
{
  "id": Long,
  "nombre": String (2-100 caracteres),
  "descripcion": String (0-500 caracteres),
  "precio": BigDecimal (> 0),
  "stock": Integer (>= 0),
  "activo": Boolean,
  "fechaCreacion": LocalDateTime,
  "fechaActualizacion": LocalDateTime
}
```

## Validaciones

- **Nombre**: Obligatorio, 2-100 caracteres
- **Precio**: Obligatorio, mayor que 0, máximo 10 dígitos enteros y 2 decimales
- **Stock**: No puede ser negativo
- **Descripción**: Máximo 500 caracteres

## Características Implementadas

### Arquitectura por Capas
- **Controller**: Manejo de peticiones HTTP y respuestas
- **Service**: Lógica de negocio y validaciones
- **DAO**: Abstracción de acceso a datos
- **Repository**: Persistencia con Spring Data JPA
- **Entity**: Modelo de datos con validaciones JPA

### Funcionalidades Avanzadas
- ✅ Paginación y ordenamiento
- ✅ Búsqueda por múltiples criterios
- ✅ Filtros avanzados
- ✅ Gestión de stock
- ✅ Activación/desactivación de productos
- ✅ Manejo de excepciones centralizado
- ✅ Validación de datos con Bean Validation
- ✅ Logging estructurado
- ✅ DTOs para transferencia de datos
- ✅ Mappers para conversión de objetos

### Gestión de Stock
- Actualización de stock
- Incrementar/decrementar stock con validaciones
- Alertas de stock bajo
- Control de stock negativo

## Cómo Ejecutar

1. **Clonar el repositorio**
2. **Configurar MySQL** (crear base de datos `productos_db`)
3. **Ejecutar la aplicación**:
   ```bash
   mvn spring-boot:run
   ```
4. **Acceder a la API**: `http://localhost:8080/api/productos`

## Testing

Ejecutar tests:
```bash
mvn test
```

Los tests utilizan H2 en memoria para no afectar la base de datos principal.

## Próximas Mejoras

- [ ] Autenticación y autorización
- [ ] Caché con Redis
- [ ] Documentación con Swagger/OpenAPI
- [ ] Métricas con Micrometer
- [ ] Docker containerization
- [ ] Frontend con React/Vue