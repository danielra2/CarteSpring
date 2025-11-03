package mycode.cartespring;

import jakarta.persistence.criteria.CriteriaBuilder;
import mycode.cartespring.models.Carte;
import mycode.cartespring.repository.CarteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@SpringBootApplication
public class CarteSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarteSpringApplication.class, args);
    }

    @Bean
    CommandLineRunner show(CarteRepository carteRepository) {
        return args -> {
            System.out.println("==========");
            List<Carte> carteList = carteRepository.getAllCarti();
            carteList.stream().forEach(System.out::println);


            Optional<Carte> carte = carteRepository.findCarteByNumeCarteIs("Marțianul");
            if (carte.isPresent()) {
                Carte carte1 = carte.get();
            } else {
                System.out.println("Cartea nu exista");
            }


            int pragPagini = 400;
            System.out.println("Cautare Carti cu peste " + pragPagini + "pagini");
            List<Carte> cartiLungi = carteRepository.findByNumarPaginiGreaterThan(pragPagini);
            if (!cartiLungi.isEmpty()) {
                System.out.println("S-au gasit " + cartiLungi.size() + " carti mai lungi de " + pragPagini + " pagini:");
                cartiLungi.stream().forEach(System.out::println);
            } else {
                System.out.println("Nu s-a gasit nicio carte cu mai mult de " + pragPagini + " pagini.");
            }


            Long idDeVerificatExistent = 1L;
            boolean existaCarte1 = carteRepository.existsById(idDeVerificatExistent);
            if (existaCarte1) {
                System.out.println("Cartea cu ID-ul " + idDeVerificatExistent + " EXISTA.");
            } else {
                System.out.println("Cartea cu ID-ul " + idDeVerificatExistent + " NU EXISTA.");
            }


            long total = carteRepository.count();
            System.out.println("Numarul total de carti este: " + total);


            List<Carte> carteList1 = carteRepository.findByNumarPaginiBetween(100, 200);
            System.out.println("Cartile cu numarul de pagini intre 100 si 200 sunt");
            carteList1.stream().forEach(System.out::println);

            String text = "war";
            List<Carte> carteList2 = carteRepository.findByNumeCarteContainingIgnoreCase(text);
            System.out.println("Cartile care contin " + text);
            carteList2.stream().forEach(System.out::println);


            String prefix = "Cei";
            List<Carte> carteList3 = carteRepository.findByNumeCarteStartingWith(prefix);
            System.out.println("Cartile care incep cu " + prefix);
            carteList3.stream().forEach(System.out::println);


            String sufix = "copilarie";
            List<Carte> carteList4 = carteRepository.findByNumeCarteEndingWith(sufix);
            System.out.println("Cartile care se termina cu :" + sufix);
            carteList4.stream().forEach(System.out::println);


            String pattern = "Cei";
            Optional<Carte> carteOptional = carteRepository.findByNumeCarteLike(pattern);
            if (carteOptional.isPresent()) {
                carteOptional.stream().forEach(System.out::println);
            } else {
                System.out.println("Nu exista nicio carte de acest fel");
            }


            List<Integer> numarPagini = new ArrayList<>();
            numarPagini.add(432);
            numarPagini.add(328);
            numarPagini.add(180);

            List<Carte> carteList10 = carteRepository.findByNumarPaginiIn(numarPagini);

            System.out.println("==================Cartile");
            carteList10.stream().forEach(System.out::println);


            List<Integer> numarPagini2 = new ArrayList<>();
            numarPagini2.add(4);
            numarPagini2.add(528);
            numarPagini2.add(180);


            List<Carte> carteList5 = carteRepository.findByNumarPaginiNotIn(numarPagini2);
            System.out.println("CARTILE BUNE:");
            carteList5.stream().forEach(System.out::println);


            //sortare crescatoare dupa nr de pagini

            List<Carte> carteList6 = carteRepository.findAllByOrderByNumarPaginiAsc();
            carteList6.stream().forEach(System.out::println);

            //cautare carte dupa nr pagini si titlu

            String numeCarte = "Marele Gatsby";
            int nr = 180;

            List<Carte> carteList7 = carteRepository.findByNumeCarteAndNumarPagini(numeCarte, nr);
            System.out.println("CARTEA");
            carteList7.stream().forEach(System.out::println);


            String numeCarte1 = "Marele Gatsby";
            int nr1 = 456;
            List<Carte> carteList8 = carteRepository.findByNumeCarteOrNumarPagini(numeCarte1, nr1);
            carteList8.stream().forEach(System.out::println);

            String numeCarte5 = "Ferma animalelor";
            Boolean exista = carteRepository.existsByNumeCarte(numeCarte5);

            if (exista) {
                System.out.println("Cartea " + numeCarte5 + " exista");

            } else {
                System.out.println("Cartea nu exista");
            }

            String numeCarte11 = "Ion";
            int numarPagini11 = 456;

            Boolean exista1 = carteRepository.existsByNumeCarteAndNumarPagini(numeCarte11, numarPagini11);
            if (exista1) {
                System.out.println("Cartea " + numeCarte11 + " exista");
            } else {
                System.out.println("Cartea nu exista");
            }
            List<Carte> carteList9 = carteRepository.findAllByNumeCarte("Ion");
            carteList9.stream().forEach(System.out::println);


            System.out.println("\n1. Cea mai groasa carte ");
            Optional<Carte> ceaMaiGroasa = carteRepository.findFirstByOrderByNumarPaginiDesc();
            ceaMaiGroasa.ifPresentOrElse(System.out::println, () -> System.out.println("Nu s-a gasit."));

            System.out.println("\n2. Top 3 carți cele mai subțiri (findTop3ByOrderByNumarPaginiAsc):");
            List<Carte> top3Subtiri = carteRepository.findTop3ByOrderByNumarPaginiAsc();
            top3Subtiri.stream().forEach(System.out::println);

            String numeCautat = "Ion";
            System.out.println("\n3. Top 5 carți cu numele '" + numeCautat + "', sortate:");
            List<Carte> top5DupaNume = carteRepository.findTop5ByNumeCarteOrderByNumarPaginiAsc(numeCautat);
            top5DupaNume.stream().forEach(System.out::println);

            System.out.println("\n4. Titluri distincte");
            List<String> titluriDistincte = carteRepository.findDistinctNumeCarte();
            titluriDistincte.stream().forEach(System.out::println);

            // METODE CU DELETE

            System.out.println("\n5. Șterge carți după nume:");
            carteRepository.deleteByNumeCarte("Ferma animalelor");
            System.out.println("Carți ramase după ștergere:");
            carteRepository.findAll().forEach(System.out::println);

            int paginiDeSters = 190;
            System.out.println("\n6. Șterge carți cu < " +paginiDeSters + " pagini ");
            carteRepository.deleteByNumarPaginiLessThan(paginiDeSters);
            System.out.println("Cărți rămase după ștergere:");
            carteRepository.findAll().forEach(System.out::println);

            String numeDeStersSiNumarat = "Baltagul";
            System.out.println("\n7. Șterge și numără cărți după nume: '" + numeDeStersSiNumarat );
            long numarSters = carteRepository.deleteByNumeCarte(numeDeStersSiNumarat);
            System.out.println("Înregistrări șterse: " + numarSters);
            System.out.println("Cărți rămase în final:");
            carteRepository.findAll().forEach(System.out::println);


            System.out.println("\n8. Carti lungi si ISBN specific:");
            List<Carte> cartiLungi2 = carteRepository.findLongAndSpecificIsbnBooks(300, "ISBN-1");
            cartiLungi2.stream().forEach(System.out::println);

            System.out.println("\n9. Cea mai groasa carte ");
            List<Carte> longestBooks = carteRepository.findLongestBooks();
            longestBooks.stream().forEach(System.out::println);

            System.out.println("\n11. Cautare Complexa: Ion 400 500 pagini:");
            List<Carte> cautare = carteRepository.searchBooks("Ion", 400, 500);
            cautare.stream().forEach(System.out::println);

            System.out.println("\n12. Update pagini 'Marele Gatsby' +50:");
            carteRepository.increasePagesByBookTitle("Marele Gatsby", 50);

            System.out.println("\n13. Carti cu pagini peste medie:");
            List<Carte> pesteMedie = carteRepository.findBooksAboveAveragePages();
            pesteMedie.stream().forEach(System.out::println);


        };



        };
    }

