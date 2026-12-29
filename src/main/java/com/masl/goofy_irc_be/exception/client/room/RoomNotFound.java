package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.ROOM_NOT_FOUND, detailFields = {"name"})
public class RoomNotFound extends BaseClientException {
    public RoomNotFound(String name) {
        super("Room not found: " + name, Map.of("name", name));
    }
}
