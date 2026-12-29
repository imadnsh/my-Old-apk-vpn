.class final Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyUI;->contributeDepsOnAdaptyReady(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "Lcom/adapty/ui/internal/cache/MediaFetchService;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$3;

    invoke-direct {v0}, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$3;-><init>()V

    sput-object v0, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$3;->INSTANCE:Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$3;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/ui/internal/cache/MediaFetchService;
    .locals 8

    .line 2
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 3
    sget-object v1, LIF1;->a:LJF1;

    const-class v2, Lcom/adapty/ui/internal/cache/CacheFileManager;

    invoke-virtual {v1, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    const/4 v3, 0x0

    .line 4
    invoke-virtual {v0, v3, v2, v3}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    .line 5
    check-cast v2, Lcom/adapty/ui/internal/cache/CacheFileManager;

    .line 6
    new-instance v4, Lcom/adapty/ui/internal/cache/MediaDownloader;

    invoke-direct {v4}, Lcom/adapty/ui/internal/cache/MediaDownloader;-><init>()V

    .line 7
    new-instance v5, Lcom/adapty/ui/internal/cache/MediaSaver;

    invoke-direct {v5, v2}, Lcom/adapty/ui/internal/cache/MediaSaver;-><init>(Lcom/adapty/ui/internal/cache/CacheFileManager;)V

    .line 8
    new-instance v6, Lcom/adapty/ui/internal/cache/SingleMediaHandlerFactory;

    .line 9
    const-class v7, Lcom/adapty/ui/internal/cache/CacheCleanupService;

    .line 10
    invoke-virtual {v1, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    .line 11
    invoke-virtual {v0, v3, v1, v3}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/cache/CacheCleanupService;

    .line 12
    invoke-direct {v6, v4, v5, v2, v0}, Lcom/adapty/ui/internal/cache/SingleMediaHandlerFactory;-><init>(Lcom/adapty/ui/internal/cache/MediaDownloader;Lcom/adapty/ui/internal/cache/MediaSaver;Lcom/adapty/ui/internal/cache/CacheFileManager;Lcom/adapty/ui/internal/cache/CacheCleanupService;)V

    .line 13
    new-instance v0, Lcom/adapty/ui/internal/cache/MediaFetchService;

    invoke-direct {v0, v6}, Lcom/adapty/ui/internal/cache/MediaFetchService;-><init>(Lcom/adapty/ui/internal/cache/SingleMediaHandlerFactory;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$3;->invoke()Lcom/adapty/ui/internal/cache/MediaFetchService;

    move-result-object v0

    return-object v0
.end method
