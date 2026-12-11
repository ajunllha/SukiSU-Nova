package com.kaer.starsu.data.repository

import com.kaer.starsu.data.model.Module
import com.kaer.starsu.data.model.ModuleUpdateInfo

interface ModuleRepository {
    suspend fun getModules(): Result<List<Module>>
    suspend fun checkUpdate(module: Module): Result<ModuleUpdateInfo>
}
