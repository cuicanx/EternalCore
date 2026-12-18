package com.eternalcode.core.feature.enchant.messages;

import com.eternalcode.core.feature.enchant.messages.ENEnchantMessages;
import com.eternalcode.multification.notice.Notice;

public class ZHEnchantMessages
extends ENEnchantMessages {
    public ZHEnchantMessages() {
        this.enchantedItem = Notice.chat((String[])new String[]{"<color:#9d6eef>\u25ba <white>\u624b\u4e2d\u7269\u54c1\u5df2\u9644\u9b54\uff01"});
        this.enchantmentNotFound = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u63d0\u4f9b\u7684\u9644\u9b54\u65e0\u6548\uff01"});
        this.enchantmentLevelUnsupported = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u4e0d\u652f\u6301\u8be5\u9644\u9b54\u7b49\u7ea7\uff01"});
    }
}

