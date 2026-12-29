package com.unity3d.ads.core.data.datasource;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsInitModuleListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetInitModuleListeners;
import com.unity3d.ads.core.domain.GetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C12994s00;
import p000.C13157t00;
import p000.C13813x11;
import p000.C13976y11;
import p000.C8765Cb2;
import p000.EnumC7960qT;
import p000.InterfaceC8489yF;
import p000.P11;
import p000.Ti2;
import p000.Uv2;
import p000.XO0;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidModuleInitParamsDataSource;", "Lcom/unity3d/ads/core/data/datasource/ModuleInitParamsDataSource;", "Lcom/unity3d/ads/core/domain/GetInitModuleListeners;", "getInitModuleListeners", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "LKG;", "ioDispatcher", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "getIsModulesInitEnabled", "<init>", "(Lcom/unity3d/ads/core/domain/GetInitModuleListeners;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LKG;Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;)V", "", "Ly11;", "collectInitParams", "()Ljava/util/List;", "invoke", "(LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetInitModuleListeners;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "LKG;", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidModuleInitParamsDataSource implements ModuleInitParamsDataSource {
    private final GetInitModuleListeners getInitModuleListeners;
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;
    private final AbstractC0685KG ioDispatcher;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AndroidModuleInitParamsDataSource(GetInitModuleListeners getInitModuleListeners, SendDiagnosticEvent sendDiagnosticEvent, AbstractC0685KG abstractC0685KG, GetIsModulesInitEnabled getIsModulesInitEnabled) {
        AbstractC10379bz0.m10865q(getInitModuleListeners, "getInitModuleListeners");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(abstractC0685KG, "ioDispatcher");
        AbstractC10379bz0.m10865q(getIsModulesInitEnabled, "getIsModulesInitEnabled");
        this.getInitModuleListeners = getInitModuleListeners;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.ioDispatcher = abstractC0685KG;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<C13976y11> collectInitParams() {
        Object m34972o;
        Object m34972o2;
        XO0 m7534x = Uv2.m7534x();
        C13157t00 c13157t00 = C13157t00.f57499a;
        for (UnityAdsInitModuleListener unityAdsInitModuleListener : this.getInitModuleListeners.invoke()) {
            long m5486a = P11.m5486a();
            try {
                String moduleName = unityAdsInitModuleListener.moduleName();
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_STARTED, (Double) null, AbstractC11112gW0.m29787f0(new Pair("module_name", moduleName)), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 250, (Object) null);
                byte[] initParams = unityAdsInitModuleListener.initParams(c13157t00);
                if (initParams != null) {
                    C13813x11 m35972h = C13976y11.m35972h();
                    AbstractC10379bz0.m10864p(m35972h, "newBuilder(...)");
                    AbstractC10379bz0.m10865q(moduleName, "value");
                    m35972h.m35587c(moduleName);
                    m35972h.m35588d(AbstractC8264us.m34999f(0, initParams, initParams.length));
                    m35972h.m35586b(unityAdsInitModuleListener.getClass().getName());
                    AbstractC3086e build = m35972h.build();
                    AbstractC10379bz0.m10864p(build, "build(...)");
                    m7534x.add((C13976y11) build);
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(new C8765Cb2(m5486a))), AbstractC11112gW0.m29787f0(new Pair("module_name", moduleName)), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54356EL, (Object) null);
                m34972o = Ti2.f14964a;
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            Throwable m31478a = C11574jI1.m31478a(m34972o);
            if (m31478a != null) {
                try {
                    m34972o2 = unityAdsInitModuleListener.moduleName();
                } catch (Throwable th2) {
                    m34972o2 = AbstractC13426uh0.m34972o(th2);
                }
                if (m34972o2 instanceof C11411iI1) {
                    m34972o2 = "";
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_FAILURE_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(new C8765Cb2(m5486a))), AbstractC10949fW0.m29437j0(new Pair("module_name", (String) m34972o2), new Pair("reason", "uncaught_exception"), new Pair("reason_debug", ExceptionExtensionsKt.getShortenedStackTrace$default(m31478a, 0, 1, null))), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54356EL, (Object) null);
            }
        }
        return Uv2.m7518n(m7534x);
    }

    @Override // com.unity3d.ads.core.data.datasource.ModuleInitParamsDataSource
    public Object invoke(InterfaceC8489yF interfaceC8489yF) {
        return !this.getIsModulesInitEnabled.invoke() ? C12994s00.f56619a : AbstractC13263th0.m34711c0(this.ioDispatcher, new AndroidModuleInitParamsDataSource$invoke$2(this, null), interfaceC8489yF);
    }
}
