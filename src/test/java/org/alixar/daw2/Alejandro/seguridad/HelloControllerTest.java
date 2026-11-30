package org.alixar.daw2.Alejandro.seguridad;

import org.alixar.daw2.Alejandro.seguridad.controller.HelloController;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;


@WebMvcTest(HelloController.class) //Esta anotacion indica que estamos probando solo el controlador nose que
@AutoConfigureMockMvc(addFilters = false) //Desactiva filtros de seguridad para pruebas
public class HelloControllerTest {

}
