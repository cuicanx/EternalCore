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
import com.eternalcode.core.feature.deathteleport.messages.ZHDeathTeleportMessages;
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
import com.eternalcode.core.feature.lag.messages.ZHLagMessages;
import com.eternalcode.core.feature.motd.messages.ZHMotdMessages;
import com.eternalcode.core.feature.msg.messages.ZHMsgMessages;
import com.eternalcode.core.feature.near.messages.ZHNearMessages;
import com.eternalcode.core.feature.mobignore.messages.ZHMobIgnoreMessages;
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
import com.eternalcode.core.teleport.messages.ZHTeleportMessages;
import com.eternalcode.core.feature.teleportoffline.ZHTeleportOfflineMessages;
import com.eternalcode.core.feature.teleportrandomplayer.messages.ZHTeleportToRandomPlayerMessages;
import com.eternalcode.core.feature.teleportrequest.messages.ZHTeleportRequestMessages;
import com.eternalcode.core.feature.time.messages.ZHTimeAndWeatherMessages;
import com.eternalcode.core.feature.vanish.messages.ZHVanishMessages;
import com.eternalcode.core.feature.warp.messages.ZHWarpMessages;
import com.eternalcode.core.feature.whois.ZHWhoIsMessages;
import com.eternalcode.core.litecommand.argument.messages.ZHArgumentMessages;
import com.eternalcode.core.translation.AbstractTranslation;
import com.eternalcode.core.translation.Language;
import eu.okaeri.configs.OkaeriConfig;
import eu.okaeri.configs.annotation.Comment;
import java.io.File;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
public class ZHTranslation extends AbstractTranslation {

    public ZHTranslation(Language language) {
        super(language);
    }

    public ZHTranslation() {
        this(Language.ZH);
    }

    @Comment({
        "#",
        "# This file is responsible for the English translation in eternalcore.",
        "#",
        "# If you need help with setup or have any questions related to EternalCore,",
        "# join us in our discord, or write a request in the \"Issues\" tab on GitHub",
        "#",
        "# Issues: https://github.com/EternalCodeTeam/EternalCore/issues",
        "# Discord: https://discord.gg/FQ7jmGBd6c",
        "# Website: https://eternalcode.pl/",
        "# SourceCode: https://github.com/EternalCodeTeam/EternalCore",
    })
    @Comment({
        " ",
        "# You can use MiniMessages formatting everywhere, or standard &7, &e etc.",
        "# More information about MiniMessages: https://docs.adventure.kyori.net/minimessage/format.html",
        "# You can use the web generator to generate and preview messages: https://webui.adventure.kyori.net/",
        "#",
        "# The new notification system supports various formats and options:",
        "#",
        "# Examples:",
        "#",
        "# example: []",
        "#",
        "# example: \"Hello world\"",
        "#",
        "# example:",
        "#   - \"Hello\"",
        "#   - \"world\"",
        "#",
        "# example:",
        "#   title: \"Hello world\"",
        "#   subtitle: \"Subtitle\"",
        "#   times: \"1s 2s 1s\"",
        "#",
        "# example:",
        "#   subtitle: \"Subtitle\"",
        "#   chat: \"Death message\"",
        "#",
        "# example:",
        "#   actionbar: \"Hello world\"",
        "#   chat:",
        "#     - \"Hello\"",
        "#     - \"world\"",
        "#",
        "# example:",
        "#   actionbar: \"Hello world\"",
        "#   # https://hub.spigotmc.org/javadocs/bukkit/org/bukkit/Sound.html ",
        "#   sound: \"ZHTITY_PLAYER_LEVELUP 2.0 1.0\"",
        "#",
        "# example:",
        "#   actionbar: \"Hello world\"",
        "#   # Sound categories: https://hub.spigotmc.org/javadocs/spigot/org/bukkit/SoundCategory.html",
        "#   sound: \"ZHTITY_PLAYER_LEVELUP WEATHER 2.0 1.0\" # If you want to play a sound in a certain category, for example if a player has the sound category \"WEATHER\" in the game settings set to 0%, the sound will not play.",
        "#",
        "# example:",
        "#   titleHide: true # This clearing the title from the screen, example if other plugin send title you can clear it with this for any action",
        "#",
        " "
    })
    @Comment("# Command arguments")
    public ZHArgumentMessages argument = new ZHArgumentMessages();

    @Comment("# General value formatting")
    public ZHFormatSection format = new ZHFormatSection();

    @Getter
    public static class ZHFormatSection extends OkaeriConfig implements Format {
        public String enable = "<green>启用";
        public String disable = "<red>禁用";
    }

    @Comment("# Chat")
    public ZHChatMessages chat = new ZHChatMessages();

    @Comment("# Admin chat")
    public ZHAdminChatMessages adminChat = new ZHAdminChatMessages();

    @Comment("# Private messages")
    public ZHMsgMessages msg = new ZHMsgMessages();

    @Comment("# Broadcast")
    public ZHBroadcastMessages broadcast = new ZHBroadcastMessages();

    @Comment("# Auto messages")
    public ZHAutoMessageMessages autoMessage = new ZHAutoMessageMessages();

    @Comment("# Join message")
    public ZHJoinMessage join = new ZHJoinMessage();

    @Comment("# Quit message")
    public ZHQuitMessage quit = new ZHQuitMessage();

    @Comment("# MOTD (Message of the Day)")
    public ZHMotdMessages motd = new ZHMotdMessages();

    @Comment("# Death messages")
    public ZHDeathMessages deathMessage = new ZHDeathMessages();

