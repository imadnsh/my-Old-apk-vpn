package androidx.glance.appwidget.protobuf;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import p000.C6664gz;
import p000.C7985qs;
import p000.K71;

/* renamed from: androidx.glance.appwidget.protobuf.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1844k {

    /* renamed from: f */
    public static final C1844k f21139f = new C1844k(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f21140a;

    /* renamed from: b */
    public int[] f21141b;

    /* renamed from: c */
    public Object[] f21142c;

    /* renamed from: d */
    public int f21143d = -1;

    /* renamed from: e */
    public boolean f21144e;

    public C1844k(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f21140a = i;
        this.f21141b = iArr;
        this.f21142c = objArr;
        this.f21144e = z;
    }

    /* renamed from: a */
    public final void m10052a(int i) {
        int[] iArr = this.f21141b;
        if (i > iArr.length) {
            int i2 = this.f21140a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f21141b = Arrays.copyOf(iArr, i);
            this.f21142c = Arrays.copyOf(this.f21142c, i);
        }
    }

    /* renamed from: b */
    public final int m10053b() {
        int m29932l0;
        int m29934n0;
        int m29928h0;
        int i = this.f21143d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f21140a; i3++) {
            int i4 = this.f21141b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f21142c[i3]).getClass();
                    m29928h0 = C6664gz.m29928h0(i5);
                } else if (i6 == 2) {
                    m29928h0 = C6664gz.m29925e0(i5, (C7985qs) this.f21142c[i3]);
                } else if (i6 == 3) {
                    m29932l0 = C6664gz.m29932l0(i5) * 2;
                    m29934n0 = ((C1844k) this.f21142c[i3]).m10053b();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(InvalidProtocolBufferException.m9905b());
                    }
                    ((Integer) this.f21142c[i3]).getClass();
                    m29928h0 = C6664gz.m29927g0(i5);
                }
                i2 = m29928h0 + i2;
            } else {
                long longValue = ((Long) this.f21142c[i3]).longValue();
                m29932l0 = C6664gz.m29932l0(i5);
                m29934n0 = C6664gz.m29934n0(longValue);
            }
            i2 = m29934n0 + m29932l0 + i2;
        }
        this.f21143d = i2;
        return i2;
    }

    /* renamed from: c */
    public final void m10054c(int i, Object obj) {
        if (!this.f21144e) {
            throw new UnsupportedOperationException();
        }
        m10052a(this.f21140a + 1);
        int[] iArr = this.f21141b;
        int i2 = this.f21140a;
        iArr[i2] = i;
        this.f21142c[i2] = obj;
        this.f21140a = i2 + 1;
    }

    /* renamed from: d */
    public final void m10055d(K71 k71) {
        if (this.f21140a == 0) {
            return;
        }
        k71.getClass();
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        for (int i = 0; i < this.f21140a; i++) {
            int i2 = this.f21141b[i];
            Object obj = this.f21142c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                c6664gz.m29939E0(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                c6664gz.m29953v0(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                k71.m3998z(i3, (C7985qs) obj);
            } else if (i4 == 3) {
                c6664gz.m29936B0(i3, 3);
                ((C1844k) obj).m10055d(k71);
                c6664gz.m29936B0(i3, 4);
            } else {
                if (i4 != 5) {
                    throw new RuntimeException(InvalidProtocolBufferException.m9905b());
                }
                c6664gz.m29951t0(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1844k)) {
            return false;
        }
        C1844k c1844k = (C1844k) obj;
        int i = this.f21140a;
        if (i == c1844k.f21140a) {
            int[] iArr = this.f21141b;
            int[] iArr2 = c1844k.f21141b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.f21142c;
                    Object[] objArr2 = c1844k.f21142c;
                    int i3 = this.f21140a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f21140a;
        int i2 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + i) * 31;
        int[] iArr = this.f21141b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.f21142c;
        int i7 = this.f21140a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
