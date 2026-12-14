# AutoSwitchIME - 主索引

IntelliJ/VSCode 插件：Vim 模式切换时自动切换输入法中英文状态，并用光标颜色指示。

**当前版本**: v3.2.9

## 环境与专题

- 在 WSL 中使用 Docker 开发。开发环境只能安装在容器内，安装程序前必须取得用户同意。
- 操作代码、配置或执行构建、打包、发布前，按下表读取并执行所有命中模块的指令，不加载无关模块。模块规则补充全局约束，不得降低全局格式化和语言规范。
- 操作命令见 [GUIDE.md](GUIDE.md)，工具链与目标 IDE 版本按构建专题和实际构建配置核对。

| 模块 | 文件 | 职责 |
|------|------|------|
| 环境构建 | [`.codex/agents/env-build.md`](.codex/agents/env-build.md) | 工具链版本、Docker 构建、版本同步、打包校验、GitHub 发布 |
| IdeaVim 集成 | [`.codex/agents/ideavim-integration.md`](.codex/agents/ideavim-integration.md) | VimExtension、plugin.xml |
| 输入法控制 | [`.codex/agents/ime-control.md`](.codex/agents/ime-control.md) | ImeGateway、系统 Provider、输入法 Provider |
| UI/光标 | [`.codex/agents/ui-caret.md`](.codex/agents/ui-caret.md) | 光标颜色管理（IntelliJ+VSCode） |
| 设置面板 | [`.codex/agents/settings.md`](.codex/agents/settings.md) | 配置项、正则规则（IntelliJ+VSCode） |
| 已知问题 | [`.codex/agents/issues.md`](.codex/agents/issues.md) | 版本日志、待完成、已知 bug |
| 架构设计 | Obsidian `技术/自研规划/AutoSwitchIME/流程设计.md` | 输入法接管、Coordinator、多编辑器调度与项目结构；设计文档直接放在项目笔记根目录，不重复增加“项目规划/输入法接管”层级 |

## 开发约束

- 输入状态必须取自焦点校验后的输入法级可选能力或系统级默认能力，不信任状态文件；Rime 通过 Lua 命名共享内存提供状态，Windows 默认实现读取系统 IME 与物理 CapsLock。
- VSCode 与 IntelliJ 行为一致，操作系统差异和输入法差异分别在两级 Provider 隔离。
- 整体架构固定分为输入监控、输入切换处理、光标颜色处理三部分；三者只通过 `ImeState` 和 Coordinator 事件协作，不得互相读取平台实现细节。
- `ImeGateway` 按单项能力合并两级 Provider：输入法级已实现则优先使用，未实现才使用系统级；专用切换执行失败不得静默降级。
- 已声明的输入法级状态源不可用时必须暂停插件动作和光标更新；只有未实现专用状态源或可用快照缺少单项字段时才能使用系统级能力。
- 操作系统通过 `SystemImeProvider` 和 Registry 扩展，输入法通过 `ImeProvider` 和 Registry 按需实现；未实现的输入法不得出现在可选列表。
- 光标颜色只绑定当前实际 `ImeState`，不得附加 Vim 模式、规则动作、焦点或其他显示条件。
- 动作目标、命令成功结果和临时确认状态不得写入 `ImeState`；光标只能在输入法或系统状态源回读实际值后更新。
- 所有原生 Win32 调用集中在 `ime-sys/`。
