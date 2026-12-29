package com.masl.goofy_irc_be.exception.client.priv;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.PRIV_USER_NOT_FOUND, detailFields = {"handle"})
public class UserNotFound extends BaseClientException {
    public UserNotFound(String handle) {
        super("User with handle not found: " + handle, Map.of("handle", handle));
    }
}
