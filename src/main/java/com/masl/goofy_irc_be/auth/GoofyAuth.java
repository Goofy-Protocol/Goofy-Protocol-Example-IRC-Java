package com.masl.goofy_irc_be.auth;

import com.masl.goofy_protocol_commons.auth.BaseGoofyAuth;
import com.masl.goofy_protocol_commons.auth.BaseGoofyAuthUser;
import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;
import com.masl.goofy_irc_be.config.ROLES;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.ArrayList;

public class GoofyAuth extends BaseGoofyAuth {
    private final boolean isAdmin;
    private final boolean isUser;

    public GoofyAuth() {
        super();
        isAdmin = false;
        isUser = false;
        isAuthenticated = false;
    }

    public GoofyAuth(SignedRequest signedRequest, boolean isUser, boolean isAdmin) {
        this.isUser = isUser;
        this.isAdmin = isAdmin;

        var authorities = new ArrayList<GrantedAuthority>();
        authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.OUTSIDE_ENTITY));
        if (isUser)
            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.REGISTERED_USER));
        if (isAdmin)
            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.ADMIN));

        super(signedRequest, authorities);
    }

    @Override
    public BaseGoofyAuthUser createAuthUser() {
        return new GoofyAuthUser(signedRequest.handle(), isUser, isAdmin, signedRequest);
    }
}