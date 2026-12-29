package p000;

import java.util.Iterator;

/* renamed from: pe1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12603pe1 extends AbstractC1773ai {

    /* renamed from: a */
    public final C1565Xd f54951a;

    /* renamed from: b */
    public final int f54952b;

    public C12603pe1(int i, C1565Xd c1565Xd) {
        this.f54951a = c1565Xd;
        this.f54952b = i;
    }

    @Override // p000.AbstractC1773ai
    /* renamed from: a */
    public final int mo9311a() {
        return 1;
    }

    @Override // p000.AbstractC1773ai
    /* renamed from: b */
    public final void mo9312b(int i, C1565Xd c1565Xd) {
        throw new IllegalStateException();
    }

    @Override // p000.AbstractC1773ai
    public final Object get(int i) {
        if (i == this.f54952b) {
            return this.f54951a;
        }
        return null;
    }

    @Override // p000.AbstractC1773ai, java.lang.Iterable
    public final Iterator iterator() {
        return new C13712wQ1(this, 2);
    }
}
