package com.eternalcode.core.feature.gamemode.messages;

import com.eternalcode.core.feature.gamemode.messages.ENGameModeMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHGameModeMessages
extends ENGameModeMessages {
    public ZHGameModeMessages() {
        this.gamemodeTypeInvalid = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u65e0\u6548\u7684\u6e38\u620f\u6a21\u5f0f\u7c7b\u578b"});
    }
}

