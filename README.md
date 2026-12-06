# Better Sodium Video Settings Button Next

## Project Overview

Better Sodium Video Settings Button Next (abbreviated as `bsvsbn`) is a client-side mod for Minecraft 26.1 through 26.3 (Fabric). Its design goal is to restore the vanilla “Video Settings” entry and, while preserving the structure of the vanilla video settings screen, provide a separate entry point to Sodium’s video settings screen.

This mod does not modify Sodium’s rendering behavior, nor does it replace Sodium’s settings screen; its scope is limited to UI navigation and entry-point integration.

## Fork Information

This project is a fork of Better Sodium Video Settings Button.

- Modrinth: <https://modrinth.com/mod/better-sodium-video-settings-button>
- GitHub: <https://github.com/piemanau/better-sodium-video-settings>
- This fork: <https://github.com/239LAN/better-sodium-video-settings-next>

## Features

1. **Restoration of the Vanilla Entry**

   In Minecraft 26.1 through 26.3 with Sodium installed, the “Video Settings” button on the Options screen usually opens the Sodium settings screen directly. This mod restores this button so that it opens the vanilla video settings screen.

2. **Provision of a Sodium Entry**

   A “Sodium Video Settings” button is added at the bottom of the vanilla video settings screen. Clicking this button opens Sodium 0.8.x or 0.9.x’s video settings screen.

3. **Compatibility with Reese’s Sodium Options**

   If Reese’s Sodium Options is also installed, its screen takeover logic remains effective, and no additional configuration is required for this mod.

4. **Client-Side Only**

   This mod loads on the client only and is not intended for dedicated servers.

## Compatibility

| Item | Requirement |
| --- | --- |
| Minecraft | 26.1, 26.1.1, 26.1.2, 26.2, 26.3 |
| Mod Loader | Fabric Loader 0.20.1 or later |
| Java | Java 25 or later |
| Sodium | 0.8.x or 0.9.x (required) |
| Fabric API | Not required |

The same build works across all listed Minecraft versions; separate builds are not required.

Verified combinations:

- Minecraft 26.1.1 + Fabric Loader 0.20.1 + Fabric API 0.155.4+26.1.2 + Sodium 0.8.9
- Minecraft 26.2 + Fabric API 0.161.1+26.2 + Sodium 0.9.4-beta.1
- Minecraft 26.3 + Fabric API 0.169.0+26.3 + Sodium 0.9.4-beta.3

Minecraft 26.1 and 26.1.2 use the same screen APIs as 26.1.1 and are covered by the same build, but were not launched separately during testing.

## Installation

1. Install any version of Minecraft 26.1 through 26.3 and the corresponding version of Fabric Loader.
2. Place the Fabric version of Sodium 0.8.x or 0.9.x in the `mods` folder within the game directory.
3. Place this mod’s file `bsvsbn-1.1.0.jar` in the same `mods` folder.
4. Launch the game client.

## Usage

1. Open the “Options” screen.
2. Select “Video Settings...” to open the vanilla video settings screen.
3. At the bottom of this screen, select “Sodium Video Settings” to open the Sodium video settings screen.

The interface strings switch automatically according to the client language. English, Simplified Chinese, Polish, Brazilian Portuguese, and Russian text are currently provided.

## Download

Official releases are published via GitHub Releases:

<https://github.com/239LAN/better-sodium-video-settings-next/releases>

## Build

### Environment Requirements

- JDK 25
- The project’s bundled Gradle Wrapper (Gradle 9.8.2)

### Build Steps

```bash
./gradlew clean build
```

The build artifact is located at:

```text
build/libs/bsvsbn-1.1.0.jar
```

Minecraft 26.x no longer uses obfuscation mappings. This project uses Fabric Loom’s no-remap mode, so neither Yarn nor Mojang mappings are required.

### Directory Structure

```text
src/main/java/dev/pieman/mixins/   Mixin implementations
src/main/java/dev/pieman/util/      Cross-version screen utilities
src/main/resources/assets/bsvsbn/   Icons and language files
src/main/resources/bsvsbn.mixins.json
src/main/resources/fabric.mod.json
```

