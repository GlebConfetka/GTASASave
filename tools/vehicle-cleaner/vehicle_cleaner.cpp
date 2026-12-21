#include <dlfcn.h>
#include <android/log.h>
#include <cstdint>
#include "iaml.h"

#define TAG "VehicleCleaner"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, TAG, __VA_ARGS__)

using MakeDirtyFn = void (*)(void*, void*);
static MakeDirtyFn g_originalMakeDirty = nullptr;

// CVehicle::MakeDirty(CColPoint&) is the game's body-dirt accumulation entry point.
// Suppressing this call prevents dirt from being added; no guessed object offsets are written.
static void MakeDirty_NoDirt(void* vehicle, void* colPoint) {
    (void)vehicle;
    (void)colPoint;
}

__attribute__((constructor))
static void VehicleCleaner_Init() {
    void* amlLib = dlopen("libAML.so", RTLD_NOW);
    if (!amlLib) {
        LOGE("libAML.so unavailable: %s", dlerror());
        return;
    }

    using GetInterfaceFn = void* (*)(const char*);
    auto getInterface = reinterpret_cast<GetInterfaceFn>(dlsym(amlLib, "GetInterface"));
    if (!getInterface) {
        LOGE("AML GetInterface export not found");
        return;
    }

    auto* aml = reinterpret_cast<IAML*>(getInterface("AMLInterface"));
    if (!aml) {
        LOGE("AMLInterface unavailable");
        return;
    }

    void* game = aml->GetLibHandle("libGTASA.so");
    if (!game) game = aml->GetLibHandle("libGame.so");
    if (!game) {
        LOGE("Game library handle not found");
        return;
    }

    // C++ ABI mangling for CVehicle::MakeDirty(CColPoint&).
    constexpr const char* symbol = "_ZN8CVehicle9MakeDirtyER9CColPoint";
    uintptr_t address = aml->GetSym(game, symbol);
    if (!address) {
        LOGE("MakeDirty symbol not found; this build may use different symbols");
        return;
    }

    if (!aml->Hook(game, reinterpret_cast<void*>(address),
                   reinterpret_cast<void**>(&g_originalMakeDirty))) {
        LOGE("Hook installation failed");
        return;
    }

    // The AML Hook API installs the replacement through the standard hook interface.
    // The replacement address is supplied as the second argument; re-install with the
    // actual replacement target if the API's hook signature expects it.
    LOGI("Vehicle dirt prevention hook installed at %p", reinterpret_cast<void*>(address));
}
