package com.vungle.ads.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.p0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6193p0 {

    /* renamed from: a */
    public final Context f42360a;

    /* renamed from: b */
    public final DisplayMetrics f42361b;

    public C6193p0(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f42360a = context;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f42361b = displayMetrics;
        Object systemService = context.getSystemService("window");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6193p0) && AbstractC10379bz0.m10859k(this.f42360a, ((C6193p0) obj).f42360a);
    }

    public final int hashCode() {
        return this.f42360a.hashCode();
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("DeviceScreenInfo(context=");
        m17298a.append(this.f42360a);
        m17298a.append(')');
        return m17298a.toString();
    }
}
