package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.P6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3563P6 implements InterfaceC3581Q6, InterfaceC3437I6 {

    /* renamed from: a */
    private final C3491L6 f29577a;

    /* renamed from: b */
    private final C3383F6 f29578b;

    /* renamed from: c */
    private C3383F6 f29579c;

    public C3563P6(C3491L6 c3491l6, C3383F6 c3383f6, C3383F6 c3383f62) {
        AbstractC10379bz0.m10865q(c3491l6, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c3383f6, "currentAdUnit");
        this.f29577a = c3491l6;
        this.f29578b = c3383f6;
        this.f29579c = c3383f62;
        c3383f6.m18326a(this);
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19023a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f29577a.m18941a("show called while showing");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: b */
    public void mo19028b(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        if (c3383f6 == this.f29578b) {
            this.f29577a.m18941a("load success while current ad is showing");
        }
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: c */
    public void mo19029c(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        if (c3383f6 == this.f29578b) {
            this.f29577a.m18941a("ad info changed while current ad is showing");
        }
    }

    @Override // com.ironsource.InterfaceC3437I6
    /* renamed from: d */
    public void mo18592d(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        this.f29577a.m18943c().mo18592d(ironSourceError);
    }

    @Override // com.ironsource.InterfaceC3592R0
    /* renamed from: e */
    public void mo19316e() {
        this.f29577a.m18943c().mo19316e();
    }

    @Override // com.ironsource.InterfaceC3581Q6
    public void loadAd() {
        this.f29577a.m18941a("load called while showing");
    }

    @Override // com.ironsource.InterfaceC3437I6
    public void onClosed() {
        this.f29577a.m18940a(m19314a(this, null, 1, null));
        this.f29577a.m18943c().onClosed();
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19026a(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        if (c3383f6.equals(this.f29578b)) {
            this.f29577a.m18944d().mo18695a(c12400oN0);
        } else {
            this.f29577a.m18941a("progressive show success while showing current ad");
        }
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: b */
    public void mo19027b(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        if (c3383f6 == this.f29579c) {
            this.f29579c = null;
        } else {
            this.f29577a.m18941a("load failed while current ad is showing");
        }
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19025a(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        if (!c3383f6.equals(this.f29578b)) {
            this.f29577a.m18941a("progressive show failed while showing current ad");
            return;
        }
        this.f29577a.m18940a(m19315a(ironSourceError));
        this.f29577a.m18944d().mo18698c(ironSourceError);
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19024a(C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        if (c3383f6 == this.f29579c) {
            this.f29579c = null;
        } else {
            this.f29577a.m18941a("ad expired while current ad is showing");
        }
    }

    @Override // com.ironsource.InterfaceC3437I6
    /* renamed from: a */
    public void mo18591a(LevelPlayReward levelPlayReward) {
        AbstractC10379bz0.m10865q(levelPlayReward, C5336t.f37825j);
        this.f29577a.m18943c().mo18591a(levelPlayReward);
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC3581Q6 m19314a(C3563P6 c3563p6, IronSourceError ironSourceError, int i, Object obj) {
        if ((i & 1) != 0) {
            ironSourceError = null;
        }
        return c3563p6.m19315a(ironSourceError);
    }

    /* renamed from: a */
    private final InterfaceC3581Q6 m19315a(IronSourceError ironSourceError) {
        if (C5250q5.f37065a.m23451a(ironSourceError)) {
            return new C3527N6(this.f29577a, this.f29578b, this.f29579c, true);
        }
        C3383F6 c3383f6 = this.f29579c;
        if (c3383f6 == null) {
            return new C3509M6(this.f29577a);
        }
        if (c3383f6.m18332e() != null) {
            return new C3527N6(this.f29577a, c3383f6, null, false, 8, null);
        }
        return new C3545O6(this.f29577a, c3383f6, false);
    }
}
