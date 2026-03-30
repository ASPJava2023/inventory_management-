package com.mxPertz.reopsitory;

import com.mxPertz.entity.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Long> {

}
