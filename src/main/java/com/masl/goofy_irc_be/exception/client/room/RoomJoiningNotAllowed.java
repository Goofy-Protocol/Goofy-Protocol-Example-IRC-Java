package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_JOINING_NOT_ALLOWED)
public class RoomJoiningNotAllowed extends BaseClientException {
    public RoomJoiningNotAllowed() {
        super("Joining this room is not allowed");
    }
}
