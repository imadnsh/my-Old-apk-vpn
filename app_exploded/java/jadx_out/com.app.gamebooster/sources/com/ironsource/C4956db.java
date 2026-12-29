package com.ironsource;

import com.ironsource.AbstractC5397w3;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.db */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4956db implements InterfaceC4975eb {

    /* renamed from: a */
    private final C3674Va f34868a;

    /* renamed from: b */
    private final C4929c3 f34869b;

    /* renamed from: c */
    private final C4929c3 f34870c;

    /* renamed from: d */
    private final long f34871d;

    /* renamed from: e */
    private final boolean f34872e;

    public C4956db(C3674Va c3674Va, C4929c3 c4929c3, C4929c3 c4929c32, long j, boolean z) {
        AbstractC10379bz0.m10865q(c3674Va, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c4929c3, "currentAdUnit");
        AbstractC10379bz0.m10865q(c4929c32, "reloadingAdUnit");
        this.f34868a = c3674Va;
        this.f34869b = c4929c3;
        this.f34870c = c4929c32;
        this.f34871d = j;
        this.f34872e = z;
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: a */
    public void mo19652a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f34868a.m19936a(c3323c0, this.f34870c, this.f34869b, (AbstractC5397w3) new AbstractC5397w3.c(this.f34868a.m19955o().mo18200a() - this.f34871d, AbstractC5397w3.d.C8648d.f38130a), false, Long.valueOf(this.f34871d));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: b */
    public void mo20077b() {
        this.f34868a.m19944a("Loading an ad while reloading after timer finished");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: c */
    public void mo20078c() {
        this.f34869b.m24711a(true);
        this.f34870c.m24711a(true);
        C3674Va c3674Va = this.f34868a;
        c3674Va.m19941a((InterfaceC4975eb) new C3710Xa(c3674Va));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: d */
    public void mo20079d() {
        C3674Va c3674Va = this.f34868a;
        c3674Va.m19941a((InterfaceC4975eb) new C3765ab(c3674Va, this.f34869b));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: f */
    public void mo20080f() {
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: b */
    public void mo19654b(IronSourceError ironSourceError) {
        this.f34868a.m19943a(ironSourceError, this.f34869b, (AbstractC5397w3) new AbstractC5397w3.c(this.f34868a.m19955o().mo18200a() - this.f34871d, AbstractC5397w3.d.c.f38129a), this.f34872e, false, Long.valueOf(this.f34871d));
    }

    public /* synthetic */ C4956db(C3674Va c3674Va, C4929c3 c4929c3, C4929c3 c4929c32, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3674Va, c4929c3, c4929c32, j, (i & 16) != 0 ? true : z);
    }
}
