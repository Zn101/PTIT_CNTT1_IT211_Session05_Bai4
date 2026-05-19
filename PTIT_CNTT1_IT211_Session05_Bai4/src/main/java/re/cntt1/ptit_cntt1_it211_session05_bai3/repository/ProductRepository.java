package re.cntt1.ptit_cntt1_it211_session05_bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.cntt1.ptit_cntt1_it211_session05_bai3.model.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
