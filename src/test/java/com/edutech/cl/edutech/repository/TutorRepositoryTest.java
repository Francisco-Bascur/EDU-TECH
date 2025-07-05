package com.edutech.cl.edutech.repository;

import lombok.Data;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
class TutorRepositoryTest {

    @Autowired
    TutorRepository tutorRepository;

    @BeforeEach
    void setUp() {
    }
}