package com.mioestore.truelayer_test.integration;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface TestRepository extends JpaRepository<Holdings, Long> {

}