    @Comment("# AFK")
    public ZHAfkMessages afk = new ZHAfkMessages();

    @Comment("# Ignore")
    public ZHIgnoreMessages ignore = new ZHIgnoreMessages();

    @Comment("# Teleportation")
    public ZHTeleportMessages teleport = new ZHTeleportMessages();

    @Comment("# Teleport requests (TPA)")
    public ZHTeleportRequestMessages tpa = new ZHTeleportRequestMessages();

    @Comment("# Teleport to random player")
    public ZHTeleportToRandomPlayerMessages teleportToRandomPlayer = new ZHTeleportToRandomPlayerMessages();

    @Comment("# Random teleport")
    public ZHRandomTeleportMessages randomTeleport = new ZHRandomTeleportMessages();

    @Comment("# Back")
    public ZHBackMessages back = new ZHBackMessages();

    @Comment("# Automatic teleportation back to the last death location after respawning")
    public ZHDeathTeleportMessages deathTeleport = new ZHDeathTeleportMessages();

    @Comment("# Teleport to offline players")
    public ZHTeleportOfflineMessages teleportToOfflinePlayer = new ZHTeleportOfflineMessages();

    @Comment("# Home")
    public ZHHomeMessages home = new ZHHomeMessages();

    @Comment("# Warp")
    public ZHWarpMessages warp = new ZHWarpMessages();

    @Comment("# Spawn")
    public ZHSpawnMessages spawn = new ZHSpawnMessages();

    @Comment("# Near")
    public ZHNearMessages near = new ZHNearMessages();

    @Comment("# No Target")
    public ZHMobIgnoreMessages noTarget = new ZHMobIgnoreMessages();

    @Comment("# Heal")
    public ZHHealMessages heal = new ZHHealMessages();

    @Comment("# Feed")
    public ZHFeedMessages feed = new ZHFeedMessages();

    @Comment("# Fly")
    public ZHFlyMessages fly = new ZHFlyMessages();

    @Comment("# Speed")
    public ZHSpeedMessages speed = new ZHSpeedMessages();

    @Comment("# God mode")
    public ZHGodModeMessages godmode = new ZHGodModeMessages();

    @Comment("# Freeze")
    public ZHFreezeMessages freeze = new ZHFreezeMessages();

    @Comment("# Vanish")
    public ZHVanishMessages vanish = new ZHVanishMessages();

    @Comment("# Game mode")
    public ZHGameModeMessages gamemode = new ZHGameModeMessages();

    @Comment("# Time and weather")
    public ZHTimeAndWeatherMessages timeAndWeather = new ZHTimeAndWeatherMessages();

    @Comment("# Ping")
    public ZHPingMessages ping = new ZHPingMessages();

    @Comment("# Online players")
    public ZHOnlineMessages online = new ZHOnlineMessages();

    @Comment("# Player information")
    public ZHWhoIsMessages whois = new ZHWhoIsMessages();

    @Comment("# Last seen")
    public ZHSeenMessages seen = new ZHSeenMessages();

    @Comment("# Playtime")
    public ZHPlaytimeMessages playtime = new ZHPlaytimeMessages();

    @Comment("# Give items")
    public ZHGiveMessages give = new ZHGiveMessages();

    @Comment("# Clear inventory")
    public ZHClearMessages clear = new ZHClearMessages();

    @Comment("# Disposal")
    public ZHDisposalMessages disposal = new ZHDisposalMessages();

    @Comment("# Containers")
    public ZHContainerMessages container = new ZHContainerMessages();

    @Comment("# Set slot")
    public ZHSetSlotMessages setSlot = new ZHSetSlotMessages();

    @Comment("# Item edit")
    public ZHItemEditMessages itemEdit = new ZHItemEditMessages();

    @Comment("# Enchant")
    public ZHEnchantMessages enchant = new ZHEnchantMessages();

    @Comment("# Repair")
    public ZHRepairMessages repair = new ZHRepairMessages();

    @Comment("# Skull")
    public ZHSkullMessages skull = new ZHSkullMessages();

    @Comment("# Sign editor")
    public ZHSignEditorMessages signEditor = new ZHSignEditorMessages();

    @Comment("# Powertool")
    public ZHPowertoolMessages powertool = new ZHPowertoolMessages();

    @Comment("# Kill")
    public ZHKillMessages kill = new ZHKillMessages();

    @Comment("# Burn")
    public ZHBurnMessages burn = new ZHBurnMessages();

    @Comment("# Butcher")
    public ZHButcherMessages butcher = new ZHButcherMessages();

    @Comment("# Jail")
    public ZHJailMessages jailSection = new ZHJailMessages();

    @Comment("# Sudo")
    public ZHSudoMessages sudo = new ZHSudoMessages();

    @Comment("# Help chat")
    public ZHHelpOpMessages helpOp = new ZHHelpOpMessages();

    @Comment("# Elder Guardian")
    public ZHElderGuardianMessages elderGuardian = new ZHElderGuardianMessages();

    @Comment("# Demo Screen")
    public ZHDemoScreenMessages demoScreen = new ZHDemoScreenMessages();

    @Comment("# End Screen")
    public ZHEndScreenMessages endScreen = new ZHEndScreenMessages();

    @Comment("# Lag")
    public ZHLagMessages lag = new ZHLagMessages();

    @Override
    public File getConfigFile(File dataFolder) {
        return new File(dataFolder, "lang" + File.separator + "en_messages.yml");
    }
}
