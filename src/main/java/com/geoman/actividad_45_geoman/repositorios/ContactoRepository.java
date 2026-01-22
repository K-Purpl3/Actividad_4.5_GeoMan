package com.geoman.actividad_45_geoman.repositorios;

import com.geoman.actividad_45_geoman.entidades.Contacto;

import java.util.List;

public interface ContactoRepository {
    List<Contacto> obtenerTodos();
    Contacto obtenerPorId(Long id);
    Contacto guardar (Contacto contacto);
    void eliminar(Long id);
}
