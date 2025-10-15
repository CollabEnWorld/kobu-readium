package com.margelo.nitro.kobureadiumrn
  
import com.facebook.proguard.annotations.DoNotStrip

@DoNotStrip
class KobuReadiumRn : HybridKobuReadiumRnSpec() {
  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }
}
