package com.unity3d.ads.core.domain;

import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5609l;
import com.unity3d.ads.TokenConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.C12209nB0;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8235uQ;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2", m28806f = "AndroidBuildHeaderBiddingToken.kt", m28807l = {C5609l.f39863f, 102, 103, 104, 113, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidBuildHeaderBiddingToken$invoke$2 extends P32 implements Function2 {
    final /* synthetic */ TokenConfiguration $tokenConfiguration;
    final /* synthetic */ int $tokenNumber;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ AndroidBuildHeaderBiddingToken this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidBuildHeaderBiddingToken$invoke$2(AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken, TokenConfiguration tokenConfiguration, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidBuildHeaderBiddingToken;
        this.$tokenConfiguration = tokenConfiguration;
        this.$tokenNumber = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Ti2 invokeSuspend$lambda$0(InterfaceC8235uQ interfaceC8235uQ, Throwable th) {
        ((C12209nB0) interfaceC8235uQ).mo8854c(null);
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidBuildHeaderBiddingToken$invoke$2 androidBuildHeaderBiddingToken$invoke$2 = new AndroidBuildHeaderBiddingToken$invoke$2(this.this$0, this.$tokenConfiguration, this.$tokenNumber, interfaceC8489yF);
        androidBuildHeaderBiddingToken$invoke$2.L$0 = obj;
        return androidBuildHeaderBiddingToken$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidBuildHeaderBiddingToken$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0328  */
    /* JADX WARN: Type inference failed for: r10v20, types: [uQ] */
    /* JADX WARN: Type inference failed for: r11v24, types: [uQ] */
    /* JADX WARN: Type inference failed for: r11v28, types: [uQ] */
    /* JADX WARN: Type inference failed for: r14v13, types: [uQ] */
    /* JADX WARN: Type inference failed for: r14v9, types: [uQ] */
    /* JADX WARN: Type inference failed for: r15v6, types: [uQ] */
    /* JADX WARN: Type inference failed for: r4v12, types: [uQ] */
    /* JADX WARN: Type inference failed for: r7v10, types: [uQ] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
