# F3 中文化 1.1.0（NeoForge 1.21.1）

一个只翻译 Minecraft Java 版 F3 调试界面的客户端模组。

## 目标环境

- Minecraft Java Edition 1.21.1
- NeoForge 21.1.268
- Java 21

## 1.1.0 更新日志

- 扩展世界坐标、区块、光照、群系、地形和噪声相关标签翻译。
- 扩展服务器、区块缓存、方块实体及实体调试信息翻译。
- 扩展内存、帧耗时、刻耗时、渲染距离和图形后端等标签翻译。
- 补充 F3 快捷键提示翻译。
- 保留动态数值、资源位置和注册 ID，避免影响调试信息识别。
- 仍然只修改 F3 调试界面，不使用在线翻译服务。

## 构建与安装

GitHub Actions 会在推送到 main 分支后自动构建，也可以在 Actions 页面手动运行 **Build F3 Chinese**。

构建成功后，在对应工作流运行记录的 Artifacts 区域下载 `F3Chinese-1.1.0`，解压后将 JAR 放入 Minecraft 实例的 `mods` 文件夹。
