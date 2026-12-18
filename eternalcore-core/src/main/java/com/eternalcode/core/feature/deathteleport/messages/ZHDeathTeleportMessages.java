package com.eternalcode.core.feature.deathteleport.messages;

import com.eternalcode.multification.notice.Notice;
import eu.okaeri.configs.OkaeriConfig;
import eu.okaeri.configs.annotation.Comment;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
public class ZHDeathTeleportMessages extends OkaeriConfig implements DeathTeleportMessages {

    @Comment("# {TIME} - 传送前剩余时间")
    public Notice deathTeleportStarted = Notice.actionbar(
        "<color:#9d6eef>► <white>将在 <color:#9d6eef>{TIME}<white> 秒后把你传送回死亡地点...");

    public Notice deathTeleportSuccess = Notice.chat(
        "<green>► <white>你已被传送回死亡地点！");

    public Notice deathTeleportSelfEnabled = Notice.chat(
        "<green>► <white>死亡后自动传送回死亡地点已 <green>开启<white>！");
    public Notice deathTeleportSelfDisabled = Notice.chat(
        "<red>► <white>死亡后自动传送回死亡地点已 <red>关闭<white>！");

    public Notice deathTeleportOtherEnabled = Notice.chat(
        "<green>► <white>已为 <green>{PLAYER}<white> <green>开启 <white>死亡后自动传送！");
    public Notice deathTeleportOtherDisabled = Notice.chat(
        "<red>► <white>已为 <green>{PLAYER}<white> <red>关闭 <white>死亡后自动传送！");
}
