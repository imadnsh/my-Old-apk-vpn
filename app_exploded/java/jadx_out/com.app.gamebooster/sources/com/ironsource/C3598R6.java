package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3383F6;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.R6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3598R6 implements InterfaceC3473K6, C3383F6.b, C3383F6.a {

    /* renamed from: f */
    public static final a f29705f = new a(null);

    /* renamed from: g */
    public static final String f29706g = "Fullscreen ProgressiveOnShown Strategy";

    /* renamed from: a */
    private final C5413x0 f29707a;

    /* renamed from: b */
    private final InterfaceC3401G6 f29708b;

    /* renamed from: c */
    private final InterfaceC3437I6 f29709c;

    /* renamed from: d */
    private final InterfaceC3455J6 f29710d;

    /* renamed from: e */
    private InterfaceC3706X6 f29711e;

    /* renamed from: com.ironsource.R6$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3598R6(C5413x0 c5413x0, InterfaceC3401G6 interfaceC3401G6, InterfaceC3437I6 interfaceC3437I6, InterfaceC3455J6 interfaceC3455J6) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(interfaceC3401G6, "factory");
        AbstractC10379bz0.m10865q(interfaceC3437I6, "fullscreenAdUnitListener");
        AbstractC10379bz0.m10865q(interfaceC3455J6, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f29707a = c5413x0;
        this.f29708b = interfaceC3401G6;
        this.f29709c = interfaceC3437I6;
        this.f29710d = interfaceC3455J6;
        this.f29711e = new C3616S6(this, null, false, 4, null);
    }

    /* renamed from: a */
    public final C5413x0 m19448a() {
        return this.f29707a;
    }

    /* renamed from: b */
    public final InterfaceC3401G6 m19451b() {
        return this.f29708b;
    }

    /* renamed from: c */
    public final InterfaceC3437I6 m19452c() {
        return this.f29709c;
    }

    /* renamed from: d */
    public final InterfaceC3455J6 m19453d() {
        return this.f29710d;
    }

    @Override // com.ironsource.InterfaceC3473K6
    public void loadAd() {
        this.f29711e.loadAd();
    }

    @Override // com.ironsource.InterfaceC3473K6
    /* renamed from: a */
    public void mo18829a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f29711e.mo19567a(activity);
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: b */
    public void mo18337b(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29711e.mo19572c(c12400oN0);
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: c */
    public void mo18338c(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29711e.mo19570b(c12400oN0);
    }

    /* renamed from: a */
    public final void m19449a(InterfaceC3706X6 interfaceC3706X6) {
        AbstractC10379bz0.m10865q(interfaceC3706X6, "state");
        this.f29711e = interfaceC3706X6;
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: b */
    public void mo18336b(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f29711e.mo19569b(ironSourceError);
    }

    /* renamed from: a */
    public final void m19450a(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f29707a.m24638f().m19313h().m18476f("Fullscreen ProgressiveOnShown Strategy - ".concat(str));
    }

    @Override // com.ironsource.C3383F6.a
    /* renamed from: a */
    public void mo18334a(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29711e.mo19568a(c12400oN0);
    }

    @Override // com.ironsource.C3383F6.a
    /* renamed from: a */
    public void mo18333a(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f29711e.mo19571c(ironSourceError);
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: a */
    public void mo18335a(C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f29711e.mo19566a();
    }
}
