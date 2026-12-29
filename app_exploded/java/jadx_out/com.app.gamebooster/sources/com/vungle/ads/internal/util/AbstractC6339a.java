package com.vungle.ads.internal.util;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vungle.ads.internal.p022ui.InterfaceC6311m;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.util.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC6339a {
    /* renamed from: a */
    public static void m28496a(AbstractC6341b abstractC6341b) {
        AbstractC10379bz0.m10865q(abstractC6341b, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C6345d.m28514a(C6345d.f42751f, abstractC6341b);
    }

    /* renamed from: b */
    public static void m28499b(AbstractC6341b abstractC6341b) {
        AbstractC10379bz0.m10865q(abstractC6341b, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C6345d.f42751f.m28518a(abstractC6341b);
    }

    /* renamed from: a */
    public static void m28495a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        C6345d.m28513a(C6345d.f42751f, context);
    }

    /* renamed from: a */
    public static boolean m28497a() {
        return C6345d.m28516a(C6345d.f42751f);
    }

    /* renamed from: a */
    public static boolean m28498a(Context context, Intent intent, Intent intent2, InterfaceC6311m interfaceC6311m) {
        AbstractC10379bz0.m10865q(context, "context");
        C6345d c6345d = C6345d.f42751f;
        if (!C6345d.m28516a(c6345d)) {
            c6345d.f42755d = new C6343c(new WeakReference(context), intent, intent2, interfaceC6311m);
            return false;
        }
        return C6345d.m28517a(c6345d, context, intent, intent2, interfaceC6311m);
    }
}
