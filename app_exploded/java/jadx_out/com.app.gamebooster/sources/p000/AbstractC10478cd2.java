package p000;

import android.os.SystemClock;

/* renamed from: cd2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10478cd2 {
    /* renamed from: a */
    public static C8189ti m11073a(InterfaceC10558d40 interfaceC10558d40) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int length = interfaceC10558d40.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (interfaceC10558d40.mo4783a(i2, elapsedRealtime)) {
                i++;
            }
        }
        return new C8189ti(length, i);
    }
}
