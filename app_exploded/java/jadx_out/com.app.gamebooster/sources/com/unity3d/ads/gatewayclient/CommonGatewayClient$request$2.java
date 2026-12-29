package com.unity3d.ads.gatewayclient;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.OperationType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C12290nj2;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.gatewayclient.CommonGatewayClient$request$2", m28806f = "CommonGatewayClient.kt", m28807l = {65}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lrj2;", "<anonymous>", "(LSG;)Lrj2;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CommonGatewayClient$request$2 extends P32 implements Function2 {
    final /* synthetic */ MediationInfo $mediationInfo;
    final /* synthetic */ OperationType $operationType;
    final /* synthetic */ C12290nj2 $request;
    final /* synthetic */ RequestPolicy $requestPolicy;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ CommonGatewayClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonGatewayClient$request$2(CommonGatewayClient commonGatewayClient, OperationType operationType, String str, C12290nj2 c12290nj2, RequestPolicy requestPolicy, MediationInfo mediationInfo, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = commonGatewayClient;
        this.$operationType = operationType;
        this.$url = str;
        this.$request = c12290nj2;
        this.$requestPolicy = requestPolicy;
        this.$mediationInfo = mediationInfo;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new CommonGatewayClient$request$2(this.this$0, this.$operationType, this.$url, this.$request, this.$requestPolicy, this.$mediationInfo, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((CommonGatewayClient$request$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        RequestUrlFactory requestUrlFactory;
        Object executeWithRetry;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        CommonGatewayClient commonGatewayClient = this.this$0;
        requestUrlFactory = commonGatewayClient.requestUrlFactory;
        String requestUrl = requestUrlFactory.getRequestUrl(this.$operationType, this.$url);
        C12290nj2 c12290nj2 = this.$request;
        RequestPolicy requestPolicy = this.$requestPolicy;
        OperationType operationType = this.$operationType;
        MediationInfo mediationInfo = this.$mediationInfo;
        this.label = 1;
        executeWithRetry = commonGatewayClient.executeWithRetry(requestUrl, c12290nj2, requestPolicy, operationType, mediationInfo, this);
        return executeWithRetry == enumC1281TG ? enumC1281TG : executeWithRetry;
    }
}
