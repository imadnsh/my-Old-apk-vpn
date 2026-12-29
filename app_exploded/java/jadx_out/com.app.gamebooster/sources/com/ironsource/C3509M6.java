package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.M6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3509M6 implements InterfaceC3581Q6 {

    /* renamed from: a */
    private final C3491L6 f28973a;

    public C3509M6(C3491L6 c3491l6) {
        AbstractC10379bz0.m10865q(c3491l6, C5126m4.f.f35843e);
        this.f28973a = c3491l6;
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19023a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f28973a.m18941a("show called before load success");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: b */
    public void mo19028b(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28973a.m18941a("load success before load called");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: c */
    public void mo19029c(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28973a.m18941a("load success with better ad before load called");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    public void loadAd() {
        C3383F6 mo18423a = this.f28973a.m18942b().mo18423a(true, this.f28973a.m18943c());
        this.f28973a.m18940a(new C3545O6(this.f28973a, mo18423a, true));
        mo18423a.m18325a(this.f28973a);
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19024a(C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f28973a.m18941a("ad expired before load called");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: b */
    public void mo19027b(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f28973a.m18941a("load failed before load called");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19026a(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28973a.m18941a("ad display success before load called");
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19025a(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f28973a.m18941a("ad display failed before load called");
    }
}
