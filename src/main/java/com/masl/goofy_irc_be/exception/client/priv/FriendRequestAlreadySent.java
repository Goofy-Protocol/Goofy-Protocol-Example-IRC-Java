package com.masl.goofy_irc_be.exception.client.priv;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.PRIV_FRIEND_REQUEST_ALREADY_SENT)
public class FriendRequestAlreadySent extends BaseClientException {
    public FriendRequestAlreadySent() {
        super("You already sent a friend request to this user!");
    }
}
