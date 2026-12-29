package com.adapty.internal.utils;

import android.content.Context;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.models.FallbackPaywallsInfo;
import com.adapty.internal.data.models.FallbackVariations;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.FileLocation;
import com.vungle.ads.internal.protos.Sdk;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC14007yB2;
import p000.AbstractC6595fw;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.EnumC13193tC0;
import p000.InterfaceC13254te0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 %2\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00102\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010 J\u001f\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010!J+\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$¨\u0006&"}, m32050d2 = {"Lcom/adapty/internal/utils/FallbackPaywallRetriever;", "", "Landroid/content/Context;", "appContext", "LTi0;", "gson", "<init>", "(Landroid/content/Context;LTi0;)V", "Lcom/adapty/utils/FileLocation;", "source", "Lkotlin/Function0;", "Ljava/io/InputStream;", "createInputStream", "Lcom/adapty/internal/data/models/FallbackPaywallsInfo;", "getMetaInfo", "(Lcom/adapty/utils/FileLocation;Lte0;)Lcom/adapty/internal/data/models/FallbackPaywallsInfo;", "", "placementId", "Lcom/adapty/internal/data/models/FallbackVariations;", "getPaywall", "(Ljava/lang/String;Lte0;)Lcom/adapty/internal/data/models/FallbackVariations;", "viewConfigurationId", "", "getUiSchema", "(Ljava/lang/String;Lte0;)Ljava/util/Map;", "Ljava/io/Reader;", "reader", "topLevelName", "nestedName", "LpC0;", "createFilteringReader", "(Ljava/io/Reader;Ljava/lang/String;Ljava/lang/String;)LpC0;", "(Lcom/adapty/utils/FileLocation;)Lcom/adapty/internal/data/models/FallbackPaywallsInfo;", "(Lcom/adapty/utils/FileLocation;Ljava/lang/String;)Lcom/adapty/internal/data/models/FallbackVariations;", "(Lcom/adapty/utils/FileLocation;Ljava/lang/String;)Ljava/util/Map;", "Landroid/content/Context;", "LTi0;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FallbackPaywallRetriever {

    @Deprecated
    private static final int CURRENT_FALLBACK_PAYWALL_VERSION = 10;
    private static final Companion Companion = new Companion(null);
    private final Context appContext;
    private final C9696Ti0 gson;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/utils/FallbackPaywallRetriever$Companion;", "", "()V", "CURRENT_FALLBACK_PAYWALL_VERSION", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public FallbackPaywallRetriever(Context context, C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(context, "appContext");
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.appContext = context;
        this.gson = c9696Ti0;
    }

    private final C12541pC0 createFilteringReader(final Reader reader, final String topLevelName, final String nestedName) {
        return new C12541pC0(reader) { // from class: com.adapty.internal.utils.FallbackPaywallRetriever$createFilteringReader$1
            private int currentDepth;
            private boolean skippingMode;

            private final void consumeSkippingMode() {
                this.skippingMode = false;
            }

            @Override // p000.C12541pC0
            public void beginArray() {
                super.beginArray();
                this.currentDepth++;
                if (this.skippingMode) {
                    EnumC13193tC0 peek = peek();
                    while (peek != EnumC13193tC0.f57608b) {
                        skipValue();
                        peek = peek();
                    }
                    this.skippingMode = false;
                }
            }

            @Override // p000.C12541pC0
            public void beginObject() {
                super.beginObject();
                this.currentDepth++;
                if (this.skippingMode) {
                    EnumC13193tC0 peek = peek();
                    while (peek != EnumC13193tC0.f57610d) {
                        skipValue();
                        peek = peek();
                    }
                    this.skippingMode = false;
                }
            }

            @Override // p000.C12541pC0
            public void endArray() {
                super.endArray();
                this.currentDepth--;
            }

            @Override // p000.C12541pC0
            public void endObject() {
                super.endObject();
                this.currentDepth--;
            }

            public final int getCurrentDepth() {
                return this.currentDepth;
            }

            public final boolean getSkippingMode() {
                return this.skippingMode;
            }

            @Override // p000.C12541pC0
            public boolean nextBoolean() {
                boolean nextBoolean = super.nextBoolean();
                consumeSkippingMode();
                return nextBoolean;
            }

            @Override // p000.C12541pC0
            public double nextDouble() {
                double nextDouble = super.nextDouble();
                consumeSkippingMode();
                return nextDouble;
            }

            @Override // p000.C12541pC0
            public int nextInt() {
                int nextInt = super.nextInt();
                consumeSkippingMode();
                return nextInt;
            }

            @Override // p000.C12541pC0
            public long nextLong() {
                long nextLong = super.nextLong();
                consumeSkippingMode();
                return nextLong;
            }

            @Override // p000.C12541pC0
            public String nextName() {
                String nextName = super.nextName();
                boolean z = true;
                if ((this.currentDepth != 1 || AbstractC10379bz0.m10859k(nextName, topLevelName)) && (this.currentDepth != 2 || AbstractC10379bz0.m10859k(nextName, nestedName))) {
                    z = false;
                }
                this.skippingMode = z;
                AbstractC10379bz0.m10864p(nextName, "name");
                return nextName;
            }

            @Override // p000.C12541pC0
            public void nextNull() {
                super.nextNull();
                consumeSkippingMode();
            }

            @Override // p000.C12541pC0
            public String nextString() {
                String nextString = super.nextString();
                consumeSkippingMode();
                AbstractC10379bz0.m10864p(nextString, "super.nextString().also { consumeSkippingMode() }");
                return nextString;
            }

            public final void setCurrentDepth(int i) {
                this.currentDepth = i;
            }

            public final void setSkippingMode(boolean z) {
                this.skippingMode = z;
            }
        };
    }

    public final FallbackPaywallsInfo getMetaInfo(FileLocation source) {
        AbstractC10379bz0.m10865q(source, "source");
        if (source instanceof FileLocation.Uri) {
            return getMetaInfo(source, new FallbackPaywallRetriever$getMetaInfo$1(this, source));
        }
        if (source instanceof FileLocation.Asset) {
            return getMetaInfo(source, new FallbackPaywallRetriever$getMetaInfo$2(this, source));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final FallbackVariations getPaywall(FileLocation source, String placementId) {
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(placementId, "placementId");
        if (source instanceof FileLocation.Uri) {
            return getPaywall(placementId, new FallbackPaywallRetriever$getPaywall$1(this, source));
        }
        if (source instanceof FileLocation.Asset) {
            return getPaywall(placementId, new FallbackPaywallRetriever$getPaywall$2(this, source));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Map<String, Object> getUiSchema(FileLocation source, String viewConfigurationId) {
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
        if (source instanceof FileLocation.Uri) {
            return getUiSchema(viewConfigurationId, new FallbackPaywallRetriever$getUiSchema$1(this, source));
        }
        if (source instanceof FileLocation.Asset) {
            return getUiSchema(viewConfigurationId, new FallbackPaywallRetriever$getUiSchema$2(this, source));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final FallbackPaywallsInfo getMetaInfo(FileLocation source, InterfaceC13254te0 createInputStream) {
        try {
            InputStream inputStream = (InputStream) createInputStream.invoke();
            if (inputStream != null) {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream, AbstractC6595fw.f45310a);
                try {
                    C9696Ti0 c9696Ti0 = this.gson;
                    c9696Ti0.getClass();
                    FallbackPaywallsInfo fallbackPaywallsInfo = (FallbackPaywallsInfo) AbstractC14007yB2.m36027d0(FallbackPaywallsInfo.class).cast(c9696Ti0.m7073c(inputStreamReader, Rg2.get(FallbackPaywallsInfo.class)));
                    int version = fallbackPaywallsInfo.getMeta().getVersion();
                    if (version < 10) {
                        throw new AdaptyError(null, "The fallback file version is not correct. Download a new one from the Adapty Dashboard.", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
                    }
                    if (version <= 10) {
                        FallbackPaywallsInfo copy = fallbackPaywallsInfo.copy(source);
                        inputStreamReader.close();
                        if (copy != null) {
                            return copy;
                        }
                    } else {
                        throw new AdaptyError(null, "The fallback file version is not correct. Please update the AdaptySDK.", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
                    }
                } finally {
                }
            }
            throw new AdaptyError(null, "Couldn't open fallback file.", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
        } catch (Exception e) {
            if (e instanceof AdaptyError) {
                Logger logger = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
                if (logger.canLog(adaptyLogLevel.value)) {
                    AbstractC0804Lz.m4603t(adaptyLogLevel, String.valueOf(e.getMessage()), logger.getLogExecutor());
                    throw e;
                }
                throw e;
            }
            String str = "Couldn't set fallback file. " + e;
            Logger logger2 = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.ERROR;
            if (logger2.canLog(adaptyLogLevel2.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel2, str, logger2.getLogExecutor());
            }
            throw new AdaptyError(e, str, AdaptyErrorCode.WRONG_PARAMETER);
        }
    }

    private final FallbackVariations getPaywall(String placementId, InterfaceC13254te0 createInputStream) {
        try {
            InputStream inputStream = (InputStream) createInputStream.invoke();
            if (inputStream != null) {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream, AbstractC6595fw.f45310a);
                try {
                    C12541pC0 createFilteringReader = createFilteringReader(inputStreamReader, "data", placementId);
                    try {
                        createFilteringReader.setLenient(true);
                        C9696Ti0 c9696Ti0 = this.gson;
                        c9696Ti0.getClass();
                        FallbackVariations fallbackVariations = (FallbackVariations) c9696Ti0.m7072b(createFilteringReader, Rg2.get((Type) FallbackVariations.class));
                        FallbackVariations fallbackVariations2 = (!AbstractC10379bz0.m10859k(placementId, fallbackVariations.getPlacementId()) || fallbackVariations.getData().isEmpty()) ? null : fallbackVariations;
                        if (fallbackVariations2 == null) {
                            String str = "";
                            String str2 = fallbackVariations.getData().isEmpty() ? " Data is empty." : "";
                            if (!AbstractC10379bz0.m10859k(placementId, fallbackVariations.getPlacementId())) {
                                str = " id (" + fallbackVariations.getPlacementId() + ") != " + placementId + ".";
                            }
                            throw new AdaptyError(null, "Couldn't parse fallback variation (placementId: " + placementId + ")." + str2 + str, AdaptyErrorCode.DECODING_FAILED, 1, null);
                        }
                        createFilteringReader.close();
                        inputStreamReader.close();
                        return fallbackVariations2;
                    } finally {
                    }
                } finally {
                }
            } else {
                throw new AdaptyError(null, "Couldn't open fallback file.", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
            }
        } catch (Exception e) {
            if (e instanceof AdaptyError) {
                Logger logger = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
                if (logger.canLog(adaptyLogLevel.value)) {
                    AbstractC0804Lz.m4603t(adaptyLogLevel, String.valueOf(e.getMessage()), logger.getLogExecutor());
                }
            } else {
                Logger logger2 = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.ERROR;
                if (logger2.canLog(adaptyLogLevel2.value)) {
                    AbstractC0804Lz.m4603t(adaptyLogLevel2, "Couldn't retrieve fallback variation (placementId: " + placementId + "). " + e, logger2.getLogExecutor());
                }
            }
            return null;
        }
    }

    private final Map<String, Object> getUiSchema(String viewConfigurationId, InterfaceC13254te0 createInputStream) {
        try {
            InputStream inputStream = (InputStream) createInputStream.invoke();
            if (inputStream != null) {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream, AbstractC6595fw.f45310a);
                try {
                    C12541pC0 createFilteringReader = createFilteringReader(inputStreamReader, "ui_builder", viewConfigurationId);
                    try {
                        createFilteringReader.setLenient(true);
                        Type type = new Rg2<Map<String, ? extends Object>>() { // from class: com.adapty.internal.utils.FallbackPaywallRetriever$getUiSchema$3$1$type$1
                        }.getType();
                        C9696Ti0 c9696Ti0 = this.gson;
                        c9696Ti0.getClass();
                        Object m7072b = c9696Ti0.m7072b(createFilteringReader, Rg2.get(type));
                        AbstractC10379bz0.m10864p(m7072b, "gson.fromJson(jsonReader, type)");
                        Object obj = ((Map) m7072b).get("ui_builder");
                        Map map = obj instanceof Map ? (Map) obj : null;
                        Object obj2 = map != null ? map.get(viewConfigurationId) : null;
                        Map<String, Object> map2 = obj2 instanceof Map ? (Map) obj2 : null;
                        createFilteringReader.close();
                        inputStreamReader.close();
                        return map2;
                    } finally {
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, "Couldn't retrieve fallback ui schema (viewConfigurationId: " + viewConfigurationId + "). " + e, logger.getLogExecutor());
            }
        }
        return null;
    }
}
