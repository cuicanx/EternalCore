package com.eternalcode.core.feature.butcher.messages;

import com.eternalcode.core.feature.butcher.messages.ENButcherMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHButcherMessages
extends ENButcherMessages {
    public ZHButcherMessages() {
        this.invalidChunkNumber = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u533a\u5757\u6570\u91cf\u4e0d\u6b63\u786e\uff01"});
    }
}

