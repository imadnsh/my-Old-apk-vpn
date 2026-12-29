package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* renamed from: Gs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC9015Gs1 {

    /* renamed from: a */
    public static final HH1 f5328a = new HH1();

    /* renamed from: b */
    public static final Object f5329b = new Object();

    /* renamed from: c */
    public static C9523Qc1 f5330c = null;

    /* renamed from: a */
    public static long m2801a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC1394V2.m7552a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* renamed from: b */
    public static C9523Qc1 m2802b() {
        C9523Qc1 c9523Qc1 = new C9523Qc1(2);
        f5330c = c9523Qc1;
        f5328a.set(c9523Qc1);
        return f5330c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:33|34|35|(2:75|76)(1:37)|38|(9:45|(1:49)|(1:56)|57|(2:65|66)|61|62|63|64)|(1:72)(1:(1:74))|(1:49)|(3:51|54|56)|57|(1:59)|65|66|61|62|63|64) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c5, code lost:
    
        r5 = 327680;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m2803c(android.content.Context r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9015Gs1.m2803c(android.content.Context, boolean):void");
    }
}
