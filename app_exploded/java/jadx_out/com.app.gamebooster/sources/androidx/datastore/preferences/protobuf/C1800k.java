package androidx.datastore.preferences.protobuf;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import p000.C13893xZ1;
import p000.C7440iz;
import p000.C8129ss;

/* renamed from: androidx.datastore.preferences.protobuf.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1800k {

    /* renamed from: f */
    public static final C1800k f20925f = new C1800k(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f20926a;

    /* renamed from: b */
    public int[] f20927b;

    /* renamed from: c */
    public Object[] f20928c;

    /* renamed from: d */
    public int f20929d = -1;

    /* renamed from: e */
    public boolean f20930e;

    public C1800k(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f20926a = i;
        this.f20927b = iArr;
        this.f20928c = objArr;
        this.f20930e = z;
    }

    /* renamed from: a */
    public final void m9763a(int i) {
        int[] iArr = this.f20927b;
        if (i > iArr.length) {
            int i2 = this.f20926a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f20927b = Arrays.copyOf(iArr, i);
            this.f20928c = Arrays.copyOf(this.f20928c, i);
        }
    }

    /* renamed from: b */
    public final int m9764b() {
        int m31362z0;
        int m31358B0;
        int m31362z02;
        int i = this.f20929d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f20926a; i3++) {
            int i4 = this.f20927b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f20928c[i3]).getClass();
                    m31362z02 = C7440iz.m31362z0(i5) + 8;
                } else if (i6 == 2) {
                    m31362z02 = C7440iz.m31359w0(i5, (C8129ss) this.f20928c[i3]);
                } else if (i6 == 3) {
                    m31362z0 = C7440iz.m31362z0(i5) * 2;
                    m31358B0 = ((C1800k) this.f20928c[i3]).m9764b();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(InvalidProtocolBufferException.m9609b());
                    }
                    ((Integer) this.f20928c[i3]).getClass();
                    m31362z02 = C7440iz.m31362z0(i5) + 4;
                }
                i2 = m31362z02 + i2;
            } else {
                long longValue = ((Long) this.f20928c[i3]).longValue();
                m31362z0 = C7440iz.m31362z0(i5);
                m31358B0 = C7440iz.m31358B0(longValue);
            }
            i2 = m31358B0 + m31362z0 + i2;
        }
        this.f20929d = i2;
        return i2;
    }

    /* renamed from: c */
    public final void m9765c(int i, Object obj) {
        if (!this.f20930e) {
            throw new UnsupportedOperationException();
        }
        m9763a(this.f20926a + 1);
        int[] iArr = this.f20927b;
        int i2 = this.f20926a;
        iArr[i2] = i;
        this.f20928c[i2] = obj;
        this.f20926a = i2 + 1;
    }

    /* renamed from: d */
    public final void m9766d(C13893xZ1 c13893xZ1) {
        if (this.f20926a == 0) {
            return;
        }
        c13893xZ1.getClass();
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        for (int i = 0; i < this.f20926a; i++) {
            int i2 = this.f20927b[i];
            Object obj = this.f20928c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                c7440iz.m31382V0(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                c7440iz.m31372L0(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                c7440iz.m31368H0(i3, (C8129ss) obj);
            } else if (i4 == 3) {
                c7440iz.m31379S0(i3, 3);
                ((C1800k) obj).m9766d(c13893xZ1);
                c7440iz.m31379S0(i3, 4);
            } else {
                if (i4 != 5) {
                    throw new RuntimeException(InvalidProtocolBufferException.m9609b());
                }
                c7440iz.m31370J0(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1800k)) {
            return false;
        }
        C1800k c1800k = (C1800k) obj;
        int i = this.f20926a;
        if (i == c1800k.f20926a) {
            int[] iArr = this.f20927b;
            int[] iArr2 = c1800k.f20927b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.f20928c;
                    Object[] objArr2 = c1800k.f20928c;
                    int i3 = this.f20926a;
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
        int i = this.f20926a;
        int i2 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + i) * 31;
        int[] iArr = this.f20927b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.f20928c;
        int i7 = this.f20926a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
