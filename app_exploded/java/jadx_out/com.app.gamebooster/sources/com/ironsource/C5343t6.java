package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.InterfaceC3473K6;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.t6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5343t6 implements InterfaceC3437I6, InterfaceC3455J6 {

    /* renamed from: a */
    private final InterfaceC5381v6 f37881a;

    /* renamed from: b */
    private final C5005g0 f37882b;

    /* renamed from: c */
    private final InterfaceC3473K6 f37883c;

    public C5343t6(InterfaceC5381v6 interfaceC5381v6, C5413x0 c5413x0, C5005g0 c5005g0, InterfaceC3473K6.b bVar, InterfaceC3401G6 interfaceC3401G6) {
        AbstractC10379bz0.m10865q(interfaceC5381v6, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        AbstractC10379bz0.m10865q(bVar, "adUnitStrategyFactory");
        AbstractC10379bz0.m10865q(interfaceC3401G6, "fullscreenAdUnitFactory");
        this.f37881a = interfaceC5381v6;
        this.f37882b = c5005g0;
        this.f37883c = bVar.m18834a(c5413x0, c5413x0.m24631b(c5005g0.m21761e(), c5005g0.m21759c()), interfaceC3401G6, this, this);
    }

    /* renamed from: a */
    public final void m24242a(Activity activity, C3336Cd c3336Cd) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f37882b.m21757a(c3336Cd);
        this.f37883c.mo18829a(activity);
    }

    /* renamed from: b */
    public final void m24243b() {
        this.f37883c.loadAd();
    }

    @Override // com.ironsource.InterfaceC3455J6
    /* renamed from: c */
    public void mo18698c(IronSourceError ironSourceError) {
        InterfaceC5381v6 interfaceC5381v6 = this.f37881a;
        String uuid = this.f37882b.m21758b().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        interfaceC5381v6.mo23290b(new C12235nN0(ironSourceError, uuid, this.f37882b.m21759c()));
    }

    @Override // com.ironsource.InterfaceC3437I6
    /* renamed from: d */
    public void mo18592d(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        InterfaceC5381v6 interfaceC5381v6 = this.f37881a;
        String uuid = this.f37882b.m21758b().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        interfaceC5381v6.mo23285a(new C12235nN0(ironSourceError, uuid, this.f37882b.m21759c()));
    }

    @Override // com.ironsource.InterfaceC3592R0
    /* renamed from: e */
    public void mo19316e() {
        this.f37881a.onAdClicked();
    }

    @Override // com.ironsource.InterfaceC3455J6
    public void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f37881a.onAdInfoChanged(c12400oN0);
    }

    @Override // com.ironsource.InterfaceC3437I6
    public void onClosed() {
        this.f37881a.onAdClosed();
    }

    @Override // com.ironsource.InterfaceC3455J6
    /* renamed from: b */
    public void mo18697b(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f37881a.onAdLoaded(c12400oN0);
    }

    @Override // com.ironsource.InterfaceC3455J6
    /* renamed from: a */
    public void mo18695a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f37881a.onAdDisplayed(c12400oN0);
    }

    @Override // com.ironsource.InterfaceC3455J6
    /* renamed from: b */
    public void mo18696b(IronSourceError ironSourceError) {
        InterfaceC5381v6 interfaceC5381v6 = this.f37881a;
        String uuid = this.f37882b.m21758b().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        interfaceC5381v6.onAdLoadFailed(new C12235nN0(ironSourceError, uuid, this.f37882b.m21759c()));
    }

    @Override // com.ironsource.InterfaceC3437I6
    /* renamed from: a */
    public void mo18591a(LevelPlayReward levelPlayReward) {
        AbstractC10379bz0.m10865q(levelPlayReward, C5336t.f37825j);
        this.f37881a.mo23284a(levelPlayReward);
    }

    @Override // com.ironsource.InterfaceC3455J6
    /* renamed from: a */
    public void mo18694a() {
        this.f37881a.mo23278a();
    }

    public /* synthetic */ C5343t6(InterfaceC5381v6 interfaceC5381v6, C5413x0 c5413x0, C5005g0 c5005g0, InterfaceC3473K6.b bVar, InterfaceC3401G6 interfaceC3401G6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC5381v6, c5413x0, c5005g0, (i & 8) != 0 ? new InterfaceC3473K6.b() : bVar, interfaceC3401G6);
    }
}
