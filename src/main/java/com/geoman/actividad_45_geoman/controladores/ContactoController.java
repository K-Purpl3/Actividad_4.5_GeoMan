package com.geoman.actividad_45_geoman.controladores;

import com.geoman.actividad_45_geoman.entidades.Contacto;
import com.geoman.actividad_45_geoman.servicios.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contactos")
public class ContactoController {
    private final ContactoService contactoService;
    @Autowired
    public ContactoController(ContactoService contactoService) {
        this.contactoService = contactoService;
    }
    @GetMapping
    public List<Contacto> obtenerTodos() {
        return contactoService.obtenerTodos();
    }
    @GetMapping("/{id}")
    public Contacto obtenerPorId(@PathVariable Long id) {
        return contactoService.obtenerPorId(id);
    }
    @PostMapping
    public Contacto guardar(@RequestBody Contacto contacto) {
        return contactoService.guardar(contacto);
    }
    @PutMapping("/{id}")
    public Contacto actualizar(@PathVariable Long id, @RequestBody Contacto contacto) {
        Contacto contactoExistente = contactoService.obtenerPorId(id);
        if (contactoExistente != null) {
            contactoExistente.setTelefono(contacto.getTelefono());
            // Si también quisieras actualizar el nombre:
            // contactoExistente.setNombre(contacto.getNombre());
            return contactoService.guardar(contactoExistente);
        }
        return null; // O lanzar una excepción si no existe
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        contactoService.eliminar(id);
    }
}