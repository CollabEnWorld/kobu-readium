#include <jni.h>
#include "kobureadiumrnOnLoad.hpp"

JNIEXPORT jint JNICALL JNI_OnLoad(JavaVM* vm, void*) {
  return margelo::nitro::kobureadiumrn::initialize(vm);
}
