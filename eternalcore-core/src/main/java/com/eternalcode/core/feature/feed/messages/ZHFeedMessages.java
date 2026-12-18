package com.eternalcode.core.feature.feed.messages;

import com.eternalcode.core.feature.feed.messages.ENFeedMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHFeedMessages
extends ENFeedMessages {
    public ZHFeedMessages() {
        this.fed = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u4f60\u5df2\u88ab\u5582\u98df\uff01"});
    }
}

