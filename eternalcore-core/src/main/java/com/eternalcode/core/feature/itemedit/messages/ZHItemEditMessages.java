package com.eternalcode.core.feature.itemedit.messages;

import com.eternalcode.core.feature.itemedit.messages.ENItemEditMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHItemEditMessages
extends ENItemEditMessages {
    public ZHItemEditMessages() {
        this.itemClearNameMessage = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u7269\u54c1\u540d\u79f0\u5df2\u6e05\u9664\uff01"});
        this.itemClearLoreMessage = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u7269\u54c1\u63cf\u8ff0\u5df2\u6e05\u9664\uff01"});
    }
}

