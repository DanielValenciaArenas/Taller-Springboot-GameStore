package co.edu.uniquindio.gamestore.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "desarrolladoras")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Desarrolladora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String sitioWeb;

    @OneToMany(mappedBy = "desarrolladora", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Videojuego> videojuegos;
}
