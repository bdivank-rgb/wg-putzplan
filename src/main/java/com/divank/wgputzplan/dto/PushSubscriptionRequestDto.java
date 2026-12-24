package com.divank.wgputzplan.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PushSubscriptionRequestDto {


    @NotNull
    private Long flatmateId;
    @NotBlank
    private String endpoint;
    @Valid
    @NotNull
    private Keys keys;

    public Long getFlatmateId() {
        return flatmateId;
    }

    public void setFlatmateId(Long flatmateId) {
        this.flatmateId = flatmateId;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public Keys getKeys() {
        return keys;
    }

    public void setKeys(Keys keys) {
        this.keys = keys;
    }

    public static class Keys{
        @NotBlank
        private String p256dh;
        @NotBlank
        private String auth;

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
    }
}
