package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.N6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3527N6 implements InterfaceC3581Q6 {

    /* renamed from: a */
    private final C3491L6 f29012a;

    /* renamed from: b */
    private final C3383F6 f29013b;

    /* renamed from: c */
    private C3383F6 f29014c;

    /* renamed from: d */
    private boolean f29015d;

    public C3527N6(C3491L6 c3491l6, C3383F6 c3383f6, C3383F6 c3383f62, boolean z) {
        AbstractC10379bz0.m10865q(c3491l6, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c3383f6, "currentAdUnit");
        this.f29012a = c3491l6;
        this.f29013b = c3383f6;
        this.f29014c = c3383f62;
        this.f29015d = z;
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19023a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f29012a.m18940a(new C3563P6(this.f29012a, this.f29013b, this.f29014c));
        this.f29013b.m18324a(activity, this.f29012a);
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: b */
    public void mo19028b(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        if (AbstractC10379bz0.m10859k(this.f29013b, c3383f6)) {
            this.f29012a.m18941a("load success after current ad is loaded");
        }
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: c */
    public void mo19029c(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        if (c3383f6.equals(this.f29013b)) {
            this.f29012a.m18944d().onAdInfoChanged(c12400oN0);
        }
    }

    @Override // com.ironsource.InterfaceC3581Q6
    public void loadAd() {
        if (this.f29015d) {
            this.f29012a.m18941a("load called while current ad is loaded");
            return;
        }
        this.f29015d = true;
        C12400oN0 m18332e = this.f29013b.m18332e();
        if (m18332e == null) {
            this.f29012a.m18941a("current ad is loaded without ad info");
            return;
        }
        this.f29012a.m18944d().mo18697b(m18332e);
        if (this.f29014c == null) {
            C3383F6 mo18423a = this.f29012a.m18942b().mo18423a(false, this.f29012a.m18943c());
            this.f29014c = mo18423a;
            mo18423a.m18325a(this.f29012a);
        }
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: b */
    public void mo19027b(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        if (c3383f6.equals(this.f29014c)) {
            this.f29014c = null;
        } else {
            this.f29012a.m18941a("load failed after current ad is loaded");
        }
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19026a(C3383F6 c3383f6, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        if (c3383f6.equals(this.f29013b)) {
            this.f29012a.m18941a("show success when loaded");
        } else {
            this.f29012a.m18941a("progressive show success while current ad is loaded");
        }
    }

    public /* synthetic */ C3527N6(C3491L6 c3491l6, C3383F6 c3383f6, C3383F6 c3383f62, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3491l6, c3383f6, c3383f62, (i & 8) != 0 ? false : z);
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19025a(C3383F6 c3383f6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        if (c3383f6.equals(this.f29013b)) {
            this.f29012a.m18941a("show failed when loaded");
        } else {
            this.f29012a.m18941a("progressive show failed while current ad is loaded");
        }
    }

    @Override // com.ironsource.InterfaceC3581Q6
    /* renamed from: a */
    public void mo19024a(C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        if (c3383f6.equals(this.f29014c)) {
            this.f29014c = null;
        } else if (c3383f6.equals(this.f29013b)) {
            m19110a();
        }
    }

    /* renamed from: a */
    private final void m19110a() {
        InterfaceC3581Q6 c3545o6;
        C3383F6 c3383f6 = this.f29014c;
        if (c3383f6 == null) {
            C3491L6 c3491l6 = this.f29012a;
            c3491l6.m18940a(new C3509M6(c3491l6));
        } else {
            if (c3383f6.m18332e() != null) {
                C3491L6 c3491l62 = this.f29012a;
                C3383F6 c3383f62 = this.f29014c;
                AbstractC10379bz0.m10862n(c3383f62);
                c3545o6 = new C3527N6(c3491l62, c3383f62, null, false, 8, null);
            } else {
                C3491L6 c3491l63 = this.f29012a;
                C3383F6 c3383f63 = this.f29014c;
                AbstractC10379bz0.m10862n(c3383f63);
                c3545o6 = new C3545O6(c3491l63, c3383f63, false);
            }
            this.f29012a.m18940a(c3545o6);
        }
        this.f29012a.m18944d().mo18694a();
    }
}
