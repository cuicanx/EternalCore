package com.eternalcode.core.feature.fly.messages;

import com.eternalcode.core.feature.fly.messages.ENFlyMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHFlyMessages
extends ENFlyMessages {
    public ZHFlyMessages() {
        this.flyEnabled = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u98de\u884c\u6a21\u5f0f\u73b0\u5728\u4e3a {STATE}"});
        this.flyDisabled = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u98de\u884c\u6a21\u5f0f\u73b0\u5728\u4e3a {STATE}"});
    }
}

