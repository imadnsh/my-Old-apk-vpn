package p000;

import androidx.glance.appwidget.protobuf.AbstractC1838e;
import androidx.glance.appwidget.protobuf.UninitializedMessageException;

/* renamed from: Gf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC8988Gf0 implements Cloneable {

    /* renamed from: a */
    public final AbstractC1838e f5167a;

    /* renamed from: b */
    public AbstractC1838e f5168b;

    public AbstractC8988Gf0(AbstractC1838e abstractC1838e) {
        this.f5167a = abstractC1838e;
        if (abstractC1838e.m9957f()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f5168b = abstractC1838e.m9959h();
    }

    /* renamed from: d */
    public static void m2760d(Object obj, Object obj2) {
        C9937Xu1 c9937Xu1 = C9937Xu1.f18102c;
        c9937Xu1.getClass();
        c9937Xu1.m8303a(obj.getClass()).mo9985b(obj, obj2);
    }

    /* renamed from: a */
    public final AbstractC1838e m2761a() {
        AbstractC1838e m2762b = m2762b();
        m2762b.getClass();
        if (AbstractC1838e.m9955e(m2762b, true)) {
            return m2762b;
        }
        throw new UninitializedMessageException();
    }

    /* renamed from: b */
    public final AbstractC1838e m2762b() {
        if (!this.f5168b.m9957f()) {
            return this.f5168b;
        }
        AbstractC1838e abstractC1838e = this.f5168b;
        abstractC1838e.getClass();
        C9937Xu1 c9937Xu1 = C9937Xu1.f18102c;
        c9937Xu1.getClass();
        c9937Xu1.m8303a(abstractC1838e.getClass()).mo9986c(abstractC1838e);
        abstractC1838e.m9958g();
        return this.f5168b;
    }

    /* renamed from: c */
    public final void m2763c() {
        if (this.f5168b.m9957f()) {
            return;
        }
        AbstractC1838e m9959h = this.f5167a.m9959h();
        m2760d(m9959h, this.f5168b);
        this.f5168b = m9959h;
    }

    public final Object clone() {
        AbstractC8988Gf0 abstractC8988Gf0 = (AbstractC8988Gf0) this.f5167a.mo4926b(5);
        abstractC8988Gf0.f5168b = m2762b();
        return abstractC8988Gf0;
    }
}
