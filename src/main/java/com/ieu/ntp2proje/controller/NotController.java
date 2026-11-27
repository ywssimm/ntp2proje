package com.ieu.ntp2proje.controller;

import com.ieu.ntp2proje.model.NotKaydi;
import com.ieu.ntp2proje.service.NotService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notlar")
public class NotController {

    private final NotService notService;

    public NotController(NotService notService) {
        this.notService = notService;
    }

    @GetMapping
    public List<NotKaydi> listele() {
        return notService.hepsiniGetir();
    }

    @PostMapping
    public NotKaydi ekle(@RequestBody NotKaydi notKaydi) {
        return notService.kaydet(notKaydi);
    }
}
