package com.margelo.nitro.kobureadiumrn

import com.facebook.react.TurboReactPackage
import com.facebook.react.bridge.NativeModule
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.module.model.ReactModuleInfoProvider
import com.margelo.nitro.NitroModules

import kobureadiumrn.views.HybridKobuReadiumRnViewManager

class KobuReadiumRnPackage : TurboReactPackage() {
    override fun getModule(name: String, reactContext: ReactApplicationContext): NativeModule? {
        return null
    }

    override fun getReactModuleInfoProvider(): ReactModuleInfoProvider {
        return ReactModuleInfoProvider { HashMap() }
    }

    override fun createViewManagers(reactContext: ReactApplicationContext): List<ViewManager<*, *>> {
        return listOf(HybridKobuReadiumRnViewManager())
    }

    companion object {
        init {
            System.loadLibrary("kobureadiumrn")
        }
    }
}
