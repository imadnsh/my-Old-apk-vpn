package p000;

import com.ironsource.C5266r2;

/* renamed from: d52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10563d52 implements Comparable {

    /* renamed from: a */
    public final int f43067a;

    /* renamed from: b */
    public final int f43068b;

    /* renamed from: c */
    public final String f43069c;

    /* renamed from: d */
    public final String f43070d;

    public C10563d52(int i, String str, int i2, String str2) {
        this.f43067a = i;
        this.f43068b = i2;
        this.f43069c = str;
        this.f43070d = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C10563d52 c10563d52 = (C10563d52) obj;
        AbstractC10379bz0.m10865q(c10563d52, C5266r2.f37146d);
        int i = this.f43067a - c10563d52.f43067a;
        return i == 0 ? this.f43068b - c10563d52.f43068b : i;
    }
}
