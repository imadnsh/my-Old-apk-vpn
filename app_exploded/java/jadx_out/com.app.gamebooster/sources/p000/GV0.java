package p000;

import com.google.firebase.messaging.Constants;
import com.ironsource.C3597R5;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GV0 implements Map, Serializable, BE0 {

    /* renamed from: n */
    public static final GV0 f5028n;

    /* renamed from: a */
    public Object[] f5029a;

    /* renamed from: b */
    public Object[] f5030b;

    /* renamed from: c */
    public int[] f5031c;

    /* renamed from: d */
    public int[] f5032d;

    /* renamed from: e */
    public int f5033e;

    /* renamed from: f */
    public int f5034f;

    /* renamed from: g */
    public int f5035g;

    /* renamed from: h */
    public int f5036h;

    /* renamed from: i */
    public int f5037i;

    /* renamed from: j */
    public HV0 f5038j;

    /* renamed from: k */
    public IV0 f5039k;

    /* renamed from: l */
    public HV0 f5040l;

    /* renamed from: m */
    public boolean f5041m;

    static {
        GV0 gv0 = new GV0(0);
        gv0.f5041m = true;
        f5028n = gv0;
    }

    public GV0() {
        this(8);
    }

    /* renamed from: a */
    public final int m2638a(Object obj) {
        m2640c();
        while (true) {
            int m2647l = m2647l(obj);
            int i = this.f5033e * 2;
            int length = this.f5032d.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.f5032d;
                int i3 = iArr[m2647l];
                if (i3 <= 0) {
                    int i4 = this.f5034f;
                    Object[] objArr = this.f5029a;
                    if (i4 < objArr.length) {
                        int i5 = i4 + 1;
                        this.f5034f = i5;
                        objArr[i4] = obj;
                        this.f5031c[i4] = m2647l;
                        iArr[m2647l] = i5;
                        this.f5037i++;
                        this.f5036h++;
                        if (i2 > this.f5033e) {
                            this.f5033e = i2;
                        }
                        return i4;
                    }
                    m2644g(1);
                } else {
                    if (AbstractC10379bz0.m10859k(this.f5029a[i3 - 1], obj)) {
                        return -i3;
                    }
                    i2++;
                    if (i2 > i) {
                        m2648m(this.f5032d.length * 2);
                        break;
                    }
                    m2647l = m2647l == 0 ? this.f5032d.length - 1 : m2647l - 1;
                }
            }
        }
    }

    /* renamed from: b */
    public final GV0 m2639b() {
        m2640c();
        this.f5041m = true;
        if (this.f5037i > 0) {
            return this;
        }
        GV0 gv0 = f5028n;
        AbstractC10379bz0.m10863o(gv0, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return gv0;
    }

    /* renamed from: c */
    public final void m2640c() {
        if (this.f5041m) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        m2640c();
        int i = this.f5034f - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.f5031c;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.f5032d[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        AbstractC12937rh0.m33905N(this.f5029a, 0, this.f5034f);
        Object[] objArr = this.f5030b;
        if (objArr != null) {
            AbstractC12937rh0.m33905N(objArr, 0, this.f5034f);
        }
        this.f5037i = 0;
        this.f5034f = 0;
        this.f5036h++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m2645i(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m2646j(obj) >= 0;
    }

    /* renamed from: d */
    public final void m2641d(boolean z) {
        int i;
        Object[] objArr = this.f5030b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.f5034f;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.f5031c;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.f5029a;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.f5032d[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        AbstractC12937rh0.m33905N(this.f5029a, i3, i);
        if (objArr != null) {
            AbstractC12937rh0.m33905N(objArr, i3, this.f5034f);
        }
        this.f5034f = i3;
    }

    /* renamed from: e */
    public final boolean m2642e(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!m2643f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        HV0 hv0 = this.f5040l;
        if (hv0 != null) {
            return hv0;
        }
        HV0 hv02 = new HV0(this, 0);
        this.f5040l = hv02;
        return hv02;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f5037i == map.size() && m2642e(map.entrySet());
    }

    /* renamed from: f */
    public final boolean m2643f(Map.Entry entry) {
        AbstractC10379bz0.m10865q(entry, "entry");
        int m2645i = m2645i(entry.getKey());
        if (m2645i < 0) {
            return false;
        }
        Object[] objArr = this.f5030b;
        AbstractC10379bz0.m10862n(objArr);
        return AbstractC10379bz0.m10859k(objArr[m2645i], entry.getValue());
    }

    /* renamed from: g */
    public final void m2644g(int i) {
        Object[] objArr;
        Object[] objArr2 = this.f5029a;
        int length = objArr2.length;
        int i2 = this.f5034f;
        int i3 = length - i2;
        int i4 = i2 - this.f5037i;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr2.length / 4) {
            m2641d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr2.length) {
            C6667h1 c6667h1 = AbstractC7581l1.Companion;
            int length2 = objArr2.length;
            c6667h1.getClass();
            int m29977e = C6667h1.m29977e(length2, i5);
            Object[] objArr3 = this.f5029a;
            AbstractC10379bz0.m10865q(objArr3, "<this>");
            Object[] copyOf = Arrays.copyOf(objArr3, m29977e);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f5029a = copyOf;
            Object[] objArr4 = this.f5030b;
            if (objArr4 != null) {
                objArr = Arrays.copyOf(objArr4, m29977e);
                AbstractC10379bz0.m10864p(objArr, "copyOf(...)");
            } else {
                objArr = null;
            }
            this.f5030b = objArr;
            int[] copyOf2 = Arrays.copyOf(this.f5031c, m29977e);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            this.f5031c = copyOf2;
            int highestOneBit = Integer.highestOneBit((m29977e >= 1 ? m29977e : 1) * 3);
            if (highestOneBit > this.f5032d.length) {
                m2648m(highestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int m2645i = m2645i(obj);
        if (m2645i < 0) {
            return null;
        }
        Object[] objArr = this.f5030b;
        AbstractC10379bz0.m10862n(objArr);
        return objArr[m2645i];
    }

    @Override // java.util.Map
    public final int hashCode() {
        DV0 dv0 = new DV0(this, 0);
        int i = 0;
        while (dv0.hasNext()) {
            int i2 = dv0.f4281a;
            GV0 gv0 = (GV0) dv0.f4284d;
            if (i2 >= gv0.f5034f) {
                throw new NoSuchElementException();
            }
            dv0.f4281a = i2 + 1;
            dv0.f4282b = i2;
            Object obj = gv0.f5029a[i2];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = gv0.f5030b;
            AbstractC10379bz0.m10862n(objArr);
            Object obj2 = objArr[dv0.f4282b];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            dv0.m2297e();
            i += hashCode ^ hashCode2;
        }
        return i;
    }

    /* renamed from: i */
    public final int m2645i(Object obj) {
        int m2647l = m2647l(obj);
        int i = this.f5033e;
        while (true) {
            int i2 = this.f5032d[m2647l];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (AbstractC10379bz0.m10859k(this.f5029a[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            m2647l = m2647l == 0 ? this.f5032d.length - 1 : m2647l - 1;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f5037i == 0;
    }

    /* renamed from: j */
    public final int m2646j(Object obj) {
        int i = this.f5034f;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.f5031c[i] >= 0) {
                Object[] objArr = this.f5030b;
                AbstractC10379bz0.m10862n(objArr);
                if (AbstractC10379bz0.m10859k(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        HV0 hv0 = this.f5038j;
        if (hv0 != null) {
            return hv0;
        }
        HV0 hv02 = new HV0(this, 1);
        this.f5038j = hv02;
        return hv02;
    }

    /* renamed from: l */
    public final int m2647l(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f5035g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f5031c[r2] = r0;
        r2 = r6;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2648m(int r6) {
        /*
            r5 = this;
            int r0 = r5.f5036h
            int r0 = r0 + 1
            r5.f5036h = r0
            int r0 = r5.f5034f
            int r1 = r5.f5037i
            r2 = 0
            if (r0 <= r1) goto L10
            r5.m2641d(r2)
        L10:
            int[] r0 = new int[r6]
            r5.f5032d = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.f5035g = r6
        L1c:
            int r6 = r5.f5034f
            if (r2 >= r6) goto L50
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.f5029a
            r0 = r0[r2]
            int r0 = r5.m2647l(r0)
            int r1 = r5.f5033e
        L2c:
            int[] r3 = r5.f5032d
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.f5031c
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r6.<init>(r0)
            throw r6
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.GV0.m2648m(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0024->B:25:?, LOOP_END, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2649n(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f5029a
            java.lang.String r1 = "<this>"
            p000.AbstractC10379bz0.m10865q(r0, r1)
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.f5030b
            if (r0 == 0) goto L10
            r0[r12] = r1
        L10:
            int[] r0 = r11.f5031c
            r0 = r0[r12]
            int r1 = r11.f5033e
            int r1 = r1 * 2
            int[] r2 = r11.f5032d
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L20
            r1 = r2
        L20:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L24:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L2e
            int[] r0 = r11.f5032d
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L2f
        L2e:
            r0 = r5
        L2f:
            int r4 = r4 + 1
            int r5 = r11.f5033e
            r6 = -1
            if (r4 <= r5) goto L3b
            int[] r0 = r11.f5032d
            r0[r1] = r2
            goto L6c
        L3b:
            int[] r5 = r11.f5032d
            r7 = r5[r0]
            if (r7 != 0) goto L44
            r5[r1] = r2
            goto L6c
        L44:
            if (r7 >= 0) goto L4b
            r5[r1] = r6
        L48:
            r1 = r0
            r4 = r2
            goto L65
        L4b:
            java.lang.Object[] r5 = r11.f5029a
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.m2647l(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f5032d
            int r10 = r9.length
            int r10 = r10 + (-1)
            r5 = r5 & r10
            if (r5 < r4) goto L65
            r9[r1] = r7
            int[] r4 = r11.f5031c
            r4[r8] = r1
            goto L48
        L65:
            int r3 = r3 + r6
            if (r3 >= 0) goto L24
            int[] r0 = r11.f5032d
            r0[r1] = r6
        L6c:
            int[] r0 = r11.f5031c
            r0[r12] = r6
            int r12 = r11.f5037i
            int r12 = r12 + r6
            r11.f5037i = r12
            int r12 = r11.f5036h
            int r12 = r12 + 1
            r11.f5036h = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.GV0.m2649n(int):void");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        m2640c();
        int m2638a = m2638a(obj);
        Object[] objArr = this.f5030b;
        if (objArr == null) {
            int length = this.f5029a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f5030b = objArr;
        }
        if (m2638a >= 0) {
            objArr[m2638a] = obj2;
            return null;
        }
        int i = (-m2638a) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        AbstractC10379bz0.m10865q(map, Constants.MessagePayloadKeys.FROM);
        m2640c();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        m2644g(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int m2638a = m2638a(entry.getKey());
            Object[] objArr = this.f5030b;
            if (objArr == null) {
                int length = this.f5029a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f5030b = objArr;
            }
            if (m2638a >= 0) {
                objArr[m2638a] = entry.getValue();
            } else {
                int i = (-m2638a) - 1;
                if (!AbstractC10379bz0.m10859k(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        m2640c();
        int m2645i = m2645i(obj);
        if (m2645i < 0) {
            return null;
        }
        Object[] objArr = this.f5030b;
        AbstractC10379bz0.m10862n(objArr);
        Object obj2 = objArr[m2645i];
        m2649n(m2645i);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f5037i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f5037i * 3) + 2);
        sb.append("{");
        int i = 0;
        DV0 dv0 = new DV0(this, 0);
        while (dv0.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = dv0.f4281a;
            GV0 gv0 = (GV0) dv0.f4284d;
            if (i2 >= gv0.f5034f) {
                throw new NoSuchElementException();
            }
            dv0.f4281a = i2 + 1;
            dv0.f4282b = i2;
            Object obj = gv0.f5029a[i2];
            if (obj == gv0) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append(C3597R5.f29677U);
            Object[] objArr = gv0.f5030b;
            AbstractC10379bz0.m10862n(objArr);
            Object obj2 = objArr[dv0.f4282b];
            if (obj2 == gv0) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            dv0.m2297e();
            i++;
        }
        sb.append("}");
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    @Override // java.util.Map
    public final Collection values() {
        IV0 iv0 = this.f5039k;
        if (iv0 != null) {
            return iv0;
        }
        IV0 iv02 = new IV0(this, 0);
        this.f5039k = iv02;
        return iv02;
    }

    public GV0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int highestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.f5029a = objArr;
        this.f5030b = null;
        this.f5031c = iArr;
        this.f5032d = new int[highestOneBit];
        this.f5033e = 2;
        this.f5034f = 0;
        this.f5035g = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }
}
