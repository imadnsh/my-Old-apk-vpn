package com.adapty.internal.utils;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.utils.AdIdRetriever$getAdIdIfAvailable$1", m28806f = "AdIdRetriever.kt", m28807l = {32, 36, Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.AD_CLICK_EVENT_VALUE, Sdk.SDKMetric.SDKMetricType.AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdIdRetriever$getAdIdIfAvailable$1 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdIdRetriever this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdIdRetriever$getAdIdIfAvailable$1(AdIdRetriever adIdRetriever, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = adIdRetriever;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AdIdRetriever$getAdIdIfAvailable$1 adIdRetriever$getAdIdIfAvailable$1 = new AdIdRetriever$getAdIdIfAvailable$1(this.this$0, interfaceC8489yF);
        adIdRetriever$getAdIdIfAvailable$1.L$0 = obj;
        return adIdRetriever$getAdIdIfAvailable$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((AdIdRetriever$getAdIdIfAvailable$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x008f, code lost:
    
        if (((p000.C10612dQ1) r7).m28819a(r6) == r0) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0125 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0124 A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.AdIdRetriever$getAdIdIfAvailable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
