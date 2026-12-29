package com.masl.goofy_irc_be.crypto;

import com.masl.goofy_protocol_commons.crypto.SimpleBaseHandleHelper;
import com.masl.goofy_irc_be.entity.CachedKeyHandleEntry;
import com.masl.goofy_irc_be.entity.User;
import com.masl.goofy_irc_be.properties.GeneralProperties;
import com.masl.goofy_irc_be.repository.CachedKeyHandleRepository;
import com.masl.goofy_irc_be.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Component
public class HandleHelper extends SimpleBaseHandleHelper {
    private final CachedKeyHandleRepository cachedKeyHandleRepository;
    private final UserRepository userRepository;

    public HandleHelper(CachedKeyHandleRepository cachedKeyHandleRepository, UserRepository userRepository, GeneralProperties generalProperties) {
        super(generalProperties);
        this.cachedKeyHandleRepository = cachedKeyHandleRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Map<String, String> loadPersistedKeyToHandleMapCache() {
        // TODO: Add pruning of old entries if the table has exceeded a certain amount of entries

        return cachedKeyHandleRepository.findAll().stream()
                .collect(Collectors.toMap(
                        CachedKeyHandleEntry::getPubSplitKey,
                        CachedKeyHandleEntry::getHandle,
                        (_, b) -> b));
    }

    @Override
    public Map<String, String> loadUserKeyToHandleMap() {
        Map<String, String> resMap = new HashMap<>();

        resMap.putAll(userRepository.findAll().stream()
                .collect(Collectors.toMap(
                        User::getPubSplitKey,
                        User::getHandle,
                        (_, b) -> b)));

        return resMap;
    }

    @Override
    public boolean addPersistedKeyToHandleMapping(String pubSplitKey, String handle) {
        cachedKeyHandleRepository.save(new CachedKeyHandleEntry(pubSplitKey, handle, null, Instant.now()));
        return true;
    }

    @Override
    public String tryGetPubSplitKeyFromUser(String strippedHandle) {
        User maybeUser = userRepository.findByHandle(strippedHandle);
        if (maybeUser != null)
            return maybeUser.getPubSplitKey();

        return null;
    }

    @Override
    public String tryGetDomainFromCache(String handle) {
        CachedKeyHandleEntry entry = cachedKeyHandleRepository.findByHandle(handle);
        if (entry == null || entry.getHandleDomain() == null)
            return null;

        var domain = entry.getHandleDomain();
        log.debug("Found cached domain {} for handle {}", domain, handle);
        return domain;
    }
}
