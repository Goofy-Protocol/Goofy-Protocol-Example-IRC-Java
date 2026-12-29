package com.masl.goofy_irc_be.exception.client.priv;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.PRIV_ALREADY_FRIENDS)
public class AlreadyFriends extends BaseClientException {
    public AlreadyFriends() {
        super("You are already friends with this user!");
    }
}
