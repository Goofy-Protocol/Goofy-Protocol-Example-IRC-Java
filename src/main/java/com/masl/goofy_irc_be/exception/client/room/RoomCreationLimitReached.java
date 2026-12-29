package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_CREATION_LIMIT_REACHED)
public class RoomCreationLimitReached extends BaseClientException {
    public RoomCreationLimitReached() {
        super("Room creation limit reached");
    }
}
