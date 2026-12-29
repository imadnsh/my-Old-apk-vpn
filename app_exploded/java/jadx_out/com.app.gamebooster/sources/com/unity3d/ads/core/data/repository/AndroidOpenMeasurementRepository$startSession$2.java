package com.unity3d.ads.core.data.repository;

import android.webkit.WebView;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.model.OMResult;
import com.unity3d.ads.core.data.model.OmidOptions;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0138C5;
import p000.AbstractC12333ny0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C0269E5;
import p000.C0333F5;
import p000.C10341bm1;
import p000.C11037g02;
import p000.EnumC1281TG;
import p000.EnumC8226uH;
import p000.EnumC8690As0;
import p000.EnumC9105Ij1;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.W31;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2", m28806f = "AndroidOpenMeasurementRepository.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/core/data/model/OMResult;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/core/data/model/OMResult;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidOpenMeasurementRepository$startSession$2 extends P32 implements Function2 {
    final /* synthetic */ AbstractC8264us $opportunityId;
    final /* synthetic */ OmidOptions $options;
    final /* synthetic */ WebView $webView;
    int label;
    final /* synthetic */ AndroidOpenMeasurementRepository this$0;

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC8226uH.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidOpenMeasurementRepository$startSession$2(AndroidOpenMeasurementRepository androidOpenMeasurementRepository, AbstractC8264us abstractC8264us, OmidOptions omidOptions, WebView webView, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidOpenMeasurementRepository;
        this.$opportunityId = abstractC8264us;
        this.$options = omidOptions;
        this.$webView = webView;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidOpenMeasurementRepository$startSession$2(this.this$0, this.$opportunityId, this.$options, this.$webView, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidOpenMeasurementRepository$startSession$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        W31 w31;
        OmidManager omidManager;
        OmidManager omidManager2;
        C10341bm1 c10341bm1;
        C0333F5 createHtmlAdSessionContext;
        OmidManager omidManager3;
        OmidManager omidManager4;
        C10341bm1 c10341bm12;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        try {
            if (!this.this$0.isOMActive()) {
                return new OMResult.Failure("om_not_active", null, 2, null);
            }
            w31 = this.this$0.activeSessions;
            Map map = (Map) ((C11037g02) w31).getValue();
            AbstractC8264us abstractC8264us = this.$opportunityId;
            abstractC8264us.getClass();
            if (map.containsKey(abstractC8264us.m35002s(AbstractC12333ny0.f53668a))) {
                return new OMResult.Failure("om_session_already_exists", null, 2, null);
            }
            EnumC8226uH creativeType = this.$options.getCreativeType();
            if (creativeType == null) {
                return new OMResult.Failure("om_creative_type_null", null, 2, null);
            }
            omidManager = this.this$0.omidManager;
            EnumC8690As0 impressionType = this.$options.getImpressionType();
            if (impressionType == null) {
                impressionType = EnumC8690As0.DEFINED_BY_JAVASCRIPT;
            }
            EnumC8690As0 enumC8690As0 = impressionType;
            EnumC9105Ij1 impressionOwner = this.$options.getImpressionOwner();
            EnumC9105Ij1 enumC9105Ij1 = EnumC9105Ij1.JAVASCRIPT;
            if (impressionOwner == null) {
                impressionOwner = enumC9105Ij1;
            }
            EnumC9105Ij1 videoEventsOwner = this.$options.getVideoEventsOwner();
            if (videoEventsOwner == null) {
                videoEventsOwner = enumC9105Ij1;
            }
            C0269E5 createAdSessionConfiguration = omidManager.createAdSessionConfiguration(creativeType, enumC8690As0, impressionOwner, videoEventsOwner, this.$options.getIsolateVerificationScripts());
            int ordinal = creativeType.ordinal();
            if (ordinal == 1) {
                omidManager2 = this.this$0.omidManager;
                c10341bm1 = this.this$0.partner;
                createHtmlAdSessionContext = omidManager2.createHtmlAdSessionContext(c10341bm1, this.$webView, null, this.$options.getCustomReferenceData());
            } else {
                if (ordinal != 3) {
                    return new OMResult.Failure("om_creative_type_invalid", null, 2, null);
                }
                omidManager4 = this.this$0.omidManager;
                c10341bm12 = this.this$0.partner;
                createHtmlAdSessionContext = omidManager4.createJavaScriptAdSessionContext(c10341bm12, this.$webView, null, this.$options.getCustomReferenceData());
            }
            omidManager3 = this.this$0.omidManager;
            AbstractC0138C5 createAdSession = omidManager3.createAdSession(createAdSessionConfiguration, createHtmlAdSessionContext);
            createAdSession.mo1003a(this.$webView);
            createAdSession.mo1004b();
            this.this$0.addSession(this.$opportunityId, createAdSession);
            return OMResult.Success.INSTANCE;
        } catch (Throwable th) {
            return new OMResult.Failure("uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null));
        }
    }
}
