package mycode.cartespring.repository;

import jakarta.transaction.Transactional;
import mycode.cartespring.models.Carte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    boolean existsByNumeCarteAndNumarPagini(String nume,int numar);
    List<Carte>findAllByNumeCarte(String nume);

    // ========== METODE CU DELETE ==========

    // Șterge carți dupa nume
    // Șterge carți cu numar de pagini mai mic decat
    @Transactional
    void deleteByNumarPaginiLessThan(int numarPagini);

    // Șterge carți dupa nume și returneaza numărul de anregistrari sterse
    @Transactional
    long deleteByNumeCarte(String numeCarte);

    // ========== METODE CU FIRST/TOP/DISTINCT ==========

    // Gasește prima carte după numar de pagini descrescator
    Optional<Carte> findFirstByOrderByNumarPaginiDesc();

    // Gasește primele 3 carți cele mai subtiri
    List<Carte> findTop3ByOrderByNumarPaginiAsc();

    // Gasește primele 5 carți după un anumit nume, sortate după numarul de pagini
    List<Carte> findTop5ByNumeCarteOrderByNumarPaginiAsc(String numeCarte);

    // Gasește titluri distincte de carți
    @Query("SELECT DISTINCT c.numeCarte FROM Carte c")
    List<String> findDistinctNumeCarte();

    //  QUERY-URI PERSONALIZATE CU QURRY

    // Query JPQL: Carti cu nr pagini si isbn specific
    @Query("SELECT c FROM Carte c WHERE c.numarPagini > :pagini AND c.isbn LIKE CONCAT(:isbnPrefix, '%')")
    List<Carte> findLongAndSpecificIsbnBooks(@Param("pagini") int pagini, @Param("isbnPrefix") String isbnPrefix);

    // Query nativ SQL: Gaseste cartile cu cel mai mare numar de pagini
    @Query(value = "SELECT * FROM carti WHERE numar_pagini = (SELECT MAX(numar_pagini) FROM carti)", nativeQuery = true)
    List<Carte> findLongestBooks();



    // Query cautare complexa:filtrare dupa nume si interval de pagini
    @Query("SELECT c FROM Carte c WHERE " +
            "(:numeCarte IS NULL OR LOWER(c.numeCarte) LIKE LOWER(CONCAT('%', :numeCarte, '%'))) AND " +
            "(:paginiMin IS NULL OR c.numarPagini >= :paginiMin) AND " +
            "(:paginiMax IS NULL OR c.numarPagini <= :paginiMax)")
    List<Carte> searchBooks(@Param("numeCarte") String numeCarte,
                            @Param("paginiMin") Integer paginiMin,
                            @Param("paginiMax") Integer paginiMax);

    // Query UPDATE DML :Mareste numarul de pagini pentru un titlu
    @Modifying
    @Transactional
    @Query("UPDATE Carte c SET c.numarPagini = c.numarPagini + :increase WHERE c.numeCarte = :numeCarte")
    void increasePagesByBookTitle(@Param("numeCarte") String numeCarte, @Param("increase") int increase);

    // Query Subselect: Carti cu numar de pagini peste media generala
    @Query("SELECT c FROM Carte c WHERE c.numarPagini > (SELECT AVG(c2.numarPagini) FROM Carte c2)")
    List<Carte> findBooksAboveAveragePages();








}
