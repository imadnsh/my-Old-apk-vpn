package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3383F6;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.L6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3491L6 implements InterfaceC3473K6, C3383F6.b, C3383F6.a {

    /* renamed from: f */
    public static final a f28875f = new a(null);

    /* renamed from: g */
    public static final String f28876g = "Fullscreen ProgressiveOnLoaded Strategy";

    /* renamed from: a */
    private final C5413x0 f28877a;

    /* renamed from: b */
    private final InterfaceC3401G6 f28878b;

    /* renamed from: c */
    private final InterfaceC3437I6 f28879c;

    /* renamed from: d */
    private final InterfaceC3455J6 f28880d;

    /* renamed from: e */
    private InterfaceC3581Q6 f28881e;

    /* renamed from: com.ironsource.L6$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3491L6(C5413x0 c5413x0, InterfaceC3401G6 interfaceC3401G6, InterfaceC3437I6 interfaceC3437I6, InterfaceC3455J6 interfaceC3455J6) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(interfaceC3401G6, "factory");
        AbstractC10379bz0.m10865q(interfaceC3437I6, "fullscreenAdUnitListener");
        AbstractC10379bz0.m10865q(interfaceC3455J6, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f28877a = c5413x0;
        this.f28878b = interfaceC3401G6;
        this.f28879c = interfaceC3437I6;
        this.f28880d = interfaceC3455J6;
        this.f28881e = new C3509M6(this);
    }

    /* renamed from: a */
    public final C5413x0 m18939a() {
        return this.f28877a;
    }

    /* renamed from: b */
    public final InterfaceC3401G6 m18942b() {
        return this.f28878b;
    }

    /* renamed from: c */
    public final InterfaceC3437I6 m18943c() {
        return this.f28879c;
    }

    /* renamed from: d */
    public final InterfaceC3455J6 m18944d() {
        return this.f28880d;
    }

    @Override // com.ironsource.InterfaceC3473K6
    public void loadAd() {
        this.f28881e.loadAd();
    }

    /* renamed from: a */
    public final void m18940a(InterfaceC3581Q6 interfaceC3581Q6) {
        AbstractC10379bz0.m10865q(interfaceC3581Q6, "state");
        this.f28881e = interfaceC3581Q6;
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: b */
    public void mo18337b(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28881e.mo19028b(c3383f6, c12400oN0);
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: c */
    public void mo18338c(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28881e.mo19029c(c3383f6, c12400oN0);
    }

    @Override // com.ironsource.InterfaceC3473K6
    /* renamed from: a */
    public void mo18829a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f28881e.mo19023a(activity);
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: b */
    public void mo18336b(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f28881e.mo19027b(c3383f6, ironSourceError);
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: a */
    public void mo18335a(C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f28881e.mo19024a(c3383f6);
    }

    @Override // com.ironsource.C3383F6.a
    /* renamed from: a */
    public void mo18334a(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28881e.mo19026a(c3383f6, c12400oN0);
    }

    @Override // com.ironsource.C3383F6.a
    /* renamed from: a */
    public void mo18333a(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f28881e.mo19025a(c3383f6, ironSourceError);
    }

    /* renamed from: a */
    public final void m18941a(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f28877a.m24638f().m19313h().m18476f("Fullscreen ProgressiveOnLoaded Strategy - ".concat(str));
    }
}
