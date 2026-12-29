package p000;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: rY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12912rY0 {

    /* renamed from: a */
    public final Object f56196a;

    /* renamed from: b */
    public final int f56197b;

    /* renamed from: c */
    public final int f56198c;

    /* renamed from: d */
    public final long f56199d;

    /* renamed from: e */
    public final int f56200e;

    public C12912rY0(Object obj) {
        this(obj, -1L);
    }

    /* renamed from: a */
    public final C12912rY0 m33836a(Object obj) {
        if (this.f56196a.equals(obj)) {
            return this;
        }
        return new C12912rY0(obj, this.f56197b, this.f56198c, this.f56199d, this.f56200e);
    }

    /* renamed from: b */
    public final boolean m33837b() {
        return this.f56197b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12912rY0)) {
            return false;
        }
        C12912rY0 c12912rY0 = (C12912rY0) obj;
        return this.f56196a.equals(c12912rY0.f56196a) && this.f56197b == c12912rY0.f56197b && this.f56198c == c12912rY0.f56198c && this.f56199d == c12912rY0.f56199d && this.f56200e == c12912rY0.f56200e;
    }

    public final int hashCode() {
        return ((((((((this.f56196a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f56197b) * 31) + this.f56198c) * 31) + ((int) this.f56199d)) * 31) + this.f56200e;
    }

    public C12912rY0(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public C12912rY0(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public C12912rY0(Object obj, int i, int i2, long j, int i3) {
        this.f56196a = obj;
        this.f56197b = i;
        this.f56198c = i2;
        this.f56199d = j;
        this.f56200e = i3;
    }
}
