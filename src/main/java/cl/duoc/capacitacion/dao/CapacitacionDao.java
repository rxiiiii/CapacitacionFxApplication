package cl.duoc.capacitacion.dao;

import cl.duoc.capacitacion.model.CursoCertificado;
import cl.duoc.capacitacion.model.CursoLibre;

import java.util.Collection;
import java.util.List;

public interface CapacitacionDao {
    List<CursoLibre> cargarCursosLibre();
    List<CursoCertificado> cargarCursosCertificado();

    void guardarCursoCertificado(List<CursoCertificado>datos);
    void guardarCursoLibre(List<CursoLibre>datos);
}
