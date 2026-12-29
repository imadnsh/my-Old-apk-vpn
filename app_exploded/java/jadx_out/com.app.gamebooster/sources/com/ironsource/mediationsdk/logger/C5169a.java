package com.ironsource.mediationsdk.logger;

import android.os.Looper;
import android.util.Log;
import com.ironsource.C5126m4;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.mediationsdk.logger.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5169a extends IronSourceLogger {

    /* renamed from: c */
    public static final String f36453c = "console";

    /* renamed from: d */
    public static final String f36454d = "LevelPlaySDK: ";

    private C5169a() {
        super("console");
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
        StringBuilder sb = new StringBuilder("UIThread: ");
        sb.append(Looper.getMainLooper() == Looper.myLooper());
        sb.append(" ");
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder("Activity: ");
        sb3.append(ContextProvider.getInstance().getCurrentActiveActivity() != null ? Integer.valueOf(ContextProvider.getInstance().getCurrentActiveActivity().hashCode()) : Boolean.FALSE);
        sb3.append(" ");
        String sb4 = sb3.toString();
        if (i == 0) {
            Log.v(f36454d + ironSourceTag, sb2 + sb4 + str);
            return;
        }
        if (i != 1) {
            if (i == 2) {
                Log.w(f36454d + ironSourceTag, str);
                return;
            } else if (i == 3) {
                Log.e(f36454d + ironSourceTag, str);
                return;
            } else if (i != 4) {
                return;
            }
        }
        Log.i(f36454d + ironSourceTag, str);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, ":stacktrace[");
        m4816w.append(Log.getStackTraceString(th));
        m4816w.append(C5126m4.j.f36039e);
        log(ironSourceTag, m4816w.toString(), 3);
    }

    public C5169a(int i) {
        super("console", i);
    }
}
