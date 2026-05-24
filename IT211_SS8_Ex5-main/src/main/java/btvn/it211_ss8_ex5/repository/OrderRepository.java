package btvn.it211_ss8_ex5.repository;

import btvn.it211_ss8_ex5.entity.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<StockOrder, Long> {
}