# Proyecto Blog
Prueba Tecnica Banco Bisa S.A.

## 1. Stack Tecnológico
* SpringBoot 3.5.5
  *  Se utilizo SpringBoot debido a que es un framework basado en java que permite crear aplicaciones web y APIs REST de manera rápida y sencilla gracias a su configuración automática y extensibilidad.
* Java 17
  * Se utilizo esta version de java que es una de las más recientes pra aprovechar las mejoras en rendimiento y las nuevas caratceristicas del lenguaje.
* Maven 3.8.6
  * El manejo de dependencias y construcción del proyecto se gestiono con Maven, que es una herramienta estándar en el ecosistema de Java y que facilita la adminsitración de librerias, compilación, pruebas y empaquetado del proyecto.
* H2
  * Se utlizo la base de datos en memoria H2 para la persistencia de datos y pruebas rápidas del desarrollo, esto debido a que permite ejecutar la aplicación sin la necesidad de configurar una BD externa.
* Arquitectura Hexagonal
  *  El proyecto se diseño siguiento la arquitectura hexagonal, ya que la misma promueve una separación clara de responsabilidades y la independencia de los detalles externos. Esto permite que la lógica de negocio sea independiente de la infraestructura.


## 2. Configuración del ambiente

El archivo de configuración es simplemente el mismo que se utiliza por SpringBoot application-properties. 

A continuación se muestra un archivo de configuración de ejemplo:

``` properties
spring.application.name=project-blog

spring.datasource.url=jdbc:h2:mem:blog_db
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=jjcalderon
spring.datasource.password=

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update

spring.h2.console.path=/h2-console

spring.mvc.throw-exception-if-no-handler-found=true
spring.web.resources.add-mappings=false

springdoc.api-docs.version=openapi_3_0
```
## 3. Despliegue local de la aplicación
* Ejecutar los siguientes comandos:

```
mvn clean install
mvn spring-boot:run
```

## 4. Documentación de la API (Swagger)

La especificación del servicio a través de la siguiente ruta:[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

## 5. Acceso a la BD (H2)

La especificación del servicio a través de la siguiente ruta:[http://localhost:8080/h2-console](http://localhost:8080/h2-console)

Parametros a configurar: 

``` properties
JDBC_URL: jdbc:h2:mem:blog_db
User_Name: jjcalderon
```

## 6. Respecto al manejo de errores

* Errores de negocio

    Son errores que pueden ocurrir por reglas o condiciones esperadas.  
    Se propone su manejo a través de JSON SCHEMAS para validar la estructura de entrada de las peticiones.

* Errores de sistema 

    Son errores inesperador que ocurren en tiempo de ejecución por fallos del entorno, conexión o errores no controlados.
    Se propone su manejo con el uso de un @ContollerAdvice con un manejador global que captura excepciones y las devuelve en un formato entendible para el usuario.











 