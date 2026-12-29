package com.masl.goofy_irc_be.exception.client.priv;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.PRIV_FRIEND_REQUESTS_NOT_ALLOWED)
public class FriendRequestsNotAllowed extends BaseClientException {
    public FriendRequestsNotAllowed() {
        super("User does not allow friend requests (in general / for this handle)");
    }
}
