package es.cifpcarlos3.Actividad1_4.vo;

import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor

public class FamiliaProfesional implements Serializable {
    private String codigo;
    private String nombre;
}
