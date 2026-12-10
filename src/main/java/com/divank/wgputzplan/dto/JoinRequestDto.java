package com.divank.wgputzplan.dto;

import jakarta.validation.constraints.NotBlank;

public class JoinRequestDto {

    @NotBlank(message = "Name must not be blank")
    private String name;
    @NotBlank(message = "Invite code must not be blank")
    private String inviteCode;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }
}
