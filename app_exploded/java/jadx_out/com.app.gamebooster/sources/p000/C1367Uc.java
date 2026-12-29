package p000;

import java.io.Closeable;

/* renamed from: Uc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1367Uc implements Closeable {

    /* renamed from: a */
    public final int f15593a;

    /* renamed from: b */
    public final C0025AN f15594b;

    public C1367Uc(int i, C0025AN c0025an) {
        this.f15593a = i;
        this.f15594b = c0025an;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f15594b.close();
    }
}
