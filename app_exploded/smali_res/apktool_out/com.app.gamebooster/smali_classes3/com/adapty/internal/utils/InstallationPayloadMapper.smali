.class public final Lcom/adapty/internal/utils/InstallationPayloadMapper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000bR#\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\u000c0\u000c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/internal/utils/InstallationPayloadMapper;",
        "",
        "LTi0;",
        "gson",
        "<init>",
        "(LTi0;)V",
        "",
        "json",
        "Lcom/adapty/models/AdaptyInstallationDetails$Payload;",
        "map",
        "(Ljava/lang/String;)Lcom/adapty/models/AdaptyInstallationDetails$Payload;",
        "LTi0;",
        "Ljava/lang/reflect/Type;",
        "kotlin.jvm.PlatformType",
        "dataMapType$delegate",
        "Lkotlin/Lazy;",
        "getDataMapType",
        "()Ljava/lang/reflect/Type;",
        "dataMapType",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final dataMapType$delegate:Lkotlin/Lazy;

.field private final gson:LTi0;


# direct methods
.method public constructor <init>(LTi0;)V
    .locals 1

    const-string v0, "gson"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/utils/InstallationPayloadMapper;->gson:LTi0;

    sget-object p1, Lcom/adapty/internal/utils/InstallationPayloadMapper$dataMapType$2;->INSTANCE:Lcom/adapty/internal/utils/InstallationPayloadMapper$dataMapType$2;

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/utils/InstallationPayloadMapper;->dataMapType$delegate:Lkotlin/Lazy;

    return-void
.end method

.method private final getDataMapType()Ljava/lang/reflect/Type;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/utils/InstallationPayloadMapper;->dataMapType$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Type;

    return-object v0
.end method


# virtual methods
.method public final map(Ljava/lang/String;)Lcom/adapty/models/AdaptyInstallationDetails$Payload;
    .locals 5

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/internal/utils/InstallationPayloadMapper;->gson:LTi0;

    invoke-direct {p0}, Lcom/adapty/internal/utils/InstallationPayloadMapper;->getDataMapType()Ljava/lang/reflect/Type;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    sget-object v2, Lt00;->a:Lt00;

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    sget-object v0, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v3, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    iget v4, v3, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v0, v4}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    const-string v4, "Couldn\'t parse installation payload json: "

    invoke-static {v4, v1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v3, v1, v0}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_1
    move-object v0, v2

    :goto_1
    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    move-object v2, v0

    :goto_2
    invoke-static {v2}, Lcom/adapty/internal/utils/UtilsKt;->immutableWithInterop(Ljava/util/Map;)Lcom/adapty/utils/ImmutableMap;

    move-result-object v0

    new-instance v1, Lcom/adapty/models/AdaptyInstallationDetails$Payload;

    invoke-direct {v1, p1, v0}, Lcom/adapty/models/AdaptyInstallationDetails$Payload;-><init>(Ljava/lang/String;Lcom/adapty/utils/ImmutableMap;)V

    return-object v1
.end method
