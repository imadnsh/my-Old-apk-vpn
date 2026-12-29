package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.ZQ1;

/* renamed from: com.ironsource.T */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3627T implements InterfaceC3573Pg {

    /* renamed from: a */
    private final String f29860a;

    /* renamed from: b */
    private final InterfaceC3422H9 f29861b;

    /* renamed from: c */
    private final boolean f29862c;

    public C3627T(String str, InterfaceC3422H9 interfaceC3422H9, boolean z) {
        AbstractC10379bz0.m10865q(str, "adm");
        this.f29860a = str;
        this.f29861b = interfaceC3422H9;
        this.f29862c = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final IronSourceError m19639b() {
        return C3472K5.f28828a.m18826r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final IronSourceError m19640c() {
        return C3472K5.f28828a.m18823o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final IronSourceError m19641d() {
        return C3472K5.f28828a.m18822n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final IronSourceError m19642e() {
        return C3472K5.f28828a.m18825q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final IronSourceError m19643f() {
        return C3472K5.f28828a.m18823o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final IronSourceError m19644g() {
        return C3472K5.f28828a.m18815g();
    }

    @Override // com.ironsource.InterfaceC3573Pg
    /* renamed from: a */
    public void mo19366a() throws C3517Me {
        m19367a(this.f29862c, new ZQ1(23));
        m19367a(this.f29861b != null, new ZQ1(24));
        InterfaceC3422H9 interfaceC3422H9 = this.f29861b;
        if (interfaceC3422H9 != null) {
            if (interfaceC3422H9.mo20450f() == EnumC3458J9.f28764c) {
                m19367a(this.f29860a.length() == 0, new ZQ1(25));
            }
            if (interfaceC3422H9.mo20450f() == EnumC3458J9.f28765d) {
                m19367a(this.f29860a.length() > 0, new ZQ1(26));
            }
            m19367a(interfaceC3422H9.mo20450f() != EnumC3458J9.f28766e, new ZQ1(27));
            m19367a(interfaceC3422H9.mo20449e().length() > 0, new ZQ1(28));
        }
    }
}
