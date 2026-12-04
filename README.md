# CrediYa - Microservicio de Autenticación

## Descripción

Microservicio desarrollado para la Guía 286, correspondiente a la HU-001: Registro de solicitantes.

Permite registrar solicitantes mediante un endpoint REST, validar la información recibida y almacenar los datos en una base de datos H2.

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Data JPA
- Hibernate
- Base de datos H2
- Git y GitHub

## Arquitectura

El proyecto utiliza arquitectura hexagonal, organizada de la siguiente manera:

- `domain/model`: contiene el modelo de dominio.
- `domain/port`: define los contratos de persistencia.
- `domain/usecase`: contiene la lógica del caso de uso.
- `infrastructure/configuration`: configuración de dependencias.
- `infrastructure/drivenadapter`: implementación de persistencia con JPA.
- `infrastructure/entrypoint/controller`: controladores REST y manejo de excepciones.
- `infrastructure/entrypoint/dto`: objetos para recibir las solicitudes.

## Funcionalidad implementada

**HU-001: Registro de solicitantes**

Endpoint:

`POST /api/v1/usuarios`

Permite registrar los siguientes datos:

- Nombres
- Apellidos
- Fecha de nacimiento
- Dirección
- Teléfono
- Correo electrónico
- Salario base

## Validaciones

- Nombres y apellidos obligatorios.
- Correo electrónico obligatorio y con formato válido.
- No se permiten correos electrónicos duplicados.
- Salario obligatorio.
- Salario mínimo: 0.
- Salario máximo: 15.000.000.

## Ejemplo de solicitud

```json
{
  "nombres": "Carlos Andres",
  "apellidos": "Rodriguez Perez",
  "fechaNacimiento": "1998-05-15",
  "direccion": "Calle 10 # 20-30",
  "telefono": "3001234567",
  "correoElectronico": "carlos.rodriguez@gmail.com",
  "salarioBase": 2500000
}
```

## Respuestas HTTP

- `201 Created`: solicitante registrado correctamente.
- `400 Bad Request`: información inválida o campos obligatorios faltantes.
- `409 Conflict`: correo electrónico duplicado.
- `500 Internal Server Error`: error interno del servidor.

## Configuración y ejecución

Requisitos:
- Java 21 instalado.

Desde la raíz del proyecto, ejecutar en PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

El microservicio se ejecuta en:

`http://localhost:8081`

## Base de datos

Se utiliza H2 en modo archivo para conservar los registros entre reinicios.

Consola H2:

`http://localhost:8081/h2-console`

Configuración:

- JDBC URL: `jdbc:h2:file:./data/crediya_db`
- Usuario: `sa`
- Contraseña: vacía.

## Pruebas realizadas

- Registro correcto de solicitantes.
- Validación de campos obligatorios.
- Validación del formato del correo.
- Detección de correos duplicados.
- Validación del salario mínimo y máximo.
- Rechazo de salarios negativos.
- Verificación de respuestas HTTP.
- Consulta de registros en H2.
- Verificación de persistencia después de reiniciar el microservicio.

## Repositorio

https://github.com/esneiderj159-ai/crediya-autenticacion-sneider

**Proyecto:** CrediYa - Registro de solicitantes  
**Historia de usuario:** HU-001  
**Guía:** 286