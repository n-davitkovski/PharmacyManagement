package com.pharmacymanager;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface DistributerRepository extends CrudRepository<Distributer,Integer>{
    @Query(nativeQuery = true, value = "SELECT * FROM distributer WHERE id = :d_id")
    ArrayList<Distributer> findDistributerById(@Param("d_id")Integer dist_id);
}
