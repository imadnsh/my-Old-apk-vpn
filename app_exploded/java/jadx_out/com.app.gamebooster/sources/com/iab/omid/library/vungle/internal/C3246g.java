package com.iab.omid.library.vungle.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* renamed from: com.iab.omid.library.vungle.internal.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3246g {

    /* renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static C3246g f27840b = new C3246g();

    /* renamed from: a */
    private Context f27841a;

    private C3246g() {
    }

    /* renamed from: b */
    public static C3246g m17260b() {
        return f27840b;
    }

    /* renamed from: a */
    public Context m17261a() {
        return this.f27841a;
    }

    /* renamed from: a */
    public void m17262a(Context context) {
        this.f27841a = context != null ? context.getApplicationContext() : null;
    }
}
