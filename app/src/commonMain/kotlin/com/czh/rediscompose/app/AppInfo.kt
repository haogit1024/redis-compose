package com.czh.rediscompose.app

/** Single source for the app name, version, repository and config location shown in the UI. */
object AppInfo {
    const val NAME = "Redis Compose"
    const val VERSION = AppVersion.VERSION
    const val SHORT_VERSION = AppVersion.SHORT_VERSION
    const val CONFIG_DIR = "~/.redis-compose/"
    const val REPOSITORY_URL = "https://github.com/haogit1024/redis-compose"
}
