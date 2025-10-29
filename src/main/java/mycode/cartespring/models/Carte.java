package mycode.cartespring.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name="carti")
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Carte {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column(nullable = false,length=255)
    private String numeCarte;

    @Column(nullable = false)
    private int numarPagini;

    @Column(nullable = false,length = 255)
    private String isbn;

    @Override
    public String toString() {
        return "TITLU "+numeCarte+ " numar pagini: "+numarPagini;
    }
}
