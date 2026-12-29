package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴠ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4510 {

    /* renamed from: ﾇ */
    public static Handler f33040;

    /* renamed from: ﾒ */
    public final C4112 f33041;

    public C4510(Context context, String str, String str2) {
        this.f33041 = new C4112(context, str, str2);
    }

    /* renamed from: ﾒ */
    public static Handler m20869() {
        Handler handler;
        synchronized (C4510.class) {
            try {
                if (f33040 == null) {
                    HandlerThread handlerThread = new HandlerThread(StringFog.decrypt("NkvBvfKjb4wuWteZ8qh/\n", "fS6465PPGuk=\n"));
                    handlerThread.start();
                    f33040 = new Handler(handlerThread.getLooper());
                }
                handler = f33040;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* renamed from: ﾇ */
    public final void m20870(String str) {
        C4112 c4112 = this.f33041;
        c4112.getClass();
        try {
            C4053 c4053 = c4112.f31850;
            synchronized (c4053) {
                c4053.f31605.delete(C4053.f31604, StringFog.decrypt("pp78EHQ=\n", "zfuFLUujPyQ=\n"), new String[]{str});
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ﾒ */
    public final String m20871(String str) {
        C4112 c4112 = this.f33041;
        c4112.getClass();
        try {
            String m20636 = c4112.f31850.m20636(str);
            if (m20636 == null || TextUtils.isEmpty(m20636)) {
                return m20636;
            }
            try {
                return c4112.f31851.m20654(m20636);
            } catch (C4120 unused) {
                return "";
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: ﾒ */
    public final void m20872(String str, String str2) {
        C4112 c4112 = this.f33041;
        c4112.getClass();
        try {
            c4112.f31850.m20638(str, c4112.f31851.m20655(str2));
        } catch (Throwable unused) {
        }
    }
}
