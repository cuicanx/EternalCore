package com.eternalcode.core.feature.joinmessage.messages;

import com.eternalcode.core.feature.joinmessage.messages.ENJoinMessage;
import com.eternalcode.core.libs.com.eternalcode.multification.bukkit.notice.BukkitNotice;
import java.util.List;
import org.bukkit.Sound;

public class ZHJoinMessage
extends ENJoinMessage {
    public ZHJoinMessage() {
        this.playerJoinedServer = List.of(((BukkitNotice.Builder)BukkitNotice.builder().actionBar("<color:#9d6eef>\u25ba {PLAYER} <white>\u52a0\u5165\u4e86\u670d\u52a1\u5668\uff01")).sound(Sound.BLOCK_NOTE_BLOCK_PLING, 1.8f, 1.0f).build(), ((BukkitNotice.Builder)BukkitNotice.builder().actionBar("<color:#9d6eef>\u25ba <white>\u6b22\u8fce <color:#9d6eef>{PLAYER} <white>\u6765\u5230\u670d\u52a1\u5668\uff01")).sound(Sound.BLOCK_NOTE_BLOCK_PLING, 1.8f, 1.0f).build());
        this.playerJoinedServerFirstTime = List.of(((BukkitNotice.Builder)BukkitNotice.builder().actionBar("<color:#9d6eef>\u25ba {PLAYER} <white>\u7b2c\u4e00\u6b21\u52a0\u5165\u670d\u52a1\u5668\uff01")).sound(Sound.BLOCK_NOTE_BLOCK_PLING, 1.8f, 1.0f).build(), ((BukkitNotice.Builder)BukkitNotice.builder().actionBar("<color:#9d6eef>\u25ba {PLAYER} <white>\u7b2c\u4e00\u6b21\u6765\u5230\u6211\u4eec\u670d\u52a1\u5668\uff01")).sound(Sound.BLOCK_NOTE_BLOCK_PLING, 1.8f, 1.0f).build());
    }
}

