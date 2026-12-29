package com.ironsource;

import android.view.View;
import com.ironsource.C3618S8;
import com.ironsource.C5126m4;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.enums.EnumEntries;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.LV1;
import p000.ViewOnClickListenerC7771nv;

/* renamed from: com.ironsource.W8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3690W8 {

    /* renamed from: a */
    private C3618S8 f30115a;

    /* renamed from: b */
    private View f30116b;

    /* renamed from: c */
    private View f30117c;

    /* renamed from: d */
    private View f30118d;

    /* renamed from: e */
    private View f30119e;

    /* renamed from: f */
    private View f30120f;

    /* renamed from: g */
    private View f30121g;

    /* renamed from: h */
    private View f30122h;

    /* renamed from: i */
    private a f30123i;

    /* renamed from: com.ironsource.W8$a */
    public interface a {
        /* renamed from: a */
        void mo19476a(C3662Ug c3662Ug);

        /* renamed from: a */
        void mo19477a(b bVar);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.ironsource.W8$b */
    public static final class b {

        /* renamed from: b */
        public static final b f30124b = new b("Title", 0, C5126m4.i.f35925G0);

        /* renamed from: c */
        public static final b f30125c = new b("Advertiser", 1, C5126m4.i.f35929I0);

        /* renamed from: d */
        public static final b f30126d = new b("Body", 2, "body");

        /* renamed from: e */
        public static final b f30127e = new b("Cta", 3, C5126m4.i.f35931J0);

        /* renamed from: f */
        public static final b f30128f = new b("Icon", 4, C5126m4.i.f35933K0);

        /* renamed from: g */
        public static final b f30129g = new b("Container", 5, "container");

        /* renamed from: h */
        public static final b f30130h = new b("PrivacyIcon", 6, C5126m4.i.f35937M0);

        /* renamed from: i */
        private static final /* synthetic */ b[] f30131i;

        /* renamed from: j */
        private static final /* synthetic */ EnumEntries f30132j;

        /* renamed from: a */
        private final String f30133a;

        static {
            b[] m20074a = m20074a();
            f30131i = m20074a;
            f30132j = LV1.m4405s(m20074a);
        }

        private b(String str, int i, String str2) {
            this.f30133a = str2;
        }

        /* renamed from: a */
        private static final /* synthetic */ b[] m20074a() {
            return new b[]{f30124b, f30125c, f30126d, f30127e, f30128f, f30129g, f30130h};
        }

        /* renamed from: b */
        public static EnumEntries m20075b() {
            return f30132j;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f30131i.clone();
        }

        /* renamed from: c */
        public final String m20076c() {
            return this.f30133a;
        }
    }

    /* renamed from: com.ironsource.W8$c */
    public static final class c implements C3618S8.a {
        public c() {
        }

        @Override // com.ironsource.C3618S8.a
        /* renamed from: a */
        public void mo19580a(C3662Ug c3662Ug) {
            AbstractC10379bz0.m10865q(c3662Ug, "viewVisibilityParams");
            a m20069n = C3690W8.this.m20069n();
            if (m20069n != null) {
                m20069n.mo19476a(c3662Ug);
            }
        }
    }

    public C3690W8(C3618S8 c3618s8, View view, View view2, View view3, View view4, View view5, View view6, View view7) {
        AbstractC10379bz0.m10865q(c3618s8, "containerView");
        AbstractC10379bz0.m10865q(view7, "privacyIconView");
        this.f30115a = c3618s8;
        this.f30116b = view;
        this.f30117c = view2;
        this.f30118d = view3;
        this.f30119e = view4;
        this.f30120f = view5;
        this.f30121g = view6;
        this.f30122h = view7;
        m20044r();
        m20045s();
    }

    /* renamed from: r */
    private final void m20044r() {
        m20041a(this, this.f30116b, b.f30124b);
        m20041a(this, this.f30117c, b.f30125c);
        m20041a(this, this.f30119e, b.f30126d);
        m20041a(this, this.f30121g, b.f30127e);
        m20041a(this, this.f30118d, b.f30128f);
        m20041a(this, this.f30115a, b.f30129g);
        m20041a(this, this.f30122h, b.f30130h);
    }

    /* renamed from: s */
    private final void m20045s() {
        this.f30115a.setListener$mediationsdk_release(new c());
    }

    /* renamed from: a */
    public final C3618S8 m20046a() {
        return this.f30115a;
    }

    /* renamed from: c */
    public final View m20053c() {
        return this.f30117c;
    }

    /* renamed from: d */
    public final View m20055d() {
        return this.f30118d;
    }

    /* renamed from: e */
    public final View m20057e() {
        return this.f30119e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3690W8)) {
            return false;
        }
        C3690W8 c3690w8 = (C3690W8) obj;
        return AbstractC10379bz0.m10859k(this.f30115a, c3690w8.f30115a) && AbstractC10379bz0.m10859k(this.f30116b, c3690w8.f30116b) && AbstractC10379bz0.m10859k(this.f30117c, c3690w8.f30117c) && AbstractC10379bz0.m10859k(this.f30118d, c3690w8.f30118d) && AbstractC10379bz0.m10859k(this.f30119e, c3690w8.f30119e) && AbstractC10379bz0.m10859k(this.f30120f, c3690w8.f30120f) && AbstractC10379bz0.m10859k(this.f30121g, c3690w8.f30121g) && AbstractC10379bz0.m10859k(this.f30122h, c3690w8.f30122h);
    }

    /* renamed from: f */
    public final View m20059f() {
        return this.f30120f;
    }

    /* renamed from: g */
    public final View m20061g() {
        return this.f30121g;
    }

    /* renamed from: h */
    public final View m20063h() {
        return this.f30122h;
    }

    public int hashCode() {
        int hashCode = this.f30115a.hashCode() * 31;
        View view = this.f30116b;
        int hashCode2 = (hashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.f30117c;
        int hashCode3 = (hashCode2 + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.f30118d;
        int hashCode4 = (hashCode3 + (view3 == null ? 0 : view3.hashCode())) * 31;
        View view4 = this.f30119e;
        int hashCode5 = (hashCode4 + (view4 == null ? 0 : view4.hashCode())) * 31;
        View view5 = this.f30120f;
        int hashCode6 = (hashCode5 + (view5 == null ? 0 : view5.hashCode())) * 31;
        View view6 = this.f30121g;
        return this.f30122h.hashCode() + ((hashCode6 + (view6 != null ? view6.hashCode() : 0)) * 31);
    }

    /* renamed from: i */
    public final View m20064i() {
        return this.f30117c;
    }

    /* renamed from: j */
    public final View m20065j() {
        return this.f30119e;
    }

    /* renamed from: k */
    public final C3618S8 m20066k() {
        return this.f30115a;
    }

    /* renamed from: l */
    public final View m20067l() {
        return this.f30121g;
    }

    /* renamed from: m */
    public final View m20068m() {
        return this.f30118d;
    }

    /* renamed from: n */
    public final a m20069n() {
        return this.f30123i;
    }

    /* renamed from: o */
    public final View m20070o() {
        return this.f30120f;
    }

    /* renamed from: p */
    public final View m20071p() {
        return this.f30122h;
    }

    /* renamed from: q */
    public final View m20072q() {
        return this.f30116b;
    }

    /* renamed from: t */
    public final JSONObject m20073t() {
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put(C5126m4.i.f35925G0, this.f30116b != null).put(C5126m4.i.f35929I0, this.f30117c != null).put("body", this.f30119e != null).put(C5126m4.i.f35931J0, this.f30121g != null).put(C5126m4.i.f35935L0, this.f30120f != null).put(C5126m4.i.f35933K0, this.f30118d != null);
        AbstractC10379bz0.m10864p(put, "put(...)");
        return put;
    }

    public String toString() {
        return "ISNNativeAdViewHolder(containerView=" + this.f30115a + ", titleView=" + this.f30116b + ", advertiserView=" + this.f30117c + ", iconView=" + this.f30118d + ", bodyView=" + this.f30119e + ", mediaView=" + this.f30120f + ", ctaView=" + this.f30121g + ", privacyIconView=" + this.f30122h + ")";
    }

    /* renamed from: a */
    public final C3690W8 m20047a(C3618S8 c3618s8, View view, View view2, View view3, View view4, View view5, View view6, View view7) {
        AbstractC10379bz0.m10865q(c3618s8, "containerView");
        AbstractC10379bz0.m10865q(view7, "privacyIconView");
        return new C3690W8(c3618s8, view, view2, view3, view4, view5, view6, view7);
    }

    /* renamed from: b */
    public final View m20051b() {
        return this.f30116b;
    }

    /* renamed from: c */
    public final void m20054c(View view) {
        this.f30121g = view;
    }

    /* renamed from: d */
    public final void m20056d(View view) {
        this.f30118d = view;
    }

    /* renamed from: e */
    public final void m20058e(View view) {
        this.f30120f = view;
    }

    /* renamed from: f */
    public final void m20060f(View view) {
        AbstractC10379bz0.m10865q(view, "<set-?>");
        this.f30122h = view;
    }

    /* renamed from: g */
    public final void m20062g(View view) {
        this.f30116b = view;
    }

    /* renamed from: a */
    public static /* synthetic */ C3690W8 m20040a(C3690W8 c3690w8, C3618S8 c3618s8, View view, View view2, View view3, View view4, View view5, View view6, View view7, int i, Object obj) {
        if ((i & 1) != 0) {
            c3618s8 = c3690w8.f30115a;
        }
        if ((i & 2) != 0) {
            view = c3690w8.f30116b;
        }
        if ((i & 4) != 0) {
            view2 = c3690w8.f30117c;
        }
        if ((i & 8) != 0) {
            view3 = c3690w8.f30118d;
        }
        if ((i & 16) != 0) {
            view4 = c3690w8.f30119e;
        }
        if ((i & 32) != 0) {
            view5 = c3690w8.f30120f;
        }
        if ((i & 64) != 0) {
            view6 = c3690w8.f30121g;
        }
        if ((i & 128) != 0) {
            view7 = c3690w8.f30122h;
        }
        View view8 = view6;
        View view9 = view7;
        View view10 = view4;
        View view11 = view5;
        return c3690w8.m20047a(c3618s8, view, view2, view3, view10, view11, view8, view9);
    }

    /* renamed from: b */
    public final void m20052b(View view) {
        this.f30119e = view;
    }

    /* renamed from: a */
    public final void m20049a(C3618S8 c3618s8) {
        AbstractC10379bz0.m10865q(c3618s8, "<set-?>");
        this.f30115a = c3618s8;
    }

    /* renamed from: a */
    public final void m20048a(View view) {
        this.f30117c = view;
    }

    /* renamed from: a */
    public final void m20050a(a aVar) {
        this.f30123i = aVar;
    }

    /* renamed from: a */
    private static final void m20041a(C3690W8 c3690w8, View view, b bVar) {
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC7771nv(2, c3690w8, bVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m20042a(C3690W8 c3690w8, b bVar, View view) {
        a aVar = c3690w8.f30123i;
        if (aVar != null) {
            aVar.mo19477a(bVar);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C3690W8(com.ironsource.C3618S8 r2, android.view.View r3, android.view.View r4, android.view.View r5, android.view.View r6, android.view.View r7, android.view.View r8, android.view.View r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 2
            r0 = 0
            if (r11 == 0) goto L6
            r3 = r0
        L6:
            r11 = r10 & 4
            if (r11 == 0) goto Lb
            r4 = r0
        Lb:
            r11 = r10 & 8
            if (r11 == 0) goto L10
            r5 = r0
        L10:
            r11 = r10 & 16
            if (r11 == 0) goto L15
            r6 = r0
        L15:
            r11 = r10 & 32
            if (r11 == 0) goto L1a
            r7 = r0
        L1a:
            r10 = r10 & 64
            if (r10 == 0) goto L28
            r10 = r9
            r9 = r0
        L20:
            r8 = r7
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r1
            goto L2b
        L28:
            r10 = r9
            r9 = r8
            goto L20
        L2b:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3690W8.<init>(com.ironsource.S8, android.view.View, android.view.View, android.view.View, android.view.View, android.view.View, android.view.View, android.view.View, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
