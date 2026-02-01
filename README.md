# Spring Boot: ¿Cómo funciona?

---

## Introducción

### Spring Framework <img src="screenshots/spring.png" alt="Spring Framework Banner" width="100" height="40" align="center">

Todo surge a partir de "Spring". Un framework revolucionario creado en el 2003 basado en Java que sirve para crear cualquier tipo aplicación, desde aplicaciones pequeñas hasta aplicaciones que requieran características e infraestructura más avanzadas.

Spring es un framework qué es sumamente utilizado en diferentes áreas, y no por nada es el framework más popular para desarrollar aplicaciones en Java. Debido a:

- Flexibilidad
- Productividad
- Gran comunidad (Gran cantidad de bibliotecas)
- Rapidez
- Contribuciones de grandes compañías como: Alibaba, Amazon, Google, Microsoft, etc.

Empresas:

- Netflix lo utiliza parcialmente para el backend.
- Amazon lo usa en sus sistemas internos.
- Una gran línea de bancos como CHASE entre otros lo utilizan para su sistema de negocios.

Sin embargo, uno de los principales problemas que enfrentaban los desarrolladores era la complejidad de su configuración al inicializar un nuevo proyecto:

- Había que configurar archivos XML extensos y tediosos
- Configuración manual de los beans
- Integración compleja con servidores de aplicaciones
- Entre otros...

Todo esto provocaba una curva de aprendizaje muy pronunciada.

### Spring Boot <img src="screenshots/springboot.png" alt="Spring Framework Banner" width="100" height="40" align="center">

En el 2014 surge Spring Boot que tomando como base el framework de "Spring" tiene como objetivo eliminar la complejidad de la configuración inicial, permitiendo a los desarrolladores enfocarse en la lógica de negocio, y menos en las configuraciones. Este no utiliza XML y tiene un Servidor Web embedido (Tomcat, Jetty) por lo que tampoco hay necesidad de configurarlo a diferencia de Spring.

Además, Spring Boot viene con depencias intrínsecas que pueden ser añadidas al proyecto y configuradas automáticamente dependiendo de las necesidades, por ejemplo, en vez de tener que buscar 5 librerías diferentes en Spring para establacer una conexión con la Base de Datos; en Spring Boot puedes añadir una de estas dependencias de inicio "starter dependencies" como lo es "Spring Boot Starter Data JPA" que simplifica la integración adjuntando todas las dependencias necesarias para trabajar con una Base de Datos relacional utilizando JPA.

Básicamente Spring Boot, es Spring pero con un inicia automatizado, menos complejo y orientado a las funcionalidades. "Convención sobre configuración".

## ¿Cómo funciona?

### Inyección de dependencias

La Inyección de Dependencias es un patrón de diseño que implementa la Inversión de Control (IoC). En lugar de que una clase cree sus propias dependencias, estas son "inyectadas" desde el exterior por el contenedor de Spring. @Service @Controller @Repository, etc.

#### Proceso de creación de Beans

- Spring escanea el classpath buscando clases con @Component, @Service, @Repository, @Controller
- Crea instancias de estas clases
- Resuelve las dependencias entre beans
- Inyecta las dependencias
- Almacena los beans en el contenedor

```java
// Singleton (por defecto) - Una sola instancia para toda la aplicación
@Service
@Scope("singleton")
public class ConfiguracionService { }

// Prototype - Nueva instancia cada vez que se solicita
@Service
@Scope("prototype")
public class ReporteGenerator { }

// Request - Una instancia por petición HTTP
@Service
@Scope("request")
public class SesionUsuarioService { }

// Session - Una instancia por sesión HTTP
@Service
@Scope("session")
public class CarritoCompras { }
```

### Spring Boot Starters

Los Spring Boot Starters son dependencias "agregadoras" que incluyen todas las bibliotecas necesarias para una funcionalidad específica. Son como "paquetes todo-en-uno" que simplifican la gestión de dependencias.

Por ejemplo el Starter Web incluye:

```
- spring-web, spring-webmvc
- Tomcat embebido
- Jackson (JSON)
- Validation API
```

Y cómo este Spring Boot posee un montón como: Starters de Datos, con MongoDB, Redis; Starters de Seguridad, con Spring Security y OAuth Client; Starters de Plantillas, con Thymeleaf y Freemarker; etc.

### Servidor Embebido

Un servidor embebido es un servidor web (como Tomcat, Jetty o Undertow) que viene dentro de tu aplicación, no como un componente externo separado.

¿Qué ventaja tiene esto?

- No se necesita instalar ni configurar un servidor externo
- La aplicación es un único JAR ejecutable
- Despliegue simplificado
- Ideal para microservicios y contenedores como Docker, por ejemplo
- Desarrollo más rápido

Springboot usa Tomcat por defecto, pero puede sustituirse por Jetty o Undertow que son también muy utilizados.

### ¿Cómo era utilizando Spring con MVC tradicional?

