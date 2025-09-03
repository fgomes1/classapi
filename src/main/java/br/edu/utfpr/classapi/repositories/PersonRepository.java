package br.edu.utfpr.classapi.repositories;
import java.util.UUID;
import br.edu.utfpr.classapi.models.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, UUID> {

}
