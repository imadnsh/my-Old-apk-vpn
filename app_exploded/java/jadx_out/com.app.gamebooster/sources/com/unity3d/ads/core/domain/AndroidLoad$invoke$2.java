package com.unity3d.ads.core.domain;

import android.content.Context;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC8264us;
import p000.C8002r5;
import p000.C8834Dj0;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidLoad$invoke$2", m28806f = "AndroidLoad.kt", m28807l = {103, 107, 126, Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 180}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/core/data/model/LoadResult;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/core/data/model/LoadResult;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidLoad$invoke$2 extends P32 implements Function2 {
    final /* synthetic */ C8002r5 $bannerSize;
    final /* synthetic */ Context $context;
    final /* synthetic */ C8834Dj0 $headerBiddingAdMarkup;
    final /* synthetic */ LoadContext $loadContext;
    final /* synthetic */ UnityAdsLoadOptions $loadOptions;
    final /* synthetic */ AbstractC8264us $opportunityId;
    final /* synthetic */ String $placement;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ AndroidLoad this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidLoad$invoke$2(C8002r5 c8002r5, UnityAdsLoadOptions unityAdsLoadOptions, AndroidLoad androidLoad, C8834Dj0 c8834Dj0, AbstractC8264us abstractC8264us, String str, Context context, LoadContext loadContext, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$bannerSize = c8002r5;
        this.$loadOptions = unityAdsLoadOptions;
        this.this$0 = androidLoad;
        this.$headerBiddingAdMarkup = c8834Dj0;
        this.$opportunityId = abstractC8264us;
        this.$placement = str;
        this.$context = context;
        this.$loadContext = loadContext;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidLoad$invoke$2 androidLoad$invoke$2 = new AndroidLoad$invoke$2(this.$bannerSize, this.$loadOptions, this.this$0, this.$headerBiddingAdMarkup, this.$opportunityId, this.$placement, this.$context, this.$loadContext, interfaceC8489yF);
        androidLoad$invoke$2.L$0 = obj;
        return androidLoad$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidLoad$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    @Override // p000.AbstractC7556km
    public final java.lang.Object invokeSuspend(java.lang.Object r47) {
        /*
            Method dump skipped, instructions count: 2091
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidLoad$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
