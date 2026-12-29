package p000;

import android.util.Log;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.DataOutputStream;
import java.net.DatagramPacket;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.NavigableMap;
import java.util.Random;
import java.util.TreeMap;

/* renamed from: tK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13210tK0 {

    /* renamed from: a */
    public final int f57657a;

    /* renamed from: b */
    public int f57658b;

    /* renamed from: c */
    public final Object f57659c;

    /* renamed from: d */
    public final Object f57660d;

    /* renamed from: e */
    public final Object f57661e;

    /* renamed from: f */
    public final Object f57662f;

    public C13210tK0(AK0 ak0, int i, int i2, C13047sK0 c13047sK0, CK0 ck0) {
        this.f57660d = ak0;
        this.f57659c = ak0;
        this.f57657a = i;
        this.f57658b = i2;
        this.f57661e = c13047sK0;
        this.f57662f = ck0;
    }

    /* renamed from: a */
    public void m34626a(DataOutputStream dataOutputStream, int i) {
        C12555pI1 c12555pI1 = (C12555pI1) this.f57659c;
        if (i > 0) {
            byte[] bArr = (byte[]) c12555pI1.f54706b;
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            int m35513d = ((int) AbstractC13778wp2.m35513d(2, bArr, 3)) + 1;
            byte[] bArr2 = (byte[]) c12555pI1.f54706b;
            AbstractC13778wp2.m35511b(m35513d, bArr2, 2, 3);
            c12555pI1.f54706b = bArr2;
            long m33201l = c12555pI1.m33201l() + this.f57657a;
            byte[] bArr3 = (byte[]) c12555pI1.f54706b;
            AbstractC13778wp2.m35511b(m33201l, bArr3, 4, 7);
            c12555pI1.f54706b = bArr3;
            bArr3[1] = AbstractC13778wp2.m35510a(bArr3[1], 7, false);
        } else {
            byte[] bArr4 = (byte[]) c12555pI1.f54706b;
            bArr4[1] = AbstractC13778wp2.m35510a(bArr4[1], 7, true);
        }
        int i2 = this.f57658b;
        byte[] bArr5 = new byte[i2];
        ((Random) this.f57660d).nextBytes(bArr5);
        c12555pI1.f54708d = bArr5;
        byte[] bArr6 = (byte[]) c12555pI1.f54706b;
        int length = bArr6.length;
        byte[] bArr7 = (byte[]) c12555pI1.f54707c;
        byte[] bArr8 = new byte[length + (bArr7 != null ? bArr7.length : 0) + i2];
        System.arraycopy(bArr6, 0, bArr8, 0, bArr6.length);
        int length2 = ((byte[]) c12555pI1.f54706b).length;
        if (bArr7 != null) {
            System.arraycopy(bArr7, 0, bArr8, length2, bArr7.length);
            length2 += bArr7.length;
        }
        byte[] bArr9 = (byte[]) c12555pI1.f54708d;
        if (bArr9 != null) {
            System.arraycopy(bArr9, 0, bArr8, length2, bArr9.length);
        }
        dataOutputStream.write(bArr8);
    }

    /* renamed from: b */
    public boolean m34627b(DatagramPacket datagramPacket) {
        long nanoTime = System.nanoTime();
        byte[] data = datagramPacket.getData();
        String str = new String(data);
        if (!str.contains("VOIP_TEST_START") && !str.contains("VOIP_RESULT")) {
            try {
                C12555pI1 c12555pI1 = new C12555pI1(data);
                HashMap hashMap = (HashMap) this.f57661e;
                byte[] bArr = (byte[]) c12555pI1.f54706b;
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                Integer valueOf = Integer.valueOf((int) AbstractC13778wp2.m35513d(2, bArr, 3));
                C12501oy2 c12501oy2 = new C12501oy2();
                c12501oy2.f54447a = c12555pI1;
                c12501oy2.f54448b = nanoTime;
                hashMap.put(valueOf, c12501oy2);
                return true;
            } catch (Exception e) {
                EDebug.m27040l(e);
                return false;
            }
        }
        C12273ne0 c12273ne0 = (C12273ne0) this.f57662f;
        try {
            String trim = str.trim();
            EDebug.m27038l("receivedCmdResponse() -> " + trim);
            if (!trim.contains("VOIP_RESULT")) {
                return false;
            }
            Lx2 lx2 = (Lx2) ((C9696Ti0) c12273ne0.f53351b).m7074d(trim.split("\\|")[1], Lx2.class);
            EDebug.m27038l("Outgoing (UL) voice stream: " + lx2);
            ((HashMap) c12273ne0.f53352c).put("UL", lx2.m4581a());
            c12273ne0.f53350a = true;
            return false;
        } catch (Exception e2) {
            EDebug.m27040l(e2);
            return false;
        }
    }

    /* renamed from: c */
    public long m34628c(int i, int i2) {
        int i3;
        AK0 ak0 = (AK0) this.f57659c;
        int[] iArr = ak0.f167a;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = ak0.f168b;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 < 0) {
            AbstractC13471uw0.m35010a("width must be >= 0");
        }
        return AbstractC8158tE.m34618h(i3, i3, 0, Integer.MAX_VALUE);
    }

    /* renamed from: d */
    public void m34629d(Class cls, int i) {
        NavigableMap m34635j = m34635j(cls);
        Integer num = (Integer) m34635j.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                m34635j.remove(Integer.valueOf(i));
                return;
            } else {
                m34635j.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    /* renamed from: e */
    public void m34630e(int i) {
        while (this.f57658b > i) {
            Object m29971u = ((C11197gz2) this.f57659c).m29971u();
            H02.m2940o(m29971u);
            C1255Sr m34632g = m34632g(m29971u.getClass());
            this.f57658b -= m34632g.m6794b() * m34632g.m6793a(m29971u);
            m34629d(m29971u.getClass(), m34632g.m6793a(m29971u));
            if (Log.isLoggable(m34632g.m6795c(), 2)) {
                Log.v(m34632g.m6795c(), "evicted: " + m34632g.m6793a(m29971u));
            }
        }
    }

    /* renamed from: f */
    public synchronized Object m34631f(Class cls, int i) {
        TU0 tu0;
        int i2;
        try {
            Integer num = (Integer) m34635j(cls).ceilingKey(Integer.valueOf(i));
            if (num == null || ((i2 = this.f57658b) != 0 && this.f57657a / i2 < 2 && num.intValue() > i * 8)) {
                UU0 uu0 = (UU0) this.f57660d;
                InterfaceC12639pq1 interfaceC12639pq1 = (InterfaceC12639pq1) ((ArrayDeque) uu0.f1b).poll();
                if (interfaceC12639pq1 == null) {
                    interfaceC12639pq1 = uu0.m7318F0();
                }
                tu0 = (TU0) interfaceC12639pq1;
                tu0.f14734b = i;
                tu0.f14735c = cls;
            }
            UU0 uu02 = (UU0) this.f57660d;
            int intValue = num.intValue();
            InterfaceC12639pq1 interfaceC12639pq12 = (InterfaceC12639pq1) ((ArrayDeque) uu02.f1b).poll();
            if (interfaceC12639pq12 == null) {
                interfaceC12639pq12 = uu02.m7318F0();
            }
            tu0 = (TU0) interfaceC12639pq12;
            tu0.f14734b = intValue;
            tu0.f14735c = cls;
        } catch (Throwable th) {
            throw th;
        }
        return m34634i(tu0, cls);
    }

    /* renamed from: g */
    public C1255Sr m34632g(Class cls) {
        C1255Sr c1255Sr;
        HashMap hashMap = (HashMap) this.f57662f;
        C1255Sr c1255Sr2 = (C1255Sr) hashMap.get(cls);
        if (c1255Sr2 != null) {
            return c1255Sr2;
        }
        if (cls.equals(int[].class)) {
            c1255Sr = new C1255Sr(1);
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            c1255Sr = new C1255Sr(0);
        }
        hashMap.put(cls, c1255Sr);
        return c1255Sr;
    }

    /* renamed from: h */
    public C14024yK0 m34633h(int i) {
        C12759qc0 m1149d = ((CK0) this.f57662f).m1149d(i);
        int i2 = m1149d.f55692a;
        List list = m1149d.f55693b;
        int size = list.size();
        int i3 = 0;
        int i4 = (size == 0 || i2 + size == this.f57657a) ? 0 : this.f57658b;
        C13862xK0[] c13862xK0Arr = new C13862xK0[size];
        int i5 = 0;
        while (i3 < size) {
            int i6 = (int) ((C8994Gi0) list.get(i3)).f5194a;
            int i7 = i4;
            C13862xK0 m34218F0 = ((C13047sK0) this.f57661e).m34218F0(i2 + i3, i5, i6, m34628c(i5, i6), i7);
            i5 += i6;
            c13862xK0Arr[i3] = m34218F0;
            i3++;
            i4 = i7;
        }
        return new C14024yK0(i, c13862xK0Arr, (AK0) this.f57660d, m1149d.f55693b, i4);
    }

    /* renamed from: i */
    public Object m34634i(TU0 tu0, Class cls) {
        C1255Sr m34632g = m34632g(cls);
        Object m29965n = ((C11197gz2) this.f57659c).m29965n(tu0);
        if (m29965n != null) {
            this.f57658b -= m34632g.m6794b() * m34632g.m6793a(m29965n);
            m34629d(cls, m34632g.m6793a(m29965n));
        }
        if (m29965n != null) {
            return m29965n;
        }
        if (Log.isLoggable(m34632g.m6795c(), 2)) {
            Log.v(m34632g.m6795c(), "Allocated " + tu0.f14734b + " bytes");
        }
        int i = tu0.f14734b;
        switch (m34632g.f14159a) {
            case 0:
                return new byte[i];
            default:
                return new int[i];
        }
    }

    /* renamed from: j */
    public NavigableMap m34635j(Class cls) {
        HashMap hashMap = (HashMap) this.f57661e;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: k */
    public synchronized void m34636k(Object obj) {
        Class<?> cls = obj.getClass();
        C1255Sr m34632g = m34632g(cls);
        int m6793a = m34632g.m6793a(obj);
        int m6794b = m34632g.m6794b() * m6793a;
        if (m6794b <= this.f57657a / 2) {
            UU0 uu0 = (UU0) this.f57660d;
            InterfaceC12639pq1 interfaceC12639pq1 = (InterfaceC12639pq1) ((ArrayDeque) uu0.f1b).poll();
            if (interfaceC12639pq1 == null) {
                interfaceC12639pq1 = uu0.m7318F0();
            }
            TU0 tu0 = (TU0) interfaceC12639pq1;
            tu0.f14734b = m6793a;
            tu0.f14735c = cls;
            ((C11197gz2) this.f57659c).m29970s(tu0, obj);
            NavigableMap m34635j = m34635j(cls);
            Integer num = (Integer) m34635j.get(Integer.valueOf(tu0.f14734b));
            Integer valueOf = Integer.valueOf(tu0.f14734b);
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            m34635j.put(valueOf, Integer.valueOf(i));
            this.f57658b += m6794b;
            m34630e(this.f57657a);
        }
    }

    public C13210tK0(int i) {
        this.f57659c = new C11197gz2(16, (byte) 0);
        this.f57660d = new UU0(0);
        this.f57661e = new HashMap();
        this.f57662f = new HashMap();
        this.f57657a = i;
    }

    public C13210tK0(C12273ne0 c12273ne0, C12555pI1 c12555pI1, int i, int i2, Random random, HashMap hashMap) {
        this.f57662f = c12273ne0;
        this.f57659c = c12555pI1;
        this.f57657a = i;
        this.f57658b = i2;
        this.f57660d = random;
        this.f57661e = hashMap;
    }
}
