package com.ironsource;

import com.ironsource.mediationsdk.adquality.C5139a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.d4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4949d4 {

    /* renamed from: a */
    private final C5445ye f34831a;

    /* renamed from: b */
    private final C3709X9 f34832b;

    /* renamed from: c */
    private final C5103l3 f34833c;

    /* renamed from: d */
    private final C5112lc f34834d;

    /* renamed from: e */
    private final C3611S1 f34835e;

    /* renamed from: f */
    private final C5280rg f34836f;

    /* renamed from: g */
    private final C5139a f34837g;

    /* renamed from: com.ironsource.d4$a */
    public static final class a {

        /* renamed from: a */
        private C5445ye f34838a;

        /* renamed from: b */
        private C3709X9 f34839b;

        /* renamed from: c */
        private C5103l3 f34840c;

        /* renamed from: d */
        private C5112lc f34841d;

        /* renamed from: e */
        private C3611S1 f34842e;

        /* renamed from: f */
        private C5280rg f34843f;

        /* renamed from: g */
        private C5139a f34844g;

        public a() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        /* renamed from: a */
        public final a m21375a(C5445ye c5445ye, C3709X9 c3709x9, C5103l3 c5103l3, C5112lc c5112lc, C3611S1 c3611s1, C5280rg c5280rg, C5139a c5139a) {
            return new a(c5445ye, c3709x9, c5103l3, c5112lc, c3611s1, c5280rg, c5139a);
        }

        /* renamed from: b */
        public final C5445ye m21379b() {
            return this.f34838a;
        }

        /* renamed from: c */
        public final C3709X9 m21386c() {
            return this.f34839b;
        }

        /* renamed from: d */
        public final C5103l3 m21387d() {
            return this.f34840c;
        }

        /* renamed from: e */
        public final C5112lc m21388e() {
            return this.f34841d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return AbstractC10379bz0.m10859k(this.f34838a, aVar.f34838a) && AbstractC10379bz0.m10859k(this.f34839b, aVar.f34839b) && AbstractC10379bz0.m10859k(this.f34840c, aVar.f34840c) && AbstractC10379bz0.m10859k(this.f34841d, aVar.f34841d) && AbstractC10379bz0.m10859k(this.f34842e, aVar.f34842e) && AbstractC10379bz0.m10859k(this.f34843f, aVar.f34843f) && AbstractC10379bz0.m10859k(this.f34844g, aVar.f34844g);
        }

        /* renamed from: f */
        public final C3611S1 m21389f() {
            return this.f34842e;
        }

        /* renamed from: g */
        public final C5280rg m21390g() {
            return this.f34843f;
        }

        /* renamed from: h */
        public final C5139a m21391h() {
            return this.f34844g;
        }

        public int hashCode() {
            C5445ye c5445ye = this.f34838a;
            int hashCode = (c5445ye == null ? 0 : c5445ye.hashCode()) * 31;
            C3709X9 c3709x9 = this.f34839b;
            int hashCode2 = (hashCode + (c3709x9 == null ? 0 : c3709x9.hashCode())) * 31;
            C5103l3 c5103l3 = this.f34840c;
            int hashCode3 = (hashCode2 + (c5103l3 == null ? 0 : c5103l3.hashCode())) * 31;
            C5112lc c5112lc = this.f34841d;
            int hashCode4 = (hashCode3 + (c5112lc == null ? 0 : c5112lc.hashCode())) * 31;
            C3611S1 c3611s1 = this.f34842e;
            int hashCode5 = (hashCode4 + (c3611s1 == null ? 0 : c3611s1.hashCode())) * 31;
            C5280rg c5280rg = this.f34843f;
            int hashCode6 = (hashCode5 + (c5280rg == null ? 0 : c5280rg.hashCode())) * 31;
            C5139a c5139a = this.f34844g;
            return hashCode6 + (c5139a != null ? c5139a.hashCode() : 0);
        }

        /* renamed from: i */
        public final C5139a m21392i() {
            return this.f34844g;
        }

        /* renamed from: j */
        public final C3611S1 m21393j() {
            return this.f34842e;
        }

        /* renamed from: k */
        public final C5103l3 m21394k() {
            return this.f34840c;
        }

        /* renamed from: l */
        public final C3709X9 m21395l() {
            return this.f34839b;
        }

        /* renamed from: m */
        public final C5112lc m21396m() {
            return this.f34841d;
        }

        /* renamed from: n */
        public final C5445ye m21397n() {
            return this.f34838a;
        }

        /* renamed from: o */
        public final C5280rg m21398o() {
            return this.f34843f;
        }

        public String toString() {
            return "Builder(rewardedVideoConfigurations=" + this.f34838a + ", interstitialConfigurations=" + this.f34839b + ", bannerConfigurations=" + this.f34840c + ", nativeAdConfigurations=" + this.f34841d + ", applicationConfigurations=" + this.f34842e + ", testSuiteSettings=" + this.f34843f + ", adQualityConfigurations=" + this.f34844g + ")";
        }

        public a(C5445ye c5445ye, C3709X9 c3709x9, C5103l3 c5103l3, C5112lc c5112lc, C3611S1 c3611s1, C5280rg c5280rg, C5139a c5139a) {
            this.f34838a = c5445ye;
            this.f34839b = c3709x9;
            this.f34840c = c5103l3;
            this.f34841d = c5112lc;
            this.f34842e = c3611s1;
            this.f34843f = c5280rg;
            this.f34844g = c5139a;
        }

        /* renamed from: a */
        public static /* synthetic */ a m21368a(a aVar, C5445ye c5445ye, C3709X9 c3709x9, C5103l3 c5103l3, C5112lc c5112lc, C3611S1 c3611s1, C5280rg c5280rg, C5139a c5139a, int i, Object obj) {
            if ((i & 1) != 0) {
                c5445ye = aVar.f34838a;
            }
            if ((i & 2) != 0) {
                c3709x9 = aVar.f34839b;
            }
            if ((i & 4) != 0) {
                c5103l3 = aVar.f34840c;
            }
            if ((i & 8) != 0) {
                c5112lc = aVar.f34841d;
            }
            if ((i & 16) != 0) {
                c3611s1 = aVar.f34842e;
            }
            if ((i & 32) != 0) {
                c5280rg = aVar.f34843f;
            }
            if ((i & 64) != 0) {
                c5139a = aVar.f34844g;
            }
            C5280rg c5280rg2 = c5280rg;
            C5139a c5139a2 = c5139a;
            C3611S1 c3611s12 = c3611s1;
            C5103l3 c5103l32 = c5103l3;
            return aVar.m21375a(c5445ye, c3709x9, c5103l32, c5112lc, c3611s12, c5280rg2, c5139a2);
        }

        /* renamed from: b */
        public final void m21385b(C5445ye c5445ye) {
            this.f34838a = c5445ye;
        }

        /* renamed from: a */
        public final void m21377a(C5280rg c5280rg) {
            this.f34843f = c5280rg;
        }

        /* renamed from: b */
        public final void m21381b(C3709X9 c3709x9) {
            this.f34839b = c3709x9;
        }

        /* renamed from: a */
        public final a m21374a(C5445ye c5445ye) {
            this.f34838a = c5445ye;
            return this;
        }

        /* renamed from: b */
        public final void m21382b(C5103l3 c5103l3) {
            this.f34840c = c5103l3;
        }

        /* renamed from: a */
        public final a m21370a(C3709X9 c3709x9) {
            this.f34839b = c3709x9;
            return this;
        }

        /* renamed from: b */
        public final void m21383b(C5112lc c5112lc) {
            this.f34841d = c5112lc;
        }

        /* renamed from: a */
        public final a m21371a(C5103l3 c5103l3) {
            this.f34840c = c5103l3;
            return this;
        }

        /* renamed from: b */
        public final void m21380b(C3611S1 c3611s1) {
            this.f34842e = c3611s1;
        }

        /* renamed from: a */
        public final a m21372a(C5112lc c5112lc) {
            this.f34841d = c5112lc;
            return this;
        }

        /* renamed from: b */
        public final void m21384b(C5139a c5139a) {
            this.f34844g = c5139a;
        }

        /* renamed from: a */
        public final a m21369a(C3611S1 c3611s1) {
            this.f34842e = c3611s1;
            return this;
        }

        /* renamed from: b */
        public final a m21378b(C5280rg c5280rg) {
            this.f34843f = c5280rg;
            return this;
        }

        /* renamed from: a */
        public final a m21373a(C5139a c5139a) {
            this.f34844g = c5139a;
            return this;
        }

        public /* synthetic */ a(C5445ye c5445ye, C3709X9 c3709x9, C5103l3 c5103l3, C5112lc c5112lc, C3611S1 c3611s1, C5280rg c5280rg, C5139a c5139a, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : c5445ye, (i & 2) != 0 ? null : c3709x9, (i & 4) != 0 ? null : c5103l3, (i & 8) != 0 ? null : c5112lc, (i & 16) != 0 ? null : c3611s1, (i & 32) != 0 ? null : c5280rg, (i & 64) != 0 ? null : c5139a);
        }

        /* renamed from: a */
        public final C4949d4 m21376a() {
            return new C4949d4(this.f34838a, this.f34839b, this.f34840c, this.f34841d, this.f34842e, this.f34843f, this.f34844g, null);
        }
    }

    public /* synthetic */ C4949d4(C5445ye c5445ye, C3709X9 c3709x9, C5103l3 c5103l3, C5112lc c5112lc, C3611S1 c3611s1, C5280rg c5280rg, C5139a c5139a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c5445ye, c3709x9, c5103l3, c5112lc, c3611s1, c5280rg, c5139a);
    }

    /* renamed from: a */
    public final C5139a m21361a() {
        return this.f34837g;
    }

    /* renamed from: b */
    public final C3611S1 m21362b() {
        return this.f34835e;
    }

    /* renamed from: c */
    public final C5103l3 m21363c() {
        return this.f34833c;
    }

    /* renamed from: d */
    public final C3709X9 m21364d() {
        return this.f34832b;
    }

    /* renamed from: e */
    public final C5112lc m21365e() {
        return this.f34834d;
    }

    /* renamed from: f */
    public final C5445ye m21366f() {
        return this.f34831a;
    }

    /* renamed from: g */
    public final C5280rg m21367g() {
        return this.f34836f;
    }

    public String toString() {
        return "configurations(\n" + this.f34831a + IOUtils.LINE_SEPARATOR_UNIX + this.f34832b + IOUtils.LINE_SEPARATOR_UNIX + this.f34833c + IOUtils.LINE_SEPARATOR_UNIX + this.f34834d + ")";
    }

    private C4949d4(C5445ye c5445ye, C3709X9 c3709x9, C5103l3 c5103l3, C5112lc c5112lc, C3611S1 c3611s1, C5280rg c5280rg, C5139a c5139a) {
        this.f34831a = c5445ye;
        this.f34832b = c3709x9;
        this.f34833c = c5103l3;
        this.f34834d = c5112lc;
        this.f34835e = c3611s1;
        this.f34836f = c5280rg;
        this.f34837g = c5139a;
    }
}
