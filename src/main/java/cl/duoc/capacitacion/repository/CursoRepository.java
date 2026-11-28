package cl.duoc.capacitacion.repository;

import cl.duoc.capacitacion.dao.CapacitacionJsonDao;
import cl.duoc.capacitacion.model.Curso;
import cl.duoc.capacitacion.model.CursoCertificado;
import cl.duoc.capacitacion.model.CursoLibre;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CursoRepository {
    private final CapacitacionJsonDao dao;
    private final List<Curso> certificados = new ArrayList<>();
    public CursoRepository(CapacitacionJsonDao dao) {
        this.dao = dao;
    }

    public void cargar() {
        certificados.clear();
        certificados.addAll(dao.cargarCursosCertificado());
        certificados.addAll(dao.cargarCursosLibre());
    }

    public List<Curso> listar() {
        return Collections.unmodifiableList(certificados);
    }

    private void gurdar(){
        List<CursoCertificado> lista1 = new ArrayList<>();
        List<CursoLibre> lista2 = new ArrayList<>();

        for(Curso c : certificados) {
            if(c instanceof  CursoCertificado a){
                lista1.add(a);
            }
            if(c instanceof CursoLibre b){
                lista2.add(b);
            }
        }   dao.guardarCursoCertificado(lista1);
            dao.guardarCursoLibre(lista2);
    }
    public void agregar(Curso nuevo){
        certificados.add(nuevo);
        try{
            gurdar();
        }catch(RuntimeException e){
            certificados.remove(nuevo);
            throw e;
        }
    }
    public void eliminar(Curso existente){
        int posicion = certificados.indexOf(existente);
        if(posicion < 0){
            return;
        }
        certificados.remove(posicion);
        try {
            gurdar();
        }catch(RuntimeException e){
            certificados.add(posicion, existente);
            throw e;
        }
    }
}
