package p000;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: GA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0403GA extends AbstractMap implements Serializable {

    /* renamed from: j */
    public static final Object f4802j = new Object();

    /* renamed from: a */
    public transient Object f4803a;

    /* renamed from: b */
    public transient int[] f4804b;

    /* renamed from: c */
    public transient Object[] f4805c;

    /* renamed from: d */
    public transient Object[] f4806d;

    /* renamed from: e */
    public transient int f4807e;

    /* renamed from: f */
    public transient int f4808f;

    /* renamed from: g */
    public transient C0274EA f4809g;

    /* renamed from: h */
    public transient C0274EA f4810h;

    /* renamed from: i */
    public transient C0329F1 f4811i;

    /* renamed from: a */
    public static C0403GA m2494a(int i) {
        C0403GA c0403ga = new C0403GA();
        Cg2.m1349u(i >= 0, "Expected size must be >= 0");
        c0403ga.f4807e = Math.min(Math.max(i, 1), 1073741823);
        return c0403ga;
    }

    /* renamed from: b */
    public final Map m2495b() {
        Object obj = this.f4803a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* renamed from: c */
    public final int m2496c() {
        return (1 << (this.f4807e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (m2499f()) {
            return;
        }
        this.f4807e += 32;
        Map m2495b = m2495b();
        if (m2495b != null) {
            this.f4807e = Math.min(Math.max(size(), 3), 1073741823);
            m2495b.clear();
            this.f4803a = null;
            this.f4808f = 0;
            return;
        }
        Arrays.fill(m2502i(), 0, this.f4808f, (Object) null);
        Arrays.fill(m2503j(), 0, this.f4808f, (Object) null);
        Object obj = this.f4803a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(m2501h(), 0, this.f4808f, 0);
        this.f4808f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map m2495b = m2495b();
        return m2495b != null ? m2495b.containsKey(obj) : m2497d(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map m2495b = m2495b();
        if (m2495b != null) {
            return m2495b.containsValue(obj);
        }
        for (int i = 0; i < this.f4808f; i++) {
            if (AbstractC0492HP.m3139w(obj, m2503j()[i])) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final int m2497d(Object obj) {
        if (m2499f()) {
            return -1;
        }
        int m34952Q = AbstractC13426uh0.m34952Q(obj);
        int m2496c = m2496c();
        Object obj2 = this.f4803a;
        Objects.requireNonNull(obj2);
        int m29081p0 = AbstractC6490eM.m29081p0(m34952Q & m2496c, obj2);
        if (m29081p0 == 0) {
            return -1;
        }
        int i = ~m2496c;
        int i2 = m34952Q & i;
        do {
            int i3 = m29081p0 - 1;
            int i4 = m2501h()[i3];
            if ((i4 & i) == i2 && AbstractC0492HP.m3139w(obj, m2502i()[i3])) {
                return i3;
            }
            m29081p0 = i4 & m2496c;
        } while (m29081p0 != 0);
        return -1;
    }

    /* renamed from: e */
    public final void m2498e(int i, int i2) {
        Object obj = this.f4803a;
        Objects.requireNonNull(obj);
        int[] m2501h = m2501h();
        Object[] m2502i = m2502i();
        Object[] m2503j = m2503j();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            m2502i[i] = null;
            m2503j[i] = null;
            m2501h[i] = 0;
            return;
        }
        Object obj2 = m2502i[i3];
        m2502i[i] = obj2;
        m2503j[i] = m2503j[i3];
        m2502i[i3] = null;
        m2503j[i3] = null;
        m2501h[i] = m2501h[i3];
        m2501h[i3] = 0;
        int m34952Q = AbstractC13426uh0.m34952Q(obj2) & i2;
        int m29081p0 = AbstractC6490eM.m29081p0(m34952Q, obj);
        if (m29081p0 == size) {
            AbstractC6490eM.m29083q0(m34952Q, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = m29081p0 - 1;
            int i5 = m2501h[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                m2501h[i4] = AbstractC6490eM.m29061d0(i5, i + 1, i2);
                return;
            }
            m29081p0 = i6;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0274EA c0274ea = this.f4810h;
        if (c0274ea != null) {
            return c0274ea;
        }
        C0274EA c0274ea2 = new C0274EA(this, 0);
        this.f4810h = c0274ea2;
        return c0274ea2;
    }

    /* renamed from: f */
    public final boolean m2499f() {
        return this.f4803a == null;
    }

    /* renamed from: g */
    public final Object m2500g(Object obj) {
        if (!m2499f()) {
            int m2496c = m2496c();
            Object obj2 = this.f4803a;
            Objects.requireNonNull(obj2);
            int m29071k0 = AbstractC6490eM.m29071k0(obj, null, m2496c, obj2, m2501h(), m2502i(), null);
            if (m29071k0 != -1) {
                Object obj3 = m2503j()[m29071k0];
                m2498e(m29071k0, m2496c);
                this.f4808f--;
                this.f4807e += 32;
                return obj3;
            }
        }
        return f4802j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map m2495b = m2495b();
        if (m2495b != null) {
            return m2495b.get(obj);
        }
        int m2497d = m2497d(obj);
        if (m2497d == -1) {
            return null;
        }
        return m2503j()[m2497d];
    }

    /* renamed from: h */
    public final int[] m2501h() {
        int[] iArr = this.f4804b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* renamed from: i */
    public final Object[] m2502i() {
        Object[] objArr = this.f4805c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: j */
    public final Object[] m2503j() {
        Object[] objArr = this.f4806d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C0274EA c0274ea = this.f4809g;
        if (c0274ea != null) {
            return c0274ea;
        }
        C0274EA c0274ea2 = new C0274EA(this, 1);
        this.f4809g = c0274ea2;
        return c0274ea2;
    }

    /* renamed from: l */
    public final int m2504l(int i, int i2, int i3, int i4) {
        Object m29098y = AbstractC6490eM.m29098y(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            AbstractC6490eM.m29083q0(i3 & i5, i4 + 1, m29098y);
        }
        Object obj = this.f4803a;
        Objects.requireNonNull(obj);
        int[] m2501h = m2501h();
        for (int i6 = 0; i6 <= i; i6++) {
            int m29081p0 = AbstractC6490eM.m29081p0(i6, obj);
            while (m29081p0 != 0) {
                int i7 = m29081p0 - 1;
                int i8 = m2501h[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int m29081p02 = AbstractC6490eM.m29081p0(i10, m29098y);
                AbstractC6490eM.m29083q0(i10, m29081p0, m29098y);
                m2501h[i7] = AbstractC6490eM.m29061d0(i9, m29081p02, i5);
                m29081p0 = i8 & i;
            }
        }
        this.f4803a = m29098y;
        this.f4807e = AbstractC6490eM.m29061d0(this.f4807e, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00fe -> B:43:0x00e4). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object put(java.lang.Object r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0403GA.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map m2495b = m2495b();
        if (m2495b != null) {
            return m2495b.remove(obj);
        }
        Object m2500g = m2500g(obj);
        if (m2500g == f4802j) {
            return null;
        }
        return m2500g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map m2495b = m2495b();
        return m2495b != null ? m2495b.size() : this.f4808f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0329F1 c0329f1 = this.f4811i;
        if (c0329f1 != null) {
            return c0329f1;
        }
        C0329F1 c0329f12 = new C0329F1(1, this);
        this.f4811i = c0329f12;
        return c0329f12;
    }
}
