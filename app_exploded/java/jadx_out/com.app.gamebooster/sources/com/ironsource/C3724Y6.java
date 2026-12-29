package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3383F6;
import com.ironsource.InterfaceC3473K6;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Y6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3724Y6 implements InterfaceC3473K6, C3383F6.b, C3383F6.a {

    /* renamed from: a */
    private final C5413x0 f30231a;

    /* renamed from: b */
    private final InterfaceC3473K6.a f30232b;

    /* renamed from: c */
    private final InterfaceC3401G6 f30233c;

    /* renamed from: d */
    private final InterfaceC3437I6 f30234d;

    /* renamed from: e */
    private final InterfaceC3455J6 f30235e;

    /* renamed from: f */
    private C3383F6 f30236f;

    public C3724Y6(C5413x0 c5413x0, InterfaceC3473K6.a aVar, InterfaceC3401G6 interfaceC3401G6, InterfaceC3437I6 interfaceC3437I6, InterfaceC3455J6 interfaceC3455J6) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(aVar, "config");
        AbstractC10379bz0.m10865q(interfaceC3401G6, "fullscreenAdUnitFactory");
        AbstractC10379bz0.m10865q(interfaceC3437I6, "fullscreenAdUnitListener");
        AbstractC10379bz0.m10865q(interfaceC3455J6, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f30231a = c5413x0;
        this.f30232b = aVar;
        this.f30233c = interfaceC3401G6;
        this.f30234d = interfaceC3437I6;
        this.f30235e = interfaceC3455J6;
    }

    /* renamed from: a */
    public final C5413x0 m20245a() {
        return this.f30231a;
    }

    /* renamed from: b */
    public final InterfaceC3473K6.a m20246b() {
        return this.f30232b;
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: c */
    public void mo18338c(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f30235e.onAdInfoChanged(c12400oN0);
    }

    @Override // com.ironsource.InterfaceC3473K6
    public void loadAd() {
        C3383F6 mo18423a = this.f30233c.mo18423a(true, this.f30234d);
        mo18423a.m18325a(this);
        this.f30236f = mo18423a;
    }

    @Override // com.ironsource.InterfaceC3473K6
    /* renamed from: a */
    public void mo18829a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        C3383F6 c3383f6 = this.f30236f;
        if (c3383f6 != null) {
            c3383f6.m18324a(activity, this);
        }
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: b */
    public void mo18337b(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f30235e.mo18697b(c12400oN0);
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: a */
    public void mo18335a(C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f30236f = null;
        this.f30235e.mo18694a();
    }

    @Override // com.ironsource.C3383F6.b
    /* renamed from: b */
    public void mo18336b(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f30235e.mo18696b(ironSourceError);
    }

    @Override // com.ironsource.C3383F6.a
    /* renamed from: a */
    public void mo18334a(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f30235e.mo18695a(c12400oN0);
    }

    @Override // com.ironsource.C3383F6.a
    /* renamed from: a */
    public void mo18333a(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f30235e.mo18698c(ironSourceError);
    }
}
