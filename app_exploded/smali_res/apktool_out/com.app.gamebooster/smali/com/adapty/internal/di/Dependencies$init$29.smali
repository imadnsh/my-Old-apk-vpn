.class final Lcom/adapty/internal/di/Dependencies$init$29;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/di/Dependencies;->init$adapty_release(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V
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
        "Lcom/adapty/internal/utils/AdIdRetriever;",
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


# instance fields
.field final synthetic $appContext:Landroid/content/Context;

.field final synthetic $config:Lcom/adapty/models/AdaptyConfig;


# direct methods
.method public constructor <init>(Lcom/adapty/models/AdaptyConfig;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/di/Dependencies$init$29;->$config:Lcom/adapty/models/AdaptyConfig;

    iput-object p2, p0, Lcom/adapty/internal/di/Dependencies$init$29;->$appContext:Landroid/content/Context;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/utils/AdIdRetriever;
    .locals 6

    .line 2
    new-instance v0, Lcom/adapty/internal/utils/AdIdRetriever;

    iget-object v1, p0, Lcom/adapty/internal/di/Dependencies$init$29;->$config:Lcom/adapty/models/AdaptyConfig;

    invoke-virtual {v1}, Lcom/adapty/models/AdaptyConfig;->getAdIdCollectionDisabled$adapty_release()Z

    move-result v1

    iget-object v2, p0, Lcom/adapty/internal/di/Dependencies$init$29;->$appContext:Landroid/content/Context;

    sget-object v3, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 3
    const-class v4, Lcom/adapty/internal/data/cache/CacheRepository;

    .line 4
    sget-object v5, LIF1;->a:LJF1;

    invoke-virtual {v5, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    const/4 v5, 0x0

    .line 5
    invoke-virtual {v3, v5, v4, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/data/cache/CacheRepository;

    .line 6
    invoke-direct {v0, v1, v2, v3}, Lcom/adapty/internal/utils/AdIdRetriever;-><init>(ZLandroid/content/Context;Lcom/adapty/internal/data/cache/CacheRepository;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$29;->invoke()Lcom/adapty/internal/utils/AdIdRetriever;

    move-result-object v0

    return-object v0
.end method
