package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_MEMBER_IS_BANNED)
public class RoomMemberIsBanned extends BaseClientException {
    public RoomMemberIsBanned() {
        super("You cannot join this room because you have been banned");
    }
}
