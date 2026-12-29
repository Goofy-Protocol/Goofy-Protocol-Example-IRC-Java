package com.masl.goofy_irc_be.exception.client.priv;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.PRIV_NOT_FRIENDS, detailFields = {"handle"})
public class NotFriends extends BaseClientException {
    public NotFriends(String handle) {
        super("You are not friends with: " + handle, Map.of("handle", handle));
    }
}
