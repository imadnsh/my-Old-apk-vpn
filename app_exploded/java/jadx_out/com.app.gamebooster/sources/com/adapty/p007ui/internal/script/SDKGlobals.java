package com.adapty.p007ui.internal.script;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.text.format.DateFormat;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.domain.models.BackendProduct;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPlacement;
import com.adapty.models.AdaptyProductDiscountPhase;
import com.adapty.models.AdaptyProductSubscriptionDetails;
import com.adapty.p007ui.internal.utils.FlowMode;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.C10987fk0;
import p000.C8700Ax0;
import p000.C8754Bx0;

@Metadata(m32049d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00070\u0006H\u0002J,\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ<\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0015\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006J\u001a\u0010\u0015\u001a\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170\u0018J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\u0012\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0002J\f\u0010 \u001a\u00020\u0004*\u00020!H\u0002¨\u0006#"}, m32050d2 = {"Lcom/adapty/ui/internal/script/SDKGlobals;", "", "()V", "buildJsonObject", "", "pairs", "", "Lkotlin/Pair;", "buildPreviewSDKEnvJson", "metaInfoRetriever", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "locale", "Ljava/util/Locale;", "localizationId", "isRtl", "", "buildSDKEnvJson", "context", "Landroid/content/Context;", C5126m4.a.f35779t, "Lcom/adapty/ui/internal/utils/FlowMode;", "buildSDKProductsJson", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Lcom/adapty/models/AdaptyPaywallProduct;", "", "buildSingleProductJson", "product", "buildStaticSDKProductsJson", "flow", "Lcom/adapty/models/AdaptyFlow;", "escapeJsonString", "value", "toJsonValue", "Lcom/adapty/models/AdaptyProductDiscountPhase$PaymentMode;", "RawJson", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class SDKGlobals {
    public static final SDKGlobals INSTANCE = new SDKGlobals();

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/script/SDKGlobals$RawJson;", "", "json", "", "(Ljava/lang/String;)V", "getJson", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class RawJson {
        private final String json;

        public RawJson(String str) {
            AbstractC10379bz0.m10865q(str, "json");
            this.json = str;
        }

        public final String getJson() {
            return this.json;
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdaptyProductDiscountPhase.PaymentMode.values().length];
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.FREE_TRIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.PAY_AS_YOU_GO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.PAY_UPFRONT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SDKGlobals() {
    }

    private final String buildJsonObject(List<? extends Pair<String, ? extends Object>> pairs) {
        StringBuilder sb = new StringBuilder("{");
        boolean z = true;
        for (Pair<String, ? extends Object> pair : pairs) {
            String str = (String) pair.f51157a;
            Object obj = pair.f51158b;
            if (!z) {
                sb.append(',');
            }
            sb.append(escapeJsonString(str));
            sb.append(':');
            sb.append(toJsonValue(obj));
            z = false;
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "sb.toString()");
        return sb2;
    }

    public static /* synthetic */ String buildPreviewSDKEnvJson$default(SDKGlobals sDKGlobals, MetaInfoRetriever metaInfoRetriever, Locale locale, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        return sDKGlobals.buildPreviewSDKEnvJson(metaInfoRetriever, locale, str, z);
    }

    public static /* synthetic */ String buildSDKEnvJson$default(SDKGlobals sDKGlobals, MetaInfoRetriever metaInfoRetriever, Context context, FlowMode flowMode, Locale locale, String str, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i & 32) != 0) {
            z = false;
        }
        return sDKGlobals.buildSDKEnvJson(metaInfoRetriever, context, flowMode, locale, str2, z);
    }

    private final String buildSingleProductJson(AdaptyPaywallProduct product) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str;
        ArrayList arrayList4;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(new Pair("flowProductId", product.getPayloadData().getFlowProductId()));
        arrayList5.add(new Pair("adaptyProductId", product.getPayloadData().getAdaptyProductId()));
        arrayList5.add(new Pair("adaptyAccessLevelId", product.getAccessLevelId()));
        arrayList5.add(new Pair("adaptyProductType", product.getProductType()));
        arrayList5.add(new Pair("paywallVariationId", product.getVariationId()));
        arrayList5.add(new Pair("paywallName", product.getPaywallName()));
        arrayList5.add(new Pair("localizedTitle", product.getLocalizedTitle()));
        arrayList5.add(new Pair("localizedDescription", product.getLocalizedDescription()));
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(new Pair("amount", Double.valueOf(product.getPrice().getAmount().doubleValue())));
        arrayList6.add(new Pair("currencyCode", product.getPrice().getCurrencyCode()));
        arrayList6.add(new Pair("currencySymbol", product.getPrice().getCurrencySymbol()));
        arrayList6.add(new Pair("localizedString", product.getPrice().getLocalizedString()));
        arrayList5.add(new Pair("price", new RawJson(buildJsonObject(arrayList6))));
        AdaptyProductSubscriptionDetails subscriptionDetails = product.getSubscriptionDetails();
        if (subscriptionDetails != null) {
            ArrayList arrayList7 = new ArrayList();
            String name = subscriptionDetails.getSubscriptionPeriod().getUnit().name();
            Locale locale = Locale.ROOT;
            String lowerCase = name.toLowerCase(locale);
            AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
            arrayList7.add(new Pair("unit", lowerCase));
            arrayList7.add(new Pair("numberOfUnits", Integer.valueOf(subscriptionDetails.getSubscriptionPeriod().getNumberOfUnits())));
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(new Pair("groupIdentifier", subscriptionDetails.getBasePlanId()));
            SDKGlobals sDKGlobals = INSTANCE;
            arrayList8.add(new Pair("period", new RawJson(sDKGlobals.buildJsonObject(arrayList7))));
            arrayList8.add(new Pair("localizedPeriod", subscriptionDetails.getLocalizedSubscriptionPeriod()));
            String offerId = subscriptionDetails.getOfferId();
            if (offerId != null) {
                AdaptyProductDiscountPhase adaptyProductDiscountPhase = (AdaptyProductDiscountPhase) AbstractC8207tz.m34796R0(subscriptionDetails.getIntroductoryOfferPhases());
                ArrayList arrayList9 = new ArrayList();
                arrayList2 = arrayList5;
                if (adaptyProductDiscountPhase != null) {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList4 = arrayList8;
                    str = offerId;
                    arrayList10.add(new Pair("amount", Double.valueOf(adaptyProductDiscountPhase.getPrice().getAmount().doubleValue())));
                    arrayList10.add(new Pair("currencyCode", adaptyProductDiscountPhase.getPrice().getCurrencyCode()));
                    arrayList10.add(new Pair("currencySymbol", adaptyProductDiscountPhase.getPrice().getCurrencySymbol()));
                    arrayList10.add(new Pair("localizedString", adaptyProductDiscountPhase.getPrice().getLocalizedString()));
                    ArrayList arrayList11 = new ArrayList();
                    String lowerCase2 = adaptyProductDiscountPhase.getSubscriptionPeriod().getUnit().name().toLowerCase(locale);
                    AbstractC10379bz0.m10864p(lowerCase2, "toLowerCase(...)");
                    arrayList11.add(new Pair("unit", lowerCase2));
                    arrayList11.add(new Pair("numberOfUnits", Integer.valueOf(adaptyProductDiscountPhase.getSubscriptionPeriod().getNumberOfUnits())));
                    arrayList9.add(new Pair("price", new RawJson(sDKGlobals.buildJsonObject(arrayList10))));
                    arrayList9.add(new Pair("paymentMode", sDKGlobals.toJsonValue(adaptyProductDiscountPhase.getPaymentMode())));
                    arrayList9.add(new Pair("period", new RawJson(sDKGlobals.buildJsonObject(arrayList11))));
                    arrayList9.add(new Pair("numberOfPeriods", Integer.valueOf(adaptyProductDiscountPhase.getNumberOfPeriods())));
                    arrayList9.add(new Pair("localizedPeriod", adaptyProductDiscountPhase.getLocalizedSubscriptionPeriod()));
                    arrayList9.add(new Pair("localizedNumberOfPeriods", adaptyProductDiscountPhase.getLocalizedNumberOfPeriods()));
                } else {
                    str = offerId;
                    arrayList4 = arrayList8;
                }
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(new Pair("id", str));
                arrayList12.add(new Pair("type", "introductory"));
                if (!arrayList9.isEmpty()) {
                    arrayList12.add(new Pair("phases", new RawJson(AbstractC8323vk.m35203n(C5126m4.j.f36037d, sDKGlobals.buildJsonObject(arrayList9), C5126m4.j.f36039e))));
                }
                arrayList3 = arrayList4;
                arrayList3.add(new Pair("offer", new RawJson(sDKGlobals.buildJsonObject(arrayList12))));
            } else {
                arrayList2 = arrayList5;
                arrayList3 = arrayList8;
            }
            arrayList = arrayList2;
            arrayList.add(new Pair(FirebaseAnalytics.Param.SUBSCRIPTION, new RawJson(sDKGlobals.buildJsonObject(arrayList3))));
        } else {
            arrayList = arrayList5;
        }
        return buildJsonObject(arrayList);
    }

    private final String escapeJsonString(String value) {
        StringBuilder sb = new StringBuilder("\"");
        int length = value.length();
        for (int i = 0; i < length; i++) {
            char charAt = value.charAt(i);
            if (charAt == '\"') {
                sb.append("\\\"");
            } else if (charAt == '\\') {
                sb.append("\\\\");
            } else if (charAt == '\n') {
                sb.append("\\n");
            } else if (charAt == '\r') {
                sb.append("\\r");
            } else if (charAt == '\t') {
                sb.append("\\t");
            } else if (charAt == '\b') {
                sb.append("\\b");
            } else if (charAt == '\f') {
                sb.append("\\f");
            } else if (charAt < ' ') {
                sb.append("\\u");
                sb.append(String.format("%04x", Arrays.copyOf(new Object[]{Integer.valueOf(charAt)}, 1)));
            } else {
                sb.append(charAt);
            }
        }
        sb.append('\"');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "sb.toString()");
        return sb2;
    }

    private final String toJsonValue(Object value) {
        if (value == null) {
            return "null";
        }
        if (value instanceof Boolean) {
            return String.valueOf(((Boolean) value).booleanValue());
        }
        if (value instanceof Number) {
            return ((Number) value).toString();
        }
        if (value instanceof String) {
            return escapeJsonString((String) value);
        }
        if (value instanceof RawJson) {
            return ((RawJson) value).getJson();
        }
        if (!(value instanceof List)) {
            return escapeJsonString(value.toString());
        }
        StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
        boolean z = true;
        for (Object obj : (List) value) {
            if (!z) {
                sb.append(',');
            }
            sb.append(toJsonValue(obj));
            z = false;
        }
        sb.append(']');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "{\n            val sb = S…  sb.toString()\n        }");
        return sb2;
    }

    public final String buildPreviewSDKEnvJson(MetaInfoRetriever metaInfoRetriever, Locale locale, String localizationId, boolean isRtl) {
        String str;
        String valueOf;
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        AbstractC10379bz0.m10865q(locale, "locale");
        Pair<String, String> appBuildAndVersion = metaInfoRetriever.getAppBuildAndVersion();
        String str2 = (String) appBuildAndVersion.f51157a;
        String str3 = (String) appBuildAndVersion.f51158b;
        Locale currentLocale = metaInfoRetriever.getCurrentLocale();
        if (currentLocale != null) {
            String country = currentLocale.getCountry();
            str = (country == null || country.length() == 0) ? currentLocale.getLanguage() : AbstractC8323vk.m35212w(currentLocale.getLanguage(), "-", currentLocale.getCountry());
        } else {
            str = null;
        }
        LocaleList localeList = LocaleList.getDefault();
        AbstractC10379bz0.m10864p(localeList, "getDefault()");
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, localeList.size());
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
        C8700Ax0 it = m29598w0.iterator();
        while (it.f700c) {
            Locale locale2 = localeList.get(it.nextInt());
            String country2 = locale2.getCountry();
            arrayList.add((country2 == null || country2.length() == 0) ? locale2.getLanguage() : AbstractC8323vk.m35212w(locale2.getLanguage(), "-", locale2.getCountry()));
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Pair("platform", "android"));
        arrayList2.add(new Pair("schemaVersion", "5.0.0"));
        arrayList2.add(new Pair("localizationId", localizationId));
        arrayList2.add(new Pair("localizationDirection", isRtl ? "rtl" : "ltr"));
        arrayList2.add(new Pair("sdkVersion", metaInfoRetriever.getAdaptySdkVersion()));
        arrayList2.add(new Pair("osName", C5126m4.f35738d));
        arrayList2.add(new Pair("osVersion", metaInfoRetriever.getOs()));
        String str4 = Build.MANUFACTURER;
        AbstractC10379bz0.m10864p(str4, "MANUFACTURER");
        if (str4.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char charAt = str4.charAt(0);
            if (Character.isLowerCase(charAt)) {
                AbstractC10379bz0.m10864p(Locale.ENGLISH, "ENGLISH");
                valueOf = AbstractC10379bz0.m10853e0(charAt);
            } else {
                valueOf = String.valueOf(charAt);
            }
            sb.append((Object) valueOf);
            String substring = str4.substring(1);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            sb.append(substring);
            str4 = sb.toString();
        }
        arrayList2.add(new Pair("deviceVendor", str4));
        arrayList2.add(new Pair("deviceModel", metaInfoRetriever.getDeviceName()));
        arrayList2.add(new Pair("appBundleId", metaInfoRetriever.getApplicationId()));
        arrayList2.add(new Pair("appVersion", str3));
        arrayList2.add(new Pair(RemoteConfigConstants.RequestFieldKey.APP_BUILD, str2));
        arrayList2.add(new Pair("appCurrentLocale", str));
        arrayList2.add(new Pair("userLocales", arrayList));
        arrayList2.add(new Pair("userUses24HourClock", Boolean.FALSE));
        arrayList2.add(new Pair("placementId", "preview_placement"));
        arrayList2.add(new Pair("placementVariationId", "preview_variation"));
        arrayList2.add(new Pair("placementName", "preview"));
        arrayList2.add(new Pair("placementABTestName", "preview_abtest"));
        return buildJsonObject(arrayList2);
    }

    public final String buildSDKEnvJson(MetaInfoRetriever metaInfoRetriever, Context context, FlowMode mode, Locale locale, String localizationId, boolean isRtl) {
        String str;
        String valueOf;
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(mode, C5126m4.a.f35779t);
        AbstractC10379bz0.m10865q(locale, "locale");
        Pair<String, String> appBuildAndVersion = metaInfoRetriever.getAppBuildAndVersion();
        String str2 = (String) appBuildAndVersion.f51157a;
        String str3 = (String) appBuildAndVersion.f51158b;
        FlowMode.Live live = mode instanceof FlowMode.Live ? (FlowMode.Live) mode : null;
        AdaptyFlow flow = live != null ? live.getFlow() : null;
        AdaptyPlacement placement = flow != null ? flow.getPlacement() : null;
        Locale currentLocale = metaInfoRetriever.getCurrentLocale();
        if (currentLocale != null) {
            String country = currentLocale.getCountry();
            str = (country == null || country.length() == 0) ? currentLocale.getLanguage() : AbstractC8323vk.m35212w(currentLocale.getLanguage(), "-", currentLocale.getCountry());
        } else {
            str = null;
        }
        LocaleList localeList = LocaleList.getDefault();
        AbstractC10379bz0.m10864p(localeList, "getDefault()");
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, localeList.size());
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
        C8700Ax0 it = m29598w0.iterator();
        while (it.f700c) {
            Locale locale2 = localeList.get(it.nextInt());
            String country2 = locale2.getCountry();
            arrayList.add((country2 == null || country2.length() == 0) ? locale2.getLanguage() : AbstractC8323vk.m35212w(locale2.getLanguage(), "-", locale2.getCountry()));
        }
        boolean is24HourFormat = DateFormat.is24HourFormat(context);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Pair("platform", "android"));
        arrayList2.add(new Pair("schemaVersion", "5.0.0"));
        arrayList2.add(new Pair("localizationId", localizationId));
        arrayList2.add(new Pair("localizationDirection", isRtl ? "rtl" : "ltr"));
        arrayList2.add(new Pair("sdkVersion", metaInfoRetriever.getAdaptySdkVersion()));
        arrayList2.add(new Pair("osName", C5126m4.f35738d));
        arrayList2.add(new Pair("osVersion", metaInfoRetriever.getOs()));
        String str4 = Build.MANUFACTURER;
        AbstractC10379bz0.m10864p(str4, "MANUFACTURER");
        if (str4.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char charAt = str4.charAt(0);
            if (Character.isLowerCase(charAt)) {
                AbstractC10379bz0.m10864p(Locale.ENGLISH, "ENGLISH");
                valueOf = AbstractC10379bz0.m10853e0(charAt);
            } else {
                valueOf = String.valueOf(charAt);
            }
            sb.append((Object) valueOf);
            String substring = str4.substring(1);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            sb.append(substring);
            str4 = sb.toString();
        }
        arrayList2.add(new Pair("deviceVendor", str4));
        arrayList2.add(new Pair("deviceModel", metaInfoRetriever.getDeviceName()));
        arrayList2.add(new Pair("appBundleId", metaInfoRetriever.getApplicationId()));
        arrayList2.add(new Pair("appVersion", str3));
        arrayList2.add(new Pair(RemoteConfigConstants.RequestFieldKey.APP_BUILD, str2));
        arrayList2.add(new Pair("appCurrentLocale", str));
        arrayList2.add(new Pair("userLocales", arrayList));
        arrayList2.add(new Pair("userUses24HourClock", Boolean.valueOf(is24HourFormat)));
        arrayList2.add(new Pair("placementId", placement != null ? placement.getId() : null));
        arrayList2.add(new Pair("placementVariationId", flow != null ? flow.getVariationId() : null));
        arrayList2.add(new Pair("placementName", flow != null ? flow.getName() : null));
        arrayList2.add(new Pair("placementABTestName", placement != null ? placement.getAbTestName() : null));
        return buildJsonObject(arrayList2);
    }

    public final String buildSDKProductsJson(List<AdaptyPaywallProduct> products) {
        AbstractC10379bz0.m10865q(products, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        List<AdaptyPaywallProduct> list = products;
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(list, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        for (Object obj : list) {
            AdaptyPaywallProduct adaptyPaywallProduct = (AdaptyPaywallProduct) obj;
            String flowProductId = adaptyPaywallProduct.getPayloadData().getFlowProductId();
            if (flowProductId == null) {
                flowProductId = adaptyPaywallProduct.getPayloadData().getAdaptyProductId();
            }
            linkedHashMap.put(flowProductId, obj);
        }
        return buildSDKProductsJson(linkedHashMap);
    }

    public final String buildStaticSDKProductsJson(AdaptyFlow flow) {
        AbstractC10379bz0.m10865q(flow, "flow");
        StringBuilder sb = new StringBuilder("{");
        Iterator<AdaptyFlowPaywall> it = flow.getPaywalls().iterator();
        boolean z = true;
        while (it.hasNext()) {
            AdaptyFlowPaywall next = it.next();
            for (BackendProduct backendProduct : next.getProducts()) {
                String flowProductId = backendProduct.getFlowProductId();
                if (flowProductId == null) {
                    flowProductId = backendProduct.getId();
                }
                if (!z) {
                    sb.append(',');
                }
                sb.append(escapeJsonString(flowProductId));
                sb.append(':');
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair("flowProductId", backendProduct.getFlowProductId()));
                arrayList.add(new Pair("adaptyProductId", backendProduct.getId()));
                arrayList.add(new Pair("adaptyAccessLevelId", backendProduct.getAccessLevelId()));
                arrayList.add(new Pair("adaptyProductType", backendProduct.getDeclaredProductType()));
                arrayList.add(new Pair("paywallVariationId", next.getVariationId()));
                arrayList.add(new Pair("paywallName", next.getName()));
                sb.append(buildJsonObject(arrayList));
                z = false;
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "sb.toString()");
        return sb2;
    }

    public final String buildSDKProductsJson(Map<String, AdaptyPaywallProduct> products) {
        AbstractC10379bz0.m10865q(products, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        if (products.isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder("{");
        boolean z = true;
        for (Map.Entry<String, AdaptyPaywallProduct> entry : products.entrySet()) {
            String key = entry.getKey();
            AdaptyPaywallProduct value = entry.getValue();
            if (!z) {
                sb.append(',');
            }
            sb.append(escapeJsonString(key));
            sb.append(':');
            sb.append(buildSingleProductJson(value));
            z = false;
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "sb.toString()");
        return sb2;
    }

    private final String toJsonValue(AdaptyProductDiscountPhase.PaymentMode paymentMode) {
        int i = WhenMappings.$EnumSwitchMapping$0[paymentMode.ordinal()];
        if (i == 1) {
            return FirebaseAnalytics.Param.FREE_TRIAL;
        }
        if (i == 2) {
            return "pay_as_you_go";
        }
        if (i == 3) {
            return "pay_up_front";
        }
        if (i == 4) {
            return "unknown";
        }
        throw new NoWhenBranchMatchedException();
    }
}
