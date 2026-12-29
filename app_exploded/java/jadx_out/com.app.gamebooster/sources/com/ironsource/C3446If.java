package com.ironsource;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import p000.AbstractC10379bz0;
import p000.E12;

/* renamed from: com.ironsource.If */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3446If implements InterfaceC3522N1 {

    /* renamed from: a */
    public static final C3446If f28623a = new C3446If();

    /* renamed from: b */
    private static final String f28624b = "anr_reporter_watermark";

    private C3446If() {
    }

    @Override // com.ironsource.InterfaceC3522N1
    /* renamed from: a */
    public long mo18653a() {
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        if (applicationContext == null) {
            return -1L;
        }
        String m23050c = IronSourceUtils.m23050c(applicationContext, f28624b, "");
        AbstractC10379bz0.m10864p(m23050c, "getStringFromSharedPrefs(...)");
        Long m1737x0 = E12.m1737x0(m23050c);
        if (m1737x0 != null) {
            return m1737x0.longValue();
        }
        return -1L;
    }

    @Override // com.ironsource.InterfaceC3522N1
    /* renamed from: a */
    public void mo18654a(long j) {
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        IronSourceUtils.m23068f(applicationContext, f28624b, String.valueOf(j));
    }
}
