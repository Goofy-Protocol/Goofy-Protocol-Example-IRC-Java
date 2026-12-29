package com.masl.goofy_irc_be.exception.client.room;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;
import com.masl.goofy_irc_be.exception.client.AllClientErrorCodes;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllClientErrorCodes.ROOM_MEMBER_NOT_FOUND, detailFields = {"username"})
public class RoomMemberNotFound extends BaseClientException {
    public RoomMemberNotFound(String username) {
        super("Member not found: " + username, Map.of("username", username));
    }
}
