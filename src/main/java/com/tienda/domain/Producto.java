package com.tienda.domain;
 
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;
 
@Data
@Entity
@Table(name="producto")
public class Producto implements Serializable{
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_producto")
    private Integer idProducto;
   
    
    @Column(unique=true, nullable=false, length=50)
    @NotNull
    @Size(max=50)
    private String descripcion;
    private String detalle;
    
    @Column(precision = 12, scale=2)
    @NotNull(message="El precio no puede estar vacio")
    @DecimalMin(value="0.01", inclusive=true, message="El preciodebe de ser igual o superior a 0")
    private BigDecimal precio;

    @NotNull(message="Las existencias tienen que estar definidas")
    @Min(value= 0, message="la existencia debe ser igual o superior a 0")
    private Integer existencias;
    
    @Column(length=1024)
    @Size(max=1024)
    private String rutaImagen;
    private boolean activo;
    
   
    @ManyToOne
    @JoinColumn(name="id_categoria")
    private Categoria categoria;
}


