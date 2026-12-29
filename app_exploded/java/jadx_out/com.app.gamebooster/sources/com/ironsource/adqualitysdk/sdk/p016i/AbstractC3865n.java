package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC3865n {

    /* renamed from: ｋ */
    public static final ScheduledExecutorService f30856;

    /* renamed from: ﾇ */
    public static final Handler f30857;

    /* renamed from: ﾒ */
    public static final Handler f30858 = new Handler(Looper.getMainLooper());

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    static {
        /*
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC3865n.f30858 = r0
            r0 = 0
        Lc:
            r1 = 0
            r2 = 3
            if (r0 >= r2) goto L5a
            android.os.HandlerThread r2 = new android.os.HandlerThread     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "uNmPbGCaN/aN/w==\n"
            java.lang.String r4 = "7JvNKzTyRZM=\n"
            java.lang.String r3 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L2a
            r2.start()     // Catch: java.lang.Throwable -> L2b
            android.os.Handler r3 = new android.os.Handler     // Catch: java.lang.Throwable -> L2b
            android.os.Looper r4 = r2.getLooper()     // Catch: java.lang.Throwable -> L2b
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L2b
            goto L5b
        L2a:
            r2 = r1
        L2b:
            r3 = 1
            if (r2 == 0) goto L31
            r2.quitSafely()     // Catch: java.lang.Throwable -> L47
        L31:
            java.lang.String r2 = "14WcnQTaEtbvsomj\n"
            java.lang.String r4 = "luHN6GW2e6I=\n"
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r2, r4)     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = "6VGiGM0iPKTAEKgGzSdotY9SqhfDIW6/2l6vVMAncrTDVblYiDR5pN1JohrPaDL+\n"
            java.lang.String r5 = "rzDLdKhGHNA=\n"
            java.lang.String r4 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> L47
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC4050.m20629(r2, r4, r3)     // Catch: java.lang.Throwable -> L47
            int r0 = r0 + 1
            goto Lc
        L47:
            java.lang.String r0 = "mMoHpFJzf12g/RKa\n"
            java.lang.String r2 = "2a5W0TMfFik=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r2)
            java.lang.String r2 = "uFIH9C5W1dyREw3qLlOBzd5RD/sgVYfHi10KuCNTm8ySVhw=\n"
            java.lang.String r4 = "/jNumEsy9ag=\n"
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r2, r4)
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC4050.m20629(r0, r2, r3)
        L5a:
            r3 = r1
        L5b:
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC3865n.f30857 = r3
            if (r3 != 0) goto L63
            java.util.concurrent.ScheduledExecutorService r1 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor()
        L63:
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC3865n.f30856 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.AbstractC3865n.<clinit>():void");
    }

    /* renamed from: ﻛ */
    public static void m20532(AbstractRunnableC4637 abstractRunnableC4637) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            abstractRunnableC4637.run();
        } else {
            m20534(abstractRunnableC4637);
        }
    }

    /* renamed from: ｋ */
    public static void m20533(AbstractRunnableC4637 abstractRunnableC4637) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m20536(abstractRunnableC4637);
        } else {
            abstractRunnableC4637.run();
        }
    }

    /* renamed from: ﾇ */
    public static void m20535(AbstractRunnableC4637 abstractRunnableC4637, long j) {
        try {
            f30858.postDelayed(abstractRunnableC4637, j);
        } catch (Throwable unused) {
            AbstractC4050.m20629(StringFog.decrypt("YdlLomTgbKZZ7l6c\n", "IL0a1wWMBdI=\n"), StringFog.decrypt("G8Kg1Lvy9lEyg7nXreL2QTjPqMG78vZKM4Ok2bf49lE10azZug==\n", "XaPJuN6W1iU=\n"), false);
        }
    }

    /* renamed from: ﾒ */
    public static void m20537(AbstractRunnableC4637 abstractRunnableC4637, long j) {
        try {
            Handler handler = f30857;
            if (handler != null) {
                handler.postDelayed(abstractRunnableC4637, j);
                return;
            }
            ScheduledExecutorService scheduledExecutorService = f30856;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.schedule(abstractRunnableC4637, j, TimeUnit.MILLISECONDS);
            } else {
                AbstractC4050.m20629(StringFog.decrypt("NAIUrcK7wnoMNQGT\n", "dWZF2KPXqw4=\n"), StringFog.decrypt("vnwRmyy2yZGCfESXKfXKl553XZw/9c2E0HVQlSG3w5WbM1SBKLbXgp9hEZg7tMuakXFdnA==\n", "8BMx+U3VovY=\n"), false);
            }
        } catch (Throwable unused) {
            AbstractC4050.m20629(StringFog.decrypt("IyWS04Bi1VYbEoft\n", "YkHDpuEOvCI=\n"), StringFog.decrypt("NEWi4mldI5gdBLvhf00jiBdIqvdpXSODHASp729SZJ4dUaXqLFFighZIrvw=\n", "ciTLjgw5A+w=\n"), false);
        }
    }

    /* renamed from: ﾇ */
    public static void m20534(AbstractRunnableC4637 abstractRunnableC4637) {
        try {
            f30858.post(abstractRunnableC4637);
        } catch (Throwable unused) {
            AbstractC4050.m20629(StringFog.decrypt("EinTTB5P2lsqHsZy\n", "U02COX8jsy8=\n"), StringFog.decrypt("AhzsKyRhe3IrXfUoMnF7aSpd6CYoa3tyLA/gJiU=\n", "RH2FR0EFWwY=\n"), false);
        }
    }

    /* renamed from: ﾒ */
    public static void m20536(AbstractRunnableC4637 abstractRunnableC4637) {
        try {
            Handler handler = f30857;
            if (handler != null) {
                handler.post(abstractRunnableC4637);
                return;
            }
            ScheduledExecutorService scheduledExecutorService = f30856;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.execute(abstractRunnableC4637);
            } else {
                AbstractC4050.m20629(StringFog.decrypt("QxsOj/EVCat7LBux\n", "An9f+pB5YN8=\n"), StringFog.decrypt("wRcsH6nKyBv9F3kTrInLHeEcYBi6icwOrx5tEaTLwh/kWGkFrcrWCOAKLBy+yMoQ7hpgGA==\n", "j3gMfcipo3w=\n"), false);
            }
        } catch (Throwable unused) {
            AbstractC4050.m20629(StringFog.decrypt("yAGw51wwFsnwNqXZ\n", "iWXhkj1cf70=\n"), StringFog.decrypt("V2aUCyieJEF+J40IPo4kWn8nnwYukWNHfnKTA22SZVt1a5gV\n", "EQf9Z036BDU=\n"), false);
        }
    }
}
