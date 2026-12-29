package com.masl.goofy_irc_be.exception.client.priv;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.PRIV_USER_FIDS_LOOKUP_FAILED, detailFields = {"handle"})
public class UserFidsLookupFailed extends BaseClientException {
    public UserFidsLookupFailed(String handle) {
        super("FIDS Lookup failed for: " + handle, Map.of("handle", handle));
    }
}
