# F3 中文化 1.2.0（NeoForge 1.21.1）

一个只翻译 Minecraft Java 版 F3 调试界面的客户端模组。

## 目标环境

- Minecraft Java Edition 1.21.1
- NeoForge 21.1.268
- Java 21

## 1.2.0 更新日志

- 为 F3 中可识别的群系、方块、流体和实体注册 ID 追加本地化名称。
- 保留原始命名空间和注册 ID，中文名称追加在全角括号中，例如 `minecraft:plains（平原）`。
- 优先使用 Minecraft 和模组当前语言环境提供的本地化名称，不调用在线翻译服务。
- 扩展目标方块、目标流体和目标实体调试信息的注册名称处理。
- 保留坐标、数值、硬件型号和其他诊断数据。
- 继续只修改 F3 调试界面，不翻译游戏其他界面。

## 构建与安装

GitHub Actions 会在推送到 main 分支后自动构建。发布版本时，工作流会构建 JAR 并创建 GitHub Release。

构建成功后，也可以在对应工作流运行记录的 Artifacts 区域下载 `F3Chinese-1.2.0`，解压后将 JAR 放入 Minecraft 实例的 `mods` 文件夹。
