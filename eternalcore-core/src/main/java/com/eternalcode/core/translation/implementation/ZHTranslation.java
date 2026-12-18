package com.eternalcode.core.translation.implementation;

import com.eternalcode.core.feature.adminchat.messages.ZHAdminChatMessages;
import com.eternalcode.core.feature.afk.messages.ZHAfkMessages;
import com.eternalcode.core.feature.automessage.messages.ZHAutoMessageMessages;
import com.eternalcode.core.feature.back.messages.ZHBackMessages;
import com.eternalcode.core.feature.broadcast.messages.ZHBroadcastMessages;
import com.eternalcode.core.feature.burn.messages.ZHBurnMessages;
import com.eternalcode.core.feature.butcher.messages.ZHButcherMessages;
import com.eternalcode.core.feature.chat.messages.ZHChatMessages;
import com.eternalcode.core.feature.clear.messages.ZHClearMessages;
import com.eternalcode.core.feature.container.messages.ZHContainerMessages;
import com.eternalcode.core.feature.deathmessage.messages.ZHDeathMessages;
import com.eternalcode.core.feature.disposal.messages.ZHDisposalMessages;
import com.eternalcode.core.feature.enchant.messages.ZHEnchantMessages;
import com.eternalcode.core.feature.feed.messages.ZHFeedMessages;
import com.eternalcode.core.feature.fly.messages.ZHFlyMessages;
import com.eternalcode.core.feature.freeze.messages.ZHFreezeMessages;
import com.eternalcode.core.feature.fun.demoscreen.messages.ZHDemoScreenMessages;
import com.eternalcode.core.feature.fun.elderguardian.messages.ZHElderGuardianMessages;
import com.eternalcode.core.feature.fun.endscreen.messages.ZHEndScreenMessages;
import com.eternalcode.core.feature.gamemode.messages.ZHGameModeMessages;
import com.eternalcode.core.feature.give.messages.ZHGiveMessages;
import com.eternalcode.core.feature.godmode.messages.ZHGodModeMessages;
import com.eternalcode.core.feature.heal.messages.ZHHealMessages;
import com.eternalcode.core.feature.helpop.messages.ZHHelpOpMessages;
import com.eternalcode.core.feature.home.messages.ZHHomeMessages;
import com.eternalcode.core.feature.ignore.messages.ZHIgnoreMessages;
import com.eternalcode.core.feature.itemedit.messages.ZHItemEditMessages;
import com.eternalcode.core.feature.jail.messages.ZHJailMessages;
import com.eternalcode.core.feature.joinmessage.messages.ZHJoinMessage;
import com.eternalcode.core.feature.kill.messages.ZHKillMessages;
import com.eternalcode.core.feature.motd.messages.ZHMotdMessages;
import com.eternalcode.core.feature.msg.messages.ZHMsgMessages;
import com.eternalcode.core.feature.near.messages.ZHNearMessages;
import com.eternalcode.core.feature.onlineplayers.messages.ZHOnlineMessages;
import com.eternalcode.core.feature.ping.messages.ZHPingMessages;
import com.eternalcode.core.feature.playtime.messages.ZHPlaytimeMessages;
import com.eternalcode.core.feature.powertool.messages.ZHPowertoolMessages;
import com.eternalcode.core.feature.quitmessage.messages.ZHQuitMessage;
import com.eternalcode.core.feature.randomteleport.messages.ZHRandomTeleportMessages;
import com.eternalcode.core.feature.repair.messages.ZHRepairMessages;
import com.eternalcode.core.feature.seen.messages.ZHSeenMessages;
import com.eternalcode.core.feature.setslot.messages.ZHSetSlotMessages;
import com.eternalcode.core.feature.signeditor.messages.ZHSignEditorMessages;
import com.eternalcode.core.feature.skull.messages.ZHSkullMessages;
import com.eternalcode.core.feature.spawn.messages.ZHSpawnMessages;
import com.eternalcode.core.feature.speed.messages.ZHSpeedMessages;
import com.eternalcode.core.feature.sudo.messages.ZHSudoMessages;
import com.eternalcode.core.feature.teleportoffline.ZHTeleportOfflineMessages;
import com.eternalcode.core.feature.teleportrandomplayer.messages.ZHTeleportToRandomPlayerMessages;
import com.eternalcode.core.feature.teleportrequest.messages.ZHTeleportRequestMessages;
import com.eternalcode.core.feature.time.messages.ZHTimeAndWeatherMessages;
import com.eternalcode.core.feature.vanish.messages.ZHVanishMessages;
import com.eternalcode.core.feature.warp.messages.ZHWarpMessages;
import com.eternalcode.core.feature.whois.ZHWhoIsMessages;
import eu.okaeri.configs.OkaeriConfig;
import eu.okaeri.configs.annotation.Comment;
import eu.okaeri.configs.annotation.Comments;
import com.eternalcode.core.litecommand.argument.messages.ZHArgumentMessages;
import com.eternalcode.core.teleport.messages.ZHTeleportMessages;
import com.eternalcode.core.translation.AbstractTranslation;
import com.eternalcode.core.translation.Language;
import com.eternalcode.core.translation.Translation;
import java.io.File;
import lombok.Generated;

