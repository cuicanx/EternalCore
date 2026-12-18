package com.eternalcode.core.feature.adminchat.messages;

import com.eternalcode.core.feature.adminchat.messages.ENAdminChatMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHAdminChatMessages
extends ENAdminChatMessages {
    public ZHAdminChatMessages() {
        this.enabled = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u5df2\u542f\u7528\u7ba1\u7406\u804a\u5929\uff01"});
        this.disabled = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u5df2\u7981\u7528\u7ba1\u7406\u804a\u5929\uff01"});
        this.enabledReminder = Notice.actionbar((String)"<color:#9d6eef>\u7ba1\u7406\u804a\u5929\u9891\u9053\u5df2\u542f\u7528\uff01");
    }
}

