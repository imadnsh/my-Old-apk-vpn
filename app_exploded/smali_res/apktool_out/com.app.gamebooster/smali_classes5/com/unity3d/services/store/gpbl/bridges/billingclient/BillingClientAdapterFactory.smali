.class public final Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapterFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapterFactory;",
        "",
        "logger",
        "Lcom/unity3d/ads/core/log/Logger;",
        "billingLibraryVersionReader",
        "Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;",
        "<init>",
        "(Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;)V",
        "createBillingClientAdapter",
        "Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapter;",
        "applicationContextProvider",
        "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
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


# instance fields
.field private final billingLibraryVersionReader:Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;

.field private final logger:Lcom/unity3d/ads/core/log/Logger;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;)V
    .locals 1

    const-string v0, "logger"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "billingLibraryVersionReader"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapterFactory;->logger:Lcom/unity3d/ads/core/log/Logger;

    .line 3
    iput-object p2, p0, Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapterFactory;->billingLibraryVersionReader:Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    new-instance p2, Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;

    const/4 p3, 0x1

    const/4 p4, 0x0

    invoke-direct {p2, p4, p3, p4}, Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;-><init>(Ljava/lang/ClassLoader;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapterFactory;-><init>(Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;)V

    return-void
.end method


# virtual methods
.method public final createBillingClientAdapter(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapter;
    .locals 3

    const-string v0, "applicationContextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/unity3d/services/core/properties/ApplicationContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapterFactory;->logger:Lcom/unity3d/ads/core/log/Logger;

    const-string v1, "BillingClientAdapterFactory: ApplicationContext not initialized"

    const/4 v2, 0x2

    invoke-static {p1, v1, v0, v2, v0}, Lcom/unity3d/ads/core/log/Logger$DefaultImpls;->error$default(Lcom/unity3d/ads/core/log/Logger;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    return-object v0

    :cond_0
    :try_start_0
    new-instance v1, Lcom/unity3d/services/store/gpbl/bridges/billingclient/v8/QueryProductDetailsResultsBridge;

    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-direct {v1, v2}, Lcom/unity3d/services/store/gpbl/bridges/billingclient/v8/QueryProductDetailsResultsBridge;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lcom/unity3d/services/core/reflection/GenericBridge;->exists()Z

    move-result v1

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    sget-object v1, Lcom/unity3d/services/store/gpbl/bridges/billingclient/v8/BillingClientBridge;->Companion:Lcom/unity3d/services/store/gpbl/bridges/billingclient/v8/BillingClientBridge$Companion;

    invoke-virtual {v1, p1}, Lcom/unity3d/services/store/gpbl/bridges/billingclient/v8/BillingClientBridge$Companion;->newBuilder(Landroid/content/Context;)Lcom/unity3d/services/store/gpbl/bridges/billingclient/v8/BillingClientBuilderBridge;

    move-result-object p1

    new-instance v1, Lcom/unity3d/services/store/gpbl/bridges/billingclient/v8/BillingClientAdapter;

    iget-object v2, p0, Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapterFactory;->billingLibraryVersionReader:Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;

    invoke-virtual {v2}, Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;->read()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Lcom/unity3d/services/store/gpbl/bridges/billingclient/v8/BillingClientAdapter;-><init>(Lcom/unity3d/services/store/gpbl/bridges/billingclient/v8/BillingClientBuilderBridge;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_0
    instance-of p1, v1, LiI1;

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    move-object v0, v1

    :goto_1
    check-cast v0, Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapter;

    return-object v0
.end method
