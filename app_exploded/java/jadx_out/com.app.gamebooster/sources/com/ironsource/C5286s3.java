package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.C0599J5;
import p000.Fy2;

/* renamed from: com.ironsource.s3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5286s3 implements InterfaceC3573Pg {

    /* renamed from: a */
    private final C3675Vb f37241a;

    /* renamed from: b */
    private final C0599J5 f37242b;

    public C5286s3(C3675Vb c3675Vb, C0599J5 c0599j5) {
        this.f37241a = c3675Vb;
        this.f37242b = c0599j5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final IronSourceError m23658b() {
        return C3472K5.f28828a.m18804a("Load task config is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final IronSourceError m23659c() {
        return C3472K5.f28828a.m18820l();
    }

    @Override // com.ironsource.InterfaceC3573Pg
    /* renamed from: a */
    public void mo19366a() {
        m19367a(this.f37241a != null, new Fy2(8));
        m19367a(this.f37242b != null, new Fy2(9));
    }
}
