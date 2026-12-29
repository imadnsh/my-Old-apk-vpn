package com.unity3d.ads.core.domain;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C5126m4;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsInitModuleListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlinx.coroutines.sync.Mutex;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C11411iI1;
import p000.C11512iw0;
import p000.C11537j41;
import p000.C13157t00;
import p000.EnumC7960qT;
import p000.GV0;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"JC\u0010)\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00162\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b)\u0010*J\u0018\u0010+\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0016H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidDeliverModuleConfigs;", "Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;", "Lcom/unity3d/ads/core/domain/GetInitModuleListeners;", "getInitModuleListeners", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "LSG;", "scope", "LKG;", "ioDispatcher", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "getIsModulesInitEnabled", "<init>", "(Lcom/unity3d/ads/core/domain/GetInitModuleListeners;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LSG;LKG;Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;)V", "Lcom/unity3d/ads/UnityAdsInitModuleListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlinx/coroutines/sync/Mutex;", "lockFor", "(Lcom/unity3d/ads/UnityAdsInitModuleListener;)Lkotlinx/coroutines/sync/Mutex;", "", "", "", "sessionExtras", "()Ljava/util/Map;", "Liw0;", "initResponse", "extraData", "LTi2;", "deliver", "(Lcom/unity3d/ads/UnityAdsInitModuleListener;Liw0;Ljava/util/Map;)V", "reason", C5126m4.g.f35853e, "(Lcom/unity3d/ads/UnityAdsInitModuleListener;Ljava/lang/String;)V", "LqT;", "event", "moduleName", "", "value", "reasonDebug", "sendModuleDiagnostic", "(LqT;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "invoke", "(Liw0;)V", "notifyFailure", "(Ljava/lang/String;)V", "Lcom/unity3d/ads/core/domain/GetInitModuleListeners;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "LSG;", "LKG;", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "Ljava/util/concurrent/ConcurrentHashMap;", "listenerLocks", "Ljava/util/concurrent/ConcurrentHashMap;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidDeliverModuleConfigs implements DeliverModuleConfigs {
    private final GetInitModuleListeners getInitModuleListeners;
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;
    private final AbstractC0685KG ioDispatcher;
    private final ConcurrentHashMap<UnityAdsInitModuleListener, Mutex> listenerLocks;
    private final InterfaceC1218SG scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    public AndroidDeliverModuleConfigs(GetInitModuleListeners getInitModuleListeners, SessionRepository sessionRepository, SendDiagnosticEvent sendDiagnosticEvent, InterfaceC1218SG interfaceC1218SG, AbstractC0685KG abstractC0685KG, GetIsModulesInitEnabled getIsModulesInitEnabled) {
        AbstractC10379bz0.m10865q(getInitModuleListeners, "getInitModuleListeners");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(abstractC0685KG, "ioDispatcher");
        AbstractC10379bz0.m10865q(getIsModulesInitEnabled, "getIsModulesInitEnabled");
        this.getInitModuleListeners = getInitModuleListeners;
        this.sessionRepository = sessionRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.scope = interfaceC1218SG;
        this.ioDispatcher = abstractC0685KG;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
        this.listenerLocks = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void deliver(com.unity3d.ads.UnityAdsInitModuleListener r22, p000.C11512iw0 r23, java.util.Map<java.lang.String, ? extends java.lang.Object> r24) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidDeliverModuleConfigs.deliver(com.unity3d.ads.UnityAdsInitModuleListener, iw0, java.util.Map):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(UnityAdsInitModuleListener listener, String reason) {
        Object m34972o;
        try {
            listener.onFailure(reason, 1);
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
        try {
            m34972o = listener.moduleName();
        } catch (Throwable th2) {
            m34972o = AbstractC13426uh0.m34972o(th2);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = "unknown";
        }
        sendModuleDiagnostic$default(this, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, (String) m34972o, null, "failed", reason, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Mutex lockFor(UnityAdsInitModuleListener listener) {
        Mutex putIfAbsent;
        ConcurrentHashMap<UnityAdsInitModuleListener, Mutex> concurrentHashMap = this.listenerLocks;
        Mutex mutex = concurrentHashMap.get(listener);
        if (mutex == null && (putIfAbsent = concurrentHashMap.putIfAbsent(listener, (mutex = new C11537j41()))) != null) {
            mutex = putIfAbsent;
        }
        return mutex;
    }

    private final void sendModuleDiagnostic(EnumC7960qT event, String moduleName, Double value, String reason, String reasonDebug) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        GV0 gv0 = new GV0();
        gv0.put("module_name", moduleName);
        if (reason != null) {
        }
        if (reasonDebug != null) {
            gv0.put("reason_debug", reasonDebug);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, event, value, gv0.m2639b(), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54356EL, (Object) null);
    }

    public static /* synthetic */ void sendModuleDiagnostic$default(AndroidDeliverModuleConfigs androidDeliverModuleConfigs, EnumC7960qT enumC7960qT, String str, Double d, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            d = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        androidDeliverModuleConfigs.sendModuleDiagnostic(enumC7960qT, str, d, str2, str3);
    }

    private final Map<String, Object> sessionExtras() {
        Object m34972o;
        try {
            m34972o = AbstractC10949fW0.m29437j0(new Pair("sessionId", ProtobufExtensionsKt.toUUID(this.sessionRepository.getSessionId()).toString()), new Pair("sessionToken", this.sessionRepository.getSessionToken().m35001r()));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = C13157t00.f57499a;
        }
        return (Map) m34972o;
    }

    @Override // com.unity3d.ads.core.domain.DeliverModuleConfigs
    public void invoke(C11512iw0 initResponse) {
        AbstractC10379bz0.m10865q(initResponse, "initResponse");
        if (this.getIsModulesInitEnabled.invoke()) {
            List<UnityAdsInitModuleListener> invoke = this.getInitModuleListeners.invoke();
            if (invoke.isEmpty()) {
                return;
            }
            Map<String, Object> sessionExtras = sessionExtras();
            Iterator<T> it = invoke.iterator();
            while (it.hasNext()) {
                C11512iw0 c11512iw0 = initResponse;
                AbstractC13263th0.m34687G(this.scope, this.ioDispatcher, null, new AndroidDeliverModuleConfigs$invoke$1$1(this, (UnityAdsInitModuleListener) it.next(), c11512iw0, sessionExtras, null), 2);
                initResponse = c11512iw0;
            }
        }
    }

    @Override // com.unity3d.ads.core.domain.DeliverModuleConfigs
    public void notifyFailure(String reason) {
        AbstractC10379bz0.m10865q(reason, "reason");
        if (this.getIsModulesInitEnabled.invoke()) {
            List<UnityAdsInitModuleListener> invoke = this.getInitModuleListeners.invoke();
            if (invoke.isEmpty()) {
                return;
            }
            Iterator<T> it = invoke.iterator();
            while (it.hasNext()) {
                AbstractC13263th0.m34687G(this.scope, this.ioDispatcher, null, new AndroidDeliverModuleConfigs$notifyFailure$1$1(this, (UnityAdsInitModuleListener) it.next(), reason, null), 2);
            }
        }
    }
}
