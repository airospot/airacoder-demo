package com.airospot.istanbulkart.repository;

import com.airospot.istanbulkart.model.IstanbulkartCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IstanbulkartCardRepository extends JpaRepository<IstanbulkartCard, Long> {
    IstanbulkartCard findByCardNumber(String cardNumber);
}
