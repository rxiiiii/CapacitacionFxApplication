package cl.duoc.capacitacion.dao;

import cl.duoc.capacitacion.model.CursoCertificado;
import cl.duoc.capacitacion.model.CursoLibre;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class CapacitacionJsonDao implements CapacitacionDao {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private void escribir(String nombreArchivo, List<?> datos){
        try(Writer escritor = Files.newBufferedWriter(Path.of(nombreArchivo), StandardCharsets.UTF_8)){
            gson.toJson(escritor);
        }catch (IOException | JsonParseException e){
            throw new PersistenciaException("no se pudo guardar el archivo : "+nombreArchivo , e);
        }
    }

    @Override
    public List<CursoCertificado> cargarCursosCertificado() {
        Path archivo = Path.of("curso_certificado.json");
        if(!Files.exists(archivo)){
            return new ArrayList<>();
        }
        try(Reader leer = Files.newBufferedReader(archivo,StandardCharsets.UTF_8)){
            CursoCertificado[] leido = gson.fromJson(leer,CursoCertificado[].class);
            if(leido == null){
                return new ArrayList<>();
            }
            return new ArrayList<>(Arrays.asList(leido));
        }catch (IOException | JsonParseException e){
            throw new PersistenciaException("no se pudo leer el archivo : curso_certificado.json ",e);
        }
    }

    @Override
    public void guardarCursoCertificado(List<CursoCertificado> datos) {
        escribir("curso_certificado.json", datos);
    }

    @Override
    public List<CursoLibre> cargarCursosLibre() {
        Path archivo = Path.of("curso_libre.json");
        if(!Files.exists(archivo)){
            return new ArrayList<>();
        }
        try(Reader lector = Files.newBufferedReader(archivo,StandardCharsets.UTF_8)){
            CursoLibre[] leido = gson.fromJson(lector,CursoLibre[].class);
            if(leido == null){
                return new ArrayList<>();
            }
            return new ArrayList<>(Arrays.asList(leido));
        }catch (IOException  | JsonParseException e){
            throw new PersistenciaException("No se pudo leer el archivo : curso_certificado.json", e);
        }
    }
    @Override
    public void guardarCursoLibre(List<CursoLibre> datos) {
        escribir("curso_libre.json", datos);
    }
}
