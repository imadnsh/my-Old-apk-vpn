package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C1517Wt;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$cachingAssets$1", m28806f = "AndroidHandleGatewayAdResponse.kt", m28807l = {196}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "", "<anonymous>", "(LSG;)Z"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidHandleGatewayAdResponse$invoke$cachingAssets$1 extends P32 implements Function2 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ List<C1517Wt> $requiredAssets;
    int label;
    final /* synthetic */ AndroidHandleGatewayAdResponse this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHandleGatewayAdResponse$invoke$cachingAssets$1(AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse, AdObject adObject, List<C1517Wt> list, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidHandleGatewayAdResponse;
        this.$adObject = adObject;
        this.$requiredAssets = list;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidHandleGatewayAdResponse$invoke$cachingAssets$1(this.this$0, this.$adObject, this.$requiredAssets, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidHandleGatewayAdResponse$invoke$cachingAssets$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CacheAssets cacheAssets;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = this.this$0;
                AdObject adObject = this.$adObject;
                List<C1517Wt> list = this.$requiredAssets;
                cacheAssets = androidHandleGatewayAdResponse.cacheAssets;
                this.label = 1;
                obj = cacheAssets.invoke(adObject, list, this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            obj = AbstractC13426uh0.m34972o(th);
        }
        return obj instanceof C11411iI1 ? Boolean.FALSE : obj;
    }
}
