package com.ieu.ntp2proje.repository;

import com.ieu.ntp2proje.model.NotKaydi;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotRepository extends JpaRepository<NotKaydi, Long> {
}
