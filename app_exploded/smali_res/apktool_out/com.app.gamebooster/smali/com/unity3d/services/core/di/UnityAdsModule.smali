.class public final Lcom/unity3d/services/core/di/UnityAdsModule;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a2\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\r\u0010\u0008\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J%\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J%\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0016\u0010\u0013J%\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0017\u0010\u0013J%\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0018\u0010\u0013J%\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0019\u0010\u0013J%\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u001a\u0010\u0013J%\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u001b\u0010\u0013J%\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u001c\u0010\u0013J%\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u001d\u0010\u0013J\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008 \u0010!J#\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\'\u0010(J#\u0010)\u001a\u0008\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008)\u0010(J#\u0010*\u001a\u0008\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008*\u0010(J#\u0010+\u001a\u0008\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008+\u0010(J1\u0010.\u001a\u0008\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00042\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020&0,\u00a2\u0006\u0004\u0008.\u0010/J#\u00100\u001a\u0008\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u00080\u0010(J#\u00102\u001a\u0008\u0012\u0004\u0012\u0002010%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u00082\u0010(J\u0015\u00104\u001a\u0002032\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u00084\u00105J\u0015\u00106\u001a\u0002032\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u00086\u00105J\u0015\u00107\u001a\u0002032\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u00087\u00105J\r\u00109\u001a\u000208\u00a2\u0006\u0004\u00089\u0010:J\u001b\u0010=\u001a\u00020<2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020&0%\u00a2\u0006\u0004\u0008=\u0010>J\u001b\u0010)\u001a\u00020<2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020&0%\u00a2\u0006\u0004\u0008)\u0010>J\u001b\u0010?\u001a\u00020<2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020&0%\u00a2\u0006\u0004\u0008?\u0010>J\u001b\u0010@\u001a\u00020<2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020&0%\u00a2\u0006\u0004\u0008@\u0010>J\u001b\u0010*\u001a\u00020<2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020&0%\u00a2\u0006\u0004\u0008*\u0010>J\u001b\u0010+\u001a\u00020<2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020&0%\u00a2\u0006\u0004\u0008+\u0010>J\u001b\u0010.\u001a\u00020<2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020&0%\u00a2\u0006\u0004\u0008.\u0010>J\u001b\u00100\u001a\u00020<2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020&0%\u00a2\u0006\u0004\u00080\u0010>J\u001f\u0010C\u001a\u0002032\u0006\u0010B\u001a\u00020A2\u0006\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\u001d\u0010E\u001a\u00020<2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020&0%H\u0002\u00a2\u0006\u0004\u0008E\u0010>J-\u0010H\u001a\u0008\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH\u0002\u00a2\u0006\u0004\u0008H\u0010IJ\u000f\u0010K\u001a\u00020JH\u0002\u00a2\u0006\u0004\u0008K\u0010LJ\u000f\u0010N\u001a\u00020MH\u0002\u00a2\u0006\u0004\u0008N\u0010OJ\u000f\u0010Q\u001a\u00020PH\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ\u000f\u0010T\u001a\u00020SH\u0002\u00a2\u0006\u0004\u0008T\u0010U\u00a8\u0006V"
    }
    d2 = {
        "Lcom/unity3d/services/core/di/UnityAdsModule;",
        "",
        "<init>",
        "()V",
        "LKG;",
        "mainDispatcher",
        "()LKG;",
        "defaultDispatcher",
        "ioDispatcher",
        "Lcom/unity3d/services/core/domain/ISDKDispatchers;",
        "sdkDispatchers",
        "()Lcom/unity3d/services/core/domain/ISDKDispatchers;",
        "dispatchers",
        "LMG;",
        "errorHandler",
        "LZA0;",
        "parentJob",
        "LSG;",
        "initCoroutineScope",
        "(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;",
        "loadCoroutineScope",
        "showCoroutineScope",
        "adRefreshCoroutineScope",
        "transactionCoroutineScope",
        "ilrdCoroutineScope",
        "lifecycleCoroutineScope",
        "getTokenCoroutineScope",
        "offerwallSignalsCoroutineScope",
        "coherenceCoroutineScope",
        "omidCoroutineScope",
        "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;",
        "diagnosticEventRepository",
        "publicApiJob",
        "(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;)LZA0;",
        "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
        "applicationContextProvider",
        "dispatcher",
        "LTJ;",
        "Lcom/unity3d/ads/datastore/ByteStringStoreOuterClass$ByteStringStore;",
        "gatewayDataStore",
        "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;)LTJ;",
        "privacyDataStore",
        "privacyFsmDataStore",
        "nativeConfigurationDataStore",
        "LBJ;",
        "fetchGLInfo",
        "glInfoDataStore",
        "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;LBJ;)LTJ;",
        "iapTransactionDataStore",
        "Lcom/unity3d/ads/datastore/WebviewConfigurationStore$WebViewConfigurationStore;",
        "webViewConfigurationDataStore",
        "Lcom/unity3d/services/core/misc/JsonStorage;",
        "publicJsonStorage",
        "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;",
        "privateJsonStorage",
        "memoryJsonStorage",
        "Lg51;",
        "defaultNativeConfiguration",
        "()Lg51;",
        "dataStore",
        "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;",
        "gatewayCacheDataStore",
        "(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;",
        "idfiDataStore",
        "auidDataStore",
        "Lcom/unity3d/services/core/device/StorageManager$StorageType;",
        "storageType",
        "provideJsonStorage",
        "(Lcom/unity3d/services/core/device/StorageManager$StorageType;Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;",
        "provideByteStringDataSource",
        "",
        "dataStoreFile",
        "provideByteStringDataStore",
        "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;Ljava/lang/String;)LTJ;",
        "LW41;",
        "getDefaultAdOperations",
        "()LW41;",
        "Lk51;",
        "getDefaultRequestPolicy",
        "()Lk51;",
        "Lm51;",
        "getDefaultRequestRetryPolicy",
        "()Lm51;",
        "Lo51;",
        "getDefaultRequestTimeoutPolicy",
        "()Lo51;",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Ljava/lang/String;)Ljava/io/File;
    .locals 0

    invoke-static {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataStore$lambda$8(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Ljava/lang/Throwable;)LTi2;
    .locals 0

    invoke-static {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->publicApiJob$lambda$1$lambda$0(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Ljava/lang/Throwable;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Ljava/io/File;
    .locals 0

    invoke-static {p0}, Lcom/unity3d/services/core/di/UnityAdsModule;->webViewConfigurationDataStore$lambda$3(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Ljava/io/File;
    .locals 0

    invoke-static {p0}, Lcom/unity3d/services/core/di/UnityAdsModule;->glInfoDataStore$lambda$2(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method private final getDefaultAdOperations()LW41;
    .locals 2

    invoke-static {}, LW41;->l()LV41;

    move-result-object v0

    const-string v1, "newBuilder(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LV41;->c()V

    invoke-virtual {v0}, LV41;->d()V

    invoke-virtual {v0}, LV41;->b()V

    invoke-virtual {v0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v0

    const-string v1, "build(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LW41;

    return-object v0
.end method

.method private final getDefaultRequestPolicy()Lk51;
    .locals 3

    invoke-static {}, Lk51;->j()Lj51;

    move-result-object v0

    const-string v1, "newBuilder(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/unity3d/services/core/di/UnityAdsModule;->getDefaultRequestRetryPolicy()Lm51;

    move-result-object v1

    const-string v2, "value"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lj51;->d(Lm51;)V

    invoke-direct {p0}, Lcom/unity3d/services/core/di/UnityAdsModule;->getDefaultRequestTimeoutPolicy()Lo51;

    move-result-object v1

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lj51;->e(Lo51;)V

    invoke-virtual {v0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v0

    const-string v1, "build(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lk51;

    return-object v0
.end method

.method private final getDefaultRequestRetryPolicy()Lm51;
    .locals 2

    invoke-static {}, Lm51;->r()Ll51;

    move-result-object v0

    const-string v1, "newBuilder(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const v1, 0x1d4c0

    invoke-virtual {v0, v1}, Ll51;->g(I)V

    const/16 v1, 0x1f4

    invoke-virtual {v0, v1}, Ll51;->k(I)V

    const v1, 0x3dcccccd    # 0.1f

    invoke-virtual {v0, v1}, Ll51;->h(F)V

    invoke-virtual {v0}, Ll51;->l()V

    const/16 v1, 0x9c4

    invoke-virtual {v0, v1}, Ll51;->i(I)V

    const/high16 v1, 0x40000000    # 2.0f

    invoke-virtual {v0, v1}, Ll51;->j(F)V

    invoke-virtual {v0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v0

    const-string v1, "build(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lm51;

    return-object v0
.end method

.method private final getDefaultRequestTimeoutPolicy()Lo51;
    .locals 2

    invoke-static {}, Lo51;->n()Ln51;

    move-result-object v0

    const-string v1, "newBuilder(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v1, 0x7530

    invoke-virtual {v0, v1}, Ln51;->f(I)V

    invoke-virtual {v0, v1}, Ln51;->h(I)V

    invoke-virtual {v0, v1}, Ln51;->i(I)V

    invoke-virtual {v0, v1}, Ln51;->g(I)V

    invoke-virtual {v0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v0

    const-string v1, "build(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lo51;

    return-object v0
.end method

.method private static final glInfoDataStore$lambda$2(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Ljava/io/File;
    .locals 1

    invoke-virtual {p0}, Lcom/unity3d/services/core/properties/ApplicationContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    if-eqz p0, :cond_0

    const-string v0, "glinfo.pb"

    invoke-static {p0, v0}, Lcom/unity3d/ads/core/extensions/ContextExtensionsKt;->unityAdsDataStoreFile(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "GlInfoDataStore: ApplicationContext not initialized"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private final provideByteStringDataSource(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTJ;",
            ")",
            "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;"
        }
    .end annotation

    new-instance v0, Lcom/unity3d/ads/core/data/datasource/AndroidByteStringDataSource;

    invoke-direct {v0, p1}, Lcom/unity3d/ads/core/data/datasource/AndroidByteStringDataSource;-><init>(LTJ;)V

    return-object v0
.end method

.method private final provideByteStringDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;Ljava/lang/String;)LTJ;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "LKG;",
            "Ljava/lang/String;",
            ")",
            "LTJ;"
        }
    .end annotation

    new-instance v0, Lcom/unity3d/ads/core/data/model/ByteStringSerializer;

    invoke-direct {v0}, Lcom/unity3d/ads/core/data/model/ByteStringSerializer;-><init>()V

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v1

    invoke-virtual {p2, v1}, Lr0;->plus(LHG;)LHG;

    move-result-object p2

    invoke-static {p2}, LZI;->b(LHG;)LuF;

    move-result-object v3

    new-instance v4, Lj72;

    const/4 p2, 0x4

    invoke-direct {v4, p2, p1, p3}, Lj72;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x4

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static/range {v0 .. v5}, LW81;->k(LKQ1;LT41;Ljava/util/List;LSG;Lte0;I)LAK;

    move-result-object p1

    return-object p1
.end method

.method private static final provideByteStringDataStore$lambda$8(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Ljava/lang/String;)Ljava/io/File;
    .locals 0

    invoke-virtual {p0}, Lcom/unity3d/services/core/properties/ApplicationContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0, p1}, Lcom/unity3d/ads/core/extensions/ContextExtensionsKt;->unityAdsDataStoreFile(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "DataStore: ApplicationContext not initialized"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private final provideJsonStorage(Lcom/unity3d/services/core/device/StorageManager$StorageType;Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;
    .locals 0

    invoke-virtual {p2}, Lcom/unity3d/services/core/properties/ApplicationContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-static {p2}, Lcom/unity3d/services/core/device/StorageManager;->init(Landroid/content/Context;)Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-static {p1}, Lcom/unity3d/services/core/device/StorageManager;->getStorage(Lcom/unity3d/services/core/device/StorageManager$StorageType;)Lcom/unity3d/services/core/device/Storage;

    move-result-object p1

    const-string p2, "getStorage(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "StorageManager failed to initialize"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "JsonStorage: ApplicationContext not initialized"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private static final publicApiJob$lambda$1$lambda$0(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Ljava/lang/Throwable;)LTi2;
    .locals 0

    :try_start_0
    invoke-interface {p0}, Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    const-string p1, "Failed to flush diagnostic events"

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p1, p0}, Lcom/unity3d/services/core/log/DeviceLog;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final webViewConfigurationDataStore$lambda$3(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Ljava/io/File;
    .locals 1

    invoke-virtual {p0}, Lcom/unity3d/services/core/properties/ApplicationContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    if-eqz p0, :cond_0

    const-string v0, "webview_config.pb"

    invoke-static {p0, v0}, Lcom/unity3d/ads/core/extensions/ContextExtensionsKt;->unityAdsDataStoreFile(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "WebViewConfigDataStore: ApplicationContext not initialized"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final adRefreshCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "ad_refresh_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final auidDataStore(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTJ;",
            ")",
            "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;"
        }
    .end annotation

    const-string v0, "dataStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataSource(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object p1

    return-object p1
.end method

.method public final coherenceCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getIo()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "coherence_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final defaultDispatcher()LKG;
    .locals 1

    sget-object v0, LJU;->a:LAP;

    return-object v0
.end method

.method public final defaultNativeConfiguration()Lg51;
    .locals 4

    invoke-static {}, Lg51;->N()Lf51;

    move-result-object v0

    const-string v1, "newBuilder(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/unity3d/services/core/di/UnityAdsModule;->getDefaultAdOperations()LW41;

    move-result-object v2

    const-string v3, "value"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lf51;->d(LW41;)V

    invoke-direct {p0}, Lcom/unity3d/services/core/di/UnityAdsModule;->getDefaultRequestPolicy()Lk51;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lf51;->h(Lk51;)V

    invoke-direct {p0}, Lcom/unity3d/services/core/di/UnityAdsModule;->getDefaultRequestPolicy()Lk51;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lf51;->e(Lk51;)V

    invoke-direct {p0}, Lcom/unity3d/services/core/di/UnityAdsModule;->getDefaultRequestPolicy()Lk51;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lf51;->k(Lk51;)V

    invoke-direct {p0}, Lcom/unity3d/services/core/di/UnityAdsModule;->getDefaultRequestPolicy()Lk51;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lf51;->j(Lk51;)V

    invoke-static {}, Lb51;->o()La51;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, La51;->b()V

    invoke-virtual {v2}, La51;->d()V

    invoke-virtual {v2}, La51;->c()V

    invoke-virtual {v2}, La51;->e()V

    invoke-virtual {v2}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v2

    const-string v3, "build(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lb51;

    invoke-virtual {v0, v2}, Lf51;->f(Lb51;)V

    invoke-static {}, Ld51;->H()Lc51;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lc51;->b()V

    invoke-virtual {v2}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v1

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ld51;

    invoke-virtual {v0, v1}, Lf51;->g(Ld51;)V

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Lf51;->i(I)V

    invoke-virtual {v0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lg51;

    return-object v0
.end method

.method public final gatewayCacheDataStore(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTJ;",
            ")",
            "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;"
        }
    .end annotation

    const-string v0, "dataStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataSource(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object p1

    return-object p1
.end method

.method public final gatewayDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;)LTJ;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "LKG;",
            ")",
            "LTJ;"
        }
    .end annotation

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "gateway_cache.pb"

    invoke-direct {p0, p1, p2, v0}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;Ljava/lang/String;)LTJ;

    move-result-object p1

    return-object p1
.end method

.method public final getTokenCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "get_token_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final glInfoDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;LBJ;)LTJ;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "LKG;",
            "LBJ;",
            ")",
            "LTJ;"
        }
    .end annotation

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fetchGLInfo"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v1, Lcom/unity3d/ads/core/data/model/ByteStringSerializer;

    invoke-direct {v1}, Lcom/unity3d/ads/core/data/model/ByteStringSerializer;-><init>()V

    .line 2
    invoke-static {p3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    .line 3
    invoke-static {}, LYI;->b()Lk32;

    move-result-object p3

    invoke-virtual {p2, p3}, Lr0;->plus(LHG;)LHG;

    move-result-object p2

    invoke-static {p2}, LZI;->b(LHG;)LuF;

    move-result-object v4

    .line 4
    new-instance v5, LZi2;

    const/4 p2, 0x1

    invoke-direct {v5, p1, p2}, LZi2;-><init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;I)V

    const/4 v6, 0x2

    const/4 v2, 0x0

    invoke-static/range {v1 .. v6}, LW81;->k(LKQ1;LT41;Ljava/util/List;LSG;Lte0;I)LAK;

    move-result-object p1

    return-object p1
.end method

.method public final glInfoDataStore(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTJ;",
            ")",
            "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;"
        }
    .end annotation

    const-string v0, "dataStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataSource(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object p1

    return-object p1
.end method

.method public final iapTransactionDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;)LTJ;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "LKG;",
            ")",
            "LTJ;"
        }
    .end annotation

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    const-string v0, "iap_transaction.pb"

    invoke-direct {p0, p1, p2, v0}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;Ljava/lang/String;)LTJ;

    move-result-object p1

    return-object p1
.end method

.method public final iapTransactionDataStore(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTJ;",
            ")",
            "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;"
        }
    .end annotation

    const-string v0, "dataStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataSource(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object p1

    return-object p1
.end method

.method public final idfiDataStore(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTJ;",
            ")",
            "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;"
        }
    .end annotation

    const-string v0, "dataStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataSource(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object p1

    return-object p1
.end method

.method public final ilrdCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "ilrd_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final initCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "init_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final ioDispatcher()LKG;
    .locals 1

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LIO;->b:LIO;

    return-object v0
.end method

.method public final lifecycleCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "lifecycle_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final loadCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "load_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final mainDispatcher()LKG;
    .locals 1

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LlV0;->a:Lqj0;

    return-object v0
.end method

.method public final memoryJsonStorage(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;
    .locals 1

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/unity3d/services/core/device/StorageManager$StorageType;->MEMORY:Lcom/unity3d/services/core/device/StorageManager$StorageType;

    invoke-direct {p0, v0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideJsonStorage(Lcom/unity3d/services/core/device/StorageManager$StorageType;Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;

    move-result-object p1

    return-object p1
.end method

.method public final nativeConfigurationDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;)LTJ;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "LKG;",
            ")",
            "LTJ;"
        }
    .end annotation

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    const-string v0, "native_configuration.pb"

    invoke-direct {p0, p1, p2, v0}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;Ljava/lang/String;)LTJ;

    move-result-object p1

    return-object p1
.end method

.method public final nativeConfigurationDataStore(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTJ;",
            ")",
            "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;"
        }
    .end annotation

    const-string v0, "dataStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataSource(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object p1

    return-object p1
.end method

.method public final offerwallSignalsCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "offerwall_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final omidCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "omid_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final privacyDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;)LTJ;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "LKG;",
            ")",
            "LTJ;"
        }
    .end annotation

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    const-string v0, "privacy.pb"

    invoke-direct {p0, p1, p2, v0}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;Ljava/lang/String;)LTJ;

    move-result-object p1

    return-object p1
.end method

.method public final privacyDataStore(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTJ;",
            ")",
            "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;"
        }
    .end annotation

    const-string v0, "dataStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataSource(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object p1

    return-object p1
.end method

.method public final privacyFsmDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;)LTJ;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "LKG;",
            ")",
            "LTJ;"
        }
    .end annotation

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    const-string v0, "privacy_fsm.pb"

    invoke-direct {p0, p1, p2, v0}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;Ljava/lang/String;)LTJ;

    move-result-object p1

    return-object p1
