package io.sentry.react;

import com.facebook.react.module.model.ReactModuleInfo;
import java.util.HashMap;
import java.util.Map;
import p000.InterfaceC14003yA1;

/* renamed from: io.sentry.react.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C7330i implements InterfaceC14003yA1 {
    @Override // p000.InterfaceC14003yA1
    /* renamed from: a */
    public final Map mo1277a() {
        HashMap hashMap = new HashMap();
        hashMap.put(NativeRNSentrySpec.NAME, new ReactModuleInfo(NativeRNSentrySpec.NAME, NativeRNSentrySpec.NAME, false, false, false, true));
        hashMap.put("RNSentryReplayMask", new ReactModuleInfo("RNSentryReplayMask", "RNSentryReplayMask", false, false, false, true));
        hashMap.put("RNSentryReplayUnmask", new ReactModuleInfo("RNSentryReplayUnmask", "RNSentryReplayUnmask", false, false, false, true));
        return hashMap;
    }
}
