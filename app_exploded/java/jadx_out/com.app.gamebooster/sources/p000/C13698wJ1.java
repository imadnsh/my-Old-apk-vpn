package p000;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: wJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13698wJ1 implements InterfaceC14145z32, InterfaceC13983y32 {

    /* renamed from: i */
    public static final TreeMap f59633i = new TreeMap();

    /* renamed from: a */
    public final int f59634a;

    /* renamed from: b */
    public volatile String f59635b;

    /* renamed from: c */
    public final long[] f59636c;

    /* renamed from: d */
    public final double[] f59637d;

    /* renamed from: e */
    public final String[] f59638e;

    /* renamed from: f */
    public final byte[][] f59639f;

    /* renamed from: g */
    public final int[] f59640g;

    /* renamed from: h */
    public int f59641h;

    public C13698wJ1(int i) {
        this.f59634a = i;
        int i2 = i + 1;
        this.f59640g = new int[i2];
        this.f59636c = new long[i2];
        this.f59637d = new double[i2];
        this.f59638e = new String[i2];
        this.f59639f = new byte[i2][];
    }

    /* renamed from: e */
    public static final C13698wJ1 m35348e(int i, String str) {
        AbstractC10379bz0.m10865q(str, "query");
        TreeMap treeMap = f59633i;
        synchronized (treeMap) {
            Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry == null) {
                C13698wJ1 c13698wJ1 = new C13698wJ1(i);
                c13698wJ1.f59635b = str;
                c13698wJ1.f59641h = i;
                return c13698wJ1;
            }
            treeMap.remove(ceilingEntry.getKey());
            C13698wJ1 c13698wJ12 = (C13698wJ1) ceilingEntry.getValue();
            c13698wJ12.getClass();
            c13698wJ12.f59635b = str;
            c13698wJ12.f59641h = i;
            return c13698wJ12;
        }
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: J */
    public final void mo30084J(int i, String str) {
        AbstractC10379bz0.m10865q(str, "value");
        this.f59640g[i] = 4;
        this.f59638e[i] = str;
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: R */
    public final void mo30085R(int i, long j) {
        this.f59640g[i] = 2;
        this.f59636c[i] = j;
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: T */
    public final void mo30086T(int i, byte[] bArr) {
        this.f59640g[i] = 5;
        this.f59639f[i] = bArr;
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: a0 */
    public final void mo30087a0(int i) {
        this.f59640g[i] = 1;
    }

    @Override // p000.InterfaceC14145z32
    /* renamed from: c */
    public final String mo3200c() {
        String str = this.f59635b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // p000.InterfaceC14145z32
    /* renamed from: g */
    public final void mo3204g(InterfaceC13983y32 interfaceC13983y32) {
        int i = this.f59641h;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.f59640g[i2];
            if (i3 == 1) {
                interfaceC13983y32.mo30087a0(i2);
            } else if (i3 == 2) {
                interfaceC13983y32.mo30085R(i2, this.f59636c[i2]);
            } else if (i3 == 3) {
                interfaceC13983y32.mo30088q(i2, this.f59637d[i2]);
            } else if (i3 == 4) {
                String str = this.f59638e[i2];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC13983y32.mo30084J(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.f59639f[i2];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC13983y32.mo30086T(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: q */
    public final void mo30088q(int i, double d) {
        this.f59640g[i] = 3;
        this.f59637d[i] = d;
    }

    public final void release() {
        TreeMap treeMap = f59633i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f59634a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                AbstractC10379bz0.m10864p(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }
}
