# F3 中文化

**Minecraft Java Edition F3 调试屏幕多语言本地化模组**

![重要提示](https://img.shields.io/badge/重要提示-请按游戏版本选择对应文件-red)

F3 中文化用于本地化 Minecraft Java 版调试屏幕（F3）中的可读信息，同时保留原始技术标识，方便查阅资料、排查问题和使用命令。

- **仅处理 F3 调试屏幕**，不修改游戏其他界面。
- **保留注册 ID**，并在可识别的方块、群系、流体和实体 ID 后追加本地化名称。
- **优先使用游戏及模组已有的本地化文本**，不调用在线翻译服务。
- **客户端模组**，安装在需要显示本地化 F3 信息的客户端。

## 开发版本

| Minecraft 版本 | 当前开发版本 | 加载器 |
|---|---|---|
| 1.21.1 | **1.3.0beta** | NeoForge 21.1.268 |
| 1.21.8 | **2.3.0beta** | NeoForge 21.8.57 |

两个 Minecraft 版本独立维护。1.21.8 是额外增加的版本，不会替换 1.21.1。

## 下载

开发版本尚未作为新 Release 发布。当前公开下载仍为此前的稳定构建：

| Minecraft 版本 | 当前公开下载 | 文件 |
|---|---|---|
| 1.21.1 | 1.2.0 | [F3Chinese-1.2.0.jar](https://github.com/ttt3331932-alt/F3Chinesebyai/releases/download/v1.2.0/F3Chinese-1.2.0.jar) |
| 1.21.8 | 2.2.0 | [F3Chinese-mc-1.21.8.4.zip](https://github.com/ttt3331932-alt/F3Chinesebyai/releases/download/v2.2.0/F3Chinese-mc-1.21.8.4.zip) |

1.21.8 的公开发布文件为 ZIP 压缩包，请先解压，再将其中对应的 JAR 放入实例的 `mods` 文件夹。1.21.1 可直接将 JAR 放入 `mods` 文件夹。

**请按游戏版本选择文件，不要混用不同 Minecraft 版本的模组。**

## 功能说明

### F3 信息本地化

将已覆盖的 F3 调试信息标签翻译为当前支持的语言，涉及世界、区块、实体、渲染和运行时等调试信息。

### 注册 ID 本地化名称

对模组能够识别的群系、目标方块、目标流体和目标实体注册 ID，尝试追加当前游戏语言环境提供的本地化名称。

例如：

- `minecraft:plains（平原）`
- `minecraft:air（空气）`
- `create:andesite_casing（安山岩机壳）`

原始注册 ID 会保留，不会被本地化名称替换。

## 兼容性

| 项目 | Minecraft 1.21.8 版本 | Minecraft 1.21.1 版本 |
|---|---|---|
| Minecraft Java Edition | 1.21.8 | 1.21.1 |
| Mod Loader | NeoForge 21.8.57 | NeoForge 21.1.268 |
| Java | 21 | 21 |
| 当前开发版本 | 2.3.0beta | 1.3.0beta |

## 已知限制

- 翻译范围取决于 F3 实际输出内容和当前匹配规则，不代表所有原版或第三方模组文本都已覆盖。
- 第三方模组自行绘制的调试文本可能无法自动本地化。
- 如果游戏或模组没有提供对应语言的本地化名称，就不会追加该名称。
- 坐标、数值、版本号、硬件信息和注册 ID 等诊断内容会保留原样。

## 构建与源码

项目使用 Gradle、ModDevGradle 和 Java 21。GitHub Actions 用于自动构建。

- [源码仓库](https://github.com/ttt3331932-alt/F3Chinesebyai)
- [GitHub Actions 构建记录](https://github.com/ttt3331932-alt/F3Chinesebyai/actions)
- [全部版本与下载](https://github.com/ttt3331932-alt/F3Chinesebyai/releases)
- [MIT License](https://github.com/ttt3331932-alt/F3Chinesebyai/blob/main/LICENSE)

## 问题反馈

提交问题时，请尽量提供：

- Minecraft、NeoForge、Java 和模组版本；
- 是否安装了其他会修改 F3 调试屏幕的模组；
- F3 屏幕截图；若为崩溃问题，请附上相关日志。
