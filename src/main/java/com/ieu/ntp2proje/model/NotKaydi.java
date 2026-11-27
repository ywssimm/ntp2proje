package com.ieu.ntp2proje.model;

import jakarta.persistence.*;

    @Entity
    @Table(name = "notlar")
    public class NotKaydi {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String baslik;
        private String icerik;

        public NotKaydi() {}

        public NotKaydi(String baslik, String icerik) {
            this.baslik = baslik;
            this.icerik = icerik;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getBaslik() { return baslik; }
        public void setBaslik(String baslik) { this.baslik = baslik; }
        public String getIcerik() { return icerik; }
        public void setIcerik(String icerik) { this.icerik = icerik; }
    }

