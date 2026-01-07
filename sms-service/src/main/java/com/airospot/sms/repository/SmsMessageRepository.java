package com.airospot.sms.repository;

import com.airospot.sms.model.SmsMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmsMessageRepository extends JpaRepository<SmsMessage, Long> {
    // Bilinçli olarak idempotency check metodu eksik
}
