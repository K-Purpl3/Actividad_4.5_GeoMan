package com.geoman.actividad_45_geoman;

import com.geoman.actividad_45_geoman.entidades.Contacto;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class ClientePrueba {
    private static final String BASE_URL =
            "http://localhost:8080/contactos";

    public static void main(String[] args) {
        // IMPORTANTE: Asegúrate de que la aplicación Spring Boot (Application.java) esté ejecutándose
        // antes de correr este cliente, de lo contrario obtendrás un error de "Conexión rehusada".

// Crea un nuevo contacto para agregar
        Contacto nuevoContacto = new Contacto("Juan", "987654321");
// Ejecuta el cliente de prueba
        ClientePrueba cliente = new ClientePrueba();
        cliente.realizarPruebas(nuevoContacto);
    }
    public void realizarPruebas(Contacto nuevoContacto) {
// Agrega un nuevo contacto
        nuevoContacto = agregarContacto(nuevoContacto);
        System.out.println("Contacto agregado: " + nuevoContacto);
// Obtiene todos los contactos
        listarContactos();
// Obtiene un contacto por ID
        obtenerContactoPorId(nuevoContacto.getId());

// Modifica el contacto (Parte 2)
        nuevoContacto.setTelefono("111222333");
        nuevoContacto = modificarContacto(nuevoContacto.getId(), nuevoContacto);
        System.out.println("Contacto modificado: " + nuevoContacto);

// Elimina un contacto por ID
        eliminarContacto(nuevoContacto.getId());
// Obtiene todos los contactos después de la eliminación
        listarContactos();
    }
    private Contacto agregarContacto(Contacto contacto) {
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Contacto> response =
                restTemplate.postForEntity(BASE_URL, contacto, Contacto.class);
        return response.getBody();
    }
    private void listarContactos() {
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Contacto[]> response =
                restTemplate.getForEntity(BASE_URL, Contacto[].class);
        Contacto[] contactos = response.getBody();
        System.out.println("Lista de contactos:");
        for (Contacto contacto : contactos) {
            System.out.println(contacto);
        }
    }
    private void obtenerContactoPorId(Long id) {
        RestTemplate restTemplate = new RestTemplate();
        Contacto contacto = restTemplate.getForObject(BASE_URL + "/"
                + id, Contacto.class);
        System.out.println("Contacto obtenido por ID: " + contacto);
    }
    private Contacto modificarContacto(Long id, Contacto contacto) {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Contacto> requestEntity = new HttpEntity<>(contacto, headers);
        ResponseEntity<Contacto> response =
                restTemplate.exchange(BASE_URL + "/" + id, HttpMethod.PUT,
                        requestEntity, Contacto.class);
        return response.getBody();
    }
    private void eliminarContacto(Long id) {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.delete(BASE_URL + "/" + id);
        System.out.println("Contacto eliminado con ID: " + id);
    }
}