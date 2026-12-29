package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Lg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3501Lg {

    /* renamed from: a */
    private final InterfaceC3363E4 f28906a;

    public C3501Lg(InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        this.f28906a = interfaceC3363E4;
    }

    /* renamed from: a */
    public final boolean m18975a(long j, long j2) {
        long mo18200a = this.f28906a.mo18200a();
        return j2 <= 0 || j <= 0 || mo18200a < j || mo18200a - j > j2;
    }
}
