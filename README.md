# Sistema de gestión académica

Aplicación web para administrar facultades, proveedores, facturas y pagos. Desarrollada como trabajo práctico de la Tecnicatura Universitaria en Programación (UTN).

## Funcionalidades

| Módulo | Qué permite |
|---|---|
| Facultades | Listar, agregar y modificar |
| Proveedores | Listar, agregar, modificar y eliminar |
| Facturas | Listar, crear con sus ítems, ver ítems, modificar datos y eliminar |
| Pagos | Listar, registrar, modificar y eliminar |

## Capturas

![Menú principal](docs/menu.png)

![Edición de una factura](docs/facturas.png)

## Tecnologías

- Java 21 y Spring Boot
- Vaadin (interfaz web)
- Spring Data JPA / Hibernate
- PostgreSQL
- Jakarta Validation
- Maven

## Estructura

```
com.example
├── models         Entidades JPA
├── repositories   Acceso a datos
├── service        Lógica y validaciones
├── controllers    API REST
└── ui             Vistas Vaadin
```

Las vistas de Vaadin usan directamente los servicios. La API REST se expone por separado.

## Cómo ejecutarlo

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/kabe07/Gestion-facultad-terceros.git
   cd Gestion-facultad-terceros
   ```
2. Crear en PostgreSQL una base de datos vacía llamada `terceros01` (las tablas se generan solas al iniciar):
   ```sql
   CREATE DATABASE terceros01;
   ```
   Si tu usuario o contraseña no son los de la configuración (`postgres` / `postgres`), cambiarlos en `src/main/resources/application.properties`.
3. Iniciar la aplicación:
   ```bash
   mvn spring-boot:run
   ```
4. Abrir `http://localhost:8080`. Se puede usar otro puerto con la variable de entorno `PORT`.

## Pantallas

| Ruta | Pantalla |
|---|---|
| `/` | Menú principal |
| `/facultades` | Facultades |
| `/terceros` | Proveedores |
| `/facturas` | Facturas |
| `/pagos` | Pagos |

## API REST

Disponible para `/api/facultades` y `/api/terceros`:

| Método | Ruta | Acción |
|---|---|---|
| GET | `/api/terceros` | Listar |
| GET | `/api/terceros/{id}` | Obtener uno |
| POST | `/api/terceros` | Crear |
| PUT | `/api/terceros/{id}` | Modificar |
| DELETE | `/api/terceros/{id}` | Eliminar |

## Mejoras pendientes

- Hacer que los controllers usen los servicios.
- Manejar los errores con códigos HTTP adecuados.
- Usar `BigDecimal` para los importes.
