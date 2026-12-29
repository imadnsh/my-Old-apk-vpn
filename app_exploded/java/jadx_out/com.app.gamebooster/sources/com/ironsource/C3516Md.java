package com.ironsource;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.ironsource.environment.ContextProvider;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Md */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3516Md {

    /* renamed from: a */
    public static final C3516Md f28990a = new C3516Md();

    private C3516Md() {
    }

    /* renamed from: a */
    private final String m19057a() {
        String processName;
        processName = Application.getProcessName();
        return processName == null ? "" : processName;
    }

    /* renamed from: b */
    public final C3450J1 m19058b() {
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        String packageName = applicationContext != null ? applicationContext.getPackageName() : null;
        if (packageName == null) {
            packageName = "";
        }
        String m19057a = Build.VERSION.SDK_INT >= 28 ? m19057a() : packageName;
        return new C3450J1(m19057a, packageName.length() > 0 && AbstractC10379bz0.m10859k(m19057a, packageName));
    }
}
