package com.masl.goofy_irc_be.auth;

import com.masl.goofy_protocol_commons.auth.BaseGoofyAuthUser;
import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter @Setter
public class GoofyAuthUser extends BaseGoofyAuthUser {
    private Boolean user;
    private Boolean admin;

    public GoofyAuthUser(String handle, Boolean isUser, Boolean isAdmin, SignedRequest signedRequest) {
        this.handle = handle;
        this.signedRequest = signedRequest;
        this.user = isUser;
        this.admin = isAdmin;
    }
}
