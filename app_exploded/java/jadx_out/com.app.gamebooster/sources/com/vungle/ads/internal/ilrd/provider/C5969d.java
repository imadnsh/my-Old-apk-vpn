package com.vungle.ads.internal.ilrd.provider;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

/* renamed from: com.vungle.ads.internal.ilrd.provider.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5969d extends EI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ Bundle f41867a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5969d(Bundle bundle) {
        super(1);
        this.f41867a = bundle;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "it");
        return MaxCommunicatorSubscriber.m27820a(MaxCommunicatorSubscriber.f41858a, this.f41867a, str);
    }
}
