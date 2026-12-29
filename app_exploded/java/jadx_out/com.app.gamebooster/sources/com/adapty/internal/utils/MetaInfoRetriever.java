package com.adapty.internal.utils;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.cache.CacheKeysKt;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cache.PreferenceManager;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC8323vk;
import p000.E12;

@Metadata(m32049d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010J\u001a\u00020\u00102\b\b\u0002\u0010K\u001a\u00020LJ\u0018\u0010M\u001a\n \u001a*\u0004\u0018\u00010N0N2\b\b\u0002\u0010K\u001a\u00020LJ\u0006\u0010O\u001a\u00020PJ\u0010\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u0010H\u0002R\u0014\u0010\u000f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010\u00100\u00108F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0012R'\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010!\u001a\n \u001a*\u0004\u0018\u00010\u00100\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u001d\u0010#\u001a\u0004\u0018\u00010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b$\u0010\u0012R\u001b\u0010&\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b'\u0010\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0018\u001a\u0004\b*\u0010\u001fR\u0019\u0010,\u001a\n \u001a*\u0004\u0018\u00010-0-8F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0013\u00100\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b1\u0010\u0012R\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u0018\u001a\u0004\b4\u00105R\u0011\u00107\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0012R\u001b\u00109\u001a\u00020:8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u0018\u001a\u0004\b;\u0010<R\u0011\u0010>\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b?\u0010\u0012R\u0019\u0010@\u001a\n \u001a*\u0004\u0018\u00010\u00100\u0010¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0012R\u0014\u0010B\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0012R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010D\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0012R\u0019\u0010F\u001a\n \u001a*\u0004\u0018\u00010\u00100\u00108F¢\u0006\u0006\u001a\u0004\bG\u0010\u0012R\u0013\u0010H\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\bI\u0010\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006T"}, m32050d2 = {"Lcom/adapty/internal/utils/MetaInfoRetriever;", "", "appContext", "Landroid/content/Context;", "crossplatformMetaRetriever", "Lcom/adapty/internal/utils/CrossplatformMetaRetriever;", "adaptyUiAccessor", "Lcom/adapty/internal/utils/AdaptyUiAccessor;", "userAgentRetriever", "Lcom/adapty/internal/utils/UserAgentRetriever;", "cacheRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "preferenceManager", "Lcom/adapty/internal/data/cache/PreferenceManager;", "(Landroid/content/Context;Lcom/adapty/internal/utils/CrossplatformMetaRetriever;Lcom/adapty/internal/utils/AdaptyUiAccessor;Lcom/adapty/internal/utils/UserAgentRetriever;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cache/PreferenceManager;)V", "adaptySdkVersion", "", "getAdaptySdkVersion", "()Ljava/lang/String;", "adaptyUiVersion", "getAdaptyUiVersion", "adaptyUiVersionOrNull", "getAdaptyUiVersionOrNull", "adaptyUiVersionOrNull$delegate", "Lkotlin/Lazy;", "androidId", "kotlin.jvm.PlatformType", "getAndroidId", "appBuildAndVersion", "Lkotlin/Pair;", "getAppBuildAndVersion", "()Lkotlin/Pair;", "appBuildAndVersion$delegate", "applicationId", "getApplicationId", "builderSchemaVersion", "getBuilderSchemaVersion", "builderSchemaVersion$delegate", "builderVersion", "getBuilderVersion", "builderVersion$delegate", "crossplatformNameAndVersion", "getCrossplatformNameAndVersion", "crossplatformNameAndVersion$delegate", "currentLocale", "Ljava/util/Locale;", "getCurrentLocale", "()Ljava/util/Locale;", "currentLocaleFormatted", "getCurrentLocaleFormatted", "dateFormatter", "Ljava/text/DateFormat;", "getDateFormatter", "()Ljava/text/DateFormat;", "dateFormatter$delegate", "deviceName", "getDeviceName", "displayMetrics", "Landroid/util/DisplayMetrics;", "getDisplayMetrics", "()Landroid/util/DisplayMetrics;", "displayMetrics$delegate", "installationMetaId", "getInstallationMetaId", C4933c7.f34616F, "getOs", "platform", "getPlatform", C5126m4.i.f35951X, "getStore", "timezone", "getTimezone", "userAgent", "getUserAgent", "formatDateTimeGMT", "timestampMillis", "", "getDate", "Ljava/util/Date;", "isJustInstalled", "", "throwWrongParamError", "", "message", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MetaInfoRetriever {
    private final String adaptySdkVersion;
    private final AdaptyUiAccessor adaptyUiAccessor;

    /* renamed from: adaptyUiVersionOrNull$delegate, reason: from kotlin metadata */
    private final Lazy adaptyUiVersionOrNull;

    /* renamed from: appBuildAndVersion$delegate, reason: from kotlin metadata */
    private final Lazy appBuildAndVersion;
    private final Context appContext;
    private final String applicationId;

    /* renamed from: builderSchemaVersion$delegate, reason: from kotlin metadata */
    private final Lazy builderSchemaVersion;

    /* renamed from: builderVersion$delegate, reason: from kotlin metadata */
    private final Lazy builderVersion;
    private final CacheRepository cacheRepository;
    private final CrossplatformMetaRetriever crossplatformMetaRetriever;

    /* renamed from: crossplatformNameAndVersion$delegate, reason: from kotlin metadata */
    private final Lazy crossplatformNameAndVersion;

    /* renamed from: dateFormatter$delegate, reason: from kotlin metadata */
    private final Lazy dateFormatter;
    private final String deviceName;

    /* renamed from: displayMetrics$delegate, reason: from kotlin metadata */
    private final Lazy displayMetrics;
    private final String os;
    private final String platform;
    private final PreferenceManager preferenceManager;
    private final String store;
    private final UserAgentRetriever userAgentRetriever;

    public MetaInfoRetriever(Context context, CrossplatformMetaRetriever crossplatformMetaRetriever, AdaptyUiAccessor adaptyUiAccessor, UserAgentRetriever userAgentRetriever, CacheRepository cacheRepository, PreferenceManager preferenceManager) {
        String valueOf;
        AbstractC10379bz0.m10865q(context, "appContext");
        AbstractC10379bz0.m10865q(crossplatformMetaRetriever, "crossplatformMetaRetriever");
        AbstractC10379bz0.m10865q(adaptyUiAccessor, "adaptyUiAccessor");
        AbstractC10379bz0.m10865q(userAgentRetriever, "userAgentRetriever");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(preferenceManager, "preferenceManager");
        this.appContext = context;
        this.crossplatformMetaRetriever = crossplatformMetaRetriever;
        this.adaptyUiAccessor = adaptyUiAccessor;
        this.userAgentRetriever = userAgentRetriever;
        this.cacheRepository = cacheRepository;
        this.preferenceManager = preferenceManager;
        this.applicationId = context.getPackageName();
        this.appBuildAndVersion = AbstractC13019s81.m34078U(new MetaInfoRetriever$appBuildAndVersion$2(this));
        this.displayMetrics = AbstractC13019s81.m34078U(new MetaInfoRetriever$displayMetrics$2(this));
        String str = Build.MODEL;
        AbstractC10379bz0.m10864p(str, "MODEL");
        String str2 = Build.MANUFACTURER;
        AbstractC10379bz0.m10864p(str2, "MANUFACTURER");
        str = E12.m1735v0(str, str2, false) ? str : AbstractC8323vk.m35212w(str2, " ", str);
        AbstractC10379bz0.m10864p(str, "if (Build.MODEL.startsWi…FACTURER} ${Build.MODEL}\"");
        if (str.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char charAt = str.charAt(0);
            if (Character.isLowerCase(charAt)) {
                AbstractC10379bz0.m10864p(Locale.ENGLISH, "ENGLISH");
                valueOf = AbstractC10379bz0.m10853e0(charAt);
            } else {
                valueOf = String.valueOf(charAt);
            }
            sb.append((Object) valueOf);
            String substring = str.substring(1);
            AbstractC10379bz0.m10864p(substring, "this as java.lang.String).substring(startIndex)");
            sb.append(substring);
            str = sb.toString();
        }
        this.deviceName = str;
        this.adaptySdkVersion = "4.0.2";
        this.crossplatformNameAndVersion = AbstractC13019s81.m34078U(new MetaInfoRetriever$crossplatformNameAndVersion$2(this));
        this.os = Build.VERSION.RELEASE;
        this.platform = C5126m4.f35738d;
        this.store = "play_store";
        this.adaptyUiVersionOrNull = AbstractC13019s81.m34078U(new MetaInfoRetriever$adaptyUiVersionOrNull$2(this));
        this.builderVersion = AbstractC13019s81.m34078U(new MetaInfoRetriever$builderVersion$2(this));
        this.builderSchemaVersion = AbstractC13019s81.m34078U(new MetaInfoRetriever$builderSchemaVersion$2(this));
        this.dateFormatter = AbstractC13019s81.m34078U(MetaInfoRetriever$dateFormatter$2.INSTANCE);
    }

    public static /* synthetic */ String formatDateTimeGMT$default(MetaInfoRetriever metaInfoRetriever, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = -1;
        }
        return metaInfoRetriever.formatDateTimeGMT(j);
    }

    public static /* synthetic */ Date getDate$default(MetaInfoRetriever metaInfoRetriever, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = -1;
        }
        return metaInfoRetriever.getDate(j);
    }

    private final DateFormat getDateFormatter() {
        return (DateFormat) this.dateFormatter.getValue();
    }

    private final Void throwWrongParamError(String message) {
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, message, logger.getLogExecutor());
        }
        throw new AdaptyError(null, message, AdaptyErrorCode.WRONG_PARAMETER, 1, null);
    }

    public final String formatDateTimeGMT(long timestampMillis) {
        String format = getDateFormatter().format(getDate(timestampMillis));
        AbstractC10379bz0.m10864p(format, "dateFormatter.format(getDate(timestampMillis))");
        return format;
    }

    public final String getAdaptySdkVersion() {
        return this.adaptySdkVersion;
    }

    public final String getAdaptyUiVersion() {
        String adaptyUiVersionOrNull = getAdaptyUiVersionOrNull();
        if (adaptyUiVersionOrNull != null) {
            return adaptyUiVersionOrNull;
        }
        throwWrongParamError("Unable to retrieve the version of Adapty UI. Please ensure that the dependency is added to the project.");
        throw new KotlinNothingValueException();
    }

    public final String getAdaptyUiVersionOrNull() {
        return (String) this.adaptyUiVersionOrNull.getValue();
    }

    public final String getAndroidId() {
        return Settings.Secure.getString(this.appContext.getContentResolver(), "android_id");
    }

    public final Pair<String, String> getAppBuildAndVersion() {
        return (Pair) this.appBuildAndVersion.getValue();
    }

    public final String getApplicationId() {
        return this.applicationId;
    }

    public final String getBuilderSchemaVersion() {
        return (String) this.builderSchemaVersion.getValue();
    }

    public final String getBuilderVersion() {
        return (String) this.builderVersion.getValue();
    }

    public final Pair<String, String> getCrossplatformNameAndVersion() {
        return (Pair) this.crossplatformNameAndVersion.getValue();
    }

    public final Locale getCurrentLocale() {
        return this.appContext.getResources().getConfiguration().getLocales().get(0);
    }

    public final String getCurrentLocaleFormatted() {
        Locale currentLocale = getCurrentLocale();
        if (currentLocale == null) {
            return null;
        }
        String country = currentLocale.getCountry();
        return (country == null || country.length() == 0) ? currentLocale.getLanguage() : AbstractC8323vk.m35212w(currentLocale.getLanguage(), "-", currentLocale.getCountry());
    }

    public final Date getDate(long timestampMillis) {
        return timestampMillis == -1 ? Calendar.getInstance().getTime() : new Date(timestampMillis);
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final DisplayMetrics getDisplayMetrics() {
        Object value = this.displayMetrics.getValue();
        AbstractC10379bz0.m10864p(value, "<get-displayMetrics>(...)");
        return (DisplayMetrics) value;
    }

    public final String getInstallationMetaId() {
        return this.cacheRepository.getInstallationMetaId();
    }

    public final String getOs() {
        return this.os;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getStore() {
        return this.store;
    }

    public final String getTimezone() {
        return TimeZone.getDefault().getID();
    }

    public final String getUserAgent() {
        return this.userAgentRetriever.getUserAgent();
    }

    public final boolean isJustInstalled() {
        return this.preferenceManager.getString(CacheKeysKt.INSTALLATION_META_ID) == null;
    }
}
