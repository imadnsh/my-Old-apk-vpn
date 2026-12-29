package com.iab.omid.library.applovin.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* renamed from: com.iab.omid.library.applovin.internal.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3177g {

    /* renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static C3177g f27672b = new C3177g();

    /* renamed from: a */
    private Context f27673a;

    private C3177g() {
    }

    /* renamed from: b */
    public static C3177g m16946b() {
        return f27672b;
    }

    /* renamed from: a */
    public Context m16947a() {
        return this.f27673a;
    }

    /* renamed from: a */
    public void m16948a(Context context) {
        this.f27673a = context != null ? context.getApplicationContext() : null;
    }
}
