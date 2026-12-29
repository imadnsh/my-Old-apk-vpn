package com.margelo.nitro.mmkv;

import androidx.annotation.Keep;
import com.facebook.react.bridge.ReactApplicationContext;
import com.margelo.nitro.NitroModules;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.InterfaceC7679mV;

@Keep
@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, m32050d2 = {"Lcom/margelo/nitro/mmkv/HybridMMKVPlatformContext;", "Lcom/margelo/nitro/mmkv/HybridMMKVPlatformContextSpec;", "<init>", "()V", "getBaseDirectory", "", "getAppGroupDirectory", "react-native-mmkv_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HybridMMKVPlatformContext extends HybridMMKVPlatformContextSpec {
    @Override // com.margelo.nitro.mmkv.HybridMMKVPlatformContextSpec
    public String getAppGroupDirectory() {
        throw new Error("getAppGroupDirectory() is not supported on Android! It's iOS only.");
    }

    @Override // com.margelo.nitro.mmkv.HybridMMKVPlatformContextSpec
    public String getBaseDirectory() {
        NitroModules.Companion.getClass();
        ReactApplicationContext reactApplicationContext = NitroModules.applicationContext;
        if (reactApplicationContext != null) {
            return AbstractC0804Lz.m4593j(reactApplicationContext.getFilesDir().getAbsolutePath(), "/mmkv");
        }
        throw new Error("Cannot get MMKV base directory - No Android Context available!");
    }
}
