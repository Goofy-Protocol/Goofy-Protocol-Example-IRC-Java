package com.masl.goofy_irc_be.exception.client;

// 5_XXX_YYY
public class AllClientErrorCodes {
    public static final int ROOM_ALREADY_EXISTS = 5_003_001;
    public static final int ROOM_CREATION_LIMIT_REACHED = 5_003_002;
    public static final int ROOM_INVALID = 5_003_003;
    public static final int ROOM_NOT_FOUND = 5_003_004;
    public static final int ROOM_ACTION_NOT_ALLOWED = 5_003_005;
    public static final int ROOM_INVALID_PASSWORD_HASH = 5_003_006;
    public static final int ROOM_JOINING_NOT_ALLOWED = 5_003_007;
    public static final int ROOM_MEMBER_LIMIT_REACHED = 5_003_008;
    public static final int ROOM_MEMBER_NOT_FOUND = 5_003_009;
    public static final int ROOM_MEMBER_ALREADY_BANNED = 5_003_010;
    public static final int ROOM_MEMBER_NOT_BANNED = 5_003_011;
    public static final int ROOM_MEMBER_IS_BANNED = 5_003_012;

    public static final int PRIV_USER_NOT_FOUND = 5_004_001;
    public static final int PRIV_USER_FIDS_LOOKUP_FAILED = 5_004_002;
    public static final int PRIV_NOT_FRIENDS = 5_004_003;
    public static final int PRIV_FRIEND_REQUESTS_NOT_ALLOWED = 5_004_004;
    public static final int PRIV_FRIEND_REQUEST_ALREADY_SENT = 5_004_005;
    public static final int PRIV_ALREADY_FRIENDS = 5_004_006;
}
