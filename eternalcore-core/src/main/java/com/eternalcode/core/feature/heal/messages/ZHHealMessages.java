package com.eternalcode.core.feature.heal.messages;

import com.eternalcode.core.feature.heal.messages.ENHealMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHHealMessages
extends ENHealMessages {
    public ZHHealMessages() {
        this.healed = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u4f60\u5df2\u88ab\u6cbb\u6108\uff01"});
    }
}

