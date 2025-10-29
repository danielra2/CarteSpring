package mycode.cartespring.repository;

import mycode.cartespring.models.Carte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface CarteRepository extends JpaRepository<Carte,Long> {
    @Query("SELECT c from Carte c")
    List<Carte> getAllCarti();
    List<Carte> findByNumarPaginiGreaterThan(int numarPagini);
    boolean existsById(Long id);
    long count();
    Optional<Carte> findCarteByNumeCarteIs(String numeCarte);

    //metode cu operatori de comparatie
    List<Carte>findByNumarPaginiBetween(int val1,int val2);

    //metode cu like si containing
    List<Carte>findByNumeCarteContainingIgnoreCase(String text);
    List<Carte>findByNumeCarteStartingWith(String prefix);
    List<Carte>findByNumeCarteEndingWith(String sufix);
    Optional<Carte>findByNumeCarteLike(String pattern);

    //metode cu in si not in
   List<Carte>findByNumarPaginiIn(List<Integer>numariPagini);
   List<Carte>findByNumarPaginiNotIn(List<Integer>numarPagini);

   //metode cu sortare
    List<Carte>findAllByOrderByNumarPaginiAsc();

    //metode combinate

    //Gasim carti dupa nume si numar pagini

    List<Carte>findByNumeCarteAndNumarPagini(String numeCarte,int numarPagini);

    //Gasim carti dupa nume sau numar pagini
    List<Carte>findByNumeCarteOrNumarPagini(String numeCarte,int numarPagini);

    //metode cu exists si count

    boolean existsByNumeCarte(String nume);




}
