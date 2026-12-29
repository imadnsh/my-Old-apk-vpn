package com.unity3d.ads.core.domain.work;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.work.OverwritingInputMerger;
import androidx.work.WorkerParameters;
import com.safedk.android.analytics.events.CrashEvent;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.AbstractC8264us;
import p000.C1007P5;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.GV0;
import p000.InterfaceC13254te0;
import p000.Uv2;
import p000.Yt2;
import p000.Zu2;

@Metadata(m32049d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :2\u00020\u0001:\u0001:BI\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ'\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u0004\u0018\u00010\t2\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0#H\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\r¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u0014\u00100\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R&\u00104\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0011\u00109\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b9\u0010(¨\u0006;"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;", "", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lkotlin/Function0;", "", "findStrippedConstructor", "Lkotlin/Function1;", "Landroid/content/Context;", "", "canGetWorkManager", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lte0;Lkotlin/jvm/functions/Function1;)V", "", "throwable", "describe", "(Ljava/lang/Throwable;)Ljava/lang/String;", "reason", "reasonDebug", "LTi2;", CrashEvent.f40716e, "(Ljava/lang/String;Ljava/lang/String;)V", "context", "Lkotlin/Pair;", "detectFailure", "(Landroid/content/Context;)Lkotlin/Pair;", "findFailure", "findConfigurationFailure", "Landroid/os/Bundle;", "readStartupMetaData", "(Landroid/content/Context;)Landroid/os/Bundle;", "LjI1;", "startupMetaData", "describeInitializerProblem", "(Ljava/lang/Object;)Ljava/lang/String;", "isEnabled", "()Z", "reportEnqueueFailure", "(Ljava/lang/Throwable;)V", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lte0;", "Lkotlin/jvm/functions/Function1;", "failureCheckLock", "Ljava/lang/Object;", "failureChecked", "Z", "detectedFailure", "Lkotlin/Pair;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "reported", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isFlagOn", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WorkManagerFallback {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEBUG_INITIALIZER_REMOVED = "initializer_removed";
    private static final String DEBUG_INITIALIZER_VALUE = "initializer_value:";
    private static final String DEBUG_PROVIDER_MISSING = "provider_missing";
    private static final String INITIALIZER_META_DATA = "androidx.work.WorkManagerInitializer";
    public static final String REASON_CONSTRUCTOR_STRIPPED = "constructor_stripped";
    public static final String REASON_ENQUEUE_FAILED = "enqueue_failed";
    public static final String REASON_INITIALIZER_MISSING = "initializer_missing";
    public static final String REASON_WORKMANAGER_MISSING = "workmanager_missing";
    private static final String STARTUP_META_DATA_VALUE = "androidx.startup";
    private static final String STARTUP_PROVIDER = "androidx.startup.InitializationProvider";
    private final Function1 canGetWorkManager;
    private final ApplicationContextProvider contextProvider;
    private Pair<String, String> detectedFailure;
    private final Object failureCheckLock;
    private volatile boolean failureChecked;
    private final InterfaceC13254te0 findStrippedConstructor;
    private final AtomicBoolean reported;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.unity3d.ads.core.domain.work.WorkManagerFallback$1 */
    public /* synthetic */ class C57921 extends C1007P5 implements InterfaceC13254te0 {
        public C57921(Object obj) {
            super(0, 0, Companion.class, obj, "findStrippedConstructor", "findStrippedConstructor$unity_ads_defaultRelease(Ljava/util/List;)Ljava/lang/String;");
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            return Companion.findStrippedConstructor$unity_ads_defaultRelease$default((Companion) this.receiver, null, 1, null);
        }
    }

    @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000f\u001a\"\u0012\u001e\u0012\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u00130\u00110\u0010H\u0002J9\u0010\u0014\u001a\u0004\u0018\u00010\u00052(\b\u0002\u0010\u0015\u001a\"\u0012\u001e\u0012\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u00130\u00110\u0010H\u0001¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;", "", "<init>", "()V", "REASON_CONSTRUCTOR_STRIPPED", "", "REASON_INITIALIZER_MISSING", "REASON_ENQUEUE_FAILED", "REASON_WORKMANAGER_MISSING", "STARTUP_PROVIDER", "INITIALIZER_META_DATA", "STARTUP_META_DATA_VALUE", "DEBUG_PROVIDER_MISSING", "DEBUG_INITIALIZER_REMOVED", "DEBUG_INITIALIZER_VALUE", "reflectedConstructors", "", "Lkotlin/Pair;", "Ljava/lang/Class;", "", "findStrippedConstructor", "constructors", "findStrippedConstructor$unity_ads_defaultRelease", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String findStrippedConstructor$unity_ads_defaultRelease$default(Companion companion, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = companion.reflectedConstructors();
            }
            return companion.findStrippedConstructor$unity_ads_defaultRelease(list);
        }

        private final List<Pair<Class<?>, Class<?>[]>> reflectedConstructors() {
            return Uv2.m7484S(new Pair(OverwritingInputMerger.class, new Class[0]), new Pair(OperativeEventJob.class, new Class[]{Context.class, WorkerParameters.class}), new Pair(DiagnosticEventJob.class, new Class[]{Context.class, WorkerParameters.class}));
        }

        public final String findStrippedConstructor$unity_ads_defaultRelease(List<? extends Pair<? extends Class<?>, Class<?>[]>> constructors) {
            Object obj;
            Object m34972o;
            AbstractC10379bz0.m10865q(constructors, "constructors");
            Iterator<T> it = constructors.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                Pair pair = (Pair) obj;
                Class cls = (Class) pair.f51157a;
                Class[] clsArr = (Class[]) pair.f51158b;
                Companion companion = WorkManagerFallback.INSTANCE;
                try {
                    m34972o = cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                if (m34972o instanceof C11411iI1) {
                    break;
                }
            }
            Pair pair2 = (Pair) obj;
            if (pair2 != null) {
                return ((Class) pair2.f51157a).getName();
            }
            return null;
        }

        private Companion() {
        }
    }

    public WorkManagerFallback(ApplicationContextProvider applicationContextProvider, SessionRepository sessionRepository, SendDiagnosticEvent sendDiagnosticEvent, InterfaceC13254te0 interfaceC13254te0, Function1 function1) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "findStrippedConstructor");
        AbstractC10379bz0.m10865q(function1, "canGetWorkManager");
        this.contextProvider = applicationContextProvider;
        this.sessionRepository = sessionRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.findStrippedConstructor = interfaceC13254te0;
        this.canGetWorkManager = function1;
        this.failureCheckLock = new Object();
        this.reported = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(Context context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            m34972o = Zu2.m9092e(context);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return !(m34972o instanceof C11411iI1);
    }

    private final String describe(Throwable throwable) {
        return AbstractC8207tz.m34802X0(AbstractC7626li.m32302u0(new String[]{throwable.getClass().getName(), throwable.getMessage()}), ": ", null, null, null, 62);
    }

    private final String describeInitializerProblem(Object startupMetaData) {
        Throwable m31478a = C11574jI1.m31478a(startupMetaData);
        if (m31478a != null) {
            if (m31478a instanceof PackageManager.NameNotFoundException) {
                return DEBUG_PROVIDER_MISSING;
            }
            return null;
        }
        Bundle bundle = (Bundle) startupMetaData;
        if (bundle == null) {
            return DEBUG_INITIALIZER_REMOVED;
        }
        String string = bundle.getString(INITIALIZER_META_DATA);
        if (string != null) {
            return DEBUG_INITIALIZER_VALUE.concat(string);
        }
        Set<String> keySet = bundle.keySet();
        AbstractC10379bz0.m10864p(keySet, "keySet(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (AbstractC10379bz0.m10859k(bundle.getString((String) obj), STARTUP_META_DATA_VALUE)) {
                arrayList.add(obj);
            }
        }
        List m34818n1 = AbstractC8207tz.m34818n1(arrayList);
        if (m34818n1.isEmpty()) {
            return DEBUG_INITIALIZER_REMOVED;
        }
        return "initializer_removed:" + AbstractC8207tz.m34802X0(m34818n1, ",", null, null, null, 62);
    }

    private final Pair<String, String> detectFailure(Context context) {
        Pair<String, String> pair;
        if (this.failureChecked) {
            return this.detectedFailure;
        }
        synchronized (this.failureCheckLock) {
            try {
                if (!this.failureChecked) {
                    this.detectedFailure = findFailure(context);
                    this.failureChecked = true;
                }
                pair = this.detectedFailure;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pair;
    }

    private final Pair<String, String> findConfigurationFailure(Context context) {
        Object m34972o;
        String str = (String) this.findStrippedConstructor.invoke();
        if (str != null) {
            return new Pair<>(REASON_CONSTRUCTOR_STRIPPED, str);
        }
        try {
            m34972o = readStartupMetaData(context);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Bundle bundle = (Bundle) (m34972o instanceof C11411iI1 ? null : m34972o);
        if (AbstractC10379bz0.m10859k(bundle != null ? bundle.getString(INITIALIZER_META_DATA) : null, STARTUP_META_DATA_VALUE)) {
            return null;
        }
        context.getApplicationContext();
        if (((Boolean) this.canGetWorkManager.invoke(context)).booleanValue()) {
            return null;
        }
        return new Pair<>(REASON_INITIALIZER_MISSING, describeInitializerProblem(m34972o));
    }

    private final Pair<String, String> findFailure(Context context) {
        try {
            return findConfigurationFailure(context);
        } catch (LinkageError e) {
            return new Pair<>(REASON_WORKMANAGER_MISSING, describe(e));
        }
    }

    private final Bundle readStartupMetaData(Context context) {
        return context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), "androidx.startup.InitializationProvider"), 128).metaData;
    }

    private final void report(String reason, String reasonDebug) {
        if (this.reported.compareAndSet(false, true)) {
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            GV0 gv0 = new GV0();
            gv0.put("reason", reason);
            if (reasonDebug != null) {
            }
            String gameId = this.sessionRepository.getGameId();
            if (gameId == null) {
                gameId = "";
            }
            gv0.put("game_id", gameId);
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_workmanager_fallback", (Double) null, gv0.m2639b(), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 250, (Object) null);
        }
    }

    public final boolean isEnabled() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Pair<String, String> detectFailure = (!isFlagOn() || applicationContext == null) ? null : detectFailure(applicationContext);
        if (detectFailure != null) {
            report((String) detectFailure.f51157a, (String) detectFailure.f51158b);
        }
        return detectFailure != null;
    }

    public final boolean isFlagOn() {
        return this.sessionRepository.getFeatureFlags().m28714r();
    }

    public final void reportEnqueueFailure(Throwable throwable) {
        AbstractC10379bz0.m10865q(throwable, "throwable");
        report(REASON_ENQUEUE_FAILED, describe(throwable));
    }

    public /* synthetic */ WorkManagerFallback(ApplicationContextProvider applicationContextProvider, SessionRepository sessionRepository, SendDiagnosticEvent sendDiagnosticEvent, InterfaceC13254te0 interfaceC13254te0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(applicationContextProvider, sessionRepository, sendDiagnosticEvent, (i & 8) != 0 ? new C57921(INSTANCE) : interfaceC13254te0, (i & 16) != 0 ? new Yt2(1) : function1);
    }
}
