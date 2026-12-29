package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_MEMBER_LIMIT_REACHED)
public class RoomMemberLimitReached extends BaseClientException {
    public RoomMemberLimitReached() {
        super("Room member limit reached");
    }
}
