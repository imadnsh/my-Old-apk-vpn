package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Me */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3517Me extends IllegalArgumentException {

    /* renamed from: a */
    private final IronSourceError f28991a;

    /* renamed from: b */
    private final int f28992b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3517Me(IronSourceError ironSourceError) {
        super(ironSourceError.getErrorMessage());
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        this.f28991a = ironSourceError;
        this.f28992b = ironSourceError.getErrorCode();
    }

    /* renamed from: a */
    public final IronSourceError m19059a() {
        return this.f28991a;
    }

    /* renamed from: b */
    public final int m19060b() {
        return this.f28992b;
    }
}
