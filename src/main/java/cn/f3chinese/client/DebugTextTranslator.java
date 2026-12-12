package cn.f3chinese.client;

import cn.f3chinese.F3Chinese;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Translates F3 labels and appends localized registry names without changing
 * the original identifiers, so the displayed IDs remain usable in commands.
 */
@EventBusSubscriber(modid = F3Chinese.MOD_ID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class DebugTextTranslator {
    private static final Pattern RESOURCE_LOCATION =
        Pattern.compile("(?<![A-Za-z0-9_.-])([a-z0-9_.-]+:[a-z0-9_./-]+)");

    private enum RegistryKind {
        BLOCK, FLUID, ENTITY, ITEM, BIOME
    }

    private static final Map<String, String> LABELS = Map.ofEntries(
        // Position and world
        Map.entry("XYZ: ", "世界坐标："),
        Map.entry("Block: ", "方块坐标："),
        Map.entry("Chunk: ", "区块坐标："),
        Map.entry("Chunk-relative: ", "区块内坐标："),
        Map.entry("Facing: ", "朝向："),
        Map.entry("Client Light: ", "客户端光照："),
        Map.entry("Server Light: ", "服务器光照："),
        Map.entry("Biome: ", "生物群系："),
        Map.entry("Local Difficulty: ", "本地难度："),
        Map.entry("Day: ", "游戏天数："),
        Map.entry("Looking at: ", "视线目标："),
        Map.entry("Targeted Block: ", "目标方块："),
        Map.entry("Targeted Fluid: ", "目标流体："),
        Map.entry("Targeted Entity: ", "目标实体："),
        Map.entry("Fluid: ", "流体："),
        Map.entry("Light: ", "光照："),
        Map.entry("Height: ", "高度："),
        Map.entry("Noise: ", "噪声："),
        Map.entry("Noise Router: ", "噪声路由器："),
        Map.entry("Climate: ", "气候参数："),
        Map.entry("Terrain: ", "地形："),
        Map.entry("Heightmap: ", "高度图："),

        // Server, chunks and entities
        Map.entry("Server brand: ", "服务器品牌："),
        Map.entry("Integrated server: ", "内置服务器："),
        Map.entry("MultiplayerChunkCache: ", "多人游戏区块缓存："),
        Map.entry("Chunk cache: ", "区块缓存："),
        Map.entry("ServerChunkCache: ", "服务器区块缓存："),
        Map.entry("Chunk source: ", "区块来源："),
        Map.entry("Chunks: ", "区块："),
        Map.entry("Entities: ", "实体："),
        Map.entry("Block entities: ", "方块实体："),
        Map.entry("Forced chunks: ", "强制加载区块："),
        Map.entry("Spawn chunks: ", "出生点区块："),
        Map.entry("Pending: ", "等待处理："),
        Map.entry("Untracked: ", "未跟踪："),
        Map.entry("Sounds: ", "声音："),
        Map.entry("Particles: ", "粒子："),
        Map.entry("Listeners: ", "监听器："),
        Map.entry("Events: ", "事件："),

        // Runtime and hardware
        Map.entry("Java: ", "Java 环境："),
        Map.entry("Mem: ", "内存占用："),
        Map.entry("Allocated: ", "已分配内存："),
        Map.entry("Allocation rate: ", "内存分配速率："),
        Map.entry("CPU: ", "处理器："),
        Map.entry("Display: ", "显示设备："),
        Map.entry("GPU: ", "图形处理器："),
        Map.entry("Renderer: ", "渲染器："),
        Map.entry("Version: ", "版本信息："),
        Map.entry("Resource Packs: ", "资源包："),
        Map.entry("FPS: ", "帧率："),
        Map.entry("Frame time: ", "帧耗时："),
        Map.entry("Tick time: ", "刻耗时："),
        Map.entry("Resolution: ", "分辨率："),
        Map.entry("Window: ", "窗口："),
        Map.entry("VSync: ", "垂直同步："),
        Map.entry("Backend: ", "图形后端："),
        Map.entry("Vendor: ", "供应商："),
        Map.entry("OpenGL: ", "图形接口："),

        // Common modded renderer/debug labels
        Map.entry("Section: ", "区段："),
        Map.entry("Visible: ", "可见："),
        Map.entry("Rendered: ", "已渲染："),
        Map.entry("Shaders: ", "着色器："),
        Map.entry("Shadow: ", "阴影："),
        Map.entry("Draw calls: ", "绘制调用："),
        Map.entry("Render distance: ", "渲染距离："),
        Map.entry("Simulation distance: ", "模拟距离："),

        // F3 help list
        Map.entry("For help: press F3 + Q", "帮助：按 F3 + Q 查看快捷键"),
        Map.entry("F3 + A: Reload chunks", "F3 + A：重新加载区块"),
        Map.entry("F3 + B: Show hitboxes", "F3 + B：显示碰撞箱"),
        Map.entry("F3 + C: Copy location", "F3 + C：复制坐标"),
        Map.entry("F3 + D: Clear chat", "F3 + D：清空聊天记录"),
        Map.entry("F3 + G: Show chunk borders", "F3 + G：显示区块边界"),
        Map.entry("F3 + H: Advanced tooltips", "F3 + H：显示高级提示信息"),
        Map.entry("F3 + I: Copy block/entity data", "F3 + I：复制方块或实体数据"),
        Map.entry("F3 + N: Cycle game modes", "F3 + N：切换游戏模式"),
        Map.entry("F3 + P: Pause on lost focus", "F3 + P：失去焦点时暂停"),
        Map.entry("F3 + Q: Show this list", "F3 + Q：显示此快捷键列表"),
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
        RegistryKind nextLineKind = null;

        for (int i = 0; i < lines.size(); i++) {
            String original = lines.get(i);
            String translated = translateLabel(original);

            RegistryKind kind = nextLineKind;
            nextLineKind = null;

            if (original.startsWith("Targeted Block: ")) {
                nextLineKind = RegistryKind.BLOCK;
            } else if (original.startsWith("Targeted Fluid: ")) {
                nextLineKind = RegistryKind.FLUID;
            } else if (original.startsWith("Targeted Entity: ")) {
                nextLineKind = RegistryKind.ENTITY;
            }

            if (original.startsWith("Biome: ")) {
                translated = appendLocalizedIds(translated, RegistryKind.BIOME);
            } else if (kind != null) {
                translated = appendLocalizedIds(translated, kind);
            }

            if (!translated.equals(original)) {
                lines.set(i, translated);
            }
        }
    }

    private static String translateLabel(String line) {
        for (Map.Entry<String, String> entry : LABELS.entrySet()) {
            if (line.startsWith(entry.getKey())) {
                return entry.getValue() + line.substring(entry.getKey().length());
            }
        }
        return line;
    }

    private static String appendLocalizedIds(String line, RegistryKind kind) {
        Matcher matcher = RESOURCE_LOCATION.matcher(line);
        StringBuffer result = new StringBuffer();

        while (matcher.find()) {
            String id = matcher.group(1);
            String localizedName = getLocalizedName(id, kind);
            String replacement = id;

            if (localizedName != null && !localizedName.isBlank()
                && !localizedName.equals(id) && !localizedName.equals(translationKeyFor(id, kind))
                && !line.startsWith(id + "（")) {
                replacement = id + "（" + localizedName + "）";
            }

            matcher.appendReplacement(result, Matcher.quoteReplacement(replacement));
        }

        matcher.appendTail(result);
        return result.toString();
    }

    private static String getLocalizedName(String idText, RegistryKind kind) {
        ResourceLocation id = ResourceLocation.tryParse(idText);
        if (id == null) {
            return null;
        }

        try {
            switch (kind) {
                case BLOCK:
                    return BuiltInRegistries.BLOCK.getOptional(id)
                        .map(Block::getName).map(Component::getString).orElse(null);
                case FLUID:
                    return BuiltInRegistries.FLUID.getOptional(id)
                        .map(Fluid::getFluidType)
                        .map(type -> type.getDescription().getString()).orElse(null);
                case ENTITY:
                    return BuiltInRegistries.ENTITY_TYPE.getOptional(id)
                        .map(EntityType::getDescription).map(Component::getString).orElse(null);
                case ITEM:
                    return BuiltInRegistries.ITEM.getOptional(id)
                        .map(item -> item.getName(new ItemStack(item)))
                        .map(Component::getString).orElse(null);
                case BIOME:
                    if (BuiltInRegistries.BIOME.getOptional(id).isEmpty()) {
                        return null;
                    }
                    String key = translationKeyFor(idText, kind);
                    String value = Component.translatable(key).getString();
                    return value.equals(key) ? null : value;
                default:
                    return null;
            }
        } catch (RuntimeException ignored) {
            return null;
        }
    }

    private static String translationKeyFor(String id, RegistryKind kind) {
        ResourceLocation location = ResourceLocation.tryParse(id);
        if (location == null) {
            return id;
        }
        String prefix;
        switch (kind) {
            case BIOME:
                prefix = "biome.";
                break;
            default:
                return id;
        }
        return prefix + location.getNamespace() + "." + location.getPath().replace('/', '.');
    }
}
