package com.ironsource;

import android.app.Activity;
import com.ironsource.InterfaceC5081k0;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.C13157t00;
import p000.LV1;

/* renamed from: com.ironsource.w6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5400w6 implements InterfaceC3365E6 {

    /* renamed from: a */
    private final C5218ob f38140a;

    /* renamed from: b */
    private final a f38141b;

    /* renamed from: c */
    private final C12400oN0 f38142c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.ironsource.w6$a */
    public static final class a {

        /* renamed from: a */
        public static final a f38143a = new a("Created", 0);

        /* renamed from: b */
        public static final a f38144b = new a("Closed", 1);

        /* renamed from: c */
        public static final a f38145c = new a("Expired", 2);

        /* renamed from: d */
        public static final a f38146d = new a("ShowFailed", 3);

        /* renamed from: e */
        public static final a f38147e = new a("LoadFailed", 4);

        /* renamed from: f */
        private static final /* synthetic */ a[] f38148f;

        /* renamed from: g */
        private static final /* synthetic */ EnumEntries f38149g;

        static {
            a[] m24566a = m24566a();
            f38148f = m24566a;
            f38149g = LV1.m4405s(m24566a);
        }

        private a(String str, int i) {
        }

        /* renamed from: a */
        private static final /* synthetic */ a[] m24566a() {
            return new a[]{f38143a, f38144b, f38145c, f38146d, f38147e};
        }

        /* renamed from: b */
        public static EnumEntries m24567b() {
            return f38149g;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f38148f.clone();
        }
    }

    public C5400w6(C5218ob c5218ob, a aVar) {
        AbstractC10379bz0.m10865q(c5218ob, "adInternal");
        AbstractC10379bz0.m10865q(aVar, "status");
        this.f38140a = c5218ob;
        this.f38141b = aVar;
        String uuid = c5218ob.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        this.f38142c = new C12400oN0(uuid, c5218ob.m23296h(), c5218ob.m23292d().toString(), null, null, null, C13157t00.f57499a);
    }

    /* renamed from: d */
    private final boolean m24565d() {
        if (this.f38140a.m23296h().length() == 0) {
            C5218ob c5218ob = this.f38140a;
            String uuid = c5218ob.m23293e().toString();
            AbstractC10379bz0.m10864p(uuid, "toString(...)");
            C5218ob.m23253a(c5218ob, new C12235nN0(624, uuid, this.f38140a.m23296h(), "Ad unit ID should be specified"), 0L, 2, null);
            return false;
        }
        if (!this.f38140a.m23294f().m18878a()) {
            C5218ob c5218ob2 = this.f38140a;
            String uuid2 = c5218ob2.m23293e().toString();
            AbstractC10379bz0.m10864p(uuid2, "toString(...)");
            C5218ob.m23253a(c5218ob2, new C12235nN0(625, uuid2, this.f38140a.m23296h(), "Load must be called after init success callback"), 0L, 2, null);
            return false;
        }
        C5133mb mo18648a = this.f38140a.m23300l().mo20257f().mo18648a();
        if (mo18648a != null && mo18648a.m22423a(this.f38140a.m23296h(), this.f38140a.m23292d())) {
            return true;
        }
        C5218ob c5218ob3 = this.f38140a;
        String uuid3 = c5218ob3.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid3, "toString(...)");
        C5218ob.m23253a(c5218ob3, new C12235nN0(626, uuid3, this.f38140a.m23296h(), "Invalid ad unit id"), 0L, 2, null);
        return false;
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17593a(Activity activity, String str) {
        AbstractC10379bz0.m10865q(activity, "activity");
        String str2 = this.f38141b == a.f38145c ? "Show called on expired ad" : "Show called before load success";
        String uuid = this.f38140a.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        this.f38140a.m23287a(new C12235nN0(628, uuid, this.f38140a.m23296h(), str2), this.f38142c);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public C12400oN0 mo17595b() {
        return this.f38142c;
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: c */
    public InterfaceC5081k0 mo17597c() {
        return new InterfaceC5081k0.a(this.f38141b == a.f38145c ? "ad is invalid due to loading time" : "load ad was not called");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void loadAd() {
        if (m24565d()) {
            this.f38140a.m23303o();
        }
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClicked() {
        this.f38140a.m23289b("onAdClicked on " + this.f38141b + " state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClosed() {
        this.f38140a.m23289b("onAdClosed on " + this.f38141b + " state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f38140a.m23289b("onAdDisplayed on " + this.f38141b + " state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f38140a.m23289b("onAdInfoChanged on " + this.f38141b + " state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoadFailed(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f38140a.m23289b("onAdLoadFailed on " + this.f38141b + " state with error: " + c12235nN0.m32696a());
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f38140a.m23289b("onAdLoaded on " + this.f38141b + " state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public void mo17596b(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f38140a.m23289b("onAdDisplayFailed on " + this.f38141b + " state with error: " + c12235nN0.m32696a());
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17592a() {
        this.f38140a.m23289b("onAdExpired on " + this.f38141b + " state");
    }

    public /* synthetic */ C5400w6(C5218ob c5218ob, a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c5218ob, (i & 2) != 0 ? a.f38143a : aVar);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17594a(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f38140a.m23289b("onAdFailedWhileShown on " + this.f38141b + " state with error: " + c12235nN0.m32696a());
    }
}
