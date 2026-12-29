package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllClientErrorCodes.ROOM_MEMBER_ALREADY_BANNED, detailFields = {"username"})
public class RoomMemberAlreadyBanned extends BaseClientException {
    public RoomMemberAlreadyBanned(String username) {
        super("Member already banned: " + username, Map.of("username", username));
    }
}
