package com.ironsource.mediationsdk.adquality;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.C3327C4;
import com.ironsource.C3387Fa;
import com.ironsource.C3478Kb;
import com.ironsource.C3526N5;
import com.ironsource.C3629T1;
import com.ironsource.C3742Z6;
import com.ironsource.C4957dc;
import com.ironsource.C5024h0;
import com.ironsource.C5062j0;
import com.ironsource.C5216o9;
import com.ironsource.C5366ua;
import com.ironsource.EnumC3544O5;
import com.ironsource.RunnableC3761a7;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.ISAdQualityDeviceIdType;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.ISAdQualityMediationNetwork;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.metadata.C5173a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.E12;
import p000.RunnableC7512k5;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdQualityBridge {
    public static final Companion Companion = new Companion(null);
    private static Boolean isGetVersionMethodExist;
    private final C3478Kb tools;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isGetVersionMethodExist() {
            try {
                if (AdQualityBridge.isGetVersionMethodExist != null) {
                    return AbstractC10379bz0.m10859k(AdQualityBridge.isGetVersionMethodExist, Boolean.TRUE);
                }
                boolean z = IronSourceAdQuality.class.getDeclaredMethods().length >= 10;
                AdQualityBridge.isGetVersionMethodExist = Boolean.valueOf(z);
                return z;
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                logEvent$default(this, EnumC3544O5.f29107E, null, null, 6, null);
                return false;
            }
        }

        private static /* synthetic */ void isGetVersionMethodExist$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logEvent(EnumC3544O5 enumC3544O5, Integer num, String str) {
            JSONObject m23043b = IronSourceUtils.m23043b(false);
            if (num != null) {
                m23043b.put("errorCode", num.intValue());
            }
            if (str != null) {
                m23043b.put("reason", str);
            }
            m23043b.put(IronSourceConstants.EVENTS_EXT1, C5139a.f36129a.m22474a().m22472c());
            C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(enumC3544O5, m23043b));
        }

        public static /* synthetic */ void logEvent$default(Companion companion, EnumC3544O5 enumC3544O5, Integer num, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            companion.logEvent(enumC3544O5, num, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int versionCompare(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return -1;
            }
            Pattern compile = Pattern.compile("[^0-9.]");
            AbstractC10379bz0.m10864p(compile, "compile(...)");
            AbstractC10379bz0.m10865q(str, "input");
            String replaceAll = compile.matcher(str).replaceAll("");
            AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
            int i = 0;
            String[] strArr = (String[]) AbstractC13814x12.m35612X0(replaceAll, new String[]{"."}, 6).toArray(new String[0]);
            Pattern compile2 = Pattern.compile("[^0-9.]");
            AbstractC10379bz0.m10864p(compile2, "compile(...)");
            AbstractC10379bz0.m10865q(str2, "input");
            String replaceAll2 = compile2.matcher(str2).replaceAll("");
            AbstractC10379bz0.m10864p(replaceAll2, "replaceAll(...)");
            String[] strArr2 = (String[]) AbstractC13814x12.m35612X0(replaceAll2, new String[]{"."}, 6).toArray(new String[0]);
            while (i < strArr.length && i < strArr2.length && AbstractC10379bz0.m10859k(strArr[i], strArr2[i])) {
                i++;
            }
            if (i >= strArr.length || i >= strArr2.length) {
                return Integer.signum(strArr.length - strArr2.length);
            }
            int intValue = Integer.valueOf(strArr[i]).intValue();
            Integer valueOf = Integer.valueOf(strArr2[i]);
            AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
            return Integer.signum(AbstractC10379bz0.m10869u(intValue, valueOf.intValue()));
        }

        public final boolean adQualityAvailable() {
            return versionCompare(getAdQualitySdkVersion(), "7.9.0") >= 0;
        }

        public final String getAdQualitySdkVersion() {
            if (!isGetVersionMethodExist()) {
                return new String();
            }
            String sDKVersion = IronSourceAdQuality.getSDKVersion();
            AbstractC10379bz0.m10864p(sDKVersion, "getSDKVersion(...)");
            return sDKVersion;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdQualityBridge(Context context, String str, String str2, C5062j0 c5062j0, int i) {
        this(context, str, str2, c5062j0, i, null, 32, null);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "appKey");
        AbstractC10379bz0.m10865q(c5062j0, "adQualityDataProvider");
    }

    public static final boolean adQualityAvailable() {
        return Companion.adQualityAvailable();
    }

    private final ISAdQualityLogLevel convertToAdQualityLogLevel(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? ISAdQualityLogLevel.INFO : ISAdQualityLogLevel.ERROR : ISAdQualityLogLevel.WARNING : ISAdQualityLogLevel.INFO : ISAdQualityLogLevel.VERBOSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableRevenueDataReporting() {
        if (revenueDataReportingAvailable()) {
            this.tools.m18872a(new RunnableC7512k5(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableRevenueDataReporting$lambda$1(AdQualityBridge adQualityBridge) {
        C3387Fa.m18352b().m18354a(new C5024h0(adQualityBridge, adQualityBridge.tools));
        Companion.logEvent$default(Companion, EnumC3544O5.f29115F, null, null, 6, null);
    }

    public static final String getAdQualitySdkVersion() {
        return Companion.getAdQualitySdkVersion();
    }

    private final boolean getCoppaValue() {
        String str;
        List<String> list = C3387Fa.m18352b().m18357c().get(C5173a.f36465b);
        if (list == null || (str = (String) AbstractC8207tz.m34797S0(list)) == null) {
            return false;
        }
        return Boolean.parseBoolean(str);
    }

    private final ISAdQualityDeviceIdType getDeviceIdType() {
        return !TextUtils.isEmpty(C3742Z6.m20342a().m20343a(RunnableC3761a7.f30406N)) ? ISAdQualityDeviceIdType.NONE : ISAdQualityDeviceIdType.GAID;
    }

    private static final boolean isGetVersionMethodExist() {
        return Companion.isGetVersionMethodExist();
    }

    private static final void logEvent(EnumC3544O5 enumC3544O5, Integer num, String str) {
        Companion.logEvent(enumC3544O5, num, str);
    }

    private final boolean revenueDataReportingAvailable() {
        Companion companion = Companion;
        return companion.versionCompare(companion.getAdQualitySdkVersion(), "9.8.0") >= 0;
    }

    private static final int versionCompare(String str, String str2) {
        return Companion.versionCompare(str, str2);
    }

    public final void changeUserId(String str) {
        AbstractC10379bz0.m10865q(str, "userId");
        IronSourceAdQuality.getInstance().changeUserId(str);
    }

    public final void sendCustomMediationRevenue$mediationsdk_release(C5216o9 c5216o9) {
        AbstractC10379bz0.m10865q(c5216o9, "impressionData");
        IronSourceAdQuality.getInstance().sendCustomMediationRevenue(new ISAdQualityCustomMediationRevenue.Builder().setMediationNetwork(ISAdQualityMediationNetwork.LEVEL_PLAY).setCustomData(c5216o9.m23232d()).build());
    }

    public final void setSegment(C5366ua c5366ua) {
        AbstractC10379bz0.m10865q(c5366ua, C3629T1.f29871i);
        ISAdQualitySegment.Builder builder = new ISAdQualitySegment.Builder();
        if (c5366ua.m24390g() != null) {
            builder.setSegmentName(c5366ua.m24390g());
        }
        if (c5366ua.m24378a() > -1) {
            builder.setAge(c5366ua.m24378a());
        }
        if (c5366ua.m24385b() != null) {
            builder.setGender(c5366ua.m24385b());
        }
        if (c5366ua.m24388e() > -1) {
            builder.setLevel(c5366ua.m24388e());
        }
        if (c5366ua.m24387d() != null) {
            builder.setIsPaying(c5366ua.m24387d().get());
        }
        if (c5366ua.m24386c() > -1.0d) {
            builder.setInAppPurchasesTotal(c5366ua.m24386c());
        }
        if (c5366ua.m24391h() > 0) {
            builder.setUserCreationDate(c5366ua.m24391h());
        }
        Iterator<Pair<String, String>> it = c5366ua.m24389f().iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            Pair<String, String> next = it.next();
            String str = (String) next.first;
            String str2 = (String) next.second;
            AbstractC10379bz0.m10862n(str);
            if (E12.m1735v0(str, "custom_", false)) {
                builder.setCustomData(AbstractC13814x12.m35606R0(str, "custom_"), str2);
            }
        }
        IronSourceAdQuality.getInstance().setSegment(builder.build());
    }

    public AdQualityBridge(Context context, String str, String str2, C5062j0 c5062j0, int i, C3478Kb c3478Kb) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "appKey");
        AbstractC10379bz0.m10865q(c5062j0, "adQualityDataProvider");
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        this.tools = c3478Kb;
        ISAdQualityConfig.Builder deviceIdType = new ISAdQualityConfig.Builder().setInitializationSource("LevelPlay").setLogLevel(convertToAdQualityLogLevel(i)).setAdQualityInitListener(new ISAdQualityInitListener() { // from class: com.ironsource.mediationsdk.adquality.AdQualityBridge$configBuilder$1
            @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
            public void adQualitySdkInitFailed(ISAdQualityInitError iSAdQualityInitError, String str3) {
                AbstractC10379bz0.m10865q(iSAdQualityInitError, "isAdQualityInitError");
                AbstractC10379bz0.m10865q(str3, "message");
                EnumC3544O5 enumC3544O5 = EnumC3544O5.f29099D;
                if (iSAdQualityInitError == ISAdQualityInitError.AD_QUALITY_ALREADY_INITIALIZED) {
                    enumC3544O5 = EnumC3544O5.f29091C;
                    AdQualityBridge.this.enableRevenueDataReporting();
                }
                AdQualityBridge.Companion.logEvent(enumC3544O5, Integer.valueOf(iSAdQualityInitError.getValue()), str3);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Ad Quality failed to initialize: ".concat(str3), 3);
            }

            @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
            public void adQualitySdkInitSuccess() {
                AdQualityBridge.Companion.logEvent$default(AdQualityBridge.Companion, EnumC3544O5.f29083B, null, null, 6, null);
                AdQualityBridge.this.enableRevenueDataReporting();
            }
        }).setCoppa(getCoppaValue()).setDeviceIdType(getDeviceIdType());
        if (C5139a.f36129a.m22477b()) {
            deviceIdType.setTestMode(true);
        }
        if (!TextUtils.isEmpty(str2)) {
            deviceIdType.setUserId(str2);
        }
        Companion companion = Companion;
        if (companion.versionCompare(companion.getAdQualitySdkVersion(), "7.14.1") >= 0) {
            JSONObject m22069a = c5062j0.m22069a();
            if (m22069a.length() > 0) {
                deviceIdType.setMetaData(m22069a);
            }
        }
        Companion.logEvent$default(companion, EnumC3544O5.f29075A, null, null, 6, null);
        IronSourceAdQuality.getInstance().initialize(context, str, deviceIdType.build());
    }

    public /* synthetic */ AdQualityBridge(Context context, String str, String str2, C5062j0 c5062j0, int i, C3478Kb c3478Kb, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, c5062j0, i, (i2 & 32) != 0 ? new C3478Kb() : c3478Kb);
    }
}
