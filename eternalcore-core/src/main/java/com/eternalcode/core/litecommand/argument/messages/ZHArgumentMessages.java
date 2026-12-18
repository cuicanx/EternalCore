package com.eternalcode.core.litecommand.argument.messages;

import com.eternalcode.multification.notice.Notice;
import com.eternalcode.core.litecommand.argument.messages.ENArgumentMessages;

public class ZHArgumentMessages
extends ENArgumentMessages {
    public ZHArgumentMessages() {
        this.permissionMessage = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u4f60\u6ca1\u6709\u6743\u9650\u6267\u884c\u6b64\u547d\u4ee4\uff01 <red>({PERMISSIONS})"});
        this.missingPlayerName = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u4f60\u5fc5\u987b\u63d0\u4f9b\u4e00\u4e2a\u73a9\u5bb6\u540d\u79f0\uff01"});
        this.offlinePlayer = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u8be5\u73a9\u5bb6\u5f53\u524d\u4e0d\u5728\u7ebf\uff01"});
        this.onlyPlayer = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u8be5\u547d\u4ee4\u53ea\u80fd\u7531\u73a9\u5bb6\u6267\u884c\uff01"});
        this.numberBiggerThanZero = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u6570\u5b57\u5fc5\u987b\u5927\u4e8e 0\uff01"});
        this.numberBiggerThanOrEqualZero = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u6570\u5b57\u5fc5\u987b\u5927\u4e8e\u6216\u7b49\u4e8e 0\uff01"});
        this.stackNumberIncorrect = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u6570\u5b57\u4e0d\u6b63\u786e\uff01"});
        this.noItem = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u4f60\u9700\u8981\u7269\u54c1\u624d\u80fd\u4f7f\u7528\u6b64\u547d\u4ee4\uff01"});
        this.noMaterial = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u8be5\u7269\u54c1\u4e0d\u5b58\u5728"});
        this.noArgument = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u8be5\u53c2\u6570\u4e0d\u5b58\u5728"});
        this.incorrectLocation = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u4f4d\u7f6e\u683c\u5f0f\u4e0d\u6b63\u786e\uff01 <red>({LOCATION})"});
        this.missingPlayer = Notice.chat((String[])new String[]{"<red>\u2718 <dark_red>\u627e\u4e0d\u5230\u73a9\u5bb6\uff01"});
    }
}

