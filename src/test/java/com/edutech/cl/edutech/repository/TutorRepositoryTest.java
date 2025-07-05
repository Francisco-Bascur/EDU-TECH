package com.edutech.cl.edutech.repository;

import com.edutech.cl.edutech.model.Tutor;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;


import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
@Table(name =  "tutor")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@DataJpaTest

class TutorRepositoryTest {
    @Autowired
    TutorRepository tutorRepository;

    @BeforeEach
    void setUp() {
        Tutor tutor =
                Tutor.builder()
                        .nombre("francisco")
                        .apellido("alejandro")
                        .build();
    }

@Test
//.........
    public void findTutorByNombreIgnoreCaseFound(){
    Optional<Tutor> tutor =  tutorRepository.findTutorByNombreIgnoreCase("francisco");

}
}




