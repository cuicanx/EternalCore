package com.eternalcode.core.feature.quitmessage.messages;

import com.eternalcode.core.feature.quitmessage.messages.ENQuitMessage;
import com.eternalcode.multification.notice.Notice;
import java.util.List;

public class ZHQuitMessage
extends ENQuitMessage {
    public ZHQuitMessage() {
        this.playerLeftServer = List.of(Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>{PLAYER} <color:#9d6eef>\u9000\u51fa\u4e86\u670d\u52a1\u5668\uff01"}), Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>{PLAYER} <color:#9d6eef>\u610f\u5916\u65ad\u5f00\u4e86\u8fde\u63a5\uff01"}), Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>{PLAYER} <color:#9d6eef>\u79bb\u5f00\u4e86\u670d\u52a1\u5668\uff01"}));
    }
}

