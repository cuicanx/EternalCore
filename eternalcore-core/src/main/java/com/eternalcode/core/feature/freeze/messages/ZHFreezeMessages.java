package com.eternalcode.core.feature.freeze.messages;

import com.eternalcode.core.feature.freeze.messages.ENFreezeMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHFreezeMessages
extends ENFreezeMessages {
    public ZHFreezeMessages() {
        this.unfrozenSelf = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u4f60\u5df2\u89e3\u9664\u51bb\u7ed3\uff01</white>"});
        this.selfNotFrozen = Notice.chat((String[])new String[]{"<red>\u25ba <dark_red>\u4f60\u6ca1\u6709\u88ab\u51bb\u7ed3\uff01</dark_red>"});
    }
}

