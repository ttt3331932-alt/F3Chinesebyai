package cn.f3chinese.client;

import cn.f3chinese.F3Chinese;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;

import java.util.List;
import java.util.Map;

@EventBusSubscriber(modid = F3Chinese.MOD_ID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class DebugTextTranslator {
    private static final Map<String, String> LABELS = Map.ofEntries(
        Map.entry("XYZ: ", "坐标："),
        Map.entry("Block: ", "方块坐标："),
        Map.entry("Chunk: ", "区块坐标："),
        Map.entry("Chunk-relative: ", "区块内坐标："),
        Map.entry("Facing: ", "朝向："),
        Map.entry("Client Light: ", "客户端光照："),
        Map.entry("Biome: ", "生物群系："),
        Map.entry("Local Difficulty: ", "本地难度："),
        Map.entry("Day: ", "游戏天数："),
        Map.entry("Looking at: ", "视线目标："),
        Map.entry("Targeted Block: ", "目标方块："),
        Map.entry("Targeted Fluid: ", "目标流体："),
        Map.entry("Targeted Entity: ", "目标实体："),
        Map.entry("Java: ", "Java："),
        Map.entry("Mem: ", "内存："),
        Map.entry("Allocated: ", "已分配："),
        Map.entry("CPU: ", "处理器："),
        Map.entry("Display: ", "显示设备："),
        Map.entry("GPU: ", "显卡："),
        Map.entry("Renderer: ", "渲染器："),
        Map.entry("Version: ", "版本："),
        Map.entry("Resource Packs: ", "资源包："),
        Map.entry("Server brand: ", "服务器品牌："),
        Map.entry("Integrated server: ", "内置服务器："),
        Map.entry("MultiplayerChunkCache: ", "多人游戏区块缓存："),
        Map.entry("Chunk cache: ", "区块缓存："),
        Map.entry("Chunks: ", "区块："),
        Map.entry("Entities: ", "实体："),
        Map.entry("Sounds: ", "声音："),
        Map.entry("Particles: ", "粒子："),
        Map.entry("Debug: ", "调试："),
        Map.entry("For help: press F3 + Q", "帮助：按 F3 + Q 查看快捷键"),
        Map.entry("F3 + A: Reload chunks", "F3 + A：重新加载区块"),
        Map.entry("F3 + B: Show hitboxes", "F3 + B：显示碰撞箱"),
        Map.entry("F3 + C: Copy location", "F3 + C：复制坐标"),
        Map.entry("F3 + D: Clear chat", "F3 + D：清空聊天记录"),
        Map.entry("F3 + G: Show chunk borders", "F3 + G：显示区块边界"),
        Map.entry("F3 + H: Advanced tooltips", "F3 + H：高级提示框"),
        Map.entry("F3 + N: Cycle game modes", "F3 + N：切换游戏模式"),
        Map.entry("F3 + P: Pause on lost focus", "F3 + P：失去焦点时暂停"),
        Map.entry("F3 + Q: Show this list", "F3 + Q：显示此列表"),
        Map.entry("F3 + T: Reload resource packs", "F3 + T：重新加载资源包")
    );

    private DebugTextTranslator() {
    }

    @SubscribeEvent
    public static void onDebugText(CustomizeGuiOverlayEvent.DebugText event) {
        translateLines(event.getLeft());
        translateLines(event.getRight());
    }

    private static void translateLines(List<String> lines) {
        for (int i = 0; i < lines.size(); i++) {
            String original = lines.get(i);
            for (Map.Entry<String, String> entry : LABELS.entrySet()) {
                if (original.startsWith(entry.getKey())) {
                    lines.set(i, entry.getValue() + original.substring(entry.getKey().length()));
                    break;
                }
            }
        }
    }
}
