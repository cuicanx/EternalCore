package com.eternalcode.core.feature.home.messages;

import com.eternalcode.core.feature.home.messages.ENHomeMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHHomeMessages
extends ENHomeMessages {
    public ZHHomeMessages() {
        this.homeListEntryFormat = "<hover:show_text:'<gray>\u70b9\u51fb\u4f20\u9001'><click:run_command:'/home {HOME}'>{HOME}</click></hover>";
        this.noHomesOwned = Notice.chat((String[])new String[]{"<dark_red>\u2718 <red>\u4f60\u6ca1\u6709\u4efb\u4f55\u5bb6\u3002"});
        this.noHomesOwnedPlaceholder = "\u4f60\u6ca1\u6709\u4efb\u4f55\u5bb6\u3002";
        this.homeListEntryFormatAsAdmin = "<hover:show_text:'<gray>\u70b9\u51fb\u4f20\u9001'><click:run_command:'/homeadmin home {PLAYER} {HOME}'>{HOME}</click></hover>";
    }
}

