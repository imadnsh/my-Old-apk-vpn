.class final Lcom/adapty/internal/di/Dependencies$init$43;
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
        "Lcom/adapty/internal/utils/FlowMapper;",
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
.field public static final INSTANCE:Lcom/adapty/internal/di/Dependencies$init$43;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/internal/di/Dependencies$init$43;

    invoke-direct {v0}, Lcom/adapty/internal/di/Dependencies$init$43;-><init>()V

    sput-object v0, Lcom/adapty/internal/di/Dependencies$init$43;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$43;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/utils/FlowMapper;
    .locals 7

    .line 2
    new-instance v0, Lcom/adapty/internal/utils/FlowMapper;

    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 3
    sget-object v2, LIF1;->a:LJF1;

    const-class v3, Lcom/adapty/internal/utils/PlacementMapper;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    const/4 v4, 0x0

    .line 4
    invoke-virtual {v1, v4, v3, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/utils/PlacementMapper;

    const-class v5, Lcom/adapty/internal/utils/RemoteConfigMapper;

    .line 5
    invoke-virtual {v2, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    .line 6
    invoke-virtual {v1, v4, v5, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/internal/utils/RemoteConfigMapper;

    const-class v6, Lcom/adapty/internal/utils/ProductMapper;

    .line 7
    invoke-virtual {v2, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    .line 8
    invoke-virtual {v1, v4, v2, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/utils/ProductMapper;

    .line 9
    invoke-direct {v0, v3, v5, v1}, Lcom/adapty/internal/utils/FlowMapper;-><init>(Lcom/adapty/internal/utils/PlacementMapper;Lcom/adapty/internal/utils/RemoteConfigMapper;Lcom/adapty/internal/utils/ProductMapper;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$43;->invoke()Lcom/adapty/internal/utils/FlowMapper;

    move-result-object v0

    return-object v0
.end method
