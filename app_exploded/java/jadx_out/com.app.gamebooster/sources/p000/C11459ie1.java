package p000;

import android.os.SystemClock;

/* renamed from: ie1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11459ie1 {

    /* renamed from: c */
    public float f47221c;

    /* renamed from: d */
    public float f47222d;

    /* renamed from: a */
    public int f47219a = Integer.MIN_VALUE;

    /* renamed from: b */
    public int f47220b = Integer.MIN_VALUE;

    /* renamed from: e */
    public long f47223e = -11;

    /* renamed from: a */
    public final boolean m30350a(int i, int i2) {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.f47223e;
        boolean z = (uptimeMillis - j <= 10 && this.f47219a == i && this.f47220b == i2) ? false : true;
        if (uptimeMillis - j != 0) {
            this.f47221c = (i - this.f47219a) / (uptimeMillis - j);
            this.f47222d = (i2 - this.f47220b) / (uptimeMillis - j);
        }
        this.f47223e = uptimeMillis;
        this.f47219a = i;
        this.f47220b = i2;
        return z;
    }
}
