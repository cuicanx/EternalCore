package com.eternalcode.core.feature.godmode.messages;

import com.eternalcode.core.feature.godmode.messages.ENGodModeMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHGodModeMessages
extends ENGodModeMessages {
    public ZHGodModeMessages() {
        this.godModeEnabled = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u65e0\u654c\u6a21\u5f0f\u73b0\u5728\u4e3a {STATE}"});
        this.godModeDisabled = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u65e0\u654c\u6a21\u5f0f\u73b0\u5728\u4e3a {STATE}"});
    }
}

