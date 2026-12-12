# F3 中文化（NeoForge 1.21.1）

一个只翻译 Minecraft Java 版 F3 调试界面常见英文标签的客户端模组。

## 目标环境

- Minecraft Java Edition 1.21.1
- NeoForge 21.1.268
- Java 21

## 功能范围

- 通过 NeoForge 的 `CustomizeGuiOverlayEvent.DebugText` 修改 F3 调试文本。
- 翻译常见标签，例如坐标、区块、生物群系、光照、内存、CPU、GPU 等。
- 保留标签后面的坐标、数值、版本号、硬件型号和其他动态信息。
- 不修改游戏其他界面，不使用在线翻译服务。

## 构建

GitHub Actions 会在推送到 main 分支后自动构建，也可以在 Actions 页面手动运行 **Build F3 Chinese**。

构建成功后，在对应工作流运行记录的 Artifacts 区域下载 `F3Chinese-1.0.0`，解压后将 JAR 放入实例的 `mods` 文件夹。
