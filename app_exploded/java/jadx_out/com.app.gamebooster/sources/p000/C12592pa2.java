package p000;

import android.util.Pair;

/* renamed from: pa2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12592pa2 extends AbstractC0695KQ {

    /* renamed from: c */
    public final /* synthetic */ C12755qa2 f54922c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12592pa2(C12755qa2 c12755qa2, AbstractC7491jm abstractC7491jm) {
        super(abstractC7491jm);
        this.f54922c = c12755qa2;
    }

    @Override // p000.AbstractC0695KQ, p000.AbstractC7491jm
    /* renamed from: d */
    public final void mo1861d() {
        this.f7904b.m31766c();
        m33313m();
    }

    @Override // p000.AbstractC0695KQ, p000.AbstractC7491jm
    /* renamed from: f */
    public final void mo223f(Throwable th) {
        this.f7904b.m31767e(th);
        m33313m();
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        this.f7904b.m31768g(i, obj);
        if (AbstractC7491jm.m31763a(i)) {
            m33313m();
        }
    }

    /* renamed from: m */
    public final void m33313m() {
        Pair pair;
        synchronized (this.f54922c) {
            try {
                pair = (Pair) this.f54922c.f55675c.poll();
                if (pair == null) {
                    C12755qa2 c12755qa2 = this.f54922c;
                    c12755qa2.f55674b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pair != null) {
            this.f54922c.f55676d.execute(new RunnableC12529p80(16, this, pair));
        }
    }
}
