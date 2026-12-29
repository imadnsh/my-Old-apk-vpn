package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.O6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3545O6 implements InterfaceC3581Q6 {

    /* renamed from: a */
    private final C3491L6 f29507a;

    /* renamed from: b */
    private final C3383F6 f29508b;

    /* renamed from: c */
    private boolean f29509c;

    public C3545O6(C3491L6 c3491l6, C3383F6 c3383f6, boolean z) {
        AbstractC10379bz0.m10865q(c3491l6, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c3383f6, "currentAdUnit");
        this.f29507a = c3491l6;
        this.f29508b = c3383f6;
        this.f29509c = z;
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19023a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f29507a.m18941a("show called while loading");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: b */
    public void mo19028b(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        if (!this.f29509c) {
            this.f29507a.m18940a(new C3527N6(this.f29507a, this.f29508b, null, false));
            return;
        }
        C3383F6 mo18423a = this.f29507a.m18942b().mo18423a(false, this.f29507a.m18943c());
        this.f29507a.m18940a(new C3527N6(this.f29507a, this.f29508b, mo18423a, true));
        this.f29507a.m18944d().mo18697b(c12400oN0);
        mo18423a.m18325a(this.f29507a);
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: c */
    public void mo19029c(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29507a.m18941a("ad info changed while loading");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    public void loadAd() {
        if (this.f29509c) {
            this.f29507a.m18941a("load called while loading");
        }
        this.f29509c = true;
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19026a(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29507a.m18941a("show success while loading");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19025a(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f29507a.m18941a("show failed while loading");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19024a(C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f29507a.m18941a("ad expired while loading");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: b */
    public void mo19027b(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f29507a.m18940a(new C3509M6(this.f29507a));
        if (this.f29509c) {
            this.f29507a.m18944d().mo18696b(ironSourceError);
        }
    }
}
