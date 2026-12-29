package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J60 {

    /* renamed from: a */
    public final C12254nW1 f6842a = new C12254nW1(16);

    /* renamed from: b */
    public boolean f6843b;

    static {
        new J60(0);
    }

    public J60() {
    }

    /* renamed from: a */
    public static int m3736a(Au2 au2, int i, Object obj) {
        int serializedSize;
        int m31828R0;
        int m31827Q0 = AbstractC7505jz.m31827Q0(i);
        if (au2 == Au2.f653d) {
            m31827Q0 *= 2;
        }
        int i2 = 1;
        switch (au2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = AbstractC7505jz.f50510j;
                i2 = 8;
                return i2 + m31827Q0;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC7505jz.f50510j;
                i2 = 4;
                return i2 + m31827Q0;
            case 2:
                i2 = AbstractC7505jz.m31829S0(((Long) obj).longValue());
                return i2 + m31827Q0;
            case 3:
                i2 = AbstractC7505jz.m31829S0(((Long) obj).longValue());
                return i2 + m31827Q0;
            case 4:
                i2 = AbstractC7505jz.m31825O0(((Integer) obj).intValue());
                return i2 + m31827Q0;
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC7505jz.f50510j;
                i2 = 8;
                return i2 + m31827Q0;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC7505jz.f50510j;
                i2 = 4;
                return i2 + m31827Q0;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC7505jz.f50510j;
                return i2 + m31827Q0;
            case 8:
                i2 = obj instanceof AbstractC8264us ? AbstractC7505jz.m31824N0((AbstractC8264us) obj) : AbstractC7505jz.m31826P0((String) obj);
                return i2 + m31827Q0;
            case 9:
                Logger logger6 = AbstractC7505jz.f50510j;
                i2 = ((ZZ0) obj).getSerializedSize();
                return i2 + m31827Q0;
            case 10:
                Logger logger7 = AbstractC7505jz.f50510j;
                serializedSize = ((ZZ0) obj).getSerializedSize();
                m31828R0 = AbstractC7505jz.m31828R0(serializedSize);
                i2 = m31828R0 + serializedSize;
                return i2 + m31827Q0;
            case 11:
                if (obj instanceof AbstractC8264us) {
                    i2 = AbstractC7505jz.m31824N0((AbstractC8264us) obj);
                    return i2 + m31827Q0;
                }
                Logger logger8 = AbstractC7505jz.f50510j;
                serializedSize = ((byte[]) obj).length;
                m31828R0 = AbstractC7505jz.m31828R0(serializedSize);
                i2 = m31828R0 + serializedSize;
                return i2 + m31827Q0;
            case 12:
                i2 = AbstractC7505jz.m31828R0(((Integer) obj).intValue());
                return i2 + m31827Q0;
            case 13:
                i2 = obj instanceof InterfaceC10050Zx0 ? AbstractC7505jz.m31825O0(((InterfaceC10050Zx0) obj).getNumber()) : AbstractC7505jz.m31825O0(((Integer) obj).intValue());
                return i2 + m31827Q0;
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC7505jz.f50510j;
                i2 = 4;
                return i2 + m31827Q0;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC7505jz.f50510j;
                i2 = 8;
                return i2 + m31827Q0;
            case 16:
                int intValue = ((Integer) obj).intValue();
                i2 = AbstractC7505jz.m31828R0((intValue >> 31) ^ (intValue << 1));
                return i2 + m31827Q0;
            case 17:
                long longValue = ((Long) obj).longValue();
                i2 = AbstractC7505jz.m31829S0((longValue >> 63) ^ (longValue << 1));
                return i2 + m31827Q0;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0016, code lost:
    
        if ((r4 instanceof p000.ZZ0) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r4 instanceof p000.InterfaceC10050Zx0) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L4;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m3737d(p000.C9528Qf0 r3, java.lang.Object r4) {
        /*
            Au2 r0 = r3.f12577b
            java.nio.charset.Charset r1 = p000.AbstractC12333ny0.f53668a
            r4.getClass()
            Du2 r0 = r0.f658a
            int r0 = r0.ordinal()
            r1 = 1
            r2 = 0
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L37;
                case 2: goto L34;
                case 3: goto L31;
                case 4: goto L2e;
                case 5: goto L2b;
                case 6: goto L22;
                case 7: goto L19;
                case 8: goto L14;
                default: goto L12;
            }
        L12:
            r1 = r2
            goto L3c
        L14:
            boolean r0 = r4 instanceof p000.ZZ0
            if (r0 != 0) goto L3c
            goto L12
        L19:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof p000.InterfaceC10050Zx0
            if (r0 == 0) goto L12
            goto L3c
        L22:
            boolean r0 = r4 instanceof p000.AbstractC8264us
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L12
            goto L3c
        L2b:
            boolean r1 = r4 instanceof java.lang.String
            goto L3c
        L2e:
            boolean r1 = r4 instanceof java.lang.Boolean
            goto L3c
        L31:
            boolean r1 = r4 instanceof java.lang.Double
            goto L3c
        L34:
            boolean r1 = r4 instanceof java.lang.Float
            goto L3c
        L37:
            boolean r1 = r4 instanceof java.lang.Long
            goto L3c
        L3a:
            boolean r1 = r4 instanceof java.lang.Integer
        L3c:
            if (r1 == 0) goto L3f
            return
        L3f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r3.f12576a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            Au2 r3 = r3.f12577b
            Du2 r3 = r3.f658a
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r4}
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.J60.m3737d(Qf0, java.lang.Object):void");
    }

    /* renamed from: e */
    public static void m3738e(AbstractC7505jz abstractC7505jz, Au2 au2, int i, Object obj) {
        if (au2 == Au2.f653d) {
            abstractC7505jz.mo29671j1(i, 3);
            ((ZZ0) obj).writeTo(abstractC7505jz);
            abstractC7505jz.mo29671j1(i, 4);
        }
        abstractC7505jz.mo29671j1(i, au2.f659b);
        switch (au2.ordinal()) {
            case 0:
                abstractC7505jz.mo29664c1(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC7505jz.mo29662a1(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC7505jz.mo29675n1(((Long) obj).longValue());
                break;
            case 3:
                abstractC7505jz.mo29675n1(((Long) obj).longValue());
                break;
            case 4:
                abstractC7505jz.mo29666e1(((Integer) obj).intValue());
                break;
            case 5:
                abstractC7505jz.mo29664c1(((Long) obj).longValue());
                break;
            case 6:
                abstractC7505jz.mo29662a1(((Integer) obj).intValue());
                break;
            case 7:
                abstractC7505jz.mo29656U0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC8264us)) {
                    abstractC7505jz.mo29670i1((String) obj);
                    break;
                } else {
                    abstractC7505jz.mo29660Y0((AbstractC8264us) obj);
                    break;
                }
            case 9:
                ((ZZ0) obj).writeTo(abstractC7505jz);
                break;
            case 10:
                abstractC7505jz.mo29668g1((ZZ0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC8264us)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC7505jz.mo29658W0(bArr.length, bArr);
                    break;
                } else {
                    abstractC7505jz.mo29660Y0((AbstractC8264us) obj);
                    break;
                }
            case 12:
                abstractC7505jz.mo29673l1(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC10050Zx0)) {
                    abstractC7505jz.mo29666e1(((Integer) obj).intValue());
                    break;
                } else {
                    abstractC7505jz.mo29666e1(((InterfaceC10050Zx0) obj).getNumber());
                    break;
                }
            case 14:
                abstractC7505jz.mo29662a1(((Integer) obj).intValue());
                break;
            case 15:
                abstractC7505jz.mo29664c1(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                abstractC7505jz.mo29673l1((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                abstractC7505jz.mo29675n1((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    /* renamed from: b */
    public final void m3739b() {
        C12254nW1 c12254nW1;
        if (this.f6843b) {
            return;
        }
        int i = 0;
        while (true) {
            c12254nW1 = this.f6842a;
            if (i >= c12254nW1.f53279b.size()) {
                break;
            }
            Map.Entry m32744c = c12254nW1.m32744c(i);
            if (m32744c.getValue() instanceof AbstractC3086e) {
                ((AbstractC3086e) m32744c.getValue()).makeImmutable();
            }
            i++;
        }
        if (!c12254nW1.f53281d) {
            for (int i2 = 0; i2 < c12254nW1.f53279b.size(); i2++) {
                Map.Entry m32744c2 = c12254nW1.m32744c(i2);
                if (((C9528Qf0) m32744c2.getKey()).f12578c) {
                    m32744c2.setValue(Collections.unmodifiableList((List) m32744c2.getValue()));
                }
            }
            for (Map.Entry entry : c12254nW1.m32745d()) {
                if (((C9528Qf0) entry.getKey()).f12578c) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (!c12254nW1.f53281d) {
            c12254nW1.f53280c = c12254nW1.f53280c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c12254nW1.f53280c);
            c12254nW1.f53283f = c12254nW1.f53283f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c12254nW1.f53283f);
            c12254nW1.f53281d = true;
        }
        this.f6843b = true;
    }

    /* renamed from: c */
    public final void m3740c(C9528Qf0 c9528Qf0, Object obj) {
        if (!c9528Qf0.f12578c) {
            m3737d(c9528Qf0, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m3737d(c9528Qf0, it.next());
            }
            obj = arrayList;
        }
        this.f6842a.put(c9528Qf0, obj);
    }

    public final Object clone() {
        C12254nW1 c12254nW1;
        J60 j60 = new J60();
        int i = 0;
        while (true) {
            c12254nW1 = this.f6842a;
            if (i >= c12254nW1.f53279b.size()) {
                break;
            }
            Map.Entry m32744c = c12254nW1.m32744c(i);
            j60.m3740c((C9528Qf0) m32744c.getKey(), m32744c.getValue());
            i++;
        }
        for (Map.Entry entry : c12254nW1.m32745d()) {
            j60.m3740c((C9528Qf0) entry.getKey(), entry.getValue());
        }
        return j60;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J60) {
            return this.f6842a.equals(((J60) obj).f6842a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6842a.hashCode();
    }

    public J60(int i) {
        m3739b();
        m3739b();
    }
}
