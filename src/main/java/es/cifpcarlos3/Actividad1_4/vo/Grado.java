package es.cifpcarlos3.Actividad1_4.vo;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Grado implements Serializable {
    private String codigo;
    private String nombre;
}
