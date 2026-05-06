package es.iesclaradelrey.da2d1a.tiendajhdoasr.common.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rol {

    /** Identificador del rol, p.ej. "USER" o "ADMIN". Máximo 6 caracteres. */
    @Id
    @Column(length = 6)
    private String id;

    @Column(length = 100, nullable = false)
    private String descripcion;
}
