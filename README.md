# nomovementcheck

## English

English | [中文](#中文)

A simple server-side Fabric mod for Minecraft: Java Edition that makes the server completely trust the client on movement and position.

For the players it applies to, the server accepts every position and movement the client reports. It never sets them back or kicks them because of how they moved. Players who are not covered keep the vanilla checks unchanged.

Clients do not need the mod. Installing it on a client as well adds a settings screen for server operators.

## Warning

A player this mod applies to can fly, pass through blocks, move at any speed, and teleport with a modified client, and the server will not object. Enable it only for players you trust.

## What it removes

For the players it applies to, the server no longer:

- sets back players or vehicles that moved too quickly;
- sets back players or vehicles whose reported position differs from the server's own simulation ("moved wrongly"), or that moved into blocks;
- kicks players for floating, on foot or in a vehicle;
- kicks players for sending more than one position per tick;
- kicks players for sending positions that are not numbers, or teleport confirmations it was not waiting for. These packets are ignored instead;
- sets back players who move while asleep. The server adopts their position;
- resets the vehicle of a passenger who moves it without controlling it. The server moves the vehicle.

A single move that is longer than vanilla would ever accept is applied as a teleport: blocks along the way, such as pressure plates or water that would break a fall, do not take effect.

These parts of vanilla stay as they are for everyone:

- The coordinate range. Positions beyond X/Z ±30,000,000 or Y ±20,000,000 are clamped to it.
- Teleports started by the server, such as `/tp`, ender pearls, portals, and respawning. The server ignores movement until the client has confirmed the teleport.
- Everything that is not movement, such as reach and interaction checks.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) and [Fabric API](https://modrinth.com/mod/fabric-api) on the server.
2. Download the jar from this repository's [Releases](https://github.com/urntt/nomovementcheck/releases) page. Each release supports a single Minecraft version, shown after the `+` in its version number. For example, `1.0.0+26.3` is for Minecraft 26.3.
3. Put the jar into the server's `mods` folder.

To use the settings screen, also put the jar and Fabric API into the `mods` folder of your client. [OneConfig](https://modrinth.com/mod/oneconfig) is optional on the client: when installed, it lists the mod too. The mod works the same way in singleplayer and on LAN worlds.

## Usage

The mod does nothing until an operator enables it. Once enabled, it applies to every player by default.

Whether the mod applies to a player is decided by three settings:

| Setting | Meaning | Default |
| --- | --- | --- |
| `enabled` | Turns the whole mod on or off. While it is off, every player keeps the vanilla checks. | `false` |
| `default` | Whether the mod applies to players who have no setting of their own. | `true` |
| Player settings | Each player is `default` (follows `default` above), `true`, or `false`. `true` and `false` override the default for that player. | `default` |

For example, to trust only a few players, set `default` to `false` and set those players to `true`. To trust everyone except a few, leave `default` at `true` and set those players to `false`.

### Command

The command requires permission level 4 (server owners and the server console).

| Command | Effect |
| --- | --- |
| `/nomovementcheck` | Shows the current settings. |
| `/nomovementcheck enabled [true\|false]` | Shows or sets `enabled`. |
| `/nomovementcheck default [true\|false]` | Shows or sets `default`. |
| `/nomovementcheck player <targets>` | Shows what applies to the players. |
| `/nomovementcheck player <targets> default` | Makes the players follow `default`, removing their own setting. |
| `/nomovementcheck player <targets> true\|false` | Gives the players their own setting. |
| `/nomovementcheck player list` | Lists the players that have their own setting. |
| `/nomovementcheck player clear` | Removes every player's own setting. |

`<targets>` accepts player names, including players who are offline, and selectors such as `@a`.

### Settings screen

On a client that has the mod, bind the **Open Settings** key under **nomovementcheck** in **Options → Controls → Key Binds**. It is unbound by default.

Pressing the key opens the settings screen if you have permission level 4 on the server. The screen changes the same settings as the command, shows every online player, and lets you add offline players by name. Without the permission, or on a server that does not run the mod, you get a message instead.

With OneConfig installed, nomovementcheck also appears in OneConfig's mod list. Its **Server Settings** button does the same as the key: it opens the settings screen of the server you are playing on. OneConfig's **Open original menu** for the mod does the same. The key binding keeps working as before.

### Configuration file

The settings are saved to `config/nomovementcheck.json` on the server whenever they change:

```json
{
  "enabled": true,
  "default": false,
  "players": [
    {
      "uuid": "a8edbef7-b3bd-46a5-89c2-9da6c276ca72",
      "name": "urntt",
      "value": true
    }
  ]
}
```

The file is read when the server starts. Players are identified by `uuid`; `name` is only used for display.

## Development

Building requires the JDK version set by `java_version` in `gradle.properties`.

Build the mod:

```bash
./gradlew build
```

The jar is written to `build/libs/`.

Run the client game tests, once without OneConfig and once with it:

```bash
./gradlew runClientGameTest
```

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

They start Minecraft together with a dedicated server and connect to it. For each movement check, the client cheats the way a modified client would, and the tests verify that the server reacts as vanilla does while the mod does not apply to the player and accepts the movement while it does. They also cover the command, the permission level, the key binding, the settings screen, and the saved configuration. With `-PoneConfigRuntime=true`, the development client and the tests run with OneConfig, and the tests also check the mod's entry in it. With OneConfig loaded, a failing test does not close the game, so stop the run if it does not finish.

The game tests need a display. On a headless Linux machine, run them under Xvfb. Xvfb offers no sRGB-capable OpenGL visuals, so install Mesa's Vulkan driver (`mesa-vulkan-drivers` on Ubuntu) for the game to fall back to. It renders on the CPU, which the game only accepts with the system property `renderpearl.vulkan.allowcpudevice`; `build.gradle` sets it for the client game test run:

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

Screenshots taken by the tests are saved to `build/run/clientGameTest/screenshots/`.

## License

[MIT](LICENSE)

## 中文

[English](#english) | 中文

一个让服务器在移动和位置上完全信任客户端的简单 Fabric 服务端模组，适用于 Minecraft: Java Edition。

对于该模组适用的玩家，服务器会接受客户端报告的每一个位置和每一次移动，永远不会因为他们的移动方式而把他们拉回或踢出。不在适用范围内的玩家仍然保留原版的检查，不受任何影响。

客户端不需要安装该模组。在客户端上也安装它，可以为服务器管理员添加一个设置界面。

## 警告

该模组适用的玩家可以使用修改过的客户端飞行、穿过方块、以任意速度移动和传送，而服务器不会阻止。请只为你信任的玩家启用它。

## 移除的检查

对于该模组适用的玩家，服务器不再会：

- 把移动过快的玩家或载具拉回；
- 把报告的位置与服务器自身模拟结果不同（“moved wrongly”）或移动进方块的玩家或载具拉回；
- 因为玩家在步行或乘坐载具时悬空而将其踢出；
- 因为玩家在一个游戏刻内发送了多个位置而将其踢出；
- 因为玩家发送了不是数字的位置，或者服务器并未在等待的传送确认而将其踢出。这些数据包会被忽略；
- 把睡觉时移动的玩家拉回。服务器会采用他们的位置；
- 在乘客没有控制载具却移动了载具时重置载具。服务器会移动该载具。

如果单次移动的距离超过了原版在任何情况下都会接受的范围，这次移动会被当作传送处理：沿途的方块（例如压力板，或可以缓冲摔落的水）都不会生效。

原版的以下部分对所有人保持不变：

- 坐标范围。超出 X/Z ±30,000,000 或 Y ±20,000,000 的位置会被限制在这个范围内。
- 由服务器发起的传送，例如 `/tp`、末影珍珠、传送门和重生。在客户端确认传送之前，服务器会忽略移动。
- 所有与移动无关的内容，例如触及距离检查和交互检查。

## 安装

1. 在服务器上安装 [Fabric Loader](https://fabricmc.net/use/) 和 [Fabric API](https://modrinth.com/mod/fabric-api)。
2. 从仓库的[发布页](https://github.com/urntt/nomovementcheck/releases)下载模组。每个模组版本都支持一个特定的 Minecraft 版本（模组版本号中加号后面那部分就对应这个版本的模组支持的 Minecraft 版本，比如模组版本 `1.0.0+26.3` 对应 Minecraft 26.3）。
3. 将下载的模组 jar 放进服务器的 `mods` 文件夹。

如需使用设置界面，还需要把模组 jar 和 Fabric API 放进你客户端的 `mods` 文件夹。客户端上可选安装 [OneConfig](https://modrinth.com/mod/oneconfig)，安装后，OneConfig 中也会列出该模组。该模组在单人游戏和局域网世界中的工作方式相同。

## 使用

在管理员启用之前，该模组不会起任何作用。启用后，它默认适用于所有玩家。

该模组是否适用于某个玩家由三项设置决定：

| 设置 | 说明 | 默认值 |
| --- | --- | --- |
| `enabled` | 开启或关闭整个模组。关闭时，所有玩家都保留原版的检查。 | `false` |
| `default` | 该模组是否适用于没有单独设置的玩家。 | `true` |
| 玩家设置 | 每个玩家的设置为 `default`（跟随上面的 `default`）、`true` 或 `false`。`true` 和 `false` 会覆盖该玩家的默认值。 | `default` |

例如，如果只想信任少数几个玩家，可以把 `default` 设为 `false`，再把这些玩家设为 `true`。如果想信任除少数几个玩家以外的所有人，可以让 `default` 保持为 `true`，再把这些玩家设为 `false`。

### 命令

该命令需要 4 级权限（服务器所有者和服务器控制台）。

| 命令 | 效果 |
| --- | --- |
| `/nomovementcheck` | 显示当前设置。 |
| `/nomovementcheck enabled [true\|false]` | 显示或设置 `enabled`。 |
| `/nomovementcheck default [true\|false]` | 显示或设置 `default`。 |
| `/nomovementcheck player <targets>` | 显示适用于这些玩家的设置。 |
| `/nomovementcheck player <targets> default` | 让这些玩家跟随 `default`，并移除他们的单独设置。 |
| `/nomovementcheck player <targets> true\|false` | 为这些玩家添加单独设置。 |
| `/nomovementcheck player list` | 列出所有有单独设置的玩家。 |
| `/nomovementcheck player clear` | 移除所有玩家的单独设置。 |

`<targets>` 接受玩家名（包括不在线的玩家）和 `@a` 等选择器。

### 设置界面

在安装了该模组的客户端上，在**选项 → 按键控制 → 按键绑定**中的 **nomovementcheck** 分类下绑定**打开设置**按键。该按键默认未绑定。

如果你在服务器上拥有 4 级权限，按下该按键会打开设置界面。设置界面修改的设置与命令相同，会显示所有在线玩家，并且可以按名称添加不在线的玩家。如果没有该权限，或者服务器没有运行该模组，你会收到一条提示信息。

安装了 OneConfig 后，nomovementcheck 也会出现在 OneConfig 的模组列表中。它的**服务器设置**按钮与按键的作用相同：打开你当前所在服务器的设置界面。OneConfig 中该模组的 **Open original menu** 也有同样的作用。按键绑定仍然照常可用。

### 配置文件

每次设置发生变化时，设置都会保存到服务器上的 `config/nomovementcheck.json`：

```json
{
  "enabled": true,
  "default": false,
  "players": [
    {
      "uuid": "a8edbef7-b3bd-46a5-89c2-9da6c276ca72",
      "name": "urntt",
      "value": true
    }
  ]
}
```

服务器启动时会读取该文件。玩家通过 `uuid` 识别，`name` 只用于显示。

## 开发

构建模组需要使用 `gradle.properties` 中 `java_version` 指定的 JDK 版本。

构建模组：

```bash
./gradlew build
```

生成的 jar 文件位于 `build/libs/`。

运行客户端游戏测试，一次不加载 OneConfig，一次加载 OneConfig：

```bash
./gradlew runClientGameTest
```

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

测试会同时启动 Minecraft 和一个专用服务器，并连接到该服务器。对于每一项移动检查，客户端都会像修改过的客户端那样作弊，测试会验证：当该模组不适用于玩家时，服务器的反应与原版相同；当该模组适用时，服务器会接受这次移动。测试还会覆盖命令、权限等级、按键绑定、设置界面以及配置文件的保存情况。使用 `-PoneConfigRuntime=true` 时，开发客户端和测试会加载 OneConfig 运行，测试还会检查该模组在 OneConfig 中的条目。加载 OneConfig 时，测试失败不会关闭游戏，因此如果测试一直没有结束，请手动停止运行。

游戏测试需要图形显示环境。在无图形界面的 Linux 机器上，需要通过 Xvfb 运行测试。由于 Xvfb 不提供支持 sRGB 的 OpenGL 图形配置，因此需要安装 Mesa 的 Vulkan 驱动（Ubuntu 上的软件包为 `mesa-vulkan-drivers`），供游戏回退使用。它使用 CPU 进行渲染，而游戏只有在设置了系统属性 `renderpearl.vulkan.allowcpudevice` 时才会接受这种渲染方式，`build.gradle` 会为客户端游戏测试设置该属性：

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

测试生成的截图保存在 `build/run/clientGameTest/screenshots/`。

## 许可证

[MIT](LICENSE)
