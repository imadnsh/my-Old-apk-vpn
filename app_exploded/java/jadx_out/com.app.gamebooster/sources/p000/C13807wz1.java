package p000;

/* renamed from: wz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13807wz1 {

    /* renamed from: a */
    public final boolean f60058a;

    /* renamed from: b */
    public final int f60059b;

    public C13807wz1(int i, boolean z) {
        this.f60058a = z;
        this.f60059b = i == -1 ? 400 : i;
    }

    public C13807wz1(int i, int i2) {
        i = i == -1 ? 0 : i;
        this.f60058a = (i & 2) != 0;
        this.f60059b = i2 == -1 ? (i & 1) != 0 ? 700 : 400 : i2;
    }
}