1. Configurar web.xml (descriptor de despliegue)
   ↓
2. Configurar applicationContext.xml (beans)
   ↓
3. Configurar dispatcher-servlet.xml (MVC)
   ↓
4. Instalar servidor (Tomcat, JBoss, WebLogic)
   ↓
5. Configurar servidor manualmente
   ↓
6. Empaquetar como WAR
   ↓
7. Copiar WAR a carpeta webapps del servidor
   ↓
8. Reiniciar servidor
   ↓
9. Verificar logs del servidor
   ↓
10. Rezar para que funcione 🙏

### Proceso de Arranque

```
1. main() ejecuta SpringApplication.run()
   ↓
2. Se crea el ApplicationContext (contenedor IoC)
   ↓
3. Auto-configuración analiza el classpath
   ↓
4. Se escanean componentes (@Component, @Service, @Controller)
   ↓
5. Se registran beans en el contenedor
   ↓
6. Se inicia el servidor embebido (Tomcat por defecto)
   ↓
7. Finalmente, se tiene una aplicación lista para recibir peticiones HTTP
```

## Arquitectura de Spring Boot

La arquitectura en capas (Layered Architecture) es el patrón arquitectónico más utilizado y se utiliza convencionalmente para aplicaciones empresariales con Spring Boot.

![spring_boot_architecture](screenshots/layered_architecture.png)

### Capa Controladora

Este es el punto de entrada para las peticiones HTTP del cliente:

- Maneja peticiones HTTP (GET, POST, PUT, DELETE)
- Convierte entre HTTP y objetos Java
- Retorna códigos de estado HTTP (200, 201, 404, 500)
- Delega todo el trabajo al Service Layer.

#### Objetos de Transferencia de Datos (DTOs)

Se utilizan objetos para transferir datos entre el Controller y el Cliente.

### Capa de Servicios

Esta capa contiene toda la lógica de negocio de la aplicación. Aquí se:

- Valida reglas de negocio
- Maneja transacciones
- Convierte entre DTOs y Entities
- Orquesta operaciones complejas
- Integra con servicios externos (como email, SMS, APIs externas)
- NO tiene conocimiento de HTTP o JSON

#### Interfaces

Se encargan de definir contratos entre capas para desacoplamiento.

- Permite así múltiples implementaciones
- Asegura que se cumpla con el **principio de inversión de dependencias** (**SOLID**) que establece que los módulos de alto nivel no deben depender de los módulos de bajo nivel

### Capa de Repositorio

En este caso, mediante la capa de repositorio Spring Boot establece un acceso directo a la base de datos usando Spring Data JPA.

Aquí se establecen:

- Solo operaciones CRUD y consultas
- Spring genera automáticamente la implementación
- Abstrae la complejidad de SQL/JDBC
- Soporta múltiples bases de datos sin cambiar código

#### Entidades

Representar las tablas de la base de datos como objetos Java.

Básicamente como su nombre lo dice, son entidades que mapean objetos JAVA a su respectiva Tabla SQL.

#### Datasource

Es la conexión física a la base de datos.

## ¿Cómo inicializar un proyecto?

### Windows & Mac

Ir a [Spring Initializr Web](https://start.spring.io)

Acá configuramos el proyecto:

1. Elegimos el tipo de proyecto, lenguaje, versión de Spring Boot, Metadata del proyecto, versión de Java.

2. Seleccionamos las dependencias (Spring Boot Starters)

3. Generamos el proyecto y descargamos el .zip

4. Descomprimimos y obtenemos el proyecto listo para ser utilizado

![spring_initializr](screenshots/spring_initializr.png)

#### O si utilizas IntelliJ:

1. File → New → Project → Spring Initializr
2. Configurar proyecto
3. Seleccionar dependencias
4. Create
5. Run 'Application' (Shift + F10)

### Linux (CLI)

1. Instalar SDKMAN

```bash
#Instalar SDKMAN
curl -s "https://get.sdkman.io" | bash

# Verificar instalación
sdk version
```

2. Instalar Spring Boot

```bash
# Instalar la última versión
sdk install springboot

# Verificar instalación
spring --version
```

3. Revisar la lista de dependencias que ofrece Spring Boot antes de inicializar un proyecto

```bash
spring init --list
```

4. Inicializar el proyecto

```bash
# Inicializar el proyecto con las dependencias deseadas separadas por coma.
# En mi caso quiero crear un proyecto con los starters web y thymeleaf, ya que quiero una app web simple.
spring init --dependencies=web,thymeleaf simple-web
```

### Estructura Inicial del Proyecto:

#### Estructura de proyecto por defecto al inicializar un proyecto de Spring Boot
![initial_project_structure](screenshots/initial_project_structure.png)

#### Estructura de proyecto por convención de Arquitectura por Capas
![convenient_project_structure](screenshots/convenient_project_structure.png)

---

Proyecto "Hello World" e información investigada por Randy A. Germosén.