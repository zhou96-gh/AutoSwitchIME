package com.auto_switch_ime.adapter

import com.auto_switch_ime.core.util.Logger
import com.auto_switch_ime.settings.AutoSwitchIMESettings
import com.intellij.openapi.diagnostic.thisLogger

/**
 * IntelliJ 平台日志实现
 * 将核心库的 Logger 接口桥接到 IntelliJ 日志系统
 */
object IntelliJLogger : Logger {
    override fun info(msg: String) {
        if (!isEnabled { it.logInfo }) return
        thisLogger().info("[AutoSwitchIME] $msg")
    }

    override fun warn(msg: String, e: Throwable?) {
        if (!isEnabled { it.logWarn }) return
        if (e != null) {
            thisLogger().warn("[AutoSwitchIME] $msg", e)
        } else {
            thisLogger().warn("[AutoSwitchIME] $msg")
        }
    }

    override fun debug(msg: String) {
        if (!isEnabled { it.logDebug }) return
        thisLogger().debug("[AutoSwitchIME] $msg")
    }

    override fun error(msg: String, e: Throwable?) {
        if (!isEnabled { it.logError }) return
        if (e != null) {
            thisLogger().error("[AutoSwitchIME] $msg", e)
        } else {
            thisLogger().error("[AutoSwitchIME] $msg")
        }
    }

    private fun isEnabled(selector: (AutoSwitchIMESettings) -> Boolean): Boolean {
        return runCatching { selector(AutoSwitchIMESettings.instance) }.getOrDefault(false)
    }
}
