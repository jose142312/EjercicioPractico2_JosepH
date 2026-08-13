# MediCare - Caso Practico 2

Proyecto Maven/Spring Boot listo para abrir en Apache NetBeans.

## Requisitos
- JDK 17 o superior
- MySQL 8.x
- Apache NetBeans con soporte Maven

## 1. Crear la base de datos
Ejecute completo el archivo:

`database/medicare.sql`

Credenciales iniciales del script:
- ADMIN: `admin@medicare.com` / `12345`
- MEDICO: `medico@medicare.com` / `12345`
- PACIENTE: `paciente@medicare.com` / `12345`

## 2. Configurar MySQL
En `src/main/resources/application.properties`, por defecto se usa:
- URL: `jdbc:mysql://localhost:3306/medicare`
- Usuario: `root`
- Password: vacío

Si su MySQL tiene contraseña, puede cambiar `spring.datasource.password` o definir la variable de entorno `DB_PASSWORD`.

## 3. Configurar correo (Spring Mail)
El sistema intenta enviar bienvenida al crear/registrar usuarios. Para que el correo se envíe realmente, configure:
- `MAIL_USERNAME`: cuenta Gmail
- `MAIL_PASSWORD`: contraseña de aplicación de Gmail

Si no se configuran, el registro/CRUD sigue funcionando y se deja una advertencia en consola; el envío se activa apenas existan las credenciales.

## 4. Abrir en Apache NetBeans
1. Descomprima el ZIP.
2. NetBeans > File > Open Project.
3. Seleccione la carpeta `EjercicioPractico2_IsmaelLuo` (contiene `pom.xml`).
4. Espere que Maven descargue dependencias.
5. Run Project.
6. Abra `http://localhost:78`.

## Funcionalidades incluidas
- CRUD de Usuarios: listar, crear, editar, ver detalle y eliminar.
- CRUD de Roles: listar, crear, editar, ver detalle y eliminar.
- CRUD de Citas Médicas con paciente, especialidad, fecha, costo y estado.
- Registro público con rol PACIENTE y correo de bienvenida.
- Login/Logout con Spring Security y autenticación contra MySQL.
- Permisos por rol:
  - ADMIN: usuarios, roles, citas y consultas.
  - MEDICO: gestión de citas y consultas.
  - PACIENTE: visualización de citas.
- Redirección posterior al login según rol.
- 4 consultas JPA: estado, rango de fechas, especialidad parcial y usuarios por rol; además cuenta citas activas.
- Thymeleaf + Bootstrap, navbar/header/footer reutilizables.
- Puerto obligatorio 78.

## Nota sobre contraseñas
El script oficial del caso práctico contiene `12345` en texto plano. Para mantener compatibilidad, el proyecto permite iniciar sesión con esos datos iniciales, pero toda contraseña nueva o actualizada se guarda con BCrypt.
