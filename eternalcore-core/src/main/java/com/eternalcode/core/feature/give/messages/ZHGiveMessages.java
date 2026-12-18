package com.eternalcode.core.feature.give.messages;

import com.eternalcode.core.feature.give.messages.ENGiveMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHGiveMessages
extends ENGiveMessages {
    public ZHGiveMessages() {
        this.noSpace = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u80cc\u5305\u7a7a\u95f4\u4e0d\u8db3\uff01"});
        this.itemNotFound = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u65e0\u6548\u7684\u53ef\u83b7\u53d6\u7269\u54c1\uff01"});
    }
}

