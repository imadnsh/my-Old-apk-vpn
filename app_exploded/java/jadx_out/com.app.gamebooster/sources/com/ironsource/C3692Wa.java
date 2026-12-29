package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Wa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3692Wa implements InterfaceC4975eb {

    /* renamed from: a */
    private final C3674Va f30135a;

    /* renamed from: b */
    private boolean f30136b;

    public C3692Wa(C3674Va c3674Va, boolean z) {
        AbstractC10379bz0.m10865q(c3674Va, C5126m4.f.f35843e);
        this.f30135a = c3674Va;
        this.f30136b = z;
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: a */
    public void mo19652a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f30135a.m19944a("Received load success before load");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: b */
    public void mo20077b() {
        C4929c3 mo7957a = this.f30135a.m19949i().mo7957a(true);
        this.f30135a.m19941a((InterfaceC4975eb) new C3746Za(this.f30135a, mo7957a, this.f30136b));
        mo7957a.m24710a(this.f30135a.m19947g());
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: c */
    public void mo20078c() {
        C3674Va c3674Va = this.f30135a;
        c3674Va.m19941a((InterfaceC4975eb) new C3710Xa(c3674Va));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: d */
    public void mo20079d() {
        this.f30136b = true;
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: f */
    public void mo20080f() {
        this.f30136b = false;
    }

    public /* synthetic */ C3692Wa(C3674Va c3674Va, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3674Va, (i & 2) != 0 ? false : z);
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: b */
    public void mo19654b(IronSourceError ironSourceError) {
        this.f30135a.m19944a("Received load failed before load");
    }
}
