package com.eternalcode.core.feature.lag.messages;

import eu.okaeri.configs.OkaeriConfig;
import eu.okaeri.configs.annotation.Comment;
import java.util.List;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
public class ZHLagMessages extends OkaeriConfig implements LagMessages {

    @Comment({
            " ",
            "# {TPS-1M} - 最近 1 分钟的 TPS",
            "# {TPS-5M} - 最近 5 分钟的 TPS",
            "# {TPS-15M} - 最近 15 分钟的 TPS",
            "# {MSPT} - 平均 Tick 耗时（毫秒）",
            "# {MEMORY-USED} - 已使用内存（MB）",
            "# {MEMORY-MAX} - 最大分配内存（MB）",
            "# {MEMORY-FREE} - 空闲内存（MB）",
            "# {UPTIME} - 服务器运行时间",
            "# {ONLINE} - 在线玩家数",
            "# {MAX-PLAYERS} - 最大玩家槽位",
            "# {CORES} - 可用 CPU 核心数"
    })
    public List<String> info = List.of(
            "<color:#9d6eef>► <white>TPS: {TPS-1M}<gray>, {TPS-5M}<gray>, {TPS-15M}",
            "<color:#9d6eef>► <white>MSPT: {MSPT}",
            "<color:#9d6eef>► <white>内存: <color:#9d6eef>{MEMORY-USED}MB <white>/<color:#9d6eef>{MEMORY-MAX}MB<gray>(空闲 {MEMORY-FREE}MB)",
            "<color:#9d6eef>► <white>运行时间: <color:#9d6eef>{UPTIME}",
            "<color:#9d6eef>► <white>玩家: <color:#9d6eef>{ONLINE}<white>/<color:#9d6eef>{MAX-PLAYERS}",
            "<color:#9d6eef>► <white>CPU 核心: <color:#9d6eef>{CORES}");

    @Comment({
        " ",
        "# 每个世界统计信息上方显示的表头"
    })
    public String worldsHeader = "<color:#9d6eef>► <white>世界:";

    @Comment({
        " ",
        "# {WORLD} - 世界名称",
        "# {CHUNKS} - 已加载区块数",
        "# {ENTITIES} - 实体数量",
        "# {TILE-ENTITIES} - 方块实体数量",
        "# {PLAYERS} - 当前该世界的玩家数"
    })
    public String worldEntry = "  <gray>- <color:#9d6eef>{WORLD} <white>» <gray>区块: <color:#9d6eef>{CHUNKS}"
        + "<gray>, 实体: <color:#9d6eef>{ENTITIES}<gray>, 方块实体: <color:#9d6eef>{TILE-ENTITIES}"
        + "<gray>, 玩家: <color:#9d6eef>{PLAYERS}";
}
