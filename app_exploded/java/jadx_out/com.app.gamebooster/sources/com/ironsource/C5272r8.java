package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Objects;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.r8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5272r8 extends Throwable {

    /* renamed from: a */
    private final IronSourceError f37171a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5272r8(IronSourceError ironSourceError) {
        super(ironSourceError.getErrorMessage());
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        this.f37171a = ironSourceError;
    }

    /* renamed from: a */
    public final IronSourceError m23551a() {
        return this.f37171a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C5272r8.class.equals(obj.getClass())) {
            return false;
        }
        C5272r8 c5272r8 = (C5272r8) obj;
        if (this.f37171a.getErrorCode() != c5272r8.f37171a.getErrorCode()) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f37171a.getErrorMessage(), c5272r8.f37171a.getErrorMessage());
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f37171a.getErrorCode()), this.f37171a.getErrorMessage());
    }
}
