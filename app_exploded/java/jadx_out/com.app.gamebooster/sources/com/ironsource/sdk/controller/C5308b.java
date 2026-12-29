package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.controller.C5328v;
import com.ironsource.sdk.utils.Logger;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* renamed from: com.ironsource.sdk.controller.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
class C5308b {

    /* renamed from: b */
    private static final String f37373b = "b";

    /* renamed from: a */
    private final C5328v.s f37374a;

    public C5308b(C5328v.s sVar) {
        this.f37374a = sVar;
    }

    /* renamed from: a */
    public synchronized void m23770a(String str, String str2) throws Exception {
        if (this.f37374a == null) {
            Logger.m24167e(f37373b, "!!! nativeAPI == null !!!");
            return;
        }
        Method declaredMethod = C5328v.s.class.getDeclaredMethod(str, String.class);
        if (declaredMethod.isAnnotationPresent(JavascriptInterface.class)) {
            declaredMethod.invoke(this.f37374a, str2);
        } else {
            throw new AccessControlException("Trying to access a private function: " + str);
        }
    }

    /* renamed from: b */
    public void m23771b(String str) {
        C5328v.s sVar = this.f37374a;
        if (sVar != null) {
            sVar.m24152v(str);
        }
    }

    /* renamed from: a */
    public void m23769a(String str) {
        C5328v.s sVar = this.f37374a;
        if (sVar != null) {
            sVar.m24151u(str);
        }
    }
}
