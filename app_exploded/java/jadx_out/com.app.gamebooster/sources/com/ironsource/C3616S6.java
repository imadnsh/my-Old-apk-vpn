package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.S6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3616S6 implements InterfaceC3706X6 {

    /* renamed from: a */
    private final C3598R6 f29781a;

    /* renamed from: b */
    private final C3383F6 f29782b;

    /* renamed from: c */
    private final boolean f29783c;

    public C3616S6(C3598R6 c3598r6, C3383F6 c3383f6, boolean z) {
        AbstractC10379bz0.m10865q(c3598r6, C5126m4.f.f35843e);
        this.f29781a = c3598r6;
        this.f29782b = c3383f6;
        this.f29783c = z;
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19567a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f29781a.m19453d().mo18698c(new IronSourceError(628, this.f29783c ? "Show called on expired ad" : "Show called before load success"));
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19569b(IronSourceError ironSourceError) {
        this.f29781a.m19450a(this.f29783c ? "load failed on expired ad" : "load failed before load called");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19572c(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29781a.m19450a(this.f29783c ? "load success on expired ad" : "load success before load called");
    }

    @Override // com.ironsource.InterfaceC3706X6
    public void loadAd() {
        C3383F6 mo18423a = this.f29781a.m19451b().mo18423a(true, this.f29781a.m19452c());
        C3598R6 c3598r6 = this.f29781a;
        c3598r6.m19449a(new C3688W6(c3598r6, mo18423a));
        mo18423a.m18325a(this.f29781a);
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19570b(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29781a.m19450a(this.f29783c ? "load with better ad on expired ad" : "load success with better ad before load success");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19571c(IronSourceError ironSourceError) {
        this.f29781a.m19450a(this.f29783c ? "show failed on expired ad" : "show failed before load called");
    }

    public /* synthetic */ C3616S6(C3598R6 c3598r6, C3383F6 c3383f6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3598r6, c3383f6, (i & 4) != 0 ? false : z);
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19566a() {
        this.f29781a.m19450a(this.f29783c ? "ad expired on expired ad" : "ad expired before load called");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19568a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29781a.m19450a(this.f29783c ? "show success on expired ad" : "show success before load called");
    }
}
