package cl.fullstack.api_gateway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class GatewayController {

    @Autowired
    RestTemplate rest;

    // Comprar
    @PostMapping("/comprar")
    public String comprar(@RequestBody Object order) {

        return rest.postForObject(
                "http://localhost:8082/orders",
                order,
                String.class
        );
    }

    // Ver productos
    @GetMapping("/productos/")
    public Object getProductos() {

        return rest.getForObject(
                "http://localhost:8081/productos/",
                Object.class
        );
    }

    // Login
    @PostMapping("/login")
    public Object login(@RequestBody Object user) {

        return rest.postForObject(
                "http://localhost:8084/login",
                user,
                Object.class
        );
    }
}