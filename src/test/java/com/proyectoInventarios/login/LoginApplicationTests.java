package com.proyectoInventarios.login;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration")
class LoginApplicationTests {

    @Test
    void contextLoads() {
        // Al excluir la auto-configuración de la base de datos, 
        // la prueba pasará en verde sin buscar el puerto de MySQL.
    }

}
