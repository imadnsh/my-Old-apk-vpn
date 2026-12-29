package com.unity3d.ads.core.domain;

import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5609l;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidShowOptions;
import com.unity3d.ads.core.configuration.GameServerIdReader;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AccelerometerRepository;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.extensions.JSONObjectExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C11037g02;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1", m28806f = "AndroidShow.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY_VALUE, Sdk.SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE, 97}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidShow$invoke$1 extends P32 implements Function2 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ UnityAdsShowOptions $showOptions;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ AndroidShow this$0;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$4", m28806f = "AndroidShow.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$4 */
    public static final class C57694 extends P32 implements Function2 {
        final /* synthetic */ AdObject $ad;
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ AdPlayer $adPlayer;
        final /* synthetic */ boolean $isFullscreenShow;
        final /* synthetic */ UnityAdsShowOptions $showOptions;
        int label;
        final /* synthetic */ AndroidShow this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57694(AdPlayer adPlayer, AdObject adObject, AndroidShow androidShow, AdObject adObject2, boolean z, UnityAdsShowOptions unityAdsShowOptions, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$adPlayer = adPlayer;
            this.$ad = adObject;
            this.this$0 = androidShow;
            this.$adObject = adObject2;
            this.$isFullscreenShow = z;
            this.$showOptions = unityAdsShowOptions;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C57694(this.$adPlayer, this.$ad, this.this$0, this.$adObject, this.$isFullscreenShow, this.$showOptions, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
            return ((C57694) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            GameServerIdReader gameServerIdReader;
            JSONObject data;
            AccelerometerRepository accelerometerRepository;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            if (!((Boolean) this.$adPlayer.getWebViewContainer().getIsRenderProcessGone().getValue()).booleanValue()) {
                AdObject adObject = this.$ad;
                gameServerIdReader = this.this$0.gameServerIdReader;
                Object playerServerId = this.$ad.getPlayerServerId();
                Object obj2 = gameServerIdReader.getJsonStorage().get(gameServerIdReader.getKey());
                if (obj2 != null) {
                    boolean z = obj2 instanceof String;
                    Object obj3 = obj2;
                    if (!z) {
                        obj3 = playerServerId;
                    }
                    if (obj3 != null) {
                        playerServerId = obj3;
                    }
                }
                if (gameServerIdReader.getJsonStorage().get(gameServerIdReader.getKey()) != null) {
                    gameServerIdReader.getJsonStorage().delete(gameServerIdReader.getKey());
                }
                adObject.setPlayerServerId((String) playerServerId);
                ((C11037g02) this.$adObject.getState()).m29681j(AdObjectState.SHOWING);
                if (this.$isFullscreenShow) {
                    accelerometerRepository = this.this$0.accelerometerRepository;
                    accelerometerRepository.start();
                }
                AdPlayer adPlayer = this.$adPlayer;
                UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                adPlayer.show(new AndroidShowOptions((unityAdsShowOptions == null || (data = unityAdsShowOptions.getData()) == null) ? null : JSONObjectExtensionsKt.toBuiltInMap(data), this.$ad.getPlacementId(), this.$ad.isOfferwallAd(), this.$ad.getOfferwallPlacementName()));
            }
            return Ti2.f14964a;
        }
    }

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$5", m28806f = "AndroidShow.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "", "it", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$5 */
    public static final class C57705 extends P32 implements InterfaceC9040He0 {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ boolean $isFullscreenShow;
        final /* synthetic */ AbstractC8264us $opportunityId;
        int label;
        final /* synthetic */ AndroidShow this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57705(boolean z, AndroidShow androidShow, AdObject adObject, AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
            this.$isFullscreenShow = z;
            this.this$0 = androidShow;
            this.$adObject = adObject;
            this.$opportunityId = abstractC8264us;
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            return new C57705(this.$isFullscreenShow, this.this$0, this.$adObject, this.$opportunityId, interfaceC8489yF).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            AdRepository adRepository;
            AccelerometerRepository accelerometerRepository;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            if (this.$isFullscreenShow) {
                accelerometerRepository = this.this$0.accelerometerRepository;
                accelerometerRepository.stop();
            }
            ((C11037g02) this.$adObject.getState()).m29681j(AdObjectState.COMPLETED);
            adRepository = this.this$0.adRepository;
            adRepository.removeAd(this.$opportunityId);
            return Ti2.f14964a;
        }
    }

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$6", m28806f = "AndroidShow.kt", m28807l = {C5609l.f39863f}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "it", "", "<anonymous>", "(LA90;Lcom/unity3d/ads/core/data/model/ShowEvent;)Z"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$6 */
    public static final class C57716 extends P32 implements InterfaceC9040He0 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C57716(InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, ShowEvent showEvent, InterfaceC8489yF interfaceC8489yF) {
            C57716 c57716 = new C57716(interfaceC8489yF);
            c57716.L$0 = a90;
            c57716.L$1 = showEvent;
            return c57716.invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            ShowEvent showEvent;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                A90 a90 = (A90) this.L$0;
                ShowEvent showEvent2 = (ShowEvent) this.L$1;
                this.L$0 = showEvent2;
                this.label = 1;
                if (a90.emit(showEvent2, this) == enumC1281TG) {
                    return enumC1281TG;
                }
                showEvent = showEvent2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                showEvent = (ShowEvent) this.L$0;
                AbstractC13426uh0.m34954S(obj);
            }
            return Boolean.valueOf(((showEvent instanceof ShowEvent.Completed) || (showEvent instanceof ShowEvent.Error)) ? false : true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidShow$invoke$1(AdObject adObject, AndroidShow androidShow, UnityAdsShowOptions unityAdsShowOptions, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$adObject = adObject;
        this.this$0 = androidShow;
        this.$showOptions = unityAdsShowOptions;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidShow$invoke$1 androidShow$invoke$1 = new AndroidShow$invoke$1(this.$adObject, this.this$0, this.$showOptions, interfaceC8489yF);
        androidShow$invoke$1.L$0 = obj;
        return androidShow$invoke$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidShow$invoke$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b7, code lost:
    
        if (r12 == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x016c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x016b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0106  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidShow$invoke$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
