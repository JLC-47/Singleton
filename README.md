1. ¿Qué problema busca solucionar el patrón Singleton?
    R//= Que una clase que tenga una instancia unica en toda la aplicación y garantiza un punto global de acceso a ella.

2. ¿Por qué es importante garantizar que una clase tenga una única instancia en determinados escenarios?
    R//= Para no consumir tantos recursos de la memoria destinada para el sistema.

3. ¿Qué características identifican a una clase implementada mediante el patrón Singleton?
    R//= Que el constructor es privado y ademas tambien incluye la inyección de dependencias

4. ¿Cuál es la diferencia entre crear múltiples instancias de una clase y utilizar una única instancia compartida?
    R//=  Que no se van a consumir tantos recursos del sistema.

5. ¿Cómo implementa Spring Boot el comportamiento del patrón Singleton en sus Beans?
    R//= con inyeccion de dependencias automaticamente al iniciar a travez de anotaciones como @Component, @Service, @Repository o @Bean

6. ¿Qué ventajas ofrece utilizar Beans Singleton administrados por Spring Boot frente a implementar el patrón
manualmente en Java?
    R//= Facilita las pruebas, facilita el acoplamiento y elimina de repetir codigo

7. ¿En qué situaciones considera que el uso del patrón Singleton puede ser una buena alternativa dentro de una
aplicación de software?
    R//= Cuanto se tiene una clase que solo se deberia de instanciasr una sola vez por ejemplo el service y el controlador