package ni.edu.uam.modelos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString

public class Producto {
    private Long id;
    private String nombre;
    private String descripcion;
    private double precioCompra;
    private double precioVenta;
    private int contidad;
}