public class ZHTranslation
extends AbstractTranslation {
    @Comments(value={@Comment(value={"#", "# zh_messages.yml - EternalCore \u4e2d\u6587\u7ffb\u8bd1", "#", "# \u5982\u679c\u4f60\u9700\u8981\u5e2e\u52a9\uff0c\u8bf7\u52a0\u5165\u6211\u4eec\u7684Discord\u6216GitHub Issues", "# Issues: https://github.com/EternalCodeTeam/EternalCore/issues", "# Discord: https://discord.gg/FQ7jmGBd6c", "#", " ", "# \u4f60\u53ef\u4ee5\u5728\u4efb\u4f55\u5730\u65b9\u4f7f\u7528MiniMessages\u683c\u5f0f\u6216\u6807\u51c6\u7684 &7, &e \u7b49\u683c\u5f0f", "# MiniMessages \u6587\u6863: https://docs.adventure.kyori.net/minimessage/format.html", "# MiniMessages \u5728\u7ebf\u751f\u6210\u5668: https://webui.adventure.kyori.net/", " "}), @Comment(value={"# \u547d\u4ee4\u53c2\u6570\u9519\u8bef\u63d0\u793a"})})
    public ZHArgumentMessages argument = new ZHArgumentMessages();
    @Comment(value={"# \u901a\u7528\u683c\u5f0f\u5316\u503c"})
    public ZHFormatSection format = new ZHFormatSection();
    @Comment(value={"# \u804a\u5929"})
    public ZHChatMessages chat = new ZHChatMessages();
    @Comment(value={"# \u7ba1\u7406\u804a\u5929"})
    public ZHAdminChatMessages adminChat = new ZHAdminChatMessages();
    @Comment(value={"# \u79c1\u4eba\u6d88\u606f"})
    public ZHMsgMessages msg = new ZHMsgMessages();
    @Comment(value={"# \u5e7f\u64ad"})
    public ZHBroadcastMessages broadcast = new ZHBroadcastMessages();
    @Comment(value={"# \u81ea\u52a8\u6d88\u606f"})
    public ZHAutoMessageMessages autoMessage = new ZHAutoMessageMessages();
    @Comment(value={"# \u73a9\u5bb6\u52a0\u5165\u6d88\u606f"})
    public ZHJoinMessage join = new ZHJoinMessage();
    @Comment(value={"# \u73a9\u5bb6\u79bb\u5f00\u6d88\u606f"})
    public ZHQuitMessage quit = new ZHQuitMessage();
    @Comment(value={"# MOTD"})
    public ZHMotdMessages motd = new ZHMotdMessages();
    @Comment(value={"# \u6b7b\u4ea1\u6d88\u606f"})
    public ZHDeathMessages deathMessage = new ZHDeathMessages();
    @Comment(value={"# \u6302\u673a (AFK)"})
    public ZHAfkMessages afk = new ZHAfkMessages();
    @Comment(value={"# \u5ffd\u7565\u73a9\u5bb6"})
    public ZHIgnoreMessages ignore = new ZHIgnoreMessages();
    @Comment(value={"# \u4f20\u9001"})
    public ZHTeleportMessages teleport = new ZHTeleportMessages();
    @Comment(value={"# \u4f20\u9001\u8bf7\u6c42 (TPA)"})
    public ZHTeleportRequestMessages tpa = new ZHTeleportRequestMessages();
    @Comment(value={"# \u4f20\u9001\u5230\u968f\u673a\u73a9\u5bb6"})
    public ZHTeleportToRandomPlayerMessages teleportToRandomPlayer = new ZHTeleportToRandomPlayerMessages();
    @Comment(value={"# \u968f\u673a\u4f20\u9001"})
    public ZHRandomTeleportMessages randomTeleport = new ZHRandomTeleportMessages();
    @Comment(value={"# \u8fd4\u56de\u4e0a\u4e00\u4f4d\u7f6e"})
    public ZHBackMessages back = new ZHBackMessages();
    @Comment(value={"# \u4f20\u9001\u5230\u79bb\u7ebf\u73a9\u5bb6"})
    public ZHTeleportOfflineMessages teleportToOfflinePlayer = new ZHTeleportOfflineMessages();
    @Comment(value={"# \u5bb6 (Home)"})
    public ZHHomeMessages home = new ZHHomeMessages();
    @Comment(value={"# \u5730\u6807 (Warp)"})
    public ZHWarpMessages warp = new ZHWarpMessages();
    @Comment(value={"# \u51fa\u751f\u70b9"})
    public ZHSpawnMessages spawn = new ZHSpawnMessages();
    @Comment(value={"# \u9644\u8fd1\u73a9\u5bb6"})
    public ZHNearMessages near = new ZHNearMessages();
    @Comment(value={"# \u6cbb\u7597"})
    public ZHHealMessages heal = new ZHHealMessages();
    @Comment(value={"# \u5582\u98df"})
    public ZHFeedMessages feed = new ZHFeedMessages();
    @Comment(value={"# \u98de\u884c"})
    public ZHFlyMessages fly = new ZHFlyMessages();
    @Comment(value={"# \u901f\u5ea6"})
    public ZHSpeedMessages speed = new ZHSpeedMessages();
    @Comment(value={"# \u65e0\u654c\u6a21\u5f0f"})
    public ZHGodModeMessages godmode = new ZHGodModeMessages();
    @Comment(value={"# \u51bb\u7ed3\u73a9\u5bb6"})
    public ZHFreezeMessages freeze = new ZHFreezeMessages();
    @Comment(value={"# \u9690\u8eab"})
    public ZHVanishMessages vanish = new ZHVanishMessages();
    @Comment(value={"# \u6e38\u620f\u6a21\u5f0f"})
    public ZHGameModeMessages gamemode = new ZHGameModeMessages();
    @Comment(value={"# \u65f6\u95f4\u548c\u5929\u6c14"})
    public ZHTimeAndWeatherMessages timeAndWeather = new ZHTimeAndWeatherMessages();
    @Comment(value={"# \u5ef6\u8fdf (Ping)"})
    public ZHPingMessages ping = new ZHPingMessages();
    @Comment(value={"# \u5728\u7ebf\u73a9\u5bb6"})
    public ZHOnlineMessages online = new ZHOnlineMessages();
    @Comment(value={"# \u73a9\u5bb6\u4fe1\u606f"})
    public ZHWhoIsMessages whois = new ZHWhoIsMessages();
    @Comment(value={"# \u6700\u540e\u5728\u7ebf\u65f6\u95f4"})
    public ZHSeenMessages seen = new ZHSeenMessages();
    @Comment(value={"# \u6e38\u620f\u65f6\u957f"})
    public ZHPlaytimeMessages playtime = new ZHPlaytimeMessages();
    @Comment(value={"# \u7ed9\u4e88\u7269\u54c1"})
    public ZHGiveMessages give = new ZHGiveMessages();
    @Comment(value={"# \u6e05\u7406\u80cc\u5305"})
    public ZHClearMessages clear = new ZHClearMessages();
    @Comment(value={"# \u5783\u573e\u6876"})
    public ZHDisposalMessages disposal = new ZHDisposalMessages();
    @Comment(value={"# \u5bb9\u5668"})
    public ZHContainerMessages container = new ZHContainerMessages();
    @Comment(value={"# \u8bbe\u7f6e\u680f\u4f4d"})
    public ZHSetSlotMessages setSlot = new ZHSetSlotMessages();
    @Comment(value={"# \u7269\u54c1\u7f16\u8f91"})
    public ZHItemEditMessages itemEdit = new ZHItemEditMessages();
    @Comment(value={"# \u9644\u9b54"})
    public ZHEnchantMessages enchant = new ZHEnchantMessages();
    @Comment(value={"# \u4fee\u590d"})
    public ZHRepairMessages repair = new ZHRepairMessages();
    @Comment(value={"# \u5934\u9885"})
    public ZHSkullMessages skull = new ZHSkullMessages();
    @Comment(value={"# \u544a\u793a\u724c\u7f16\u8f91"})
    public ZHSignEditorMessages signEditor = new ZHSignEditorMessages();
    @Comment(value={"# \u5f3a\u529b\u5de5\u5177"})
    public ZHPowertoolMessages powertool = new ZHPowertoolMessages();
    @Comment(value={"# \u51fb\u6740"})
    public ZHKillMessages kill = new ZHKillMessages();
    @Comment(value={"# \u70b9\u71c3"})
    public ZHBurnMessages burn = new ZHBurnMessages();
    @Comment(value={"# \u6e05\u9664\u751f\u7269"})
    public ZHButcherMessages butcher = new ZHButcherMessages();
    @Comment(value={"# \u76d1\u72f1"})
    public ZHJailMessages jailSection = new ZHJailMessages();
    @Comment(value={"# \u5f3a\u5236\u6267\u884c (Sudo)"})
    public ZHSudoMessages sudo = new ZHSudoMessages();
    @Comment(value={"# \u6c42\u52a9\u804a\u5929"})
    public ZHHelpOpMessages helpOp = new ZHHelpOpMessages();
    @Comment(value={"# \u8fdc\u53e4\u5b88\u536b\u8005\u6548\u679c"})
    public ZHElderGuardianMessages elderGuardian = new ZHElderGuardianMessages();
    @Comment(value={"# \u6f14\u793a\u753b\u9762"})
    public ZHDemoScreenMessages demoScreen = new ZHDemoScreenMessages();
    @Comment(value={"# \u672b\u5f71\u753b\u9762"})
    public ZHEndScreenMessages endScreen = new ZHEndScreenMessages();

    public ZHTranslation() {
        super(Language.ZH);
    }

    @Override
    public File getConfigFile(File dataFolder) {
        return new File(dataFolder, "lang" + File.separator + "zh_messages.yml");
    }

    @Override
    @Generated
    public ZHArgumentMessages argument() {
        return this.argument;
    }

    @Override
    @Generated
    public ZHFormatSection format() {
        return this.format;
    }

    @Override
    @Generated
    public ZHChatMessages chat() {
        return this.chat;
    }

    @Override
    @Generated
    public ZHAdminChatMessages adminChat() {
        return this.adminChat;
    }

    @Override
    @Generated
    public ZHMsgMessages msg() {
        return this.msg;
    }

    @Override
    @Generated
    public ZHBroadcastMessages broadcast() {
        return this.broadcast;
    }

    @Override
    @Generated
    public ZHAutoMessageMessages autoMessage() {
        return this.autoMessage;
    }

    @Override
    @Generated
    public ZHJoinMessage join() {
        return this.join;
    }

    @Override
    @Generated
    public ZHQuitMessage quit() {
        return this.quit;
    }

    @Override
    @Generated
    public ZHMotdMessages motd() {
        return this.motd;
    }

    @Override
    @Generated
    public ZHDeathMessages deathMessage() {
        return this.deathMessage;
    }

    @Override
    @Generated
    public ZHAfkMessages afk() {
        return this.afk;
    }

    @Override
    @Generated
    public ZHIgnoreMessages ignore() {
        return this.ignore;
    }

    @Override
    @Generated
    public ZHTeleportMessages teleport() {
        return this.teleport;
    }

    @Override
    @Generated
    public ZHTeleportRequestMessages tpa() {
        return this.tpa;
    }

    @Override
    @Generated
    public ZHTeleportToRandomPlayerMessages teleportToRandomPlayer() {
        return this.teleportToRandomPlayer;
    }

    @Override
    @Generated
    public ZHRandomTeleportMessages randomTeleport() {
        return this.randomTeleport;
    }

    @Override
    @Generated
    public ZHBackMessages back() {
        return this.back;
    }

    @Override
    @Generated
    public ZHTeleportOfflineMessages teleportToOfflinePlayer() {
        return this.teleportToOfflinePlayer;
    }

    @Override
    @Generated
    public ZHHomeMessages home() {
        return this.home;
    }

    @Override
    @Generated
    public ZHWarpMessages warp() {
        return this.warp;
    }

    @Override
    @Generated
    public ZHSpawnMessages spawn() {
        return this.spawn;
    }

    @Override
    @Generated
    public ZHNearMessages near() {
        return this.near;
    }

    @Override
    @Generated
    public ZHHealMessages heal() {
        return this.heal;
    }

    @Override
    @Generated
    public ZHFeedMessages feed() {
        return this.feed;
    }

    @Override
    @Generated
    public ZHFlyMessages fly() {
        return this.fly;
    }

    @Override
    @Generated
    public ZHSpeedMessages speed() {
        return this.speed;
    }

    @Override
    @Generated
    public ZHGodModeMessages godmode() {
        return this.godmode;
    }

    @Override
    @Generated
    public ZHFreezeMessages freeze() {
        return this.freeze;
    }

    @Override
    @Generated
    public ZHVanishMessages vanish() {
        return this.vanish;
    }

    @Override
    @Generated
    public ZHGameModeMessages gamemode() {
        return this.gamemode;
    }

    @Override
    @Generated
    public ZHTimeAndWeatherMessages timeAndWeather() {
        return this.timeAndWeather;
    }

    @Override
    @Generated
    public ZHPingMessages ping() {
        return this.ping;
    }

    @Override
    @Generated
    public ZHOnlineMessages online() {
        return this.online;
    }

    @Override
    @Generated
    public ZHWhoIsMessages whois() {
        return this.whois;
    }

    @Override
    @Generated
    public ZHSeenMessages seen() {
        return this.seen;
    }

    @Override
    @Generated
    public ZHPlaytimeMessages playtime() {
        return this.playtime;
    }

    @Override
    @Generated
    public ZHGiveMessages give() {
        return this.give;
    }

    @Override
    @Generated
    public ZHClearMessages clear() {
        return this.clear;
    }

    @Override
    @Generated
    public ZHDisposalMessages disposal() {
        return this.disposal;
    }

    @Override
    @Generated
    public ZHContainerMessages container() {
        return this.container;
    }

    @Override
    @Generated
    public ZHSetSlotMessages setSlot() {
        return this.setSlot;
    }

    @Override
    @Generated
    public ZHItemEditMessages itemEdit() {
        return this.itemEdit;
    }

    @Override
    @Generated
    public ZHEnchantMessages enchant() {
        return this.enchant;
    }

    @Override
    @Generated
    public ZHRepairMessages repair() {
        return this.repair;
    }

    @Override
    @Generated
    public ZHSkullMessages skull() {
        return this.skull;
    }

    @Override
    @Generated
    public ZHSignEditorMessages signEditor() {
        return this.signEditor;
    }

    @Override
    @Generated
    public ZHPowertoolMessages powertool() {
        return this.powertool;
    }

    @Override
    @Generated
    public ZHKillMessages kill() {
        return this.kill;
    }

    @Override
    @Generated
    public ZHBurnMessages burn() {
        return this.burn;
    }

    @Override
    @Generated
    public ZHButcherMessages butcher() {
        return this.butcher;
    }

    @Override
    @Generated
    public ZHJailMessages jailSection() {
        return this.jailSection;
    }

    @Override
    @Generated
    public ZHSudoMessages sudo() {
        return this.sudo;
    }

    @Override
    @Generated
    public ZHHelpOpMessages helpOp() {
        return this.helpOp;
    }

    @Override
    @Generated
    public ZHElderGuardianMessages elderGuardian() {
        return this.elderGuardian;
    }

    @Override
    @Generated
    public ZHDemoScreenMessages demoScreen() {
        return this.demoScreen;
    }

    @Override
    @Generated
    public ZHEndScreenMessages endScreen() {
        return this.endScreen;
    }

    public static class ZHFormatSection
    extends OkaeriConfig
    implements Translation.Format {
        public String enable = "<green>\u542f\u7528";
        public String disable = "<red>\u7981\u7528";

        @Override
        @Generated
        public String enable() {
            return this.enable;
        }

        @Override
        @Generated
        public String disable() {
            return this.disable;
        }
    }
}

