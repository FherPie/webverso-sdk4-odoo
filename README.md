# webverso-odoo-sdk

¿Qué es?

Es un SDK en español, un kit de desarrollo para conectarte con Odoo de forma programática y apoyar los procesos del área comercial.

# El problema

Interactuar con Odoo V19 programáticamente para:

* Buscar y Crear Clientes
* Buscar Productos
* Crear una cotización
* Confirmar una Cotización
* Descargar una cotización
* Crear un Link de Pago ( Próximamente )
* Crear una factura (próximamente)

# Solución

SDK escrito en Java 21. Este SDK consta de un proyecto padre con la estructura de Maven.

* webverso-odoo-sdk (Proyecto Padre)
    * webverso-odoo-core
    * webverso-odoo-examples
    * webverso-odoo-json2

# Testing con Maven

Para testear o probar el SDK reemplaza las credenciales en el archivo:

* webverso-odoo-json2/src/test/resources/odoo-test.properties

Y ejecuta los test unitarios del paquete

* webverso-odoo-json2

Con el comando desde la terminal:

* mvn test

## Try, enjoy, have fun!