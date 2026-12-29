package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.ads.UnityAds;
import kotlin.Lazy;
import p000.AbstractC13019s81;
import p000.C12125mj0;

/* renamed from: com.ironsource.Jg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3465Jg implements InterfaceC3429Hg {

    /* renamed from: a */
    public static final C3465Jg f28785a = new C3465Jg();

    /* renamed from: b */
    private static final Lazy f28786b = AbstractC13019s81.m34078U(new C12125mj0(17));

    private C3465Jg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final String m18729b() {
        try {
            UnityAds unityAds = UnityAds.INSTANCE;
            Object invoke = UnityAds.class.getMethod(C3447Ig.f28626b, null).invoke(null, null);
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.INTERNAL.warning(th.getMessage());
            return null;
        }
    }

    @Override // com.ironsource.InterfaceC3429Hg
    /* renamed from: a */
    public String mo18551a() {
        return (String) f28786b.getValue();
    }
}
