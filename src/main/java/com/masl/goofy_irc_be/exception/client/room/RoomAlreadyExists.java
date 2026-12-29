package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_ALREADY_EXISTS, detailFields = {"name"})
public class RoomAlreadyExists extends BaseClientException {
    public RoomAlreadyExists(String name) {
        super("Room already exists: " + name, Map.of("name", name));
    }
}
