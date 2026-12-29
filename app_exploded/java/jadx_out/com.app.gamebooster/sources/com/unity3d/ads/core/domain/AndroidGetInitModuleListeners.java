package com.unity3d.ads.core.domain;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsInitModuleListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC13019s81;
import p000.AbstractC8264us;
import p000.C1399V7;
import p000.C8765Cb2;
import p000.EnumC7960qT;
import p000.P11;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetInitModuleListeners;", "Lcom/unity3d/ads/core/domain/GetInitModuleListeners;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "logger", "Lcom/unity3d/ads/core/log/Logger;", "classLoader", "Ljava/lang/ClassLoader;", "<init>", "(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/log/Logger;Ljava/lang/ClassLoader;)V", "moduleListeners", "", "Lcom/unity3d/ads/UnityAdsInitModuleListener;", "getModuleListeners", "()Ljava/util/List;", "moduleListeners$delegate", "Lkotlin/Lazy;", "invoke", "discover", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidGetInitModuleListeners implements GetInitModuleListeners {
    private final ClassLoader classLoader;
    private final Logger logger;

    /* renamed from: moduleListeners$delegate, reason: from kotlin metadata */
    private final Lazy moduleListeners;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AndroidGetInitModuleListeners(SendDiagnosticEvent sendDiagnosticEvent, Logger logger, ClassLoader classLoader) {
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.classLoader = classLoader;
        this.moduleListeners = AbstractC13019s81.m34078U(new C1399V7(this, 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<UnityAdsInitModuleListener> discover() {
        long m5486a = P11.m5486a();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_STARTED, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.DONT, (Object) null);
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = ServiceLoader.load(UnityAdsInitModuleListener.class, this.classLoader).iterator();
            AbstractC10379bz0.m10864p(it, "iterator(...)");
            while (it.hasNext()) {
                try {
                    Object next = it.next();
                    AbstractC10379bz0.m10864p(next, "next(...)");
                    arrayList.add(next);
                } catch (Throwable th) {
                    this.logger.error("Failed to load an init module listener", th);
                }
            }
        } catch (Throwable th2) {
            this.logger.error("Init module listener discovery failed", th2);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_COMPLETED_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(new C8765Cb2(m5486a))), (Map) null, AbstractC11112gW0.m29787f0(new Pair("module_count", Integer.valueOf(arrayList.size()))), (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54358IP, (Object) null);
        return arrayList;
    }

    private final List<UnityAdsInitModuleListener> getModuleListeners() {
        return (List) this.moduleListeners.getValue();
    }

    @Override // com.unity3d.ads.core.domain.GetInitModuleListeners
    public List<UnityAdsInitModuleListener> invoke() {
        return getModuleListeners();
    }

    public /* synthetic */ AndroidGetInitModuleListeners(SendDiagnosticEvent sendDiagnosticEvent, Logger logger, ClassLoader classLoader, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sendDiagnosticEvent, logger, (i & 4) != 0 ? AndroidGetInitModuleListeners.class.getClassLoader() : classLoader);
    }
}
