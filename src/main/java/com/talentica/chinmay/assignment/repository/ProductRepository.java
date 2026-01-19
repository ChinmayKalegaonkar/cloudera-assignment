package com.talentica.chinmay.assignment.repository;

import com.talentica.chinmay.assignment.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/*
*
* although we are using JpaRepository it is strictly not necessary
* we could have also used the CrudRepository
*
* but since JpaRepository extends all the other repositories we have more
* functionality included
*
* we also do not need to annotate with @Repository when extending a repository
* */
@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
}
