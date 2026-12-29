package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_ACTION_NOT_ALLOWED, description = "The attempted action is not allowed. <br>This can include things like banning yourself, leaving a room you own, etc.")
public class RoomActionNotAllowed extends BaseClientException {
    public RoomActionNotAllowed() {
        super("Attempted Action is not allowed");
    }
}
