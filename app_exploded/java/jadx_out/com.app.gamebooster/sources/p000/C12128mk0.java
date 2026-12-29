package p000;

import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: mk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12128mk0 implements FX0 {

    /* renamed from: a */
    public final long f52671a;

    /* renamed from: b */
    public long f52672b = -1;

    /* renamed from: c */
    public final List f52673c;

    /* renamed from: d */
    public final long f52674d;

    public C12128mk0(long j, List list) {
        this.f52671a = list.size() - 1;
        this.f52674d = j;
        this.f52673c = list;
    }

    @Override // p000.FX0
    /* renamed from: c */
    public final long mo2302c() {
        long j = this.f52672b;
        if (j < 0 || j > this.f52671a) {
            throw new NoSuchElementException();
        }
        return this.f52674d + ((AbstractC13761wk0) this.f52673c.get((int) j)).f59921e;
    }

    @Override // p000.FX0
    /* renamed from: e */
    public final long mo2303e() {
        long j = this.f52672b;
        if (j < 0 || j > this.f52671a) {
            throw new NoSuchElementException();
        }
        AbstractC13761wk0 abstractC13761wk0 = (AbstractC13761wk0) this.f52673c.get((int) j);
        return this.f52674d + abstractC13761wk0.f59921e + abstractC13761wk0.f59919c;
    }

    @Override // p000.FX0
    public final boolean next() {
        long j = this.f52672b + 1;
        this.f52672b = j;
        return !(j > this.f52671a);
    }
}
