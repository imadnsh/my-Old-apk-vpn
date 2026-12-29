package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.lc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5112lc {

    /* renamed from: m */
    public static final a f35505m = new a(null);

    /* renamed from: n */
    private static final int f35506n = 0;

    /* renamed from: a */
    private final boolean f35507a;

    /* renamed from: b */
    private C3737Z1 f35508b;

    /* renamed from: c */
    private int f35509c;

    /* renamed from: d */
    private long f35510d;

    /* renamed from: e */
    private boolean f35511e;

    /* renamed from: f */
    private final ArrayList<C5406wc> f35512f;

    /* renamed from: g */
    private C5406wc f35513g;

    /* renamed from: h */
    private int f35514h;

    /* renamed from: i */
    private C3451J2 f35515i;

    /* renamed from: j */
    private long f35516j;

    /* renamed from: k */
    private boolean f35517k;

    /* renamed from: l */
    private boolean f35518l;

    /* renamed from: com.ironsource.lc$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C5112lc(int i, long j, boolean z, C3737Z1 c3737z1, C3451J2 c3451j2, int i2, long j2, boolean z2, boolean z3, boolean z4) {
        AbstractC10379bz0.m10865q(c3737z1, "events");
        AbstractC10379bz0.m10865q(c3451j2, "auctionSettings");
        this.f35507a = z4;
        this.f35512f = new ArrayList<>();
        this.f35509c = i;
        this.f35510d = j;
        this.f35511e = z;
        this.f35508b = c3737z1;
        this.f35514h = i2;
        this.f35515i = c3451j2;
        this.f35516j = j2;
        this.f35517k = z2;
        this.f35518l = z3;
    }

    /* renamed from: a */
    public final void m22276a(C3737Z1 c3737z1) {
        AbstractC10379bz0.m10865q(c3737z1, "<set-?>");
        this.f35508b = c3737z1;
    }

    /* renamed from: b */
    public final int m22280b() {
        return this.f35509c;
    }

    /* renamed from: c */
    public final long m22284c() {
        return this.f35510d;
    }

    /* renamed from: d */
    public final C3451J2 m22286d() {
        return this.f35515i;
    }

    /* renamed from: e */
    public final C5406wc m22287e() {
        Iterator<C5406wc> it = this.f35512f.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            C5406wc next = it.next();
            AbstractC10379bz0.m10864p(next, "next(...)");
            C5406wc c5406wc = next;
            if (c5406wc.m18021d()) {
                return c5406wc;
            }
        }
        return this.f35513g;
    }

    /* renamed from: f */
    public final int m22288f() {
        return this.f35514h;
    }

    /* renamed from: g */
    public final C3737Z1 m22289g() {
        return this.f35508b;
    }

    /* renamed from: h */
    public final long m22290h() {
        return this.f35516j;
    }

    /* renamed from: i */
    public final boolean m22291i() {
        return this.f35517k;
    }

    /* renamed from: j */
    public final boolean m22292j() {
        return this.f35507a;
    }

    /* renamed from: k */
    public final boolean m22293k() {
        return this.f35518l;
    }

    public String toString() {
        return "NativeAdConfigurations{parallelLoad=" + this.f35509c + ", bidderExclusive=" + this.f35511e + "}";
    }

    /* renamed from: a */
    public final void m22273a(int i) {
        this.f35509c = i;
    }

    /* renamed from: b */
    public final void m22281b(int i) {
        this.f35514h = i;
    }

    /* renamed from: c */
    public final void m22285c(boolean z) {
        this.f35518l = z;
    }

    /* renamed from: a */
    public final void m22274a(long j) {
        this.f35510d = j;
    }

    /* renamed from: b */
    public final void m22282b(long j) {
        this.f35516j = j;
    }

    /* renamed from: a */
    public final boolean m22279a() {
        return this.f35511e;
    }

    /* renamed from: b */
    public final void m22283b(boolean z) {
        this.f35517k = z;
    }

    /* renamed from: a */
    public final void m22278a(boolean z) {
        this.f35511e = z;
    }

    /* renamed from: a */
    public final void m22275a(C3451J2 c3451j2) {
        AbstractC10379bz0.m10865q(c3451j2, "<set-?>");
        this.f35515i = c3451j2;
    }

    /* renamed from: a */
    public final void m22277a(C5406wc c5406wc) {
        if (c5406wc != null) {
            this.f35512f.add(c5406wc);
            if (this.f35513g == null) {
                this.f35513g = c5406wc;
            } else if (c5406wc.m18019b() == 0) {
                this.f35513g = c5406wc;
            }
        }
    }

    /* renamed from: a */
    public final C5406wc m22272a(String str) {
        AbstractC10379bz0.m10865q(str, "placementName");
        Iterator<C5406wc> it = this.f35512f.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            C5406wc next = it.next();
            AbstractC10379bz0.m10864p(next, "next(...)");
            C5406wc c5406wc = next;
            if (AbstractC10379bz0.m10859k(c5406wc.m18020c(), str)) {
                return c5406wc;
            }
        }
        return null;
    }
}
