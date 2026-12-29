package com.applovin.impl;

import com.applovin.impl.mediation.C2683h;
import com.applovin.mediation.MaxError;
import p000.GD0;

/* renamed from: com.applovin.impl.h5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2598h5 {

    /* renamed from: a */
    private final C2608i5 f24372a;

    /* renamed from: b */
    private final String f24373b;

    /* renamed from: c */
    private final String f24374c;

    /* renamed from: d */
    private final String f24375d;

    /* renamed from: e */
    private final MaxError f24376e;

    /* renamed from: f */
    private final long f24377f;

    /* renamed from: g */
    private final long f24378g;

    /* renamed from: h */
    private final boolean f24379h;

    /* renamed from: com.applovin.impl.h5$a */
    public interface a {
        /* renamed from: a */
        void mo12513a(C2598h5 c2598h5);
    }

    private C2598h5(C2608i5 c2608i5, C2683h c2683h, String str, MaxError maxError, long j, long j2) {
        this(c2608i5, str, maxError, j, j2, c2683h != null ? c2683h.m13446i() : null, c2683h != null ? c2683h.m13438b() : null, false);
    }

    /* renamed from: a */
    public static C2598h5 m12504a(C2608i5 c2608i5, C2683h c2683h, String str, long j, long j2) {
        if (c2608i5 == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (c2683h != null) {
            return new C2598h5(c2608i5, c2683h, str, null, j, j2);
        }
        throw new IllegalArgumentException("No adapterWrapper specified");
    }

    /* renamed from: b */
    public long m12507b() {
        return this.f24378g;
    }

    /* renamed from: c */
    public MaxError m12508c() {
        return this.f24376e;
    }

    /* renamed from: d */
    public String m12509d() {
        return this.f24373b;
    }

    /* renamed from: e */
    public String m12510e() {
        return this.f24375d;
    }

    /* renamed from: f */
    public C2608i5 m12511f() {
        return this.f24372a;
    }

    /* renamed from: g */
    public boolean m12512g() {
        return this.f24379h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SignalCollectionResult{mSignalProviderSpec=");
        sb.append(this.f24372a);
        sb.append(", mSdkVersion='");
        sb.append(this.f24373b);
        sb.append("', mAdapterVersion='");
        sb.append(this.f24374c);
        sb.append("', mSignalDataLength='");
        String str = this.f24375d;
        sb.append(str != null ? str.length() : 0);
        sb.append("', mErrorMessage=");
        MaxError maxError = this.f24376e;
        return GD0.m2531m(sb, maxError != null ? maxError.getMessage() : "", '}');
    }

    private C2598h5(C2608i5 c2608i5, String str, MaxError maxError, long j, long j2, String str2, String str3, boolean z) {
        this.f24372a = c2608i5;
        this.f24375d = str;
        this.f24376e = maxError;
        this.f24377f = j;
        this.f24378g = j2;
        this.f24373b = str2;
        this.f24374c = str3;
        this.f24379h = z;
    }

    /* renamed from: a */
    public static C2598h5 m12505a(C2608i5 c2608i5, MaxError maxError) {
        return m12503a(c2608i5, (C2683h) null, maxError, -1L, -1L);
    }

    /* renamed from: a */
    public static C2598h5 m12503a(C2608i5 c2608i5, C2683h c2683h, MaxError maxError, long j, long j2) {
        if (c2608i5 != null) {
            return new C2598h5(c2608i5, c2683h, null, maxError, j, j2);
        }
        throw new IllegalArgumentException("No spec specified");
    }

    /* renamed from: a */
    public static C2598h5 m12502a(C2598h5 c2598h5) {
        return new C2598h5(c2598h5.m12511f(), c2598h5.m12510e(), c2598h5.m12508c(), c2598h5.f24377f, c2598h5.f24378g, c2598h5.m12509d(), c2598h5.m12506a(), true);
    }

    /* renamed from: a */
    public String m12506a() {
        return this.f24374c;
    }
}
