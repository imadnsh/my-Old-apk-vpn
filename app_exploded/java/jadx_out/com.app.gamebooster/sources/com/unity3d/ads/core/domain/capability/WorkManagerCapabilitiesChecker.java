package com.unity3d.ads.core.domain.capability;

import android.content.ComponentName;
import android.content.Context;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10319bf0;
import p000.C11411iI1;
import p000.EnumC10534cw0;
import p000.Uv2;
import p000.XO0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;", "Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lkotlin/Function1;", "", "", "isClassPresent", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lkotlin/jvm/functions/Function1;)V", "isStartupProviderRegistered", "()Z", "", "Lcw0;", "invoke", "()Ljava/util/List;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lkotlin/jvm/functions/Function1;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class WorkManagerCapabilitiesChecker implements CapabilitiesChecker {
    private static final int NO_MATCH_FLAGS = 0;
    public static final String STARTUP_PROVIDER_CLASS = "androidx.startup.InitializationProvider";
    public static final String WORK_DATABASE_IMPL = "androidx.work.impl.WorkDatabase_Impl";
    public static final String WORK_MANAGER = "androidx.work.WorkManager";
    private final ApplicationContextProvider contextProvider;
    private final Function1 isClassPresent;

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.unity3d.ads.core.domain.capability.WorkManagerCapabilitiesChecker$1 */
    public /* synthetic */ class C57811 extends C10319bf0 implements Function1 {
        public static final C57811 INSTANCE = new C57811();

        public C57811() {
            super(1, CapabilitiesCheckerKt.class, "isClassResolvable", "isClassResolvable(Ljava/lang/String;)Z", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String str) {
            AbstractC10379bz0.m10865q(str, "p0");
            return Boolean.valueOf(CapabilitiesCheckerKt.isClassResolvable(str));
        }
    }

    public WorkManagerCapabilitiesChecker(ApplicationContextProvider applicationContextProvider, Function1 function1) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(function1, "isClassPresent");
        this.contextProvider = applicationContextProvider;
        this.isClassPresent = function1;
    }

    private final boolean isStartupProviderRegistered() {
        Object m34972o;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null) {
            return false;
        }
        try {
            m34972o = applicationContext.getPackageManager().getProviderInfo(new ComponentName(applicationContext.getPackageName(), STARTUP_PROVIDER_CLASS), 0);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return !(m34972o instanceof C11411iI1);
    }

    @Override // com.unity3d.ads.core.domain.capability.CapabilitiesChecker
    public List<EnumC10534cw0> invoke() {
        XO0 m7534x = Uv2.m7534x();
        if (((Boolean) this.isClassPresent.invoke(WORK_MANAGER)).booleanValue()) {
            m7534x.add(EnumC10534cw0.CAPABILITY_WORK_MANAGER);
        }
        if (((Boolean) this.isClassPresent.invoke(WORK_DATABASE_IMPL)).booleanValue()) {
            m7534x.add(EnumC10534cw0.CAPABILITY_WORK_MANAGER_DATABASE_IMPL);
        }
        if (isStartupProviderRegistered()) {
            m7534x.add(EnumC10534cw0.CAPABILITY_ANDROIDX_STARTUP_PROVIDER);
        }
        return Uv2.m7518n(m7534x);
    }

    public /* synthetic */ WorkManagerCapabilitiesChecker(ApplicationContextProvider applicationContextProvider, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(applicationContextProvider, (i & 2) != 0 ? C57811.INSTANCE : function1);
    }
}
