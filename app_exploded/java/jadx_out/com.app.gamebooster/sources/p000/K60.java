package p000;

import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K60 {

    /* renamed from: c */
    public static final K60 f7656c = new K60(0);

    /* renamed from: a */
    public final C12419oW1 f7657a = new C12419oW1(16);

    /* renamed from: b */
    public boolean f7658b;

    public K60() {
    }

    /* renamed from: c */
    public static int m3964c(Bu2 bu2, Object obj) {
        switch (bu2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return C1774aj.m9320k(((Long) obj).longValue());
            case 3:
                return C1774aj.m9320k(((Long) obj).longValue());
            case 4:
                return C1774aj.m9316g(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                try {
                    byte[] bytes = ((String) obj).getBytes(Constants.ENCODING);
                    return C1774aj.m9319j(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException("UTF-8 not supported.", e);
                }
            case 9:
                return ((AbstractC0200D1) obj).mo369a();
            case 10:
                return C1774aj.m9318i((AbstractC0200D1) obj);
            case 11:
                if (obj instanceof AbstractC8331vs) {
                    AbstractC8331vs abstractC8331vs = (AbstractC8331vs) obj;
                    return abstractC8331vs.size() + C1774aj.m9319j(abstractC8331vs.size());
                }
                byte[] bArr = (byte[]) obj;
                return C1774aj.m9319j(bArr.length) + bArr.length;
            case 12:
                return C1774aj.m9319j(((Integer) obj).intValue());
            case 13:
                return obj instanceof InterfaceC10213ay0 ? C1774aj.m9316g(((InterfaceC10213ay0) obj).getNumber()) : C1774aj.m9316g(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int intValue = ((Integer) obj).intValue();
                return C1774aj.m9319j((intValue >> 31) ^ (intValue << 1));
            case 17:
                long longValue = ((Long) obj).longValue();
                return C1774aj.m9320k((longValue >> 63) ^ (longValue << 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: d */
    public static int m3965d(C9474Pf0 c9474Pf0, Object obj) {
        Bu2 bu2 = c9474Pf0.f11740b;
        int i = c9474Pf0.f11739a;
        if (!c9474Pf0.f11741c) {
            int m9321l = C1774aj.m9321l(i);
            if (bu2 == Bu2.f1406e) {
                m9321l *= 2;
            }
            return m3964c(bu2, obj) + m9321l;
        }
        int i2 = 0;
        for (Object obj2 : (List) obj) {
            int m9321l2 = C1774aj.m9321l(i);
            if (bu2 == Bu2.f1406e) {
                m9321l2 *= 2;
            }
            i2 += m3964c(bu2, obj2) + m9321l2;
        }
        return i2;
    }

    /* renamed from: e */
    public static boolean m3966e(Map.Entry entry) {
        C9474Pf0 c9474Pf0 = (C9474Pf0) entry.getKey();
        if (c9474Pf0.f11740b.f1410a != Eu2.MESSAGE) {
            return true;
        }
        if (!c9474Pf0.f11741c) {
            Object value = entry.getValue();
            if (value instanceof AbstractC0200D1) {
                return ((AbstractC0200D1) value).isInitialized();
            }
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!((AbstractC0200D1) it.next()).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public static Object m3967h(C6534ez c6534ez, Bu2 bu2) {
        switch (bu2.ordinal()) {
            case 0:
                return Double.valueOf(Double.longBitsToDouble(c6534ez.m29263j()));
            case 1:
                return Float.valueOf(Float.intBitsToFloat(c6534ez.m29262i()));
            case 2:
                return Long.valueOf(c6534ez.m29265l());
            case 3:
                return Long.valueOf(c6534ez.m29265l());
            case 4:
                return Integer.valueOf(c6534ez.m29264k());
            case 5:
                return Long.valueOf(c6534ez.m29263j());
            case 6:
                return Integer.valueOf(c6534ez.m29262i());
            case 7:
                return Boolean.valueOf(c6534ez.m29265l() != 0);
            case 8:
                int m29264k = c6534ez.m29264k();
                int i = c6534ez.f44537b;
                int i2 = c6534ez.f44539d;
                if (m29264k > i - i2 || m29264k <= 0) {
                    return m29264k == 0 ? "" : new String(c6534ez.m29261h(m29264k), Constants.ENCODING);
                }
                String str = new String(c6534ez.f44536a, i2, m29264k, Constants.ENCODING);
                c6534ez.f44539d += m29264k;
                return str;
            case 9:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 10:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 11:
                return c6534ez.m29258e();
            case 12:
                return Integer.valueOf(c6534ez.m29264k());
            case 13:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            case 14:
                return Integer.valueOf(c6534ez.m29262i());
            case 15:
                return Long.valueOf(c6534ez.m29263j());
            case 16:
                int m29264k2 = c6534ez.m29264k();
                return Integer.valueOf((-(m29264k2 & 1)) ^ (m29264k2 >>> 1));
            case 17:
                long m29265l = c6534ez.m29265l();
                return Long.valueOf((-(m29265l & 1)) ^ (m29265l >>> 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if ((r3 instanceof byte[]) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if ((r3 instanceof p000.InterfaceC10213ay0) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r0 = false;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m3968j(p000.Bu2 r2, java.lang.Object r3) {
        /*
            r3.getClass()
            Eu2 r2 = r2.f1410a
            int r2 = r2.ordinal()
            r0 = 1
            r1 = 0
            switch(r2) {
                case 0: goto L36;
                case 1: goto L33;
                case 2: goto L30;
                case 3: goto L2d;
                case 4: goto L2a;
                case 5: goto L27;
                case 6: goto L1e;
                case 7: goto L12;
                case 8: goto Lf;
                default: goto Le;
            }
        Le:
            goto L38
        Lf:
            boolean r1 = r3 instanceof p000.AbstractC0200D1
            goto L38
        L12:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L1c
            boolean r2 = r3 instanceof p000.InterfaceC10213ay0
            if (r2 == 0) goto L1b
            goto L1c
        L1b:
            r0 = r1
        L1c:
            r1 = r0
            goto L38
        L1e:
            boolean r2 = r3 instanceof p000.AbstractC8331vs
            if (r2 != 0) goto L1c
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L1b
            goto L1c
        L27:
            boolean r1 = r3 instanceof java.lang.String
            goto L38
        L2a:
            boolean r1 = r3 instanceof java.lang.Boolean
            goto L38
        L2d:
            boolean r1 = r3 instanceof java.lang.Double
            goto L38
        L30:
            boolean r1 = r3 instanceof java.lang.Float
            goto L38
        L33:
            boolean r1 = r3 instanceof java.lang.Long
            goto L38
        L36:
            boolean r1 = r3 instanceof java.lang.Integer
        L38:
            if (r1 == 0) goto L3b
            return
        L3b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.K60.m3968j(Bu2, java.lang.Object):void");
    }

    /* renamed from: k */
    public static void m3969k(C1774aj c1774aj, Bu2 bu2, Object obj) {
        switch (bu2.ordinal()) {
            case 0:
                double doubleValue = ((Double) obj).doubleValue();
                c1774aj.getClass();
                c1774aj.m9331I(Double.doubleToRawLongBits(doubleValue));
                break;
            case 1:
                float floatValue = ((Float) obj).floatValue();
                c1774aj.getClass();
                c1774aj.m9330H(Float.floatToRawIntBits(floatValue));
                break;
            case 2:
                c1774aj.m9333K(((Long) obj).longValue());
                break;
            case 3:
                c1774aj.m9333K(((Long) obj).longValue());
                break;
            case 4:
                c1774aj.m9324B(((Integer) obj).intValue());
                break;
            case 5:
                c1774aj.m9331I(((Long) obj).longValue());
                break;
            case 6:
                c1774aj.m9330H(((Integer) obj).intValue());
                break;
            case 7:
                c1774aj.m9327E(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 8:
                c1774aj.getClass();
                byte[] bytes = ((String) obj).getBytes(Constants.ENCODING);
                c1774aj.m9332J(bytes.length);
                c1774aj.m9329G(bytes);
                break;
            case 9:
                c1774aj.getClass();
                ((AbstractC0200D1) obj).mo372d(c1774aj);
                break;
            case 10:
                c1774aj.m9326D((AbstractC0200D1) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC8331vs)) {
                    byte[] bArr = (byte[]) obj;
                    c1774aj.getClass();
                    c1774aj.m9332J(bArr.length);
                    c1774aj.m9329G(bArr);
                    break;
                } else {
                    AbstractC8331vs abstractC8331vs = (AbstractC8331vs) obj;
                    c1774aj.getClass();
                    c1774aj.m9332J(abstractC8331vs.size());
                    c1774aj.m9328F(abstractC8331vs);
                    break;
                }
            case 12:
                c1774aj.m9332J(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC10213ay0)) {
                    c1774aj.m9324B(((Integer) obj).intValue());
                    break;
                } else {
                    c1774aj.m9324B(((InterfaceC10213ay0) obj).getNumber());
                    break;
                }
            case 14:
                c1774aj.m9330H(((Integer) obj).intValue());
                break;
            case 15:
                c1774aj.m9331I(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                c1774aj.m9332J((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                c1774aj.m9333K((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    /* renamed from: a */
    public final void m3970a(C9474Pf0 c9474Pf0, Object obj) {
        List list;
        if (!c9474Pf0.f11741c) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m3968j(c9474Pf0.f11740b, obj);
        C12419oW1 c12419oW1 = this.f7657a;
        Object obj2 = c12419oW1.get(c9474Pf0);
        if (obj2 == null) {
            list = new ArrayList();
            c12419oW1.put(c9474Pf0, list);
        } else {
            list = (List) obj2;
        }
        list.add(obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final K60 clone() {
        C12419oW1 c12419oW1;
        K60 k60 = new K60();
        int i = 0;
        while (true) {
            c12419oW1 = this.f7657a;
            if (i >= c12419oW1.f54038b.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c12419oW1.f54038b.get(i);
            k60.m3974i((C9474Pf0) entry.getKey(), entry.getValue());
            i++;
        }
        for (Map.Entry entry2 : c12419oW1.m33010c()) {
            k60.m3974i((C9474Pf0) entry2.getKey(), entry2.getValue());
        }
        return k60;
    }

    /* renamed from: f */
    public final void m3972f() {
        if (this.f7658b) {
            return;
        }
        C12419oW1 c12419oW1 = this.f7657a;
        if (!c12419oW1.f54040d) {
            for (int i = 0; i < c12419oW1.f54038b.size(); i++) {
                Map.Entry entry = (Map.Entry) c12419oW1.f54038b.get(i);
                if (((C9474Pf0) entry.getKey()).f11741c) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : c12419oW1.m33010c()) {
                if (((C9474Pf0) entry2.getKey()).f11741c) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!c12419oW1.f54040d) {
            c12419oW1.f54039c = c12419oW1.f54039c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c12419oW1.f54039c);
            c12419oW1.f54040d = true;
        }
        this.f7658b = true;
    }

    /* renamed from: g */
    public final void m3973g(Map.Entry entry) {
        C9474Pf0 c9474Pf0 = (C9474Pf0) entry.getKey();
        Object value = entry.getValue();
        boolean z = c9474Pf0.f11741c;
        C12419oW1 c12419oW1 = this.f7657a;
        if (z) {
            Object obj = c12419oW1.get(c9474Pf0);
            if (obj == null) {
                obj = new ArrayList();
            }
            for (Object obj2 : (List) value) {
                List list = (List) obj;
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj2 = bArr2;
                }
                list.add(obj2);
            }
            c12419oW1.put(c9474Pf0, obj);
            return;
        }
        if (c9474Pf0.f11740b.f1410a != Eu2.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            c12419oW1.put(c9474Pf0, value);
            return;
        }
        Object obj3 = c12419oW1.get(c9474Pf0);
        if (obj3 != null) {
            c12419oW1.put(c9474Pf0, ((AbstractC0200D1) obj3).mo371c().mo125c((AbstractC9744Uf0) ((AbstractC0200D1) value)).mo123a());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        c12419oW1.put(c9474Pf0, value);
    }

    /* renamed from: i */
    public final void m3974i(C9474Pf0 c9474Pf0, Object obj) {
        boolean z = c9474Pf0.f11741c;
        Bu2 bu2 = c9474Pf0.f11740b;
        if (!z) {
            m3968j(bu2, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m3968j(bu2, it.next());
            }
            obj = arrayList;
        }
        this.f7657a.put(c9474Pf0, obj);
    }

    public K60(int i) {
        m3972f();
    }
}
