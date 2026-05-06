package es.iesclaradelrey.da2d1a.tiendajhdoasr.common.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "eventos_seguridad")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventoSeguridad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Fecha y hora del evento. */
    @Column(nullable = false)
    private LocalDateTime fechaHora;

    /** Nombre de usuario (email) implicado en el evento. */
    @Column(nullable = false, length = 200)
    private String username;

    /** Tipo de evento de seguridad. */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoEvento tipoEvento;

    public enum TipoEvento {
        LOGIN_OK,
        LOGIN_ERROR,
        LOGOUT
    }
}
