package com.eternalcode.core.feature.mobignore.messages;

import com.eternalcode.multification.notice.Notice;
import eu.okaeri.configs.OkaeriConfig;
import eu.okaeri.configs.annotation.Comment;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
public class ZHMobIgnoreMessages extends OkaeriConfig implements MobIgnoreMessages {
    Notice mobIgnore = Notice.chat("<color:#9d6eef>► <white>怪物将不再攻击你！");
    Notice noMobIgnore = Notice.chat("<color:#9d6eef>► <white>怪物将重新攻击你！");

    @Comment({ " ", "# 占位符: {PLAYER} - 目标玩家名" })
    Notice mobIgnoreTarget = Notice.chat("<color:#9d6eef>► <white>怪物将忽略 <green>{PLAYER}<white> - 保护已开启！");
    Notice noMobIgnoreTarget = Notice.chat("<color:#9d6eef>► <white>怪物将攻击 <green>{PLAYER}<white> - 保护已关闭！");

}