.end method

.method public final privacyFsmDataStore(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTJ;",
            ")",
            "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;"
        }
    .end annotation

    const-string v0, "dataStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideByteStringDataSource(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object p1

    return-object p1
.end method

.method public final privateJsonStorage(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;
    .locals 1

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/unity3d/services/core/device/StorageManager$StorageType;->PRIVATE:Lcom/unity3d/services/core/device/StorageManager$StorageType;

    invoke-direct {p0, v0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideJsonStorage(Lcom/unity3d/services/core/device/StorageManager$StorageType;Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;

    move-result-object p1

    return-object p1
.end method

.method public final publicApiJob(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;)LZA0;
    .locals 3

    const-string v0, "diagnosticEventRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Luh0;->c()LaB0;

    move-result-object v0

    new-instance v1, LiX1;

    const/16 v2, 0xb

    invoke-direct {v1, p1, v2}, LiX1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, LnB0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    return-object v0
.end method

.method public final publicJsonStorage(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;
    .locals 1

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/unity3d/services/core/device/StorageManager$StorageType;->PUBLIC:Lcom/unity3d/services/core/device/StorageManager$StorageType;

    invoke-direct {p0, v0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->provideJsonStorage(Lcom/unity3d/services/core/device/StorageManager$StorageType;Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;

    move-result-object p1

    return-object p1
.end method

.method public final sdkDispatchers()Lcom/unity3d/services/core/domain/ISDKDispatchers;
    .locals 1

    new-instance v0, Lcom/unity3d/services/core/domain/SDKDispatchers;

    invoke-direct {v0}, Lcom/unity3d/services/core/domain/SDKDispatchers;-><init>()V

    return-object v0
.end method

.method public final showCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "show_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final transactionCoroutineScope(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;
    .locals 1

    const-string v0, "dispatchers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentJob"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/unity3d/services/core/domain/ISDKDispatchers;->getDefault()LKG;

    move-result-object p1

    invoke-interface {p3, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "transaction_scope"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1
.end method

.method public final webViewConfigurationDataStore(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;)LTJ;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "LKG;",
            ")",
            "LTJ;"
        }
    .end annotation

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/unity3d/ads/core/data/model/WebViewConfigurationStoreSerializer;

    invoke-direct {v1}, Lcom/unity3d/ads/core/data/model/WebViewConfigurationStoreSerializer;-><init>()V

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v0

    invoke-virtual {p2, v0}, Lr0;->plus(LHG;)LHG;

    move-result-object p2

    invoke-static {p2}, LZI;->b(LHG;)LuF;

    move-result-object v4

    new-instance v5, LZi2;

    const/4 p2, 0x0

    invoke-direct {v5, p1, p2}, LZi2;-><init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;I)V

    const/4 v6, 0x4

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, LW81;->k(LKQ1;LT41;Ljava/util/List;LSG;Lte0;I)LAK;

    move-result-object p1

    return-object p1
.end method
