package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_INVALID_PASSWORD_HASH, detailFields = {"reason"})
public class RoomInvalidPasswordHash extends BaseClientException {
    public RoomInvalidPasswordHash(String reason) {
        super("Password invalid: " + reason, Map.of("reason", reason));
    }
}
