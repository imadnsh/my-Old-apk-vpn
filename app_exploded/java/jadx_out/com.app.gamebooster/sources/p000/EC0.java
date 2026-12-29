package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EC0 extends HC0 {

    /* renamed from: r */
    public static final DC0 f3219r = new DC0();

    /* renamed from: s */
    public static final C11886lC0 f3220s = new C11886lC0("closed");

    /* renamed from: o */
    public final ArrayList f3221o;

    /* renamed from: p */
    public String f3222p;

    /* renamed from: q */
    public PB0 f3223q;

    public EC0() {
        super(f3219r);
        this.f3221o = new ArrayList();
        this.f3223q = C10418cC0.f22312a;
    }

    @Override // p000.HC0
    /* renamed from: G */
    public final void mo1829G(double d) {
        if (this.f5561h == EnumC12510p12.f54528a || (!Double.isNaN(d) && !Double.isInfinite(d))) {
            m1839k0(new C11886lC0(Double.valueOf(d)));
        } else {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
        }
    }

    @Override // p000.HC0
    /* renamed from: H */
    public final void mo1830H(long j) {
        m1839k0(new C11886lC0(Long.valueOf(j)));
    }

    @Override // p000.HC0
    /* renamed from: I */
    public final void mo1831I(Boolean bool) {
        if (bool == null) {
            m1839k0(C10418cC0.f22312a);
        } else {
            m1839k0(new C11886lC0(bool));
        }
    }

    @Override // p000.HC0
    /* renamed from: M */
    public final void mo1832M(Number number) {
        if (number == null) {
            m1839k0(C10418cC0.f22312a);
            return;
        }
        if (this.f5561h != EnumC12510p12.f54528a) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m1839k0(new C11886lC0(number));
    }

    @Override // p000.HC0
    /* renamed from: Q */
    public final void mo1833Q(String str) {
        if (str == null) {
            m1839k0(C10418cC0.f22312a);
        } else {
            m1839k0(new C11886lC0(str));
        }
    }

    @Override // p000.HC0
    public final void beginArray() {
        C14167zB0 c14167zB0 = new C14167zB0();
        m1839k0(c14167zB0);
        this.f3221o.add(c14167zB0);
    }

    @Override // p000.HC0
    public final void beginObject() {
        C11071gC0 c11071gC0 = new C11071gC0();
        m1839k0(c11071gC0);
        this.f3221o.add(c11071gC0);
    }

    @Override // p000.HC0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.f3221o;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(f3220s);
    }

    @Override // p000.HC0
    public final void endArray() {
        ArrayList arrayList = this.f3221o;
        if (arrayList.isEmpty() || this.f3222p != null) {
            throw new IllegalStateException();
        }
        if (!(m1838j0() instanceof C14167zB0)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // p000.HC0
    public final void endObject() {
        ArrayList arrayList = this.f3221o;
        if (arrayList.isEmpty() || this.f3222p != null) {
            throw new IllegalStateException();
        }
        if (!(m1838j0() instanceof C11071gC0)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // p000.HC0, java.io.Flushable
    public final void flush() {
    }

    @Override // p000.HC0
    /* renamed from: g */
    public final void mo1834g(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f3221o.isEmpty() || this.f3222p != null) {
            throw new IllegalStateException("Did not expect a name");
        }
        if (!(m1838j0() instanceof C11071gC0)) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f3222p = str;
    }

    @Override // p000.HC0
    /* renamed from: g0 */
    public final void mo1835g0(boolean z) {
        m1839k0(new C11886lC0(Boolean.valueOf(z)));
    }

    @Override // p000.HC0
    /* renamed from: i */
    public final HC0 mo1836i() {
        m1839k0(C10418cC0.f22312a);
        return this;
    }

    /* renamed from: i0 */
    public final PB0 m1837i0() {
        ArrayList arrayList = this.f3221o;
        if (arrayList.isEmpty()) {
            return this.f3223q;
        }
        throw new IllegalStateException("Expected one JSON element but was " + arrayList);
    }

    /* renamed from: j0 */
    public final PB0 m1838j0() {
        return (PB0) AbstractC8323vk.m35196g(1, this.f3221o);
    }

    /* renamed from: k0 */
    public final void m1839k0(PB0 pb0) {
        if (this.f3222p != null) {
            if (!(pb0 instanceof C10418cC0) || this.f5564k) {
                ((C11071gC0) m1838j0()).m29749o(this.f3222p, pb0);
            }
            this.f3222p = null;
            return;
        }
        if (this.f3221o.isEmpty()) {
            this.f3223q = pb0;
            return;
        }
        PB0 m1838j0 = m1838j0();
        if (!(m1838j0 instanceof C14167zB0)) {
            throw new IllegalStateException();
        }
        C14167zB0 c14167zB0 = (C14167zB0) m1838j0;
        c14167zB0.getClass();
        c14167zB0.f61712a.add(pb0);
    }
}
