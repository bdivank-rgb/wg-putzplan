package com.divank.wgputzplan.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class PushSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="flatmate_id")
    private Flatmate flatmate;
    @Column(length=512,unique = true,nullable = false)
    private String endpoint;
    @Column(nullable = false)
    private String p256dh;
    @Column(nullable = false)
    private String auth;
    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Flatmate getFlatmate() {
        return flatmate;
    }

    public void setFlatmate(Flatmate flatmate) {
        this.flatmate = flatmate;
    }


    public String getP256dh() {
        return p256dh;
    }

    public void setP256dh(String p256dh) {
        this.p256dh = p256dh;
    }

    public String getAuth() {
        return auth;
    }

    public void setAuth(String auth) {
        this.auth = auth;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }
}
