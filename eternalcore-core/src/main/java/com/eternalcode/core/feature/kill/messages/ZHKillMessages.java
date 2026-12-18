package com.eternalcode.core.feature.kill.messages;

import com.eternalcode.core.feature.kill.messages.ENKillMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHKillMessages
extends ENKillMessages {
    public ZHKillMessages() {
        this.killedYourself = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u4f60\u5df2\u88ab\u6740\u6b7b\uff01"});
        this.killedByAdmin = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u4f60\u88ab\u7ba1\u7406\u5458\u6740\u6b7b\u4e86\uff01"});
    }
}

