package com.eternalcode.core.feature.chat.messages;

import com.eternalcode.core.feature.chat.messages.ENChatMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHChatMessages
extends ENChatMessages {
    public ZHChatMessages() {
        this.chatAlreadyDisabled = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u804a\u5929\u5df2\u7ecf\u88ab\u7981\u7528\uff01"});
        this.chatAlreadyEnabled = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u804a\u5929\u5df2\u7ecf\u88ab\u542f\u7528\uff01"});
        this.slowModeSet = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u6162\u901f\u6a21\u5f0f\u5df2\u8bbe\u4e3a {SLOWMODE}"});
        this.chatDisabledInfo = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u804a\u5929\u5f53\u524d\u5df2\u88ab\u7981\u7528\uff01"});
    }
}

