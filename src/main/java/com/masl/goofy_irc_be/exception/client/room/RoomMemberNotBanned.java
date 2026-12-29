package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_MEMBER_NOT_BANNED, detailFields = {"username"})
public class RoomMemberNotBanned extends BaseClientException {
    public RoomMemberNotBanned(String username) {
        super("Member not banned: " + username, Map.of("username", username));
    }
}
