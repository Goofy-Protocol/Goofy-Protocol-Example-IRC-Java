package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_INVALID, detailFields = {"reason"})
public class RoomInvalid extends BaseClientException {
    public RoomInvalid(String reason) {
        super("Room DTO invalid: " + reason, Map.of("reason", reason));
    }
}
