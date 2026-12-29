package p000;

/* renamed from: ti */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8189ti {

    /* renamed from: a */
    public int f57946a;

    /* renamed from: b */
    public int f57947b;

    public /* synthetic */ C8189ti(int i, int i2) {
        this.f57946a = i;
        this.f57947b = i2;
    }

    /* renamed from: a */
    public void m34734a(int i) {
        int i2;
        int i3 = this.f57947b;
        if (i3 < i || (i2 = this.f57946a) <= 0) {
            AbstractC13498v50.m35077w("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i), Integer.valueOf(this.f57947b), Integer.valueOf(this.f57946a));
        } else {
            this.f57946a = i2 - 1;
            this.f57947b = i3 - i;
        }
    }
}
