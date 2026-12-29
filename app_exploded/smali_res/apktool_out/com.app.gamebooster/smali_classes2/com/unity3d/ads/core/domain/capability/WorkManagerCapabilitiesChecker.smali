.class public final Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0008\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0016\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000cH\u0096\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;",
        "Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;",
        "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
        "contextProvider",
        "Lkotlin/Function1;",
        "",
        "",
        "isClassPresent",
        "<init>",
        "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lkotlin/jvm/functions/Function1;)V",
        "isStartupProviderRegistered",
        "()Z",
        "",
        "Lcw0;",
        "invoke",
        "()Ljava/util/List;",
        "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
        "Lkotlin/jvm/functions/Function1;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker$Companion;

.field private static final NO_MATCH_FLAGS:I = 0x0

.field public static final STARTUP_PROVIDER_CLASS:Ljava/lang/String; = "androidx.startup.InitializationProvider"

.field public static final WORK_DATABASE_IMPL:Ljava/lang/String; = "androidx.work.impl.WorkDatabase_Impl"

.field public static final WORK_MANAGER:Ljava/lang/String; = "androidx.work.WorkManager"


# instance fields
.field private final contextProvider:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

.field private final isClassPresent:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;->Companion:Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "contextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isClassPresent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;->contextProvider:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    .line 3
    iput-object p2, p0, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;->isClassPresent:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    sget-object p2, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker$1;->INSTANCE:Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker$1;

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;-><init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private final isStartupProviderRegistered()Z
    .locals 5

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;->contextProvider:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    invoke-virtual {v0}, Lcom/unity3d/services/core/properties/ApplicationContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    new-instance v3, Landroid/content/ComponentName;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const-string v4, "androidx.startup.InitializationProvider"

    invoke-direct {v3, v0, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2, v3, v1}, Landroid/content/pm/PackageManager;->getProviderInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ProviderInfo;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    instance-of v0, v0, LiI1;

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method


# virtual methods
.method public invoke()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcw0;",
            ">;"
        }
    .end annotation

    invoke-static {}, LUv2;->x()LXO0;

    move-result-object v0

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;->isClassPresent:Lkotlin/jvm/functions/Function1;

    const-string v2, "androidx.work.WorkManager"

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lcw0;->c:Lcw0;

    invoke-virtual {v0, v1}, LXO0;->add(Ljava/lang/Object;)Z

    :cond_0
    iget-object v1, p0, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;->isClassPresent:Lkotlin/jvm/functions/Function1;

    const-string v2, "androidx.work.impl.WorkDatabase_Impl"

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lcw0;->d:Lcw0;

    invoke-virtual {v0, v1}, LXO0;->add(Ljava/lang/Object;)Z

    :cond_1
    invoke-direct {p0}, Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;->isStartupProviderRegistered()Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Lcw0;->e:Lcw0;

    invoke-virtual {v0, v1}, LXO0;->add(Ljava/lang/Object;)Z

    :cond_2
    invoke-static {v0}, LUv2;->n(LXO0;)LXO0;

    move-result-object v0

    return-object v0
.end method
