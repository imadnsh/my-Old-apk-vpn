package com.unity3d.services;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CoroutineOpportunity;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13032sC2;
import p000.AbstractC13263th0;
import p000.AbstractC1676ZI;
import p000.AbstractC8264us;
import p000.C0756LG;
import p000.C0952OG;
import p000.C8224uF;
import p000.GV0;
import p000.InterfaceC0344FG;
import p000.InterfaceC0409GG;
import p000.InterfaceC0481HG;
import p000.InterfaceC0823MG;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 %2\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m32050d2 = {"Lcom/unity3d/services/SDKErrorHandler;", "LMG;", "LKG;", "defaultDispatcher", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "<init>", "(LKG;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "", "name", "reason", "scopeName", "stackTrace", "Lus;", "opportunityId", "LTi2;", "sendDiagnostic", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lus;)V", "LHG;", "context", "retrieveCoroutineName", "(LHG;)Ljava/lang/String;", "retrieveOpportunityId", "(LHG;)Lus;", "", "exception", "handleException", "(LHG;Ljava/lang/Throwable;)V", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "LSG;", "scope", "LSG;", "LLG;", "key", "LLG;", "getKey", "()LLG;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SDKErrorHandler implements InterfaceC0823MG {
    public static final String UNITY_PACKAGE = "com.unity3d";
    public static final String UNKNOWN_FILE = "unknown";
    private final C0756LG key;
    private final InterfaceC1218SG scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public SDKErrorHandler(AbstractC0685KG abstractC0685KG, SendDiagnosticEvent sendDiagnosticEvent) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "defaultDispatcher");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        C8224uF m8913M = AbstractC1676ZI.m8913M(AbstractC1676ZI.m8923b(abstractC0685KG), new C0952OG("SDKErrorHandler"));
        C0756LG c0756lg = C0756LG.f8560a;
        this.scope = AbstractC1676ZI.m8913M(m8913M, new SDKErrorHandler$special$$inlined$CoroutineExceptionHandler$1(c0756lg));
        this.key = c0756lg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String retrieveCoroutineName(InterfaceC0481HG context) {
        String str;
        C0952OG c0952og = (C0952OG) context.get(C0952OG.f10768b);
        return (c0952og == null || (str = c0952og.f10769a) == null) ? "unknown" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC8264us retrieveOpportunityId(InterfaceC0481HG context) {
        CoroutineOpportunity coroutineOpportunity = (CoroutineOpportunity) context.get(CoroutineOpportunity.INSTANCE);
        if (coroutineOpportunity != null) {
            return coroutineOpportunity.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendDiagnostic(String name, String reason, String scopeName, String stackTrace, AbstractC8264us opportunityId) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        GV0 gv0 = new GV0();
        gv0.put("reason", reason);
        gv0.put("reason_debug", stackTrace);
        gv0.put("coroutine_name", scopeName);
        if (opportunityId != null) {
            String uuid = ProtobufExtensionsKt.toUUID(opportunityId).toString();
            AbstractC10379bz0.m10864p(uuid, "toString(...)");
            gv0.put("impressionOpportunityId", uuid);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, name, (Double) null, gv0.m2639b(), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 250, (Object) null);
    }

    @Override // p000.InterfaceC0481HG
    public <R> R fold(R r, Function2 function2) {
        return (R) AbstractC13032sC2.m34201y(this, r, function2);
    }

    @Override // p000.InterfaceC0481HG
    public <E extends InterfaceC0344FG> E get(InterfaceC0409GG interfaceC0409GG) {
        return (E) AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0823MG
    public void handleException(InterfaceC0481HG context, Throwable exception) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(exception, "exception");
        AbstractC13263th0.m34687G(this.scope, null, null, new SDKErrorHandler$handleException$1(this, context, exception, null), 3);
    }

    @Override // p000.InterfaceC0481HG
    public InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }

    @Override // p000.InterfaceC0344FG
    public C0756LG getKey() {
        return this.key;
    }
}