## Version Notes

`1.1.0` is the current version and supports Minecraft 26.1 through 26.3. `1.0.0` is retained as a historical release for Minecraft 26.3 and is still available on the Releases page.

## License

This project is licensed under the GNU Affero General Public License v3.0 (AGPL-3.0) from version `1.1.0`. See the `LICENSE` file for the full text.

The original project’s MIT license and copyright notice are preserved in `LICENSE-MIT`.

## Acknowledgements

- Original author: PiemanDev
- Translation contributors: gitq, Disguys, 菾凴

---

# Better Sodium Video Settings Button Next

## 项目简介

Better Sodium Video Settings Button Next（缩写 `bsvsbn`）是一款面向 Minecraft 26.1 至 26.3（Fabric）的客户端模组。其设计目标在于恢复原版“Video Settings”入口，并在保留原版视频设置界面结构的前提下，提供进入 Sodium 视频设置界面的独立入口。

本模组不修改 Sodium 的渲染行为，亦不替代 Sodium 的设置界面；其作用仅限于界面导航与入口整合。

## 分支信息

本项目是 Better Sodium Video Settings Button 的分支。

- Modrinth：<https://modrinth.com/mod/better-sodium-video-settings-button>
- GitHub：<https://github.com/piemanau/better-sodium-video-settings>
- 本分支：<https://github.com/239LAN/better-sodium-video-settings-next>

## 功能说明

1. **恢复原版入口**

   Minecraft 26.1 至 26.3 安装 Sodium 后，选项界面的“Video Settings”按钮通常直接进入 Sodium 设置界面。本模组将该按钮恢复为进入原版视频设置界面。

2. **提供 Sodium 入口**

   在原版视频设置界面底部新增“Sodium Video Settings”按钮。点击该按钮后，进入 Sodium 0.8.x 或 0.9.x 的视频设置界面。

3. **兼容 Reese's Sodium Options**

   若同时安装 Reese's Sodium Options，其界面接管逻辑保持有效，本模组无需额外配置。

4. **仅客户端**

   本模组仅在客户端加载，不适用于专用服务器。

## 兼容性

| 项目 | 要求 |
| --- | --- |
| Minecraft | 26.1、26.1.1、26.1.2、26.2、26.3 |
| 模组加载器 | Fabric Loader 0.20.1 及以上 |
| Java | Java 25 及以上 |
| Sodium | 0.8.x 或 0.9.x（必需） |
| Fabric API | 非必需 |

上述版本共用同一构建，无需按游戏版本分别安装。

已实测组合：

- Minecraft 26.1.1 + Fabric Loader 0.20.1 + Fabric API 0.155.4+26.1.2 + Sodium 0.8.9
- Minecraft 26.2 + Fabric API 0.161.1+26.2 + Sodium 0.9.4-beta.1
- Minecraft 26.3 + Fabric API 0.169.0+26.3 + Sodium 0.9.4-beta.3

Minecraft 26.1 与 26.1.2 使用与 26.1.1 相同的界面 API，由同一构建覆盖，但未单独启动测试。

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
src/main/java/dev/pieman/util/      跨版本切屏工具
src/main/resources/assets/bsvsbn/   图标与语言文件
src/main/resources/bsvsbn.mixins.json
src/main/resources/fabric.mod.json
```

## 版本说明

`1.1.0` 是当前版本，支持 Minecraft 26.1 至 26.3。`1.0.0` 作为面向 Minecraft 26.3 的历史版本保留在 Releases 页面。

## 许可证

本项目自 `1.1.0` 起采用 GNU Affero General Public License v3.0（AGPL-3.0），详见 `LICENSE` 文件。

原始项目代码的 MIT 许可证与版权声明保留于 `LICENSE-MIT` 文件。

## 致谢

- 原作者：PiemanDev
- 翻译贡献者：gitq、Disguys、菾凴
