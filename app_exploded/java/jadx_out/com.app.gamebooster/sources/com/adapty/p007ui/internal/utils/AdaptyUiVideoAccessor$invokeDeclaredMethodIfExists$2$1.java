package com.adapty.p007ui.internal.utils;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\n¢\u0006\u0002\b\u0003"}, m32050d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyUiVideoAccessor$invokeDeclaredMethodIfExists$2$1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: $e */
    final /* synthetic */ Throwable f22903$e;
    final /* synthetic */ String $name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyUiVideoAccessor$invokeDeclaredMethodIfExists$2$1(String str, Throwable th) {
        super(0);
        this.$name = str;
        this.f22903$e = th;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC0804Lz.m4594k("UI v4.0.2 error: couldn't invoke method '", this.$name, "': (", this.f22903$e.getLocalizedMessage(), ")");
    }
}
