package com.ieu.ntp2proje.service;

import com.ieu.ntp2proje.model.NotKaydi;
import com.ieu.ntp2proje.repository.NotRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotService {

    private final NotRepository notRepository;

    public NotService(NotRepository notRepository) {
        this.notRepository = notRepository;
    }

    public NotKaydi kaydet(NotKaydi notKaydi) {
        return notRepository.save(notKaydi);
    }

    public List<NotKaydi> hepsiniGetir() {
        return notRepository.findAll();
    }
}
