# Better Sodium Video Settings Button Next

## 项目简介

Better Sodium Video Settings Button Next（缩写 `bsvsbn`）是一款面向 Minecraft 26.1 至 26.3（Fabric）的客户端模组。其设计目标在于恢复原版“Video Settings”入口，并在保留原版视频设置界面结构的前提下，提供进入 Sodium 视频设置界面的独立入口。

本模组不修改 Sodium 的渲染行为，亦不替代 Sodium 的设置界面；其作用仅限于界面导航与入口整合。

## 功能说明

1. **恢复原版入口**

   在 Minecraft 26.1 至 26.3 中安装 Sodium 后，选项界面的“Video Settings”按钮通常直接进入 Sodium 设置界面。本模组将该按钮恢复为进入原版视频设置界面。

2. **提供 Sodium 入口**

   在原版视频设置界面底部新增“Sodium Video Settings”按钮。点击该按钮后，进入 Sodium 0.8.x 或 0.9.x 的视频设置界面。

3. **兼容 Reese's Sodium Options**

   若同时安装 Reese's Sodium Options，其界面接管逻辑保持有效，本模组无需额外配置。

4. **客户端专用**

   本模组仅在客户端加载，不适用于专用服务器。

## 兼容性

| 项目 | 要求 |
| --- | --- |
| Minecraft | 26.1、26.1.1、26.1.2、26.2、26.3 |
| 模组加载器 | Fabric Loader 0.20.1 及以上 |
| Java | 25 及以上 |
| Sodium | 0.8.x 或 0.9.x（必需） |
| Fabric API | 非必需 |

上述版本共用同一构建，无需按游戏版本分别安装。当前构建已在 Minecraft 26.1.1、26.2 与 26.3 的开发客户端完成验证。

## 安装

1. 安装 Minecraft 26.1 至 26.3 中任一版本与对应版本的 Fabric Loader。
2. 将 Sodium 0.8.x 或 0.9.x 的 Fabric 版本放入游戏目录下的 `mods` 文件夹。
3. 将本模组文件 `bsvsbn-1.1.0.jar` 放入同一 `mods` 文件夹。
4. 启动游戏客户端。

## 使用

1. 进入“Options”界面。
2. 选择“Video Settings...”，进入原版视频设置界面。
3. 在该界面底部选择“Sodium Video Settings”，进入 Sodium 视频设置界面。

界面文案随客户端语言自动切换，当前提供英语、简体中文、波兰语、巴西葡萄牙语与俄语文本。

## 下载

正式版本通过 GitHub Releases 发布：

<https://github.com/239LAN/better-sodium-video-settings-next/releases>

## 构建

### 环境要求

- JDK 25
- 项目自带的 Gradle Wrapper（Gradle 9.8.2）

### 构建步骤

```bash
./gradlew clean build
```

构建产物位于：

```text
build/libs/bsvsbn-1.1.0.jar
```

Minecraft 26.x 已不再使用混淆映射，本项目采用 Fabric Loom 的无重映射（no-remap）模式，无需 Yarn 或 Mojang 映射。

### 目录结构

```text
src/main/java/dev/pieman/mixins/   混入实现
src/main/resources/assets/bsvsbn/   图标与语言文件
src/main/resources/bsvsbn.mixins.json
src/main/resources/fabric.mod.json
```

## 版本说明

当前版本为 `1.1.0`，面向 Minecraft 26.1 至 26.3（Fabric）。`1.0.0` 作为历史版本保留在 Releases 中，面向 Minecraft 26.3。本版本仅提供 Fabric 构建，不包含 NeoForge 模块。

## 许可证

本项目自 `1.1.0` 起采用 GNU Affero General Public License v3.0（AGPL-3.0），详见 `LICENSE` 文件。

原始项目代码的 MIT 许可证与版权声明保留于 `LICENSE-MIT` 文件。

## 致谢

- 原作者：PiemanDev
- 翻译贡献者：gitq、Disguys、菾凴

## English Summary

Better Sodium Video Settings Button Next is a client-side Fabric mod for Minecraft 26.1 through 26.3. It restores the vanilla Video Settings entry and adds a button to the vanilla video settings screen that opens Sodium's video settings. Sodium 0.8.x or 0.9.x is required. Reese's Sodium Options is supported automatically. The mod is client-only and distributed under the GNU Affero General Public License v3.0 (AGPL-3.0).
