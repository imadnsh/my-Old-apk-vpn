package com.unity3d.services.core.domain;

import com.ironsource.C5126m4;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0624JU;
import p000.AbstractC0685KG;
import p000.AbstractC11925lV0;
import p000.C0027AP;
import p000.ExecutorC0554IO;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, m32050d2 = {"Lcom/unity3d/services/core/domain/SDKDispatchers;", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "<init>", "()V", "LKG;", "io", "LKG;", "getIo", "()LKG;", BuildConfig.FLAVOR, "getDefault", C5126m4.i.f35958c0, "getMain", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SDKDispatchers implements ISDKDispatchers {
    private final AbstractC0685KG default;
    private final AbstractC0685KG io;
    private final AbstractC0685KG main;

    public SDKDispatchers() {
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        this.io = ExecutorC0554IO.f6345b;
        this.default = AbstractC0624JU.f7176a;
        this.main = AbstractC11925lV0.f51611a;
    }

    @Override // com.unity3d.services.core.domain.ISDKDispatchers
    public AbstractC0685KG getDefault() {
        return this.default;
    }

    @Override // com.unity3d.services.core.domain.ISDKDispatchers
    public AbstractC0685KG getIo() {
        return this.io;
    }

    @Override // com.unity3d.services.core.domain.ISDKDispatchers
    public AbstractC0685KG getMain() {
        return this.main;
    }
}
