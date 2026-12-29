package com.adapty.internal.crossplatform;

import com.adapty.internal.crossplatform.p005ui.DIObject;
import com.adapty.internal.crossplatform.p005ui.Dependencies;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "invoke", "()Ljava/lang/Object;", "com/adapty/internal/crossplatform/ui/Dependencies$inject$1"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.internal.crossplatform.CrossplatformHelper$special$$inlined$inject$crossplatform_release$default$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2078x40b80a21 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $named;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2078x40b80a21(String str) {
        super(0);
        this.$named = str;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.adapty.internal.crossplatform.CrossplatformHelper, java.lang.Object] */
    @Override // p000.InterfaceC13254te0
    public final CrossplatformHelper invoke() {
        Dependencies dependencies = Dependencies.INSTANCE;
        String str = this.$named;
        Object obj = dependencies.getMap$crossplatform_release().get(CrossplatformHelper.class);
        AbstractC10379bz0.m10862n(obj);
        Object obj2 = ((Map) obj).get(str);
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>");
        return ((DIObject) obj2).provide();
    }
}
