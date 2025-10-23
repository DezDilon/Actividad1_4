package es.cifpcarlos3.Actividad1_4.vo;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor

public class Ciclo implements Serializable {
    private String codigo;
    private String nombre;
    private String horas;
    private String codigoFamilia;
    private String codigoGrado;
}
