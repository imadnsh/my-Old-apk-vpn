package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Process;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.Thread;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ọ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4614 implements Thread.UncaughtExceptionHandler {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4490 f33546;

    public C4614(C4490 c4490) {
        this.f33546 = c4490;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            AbstractC4831.m21034(StringFog.decrypt("3du7SfgAoHTv\n", "nLXaJYF0yRc=\n"), StringFog.decrypt("PvZGz0vPiz1L/V3NW9iXIAT2\n", "a5glrj6o40k=\n"), StringFog.decrypt("edIdJUB4dVhG\n", "LaB8RiUaFDs=\n"), th, null, null, false, false, false);
        } catch (Throwable unused) {
        }
        this.f33546.m20851();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f33546.f33005;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        try {
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (SecurityException unused2) {
        }
    }
}
