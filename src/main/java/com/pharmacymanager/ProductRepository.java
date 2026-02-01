package com.pharmacymanager;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
    ArrayList<Product> findByPriceGreaterThan(Integer price);

    ArrayList<Product> findByPriceLessThan(Integer price);

    @Query(nativeQuery = true,value = "SELECT * FROM products where manufacturerId = :m_id")
    ArrayList<Product> findProductsByManufacturerId(@Param("m_id") Integer manufacturer_id);

//    Product findById(Integer id);

    @Query(nativeQuery = true, value = "SELECT * FROM products where distributerId = :d_id")
    ArrayList<Product> findProductByDistributerId(@Param("d_id") Integer distributer_id);
}
