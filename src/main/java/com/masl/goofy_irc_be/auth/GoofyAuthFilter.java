package com.masl.goofy_irc_be.auth;

import com.masl.goofy_irc_be.crypto.HandleHelper;
import com.masl.goofy_irc_be.crypto.IrcHandleCrypto;
import com.masl.goofy_irc_be.entity.CachedKeyHandleEntry;
import com.masl.goofy_irc_be.entity.User;
import com.masl.goofy_irc_be.repository.CachedKeyHandleRepository;
import com.masl.goofy_irc_be.repository.UserRepository;
import com.masl.goofy_protocol_commons.auth.BaseGoofyAuth;
import com.masl.goofy_protocol_commons.auth.BaseGoofyAuthFilter;
import com.masl.goofy_protocol_commons.exception.common.server.PublicKeyLookupFailed;
import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerExceptionResolver;

@Component
public class GoofyAuthFilter extends BaseGoofyAuthFilter {
    private final UserRepository userRepository;
    private final CachedKeyHandleRepository cachedKeyHandleRepository;
    private final HandleHelper handleHelper;

    public GoofyAuthFilter(IrcHandleCrypto handleCrypto, UserRepository userRepository, CachedKeyHandleRepository cachedKeyHandleRepository, Environment env,
                           @Value("${goofy.auth.max-request-bytes}") int maxRequestBytes,
                           @Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver, HandleHelper handleHelper) {
        super(handleCrypto, env, maxRequestBytes, resolver);
        this.userRepository = userRepository;
        this.cachedKeyHandleRepository = cachedKeyHandleRepository;
        this.handleHelper = handleHelper;
    }

    @Override
    public BaseGoofyAuth createGuestAuth() {
        return new GoofyAuth();
    }

    @Override
    public BaseGoofyAuth createAuthFromRequest(SignedRequest req, String strippedHandle) {
        User user = userRepository.findByHandle(req.handle());

        boolean isUser = user != null;
        boolean isAdmin = user != null && user.isAdmin();
        return new GoofyAuth(req, isUser, isAdmin);
    }

    @Override
    public void updateDomainOfCachedKeyEntry(String strippedHandle, String handleWithDomain) throws PublicKeyLookupFailed {
        CachedKeyHandleEntry entry = cachedKeyHandleRepository.findByHandle(strippedHandle);
        if (entry == null) // Should always have the entry
            throw new PublicKeyLookupFailed(strippedHandle);

        // Update Entry
        var res = handleHelper.attemptLookup(handleWithDomain);
        if (res == null)
            throw new PublicKeyLookupFailed(strippedHandle);
        if (res.getHandleDomain() != null)
            entry.setHandleDomain(res.getHandleDomain());
        cachedKeyHandleRepository.save(entry);
    }
}
