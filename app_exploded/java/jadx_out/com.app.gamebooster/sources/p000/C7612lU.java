package p000;

import com.unity3d.ads.BuildConfig;
import java.util.concurrent.CancellationException;

/* renamed from: lU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7612lU implements InterfaceC8557zF {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC14111ys1 f51588a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC13623vs1 f51589b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC7491jm f51590c;

    /* renamed from: d */
    public final /* synthetic */ C7678mU f51591d;

    public C7612lU(C7678mU c7678mU, InterfaceC14111ys1 interfaceC14111ys1, InterfaceC13623vs1 interfaceC13623vs1, AbstractC7491jm abstractC7491jm) {
        this.f51591d = c7678mU;
        this.f51588a = interfaceC14111ys1;
        this.f51589b = interfaceC13623vs1;
        this.f51590c = abstractC7491jm;
    }

    @Override // p000.InterfaceC8557zF
    /* renamed from: a */
    public final void mo32223a(C13177t62 c13177t62) {
        boolean z;
        Object obj;
        C7678mU c7678mU = this.f51591d;
        AbstractC7491jm abstractC7491jm = this.f51590c;
        InterfaceC14111ys1 interfaceC14111ys1 = this.f51588a;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f51589b;
        synchronized (c13177t62.f57551a) {
            z = c13177t62.f57553c;
        }
        if (z || (c13177t62.m34576d() && (c13177t62.m34575c() instanceof CancellationException))) {
            interfaceC14111ys1.mo3612f(interfaceC13623vs1, "DiskCacheProducer");
            abstractC7491jm.m31766c();
            return;
        }
        if (c13177t62.m34576d()) {
            interfaceC14111ys1.mo3614h(interfaceC13623vs1, "DiskCacheProducer", c13177t62.m34575c(), null);
            ((C7678mU) c7678mU.f52486d).mo1850b(abstractC7491jm, interfaceC13623vs1);
            return;
        }
        synchronized (c13177t62.f57551a) {
            obj = c13177t62.f57554d;
        }
        F00 f00 = (F00) obj;
        if (f00 == null) {
            interfaceC14111ys1.mo3607a(interfaceC13623vs1, "DiskCacheProducer", C7678mU.m32477c(interfaceC14111ys1, interfaceC13623vs1, false, 0));
            ((C7678mU) c7678mU.f52486d).mo1850b(abstractC7491jm, interfaceC13623vs1);
            return;
        }
        interfaceC14111ys1.mo3607a(interfaceC13623vs1, "DiskCacheProducer", C7678mU.m32477c(interfaceC14111ys1, interfaceC13623vs1, true, f00.m2057p()));
        interfaceC14111ys1.mo3609c(interfaceC13623vs1, "DiskCacheProducer", true);
        ((C0249Dm) interfaceC13623vs1).m1595j("disk", BuildConfig.FLAVOR);
        abstractC7491jm.m31769i(1.0f);
        abstractC7491jm.m31768g(1, f00);
        f00.close();
    }
}
