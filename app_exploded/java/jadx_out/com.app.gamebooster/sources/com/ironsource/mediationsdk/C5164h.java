package com.ironsource.mediationsdk;

import com.ironsource.C3289A2;
import com.ironsource.C5264r0;
import com.ironsource.C5285s2;
import com.ironsource.C5366ua;
import com.ironsource.mediationsdk.IronSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.InterfaceC7607lR;

/* renamed from: com.ironsource.mediationsdk.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5164h {

    /* renamed from: a */
    private final IronSource.EnumC5137a f36390a;

    /* renamed from: b */
    private final ArrayList<C3289A2> f36391b;

    /* renamed from: c */
    private boolean f36392c;

    /* renamed from: d */
    private String f36393d;

    /* renamed from: e */
    private boolean f36394e;

    /* renamed from: f */
    private Map<String, Object> f36395f;

    /* renamed from: g */
    private List<String> f36396g;

    /* renamed from: h */
    private int f36397h;

    /* renamed from: i */
    private C5285s2 f36398i;

    /* renamed from: j */
    private C5366ua f36399j;

    /* renamed from: k */
    private String f36400k;

    /* renamed from: l */
    private ISBannerSize f36401l;

    /* renamed from: m */
    private boolean f36402m;

    /* renamed from: n */
    private boolean f36403n;

    /* renamed from: o */
    private boolean f36404o;

    /* renamed from: p */
    private String f36405p;

    /* renamed from: q */
    private String f36406q;

    /* renamed from: r */
    private Boolean f36407r;

    /* renamed from: s */
    private Double f36408s;

    /* renamed from: t */
    private String f36409t;

    /* renamed from: u */
    private String f36410u;

    /* renamed from: v */
    private C5264r0 f36411v;

    public C5164h(IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(enumC5137a, "adUnit");
        this.f36390a = enumC5137a;
        this.f36391b = new ArrayList<>();
        this.f36393d = "";
        this.f36395f = new HashMap();
        this.f36396g = new ArrayList();
        this.f36397h = -1;
        this.f36400k = "";
    }

    @InterfaceC7607lR
    /* renamed from: j */
    public static /* synthetic */ void m22729j() {
    }

    @InterfaceC7607lR
    /* renamed from: o */
    public static /* synthetic */ void m22730o() {
    }

    /* renamed from: a */
    public final IronSource.EnumC5137a m22731a() {
        return this.f36390a;
    }

    /* renamed from: b */
    public final void m22747b(boolean z) {
        this.f36394e = z;
    }

    /* renamed from: c */
    public final void m22750c(boolean z) {
        this.f36392c = z;
    }

    /* renamed from: d */
    public final IronSource.EnumC5137a m22751d() {
        return this.f36390a;
    }

    /* renamed from: e */
    public final void m22756e(boolean z) {
        this.f36404o = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5164h) && this.f36390a == ((C5164h) obj).f36390a;
    }

    /* renamed from: f */
    public final C5285s2 m22757f() {
        return this.f36398i;
    }

    /* renamed from: g */
    public final ISBannerSize m22759g() {
        return this.f36401l;
    }

    /* renamed from: h */
    public final Double m22760h() {
        return this.f36408s;
    }

    public int hashCode() {
        return this.f36390a.hashCode();
    }

    /* renamed from: i */
    public final Map<String, Object> m22761i() {
        return this.f36395f;
    }

    /* renamed from: k */
    public final String m22762k() {
        return this.f36410u;
    }

    /* renamed from: l */
    public final String m22763l() {
        return this.f36393d;
    }

    /* renamed from: m */
    public final ArrayList<C3289A2> m22764m() {
        return this.f36391b;
    }

    /* renamed from: n */
    public final List<String> m22765n() {
        return this.f36396g;
    }

    /* renamed from: p */
    public final String m22766p() {
        return this.f36409t;
    }

    /* renamed from: q */
    public final C5366ua m22767q() {
        return this.f36399j;
    }

    /* renamed from: r */
    public final int m22768r() {
        return this.f36397h;
    }

    /* renamed from: s */
    public final boolean m22769s() {
        return this.f36403n;
    }

    /* renamed from: t */
    public final boolean m22770t() {
        return this.f36404o;
    }

    public String toString() {
        return "AuctionRequestParams(adUnit=" + this.f36390a + ")";
    }

    /* renamed from: u */
    public final String m22771u() {
        return this.f36400k;
    }

    /* renamed from: v */
    public final boolean m22772v() {
        return this.f36402m;
    }

    /* renamed from: w */
    public final boolean m22773w() {
        return this.f36394e;
    }

    /* renamed from: x */
    public final Boolean m22774x() {
        return this.f36407r;
    }

    /* renamed from: y */
    public final boolean m22775y() {
        return this.f36392c;
    }

    /* renamed from: a */
    public final C5164h m22732a(IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(enumC5137a, "adUnit");
        return new C5164h(enumC5137a);
    }

    /* renamed from: b */
    public final void m22746b(String str) {
        this.f36405p = str;
    }

    /* renamed from: c */
    public final void m22749c(String str) {
        this.f36410u = str;
    }

    /* renamed from: d */
    public final void m22752d(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f36393d = str;
    }

    /* renamed from: e */
    public final String m22754e() {
        return this.f36405p;
    }

    /* renamed from: f */
    public final void m22758f(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f36400k = str;
    }

    /* renamed from: a */
    public static /* synthetic */ C5164h m22728a(C5164h c5164h, IronSource.EnumC5137a enumC5137a, int i, Object obj) {
        if ((i & 1) != 0) {
            enumC5137a = c5164h.f36390a;
        }
        return c5164h.m22732a(enumC5137a);
    }

    /* renamed from: b */
    public final String m22745b() {
        return this.f36406q;
    }

    /* renamed from: c */
    public final C5264r0 m22748c() {
        return this.f36411v;
    }

    /* renamed from: d */
    public final void m22753d(boolean z) {
        this.f36403n = z;
    }

    /* renamed from: e */
    public final void m22755e(String str) {
        this.f36409t = str;
    }

    /* renamed from: a */
    public final void m22734a(C3289A2 c3289a2) {
        AbstractC10379bz0.m10865q(c3289a2, "instanceInfo");
        this.f36391b.add(c3289a2);
    }

    /* renamed from: a */
    public final void m22743a(Map<String, Object> map) {
        AbstractC10379bz0.m10865q(map, "<set-?>");
        this.f36395f = map;
    }

    /* renamed from: a */
    public final void m22742a(List<String> list) {
        AbstractC10379bz0.m10865q(list, "<set-?>");
        this.f36396g = list;
    }

    /* renamed from: a */
    public final void m22733a(int i) {
        this.f36397h = i;
    }

    /* renamed from: a */
    public final void m22737a(C5285s2 c5285s2) {
        this.f36398i = c5285s2;
    }

    /* renamed from: a */
    public final void m22738a(C5366ua c5366ua) {
        this.f36399j = c5366ua;
    }

    /* renamed from: a */
    public final void m22735a(ISBannerSize iSBannerSize) {
        this.f36401l = iSBannerSize;
    }

    /* renamed from: a */
    public final void m22744a(boolean z) {
        this.f36402m = z;
    }

    /* renamed from: a */
    public final void m22741a(String str) {
        this.f36406q = str;
    }

    /* renamed from: a */
    public final void m22739a(Boolean bool) {
        this.f36407r = bool;
    }

    /* renamed from: a */
    public final void m22740a(Double d) {
        this.f36408s = d;
    }

    /* renamed from: a */
    public final void m22736a(C5264r0 c5264r0) {
        this.f36411v = c5264r0;
    }
}
