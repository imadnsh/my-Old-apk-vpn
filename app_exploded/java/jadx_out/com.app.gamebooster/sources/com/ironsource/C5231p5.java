package com.ironsource;

import android.content.Context;
import p000.AbstractC10379bz0;
import p000.C10987fk0;

/* renamed from: com.ironsource.p5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5231p5 {

    /* renamed from: a */
    public static final C5231p5 f36989a = new C5231p5();

    private C5231p5() {
    }

    /* renamed from: a */
    private final int m23394a(Context context, int i) {
        return C10987fk0.m29576l0(i / context.getResources().getDisplayMetrics().density);
    }

    /* renamed from: b */
    public final int m23396b(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return m23394a(context, context.getResources().getDisplayMetrics().widthPixels);
    }

    /* renamed from: a */
    public final int m23395a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return m23394a(context, context.getResources().getDisplayMetrics().heightPixels);
    }
}
