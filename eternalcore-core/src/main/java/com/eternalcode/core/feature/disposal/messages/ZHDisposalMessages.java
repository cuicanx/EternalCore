package com.eternalcode.core.feature.disposal.messages;

import com.eternalcode.core.feature.disposal.messages.ENDisposalMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHDisposalMessages
extends ENDisposalMessages {
    public ZHDisposalMessages() {
        this.disposalOpened = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u5df2\u6253\u5f00\u5783\u573e\u6876\uff01"});
        this.disposalOpenedForTargetPlayer = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u5df2\u4e3a {PLAYER} \u6253\u5f00\u5783\u573e\u6876\uff01"});
    }
}

