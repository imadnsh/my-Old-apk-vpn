.class public final Lcom/adapty/internal/di/Dependencies;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JI\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n\"\n\u0008\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\u0008\n\u0010\t\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0008\u0018\u00010\u0007H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJC\u0010\r\u001a\u00028\u0000\"\n\u0008\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\u0008\n\u0010\t\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0008\u0018\u00010\u0007H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eJG\u0010\u0011\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0004*\u00020\u00012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000f2\u0014\u0010\t\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0008\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J?\u0010\u0017\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00080\u0016\"\u0004\u0008\u0000\u0010\u00042\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J=\u0010\u001d\u001a\u00020\u001c2.\u0010\u001b\u001a*\u0012&\u0012$\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000f\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00080\u00160\u001a0\u0019\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ7\u0010\u001d\u001a\u00020\u001c2(\u0010\u001f\u001a$\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000f\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00080\u00160\u001a\u00a2\u0006\u0004\u0008\u001d\u0010 J\u001f\u0010\'\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0000\u00a2\u0006\u0004\u0008%\u0010&Rb\u0010*\u001aJ\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000f\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00080\u00160(j$\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000f\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00080\u0016`)8@X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-R\u0014\u0010.\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0014\u00100\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00080\u0010/R\u0014\u00101\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00081\u0010/R\u0014\u00102\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00082\u0010/R\u0014\u00103\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00083\u0010/R\u0014\u00104\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00084\u0010/R\u0014\u00105\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00085\u0010/R\u0014\u00106\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00086\u0010/R\u0014\u00107\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00087\u0010/R\u0014\u00108\u001a\u00020\u00058\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00088\u0010/R*\u00109\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006?"
    }
    d2 = {
        "Lcom/adapty/internal/di/Dependencies;",
        "",
        "<init>",
        "()V",
        "T",
        "",
        "named",
        "Lkotlin/Function0;",
        "Lcom/adapty/internal/di/DIObject;",
        "putIfAbsent",
        "Lkotlin/Lazy;",
        "inject",
        "(Ljava/lang/String;Lte0;)Lkotlin/Lazy;",
        "injectInternal",
        "(Ljava/lang/String;Lte0;)Ljava/lang/Object;",
        "LXD0;",
        "classOfT",
        "resolve",
        "(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;",
        "initializer",
        "Lcom/adapty/internal/di/DIObject$InitType;",
        "initType",
        "",
        "singleVariantDiObject",
        "(Lte0;Lcom/adapty/internal/di/DIObject$InitType;)Ljava/util/Map;",
        "",
        "Lkotlin/Pair;",
        "deps",
        "LTi2;",
        "contribute",
        "(Ljava/lang/Iterable;)V",
        "dep",
        "(Lkotlin/Pair;)V",
        "Landroid/content/Context;",
        "appContext",
        "Lcom/adapty/models/AdaptyConfig;",
        "config",
        "init$adapty_release",
        "(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V",
        "init",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "map",
        "Ljava/util/HashMap;",
        "getMap$adapty_release",
        "()Ljava/util/HashMap;",
        "BASE",
        "Ljava/lang/String;",
        "ANALYTICS",
        "RECORD_ONLY",
        "LOCAL",
        "REMOTE",
        "CROSS_PLACEMENT_INFO",
        "PRODUCT_PAL_MAPPING",
        "VALIDATE_DATA",
        "NET_CONFIG",
        "OBSERVER_MODE",
        "onInitialDepsCreated",
        "Lte0;",
        "getOnInitialDepsCreated",
        "()Lte0;",
        "setOnInitialDepsCreated",
        "(Lte0;)V",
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


# static fields
.field private static final ANALYTICS:Ljava/lang/String; = "analytics"

.field private static final BASE:Ljava/lang/String; = "base"

.field private static final CROSS_PLACEMENT_INFO:Ljava/lang/String; = "cross_placement_info"

.field public static final INSTANCE:Lcom/adapty/internal/di/Dependencies;

.field private static final LOCAL:Ljava/lang/String; = "local"

.field private static final NET_CONFIG:Ljava/lang/String; = "net_config"

.field public static final OBSERVER_MODE:Ljava/lang/String; = "observer_mode"

.field private static final PRODUCT_PAL_MAPPING:Ljava/lang/String; = "product_pal_mapping"

.field private static final RECORD_ONLY:Ljava/lang/String; = "record_only"

.field private static final REMOTE:Ljava/lang/String; = "remote"

.field private static final VALIDATE_DATA:Ljava/lang/String; = "validate_data"

.field private static final map:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "LXD0;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/di/DIObject<",
            "*>;>;>;"
        }
    .end annotation
.end field

.field private static onInitialDepsCreated:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/internal/di/Dependencies;

    invoke-direct {v0}, Lcom/adapty/internal/di/Dependencies;-><init>()V

    sput-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lcom/adapty/internal/di/Dependencies;->map:Ljava/util/HashMap;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static inject$default(Lcom/adapty/internal/di/Dependencies;Ljava/lang/String;Lte0;ILjava/lang/Object;)Lkotlin/Lazy;
    .locals 0

    sget-object p0, LOM0;->a:LOM0;

    invoke-static {}, Lbz0;->c0()V

    const/4 p0, 0x0

    throw p0
.end method

.method public static injectInternal$default(Lcom/adapty/internal/di/Dependencies;Ljava/lang/String;Lte0;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-static {}, Lbz0;->c0()V

    const/4 p0, 0x0

    throw p0
.end method

.method public static synthetic resolve$default(Lcom/adapty/internal/di/Dependencies;Ljava/lang/String;LXD0;Lte0;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p4, p4, 0x1

    if-eqz p4, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    sget-object p2, Lcom/adapty/internal/di/DIObject$InitType;->SINGLETON:Lcom/adapty/internal/di/DIObject$InitType;

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject(Lte0;Lcom/adapty/internal/di/DIObject$InitType;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final contribute(Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lkotlin/Pair<",
            "+",
            "LXD0;",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/internal/di/DIObject<",
            "*>;>;>;>;)V"
        }
    .end annotation

    const-string v0, "deps"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->map:Ljava/util/HashMap;

    invoke-static {v0, p1}, LfW0;->p0(Ljava/util/HashMap;Ljava/lang/Iterable;)V

    return-void
.end method

.method public final contribute(Lkotlin/Pair;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "+",
            "LXD0;",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/internal/di/DIObject<",
            "*>;>;>;)V"
        }
    .end annotation

    const-string v0, "dep"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->map:Ljava/util/HashMap;

    .line 3
    iget-object v1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 4
    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 5
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final synthetic getMap$adapty_release()Ljava/util/HashMap;
    .locals 1

    sget-object v0, Lcom/adapty/internal/di/Dependencies;->map:Ljava/util/HashMap;

    return-object v0
.end method

.method public final getOnInitialDepsCreated()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/internal/di/Dependencies;->onInitialDepsCreated:Lte0;

    return-object v0
.end method

.method public final init$adapty_release(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V
    .locals 71

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "appContext"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "config"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, Lcom/adapty/internal/di/Dependencies;->map:Ljava/util/HashMap;

    sget-object v4, LIF1;->a:LJF1;

    const-class v5, Landroid/content/Context;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$1;

    invoke-direct {v6, v1}, Lcom/adapty/internal/di/Dependencies$init$1;-><init>(Landroid/content/Context;)V

    const/4 v7, 0x0

    const/4 v8, 0x2

    invoke-static {v0, v6, v7, v8, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v9, Lkotlin/Pair;

    invoke-direct {v9, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, LTi0;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    new-instance v10, Lcom/adapty/internal/di/Dependencies$init$2;

    invoke-direct {v10, v2}, Lcom/adapty/internal/di/Dependencies$init$2;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    invoke-direct {v6, v10, v7, v8, v7}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v10, Lkotlin/Pair;

    const-string v11, "base"

    invoke-direct {v10, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    sget-object v12, Lcom/adapty/internal/di/Dependencies$init$3;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$3;

    invoke-direct {v6, v12, v7, v8, v7}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v12, Lkotlin/Pair;

    const-string v13, "analytics"

    invoke-direct {v12, v13, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v10, v12}, [Lkotlin/Pair;

    move-result-object v6

    invoke-static {v6}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v6

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    new-instance v12, Lcom/adapty/internal/di/Dependencies$init$4;

    invoke-direct {v12, v2}, Lcom/adapty/internal/di/Dependencies$init$4;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    invoke-direct {v6, v12, v7, v8, v7}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v12, Lkotlin/Pair;

    const-string v14, "observer_mode"

    invoke-direct {v12, v14, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v12}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v6

    new-instance v12, Lkotlin/Pair;

    invoke-direct {v12, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$5;

    invoke-direct {v6, v1}, Lcom/adapty/internal/di/Dependencies$init$5;-><init>(Landroid/content/Context;)V

    invoke-static {v0, v6, v7, v8, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    move-object v14, v12

    new-instance v12, Lkotlin/Pair;

    invoke-direct {v12, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/CloudRepository;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$6;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$6;

    invoke-static {v0, v6, v7, v8, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v15, Lkotlin/Pair;

    invoke-direct {v15, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$7;

    invoke-direct {v6, v2}, Lcom/adapty/internal/di/Dependencies$init$7;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    invoke-static {v0, v6, v7, v8, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    move-object/from16 v16, v14

    new-instance v14, Lkotlin/Pair;

    invoke-direct {v14, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/RequestBlockingManager;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$8;

    invoke-direct {v6, v2}, Lcom/adapty/internal/di/Dependencies$init$8;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    invoke-static {v0, v6, v7, v8, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    move-object/from16 v17, v15

    new-instance v15, Lkotlin/Pair;

    invoke-direct {v15, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/HttpClient;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    move-object/from16 v18, v9

    sget-object v9, Lcom/adapty/internal/di/Dependencies$init$9;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$9;

    invoke-direct {v6, v9, v7, v8, v7}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v9, Lkotlin/Pair;

    invoke-direct {v9, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    move-object/from16 v19, v10

    sget-object v10, Lcom/adapty/internal/di/Dependencies$init$10;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$10;

    invoke-direct {v6, v10, v7, v8, v7}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v13, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v9, v10}, [Lkotlin/Pair;

    move-result-object v6

    invoke-static {v6}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v6

    new-instance v9, Lkotlin/Pair;

    invoke-direct {v9, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, LaQ1;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    sget-object v10, Lcom/adapty/internal/di/Dependencies$init$11;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$11;

    invoke-direct {v6, v10, v7, v8, v7}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v10, Lkotlin/Pair;

    const-string v7, "local"

    invoke-direct {v10, v7, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    sget-object v7, Lcom/adapty/internal/di/Dependencies$init$12;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$12;

    move-object/from16 v21, v9

    const/4 v9, 0x0

    invoke-direct {v6, v7, v9, v8, v9}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v7, Lkotlin/Pair;

    const-string v8, "remote"

    invoke-direct {v7, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v10, v7}, [Lkotlin/Pair;

    move-result-object v6

    invoke-static {v6}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$13;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$13;

    const/4 v8, 0x2

    invoke-static {v0, v6, v9, v8, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    move-object/from16 v20, v7

    sget-object v7, Lcom/adapty/internal/di/Dependencies$init$14;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$14;

    invoke-direct {v6, v7, v9, v8, v9}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    move-object/from16 v22, v10

    sget-object v10, Lcom/adapty/internal/di/Dependencies$init$15;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$15;

    invoke-direct {v6, v10, v9, v8, v9}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v10, Lkotlin/Pair;

    const-string v8, "record_only"

    invoke-direct {v10, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v10}, [Lkotlin/Pair;

    move-result-object v6

    invoke-static {v6}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/NetworkConnectionCreator;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$16;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$16;

    const/4 v8, 0x2

    invoke-static {v0, v6, v9, v8, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/NetConfigManager;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$17;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$17;

    invoke-static {v0, v6, v9, v8, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/HttpResponseManager;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    move-object/from16 v24, v7

    sget-object v7, Lcom/adapty/internal/di/Dependencies$init$18;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$18;

    move-object/from16 v25, v8

    const/4 v8, 0x2

    invoke-direct {v6, v7, v9, v8, v9}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    sget-object v11, Lcom/adapty/internal/di/Dependencies$init$19;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$19;

    invoke-direct {v6, v11, v9, v8, v9}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v13, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v11}, [Lkotlin/Pair;

    move-result-object v6

    invoke-static {v6}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/ResponseBodyConverter;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$20;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$20;

    invoke-static {v0, v6, v9, v8, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cache/ResponseCacheKeyProvider;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$21;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$21;

    invoke-static {v0, v6, v9, v8, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v13, Lkotlin/Pair;

    invoke-direct {v13, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/PayloadProvider;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$22;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$22;

    invoke-static {v0, v6, v9, v8, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$23;

    invoke-direct {v6, v2}, Lcom/adapty/internal/di/Dependencies$init$23;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    move-object/from16 v26, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$24;

    invoke-direct {v6, v2}, Lcom/adapty/internal/di/Dependencies$init$24;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    move-object/from16 v27, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/InstallationMetaCreator;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$25;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$25;

    move-object/from16 v28, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/MetaInfoRetriever;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$26;

    invoke-direct {v6, v1}, Lcom/adapty/internal/di/Dependencies$init$26;-><init>(Landroid/content/Context;)V

    move-object/from16 v29, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/CrossplatformMetaRetriever;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$27;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$27;

    move-object/from16 v30, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/AdaptyUiAccessor;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$28;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$28;

    move-object/from16 v31, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$29;

    invoke-direct {v6, v2, v1}, Lcom/adapty/internal/di/Dependencies$init$29;-><init>(Lcom/adapty/models/AdaptyConfig;Landroid/content/Context;)V

    move-object/from16 v32, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$30;

    invoke-direct {v6, v1}, Lcom/adapty/internal/di/Dependencies$init$30;-><init>(Landroid/content/Context;)V

    move-object/from16 v33, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$31;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$31;

    move-object/from16 v34, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/UserAgentRetriever;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$32;

    invoke-direct {v6, v1}, Lcom/adapty/internal/di/Dependencies$init$32;-><init>(Landroid/content/Context;)V

    move-object/from16 v35, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/IPv4Retriever;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$33;

    invoke-direct {v6, v2}, Lcom/adapty/internal/di/Dependencies$init$33;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    move-object/from16 v36, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/FallbackPaywallRetriever;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$34;

    invoke-direct {v6, v1}, Lcom/adapty/internal/di/Dependencies$init$34;-><init>(Landroid/content/Context;)V

    move-object/from16 v37, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/CustomAttributeValidator;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$35;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$35;

    move-object/from16 v38, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/VariationPicker;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$36;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$36;

    move-object/from16 v39, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/AttributionHelper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$37;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$37;

    move-object/from16 v40, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/PriceFormatter;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$38;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$38;

    move-object/from16 v41, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/HashingHelper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$39;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$39;

    move-object/from16 v42, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/ProfileStateChangeChecker;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$40;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$40;

    move-object/from16 v43, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/RemoteConfigMapper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$41;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$41;

    move-object/from16 v44, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/PlacementMapper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$42;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$42;

    move-object/from16 v45, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/FlowMapper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$43;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$43;

    move-object/from16 v46, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/ProductMapper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$44;

    invoke-direct {v6, v1}, Lcom/adapty/internal/di/Dependencies$init$44;-><init>(Landroid/content/Context;)V

    move-object/from16 v47, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/OnboardingMapper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$45;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$45;

    move-object/from16 v48, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/ReplacementModeMapper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$46;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$46;

    move-object/from16 v49, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$47;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$47;

    move-object/from16 v50, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/InstallationPayloadMapper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$48;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$48;

    move-object/from16 v51, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/ProfileMapper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$49;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$49;

    move-object/from16 v52, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/StoreManager;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$50;

    invoke-direct {v6, v1, v2}, Lcom/adapty/internal/di/Dependencies$init$50;-><init>(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V

    move-object/from16 v53, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/ReferrerManager;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$51;

    invoke-direct {v6, v1}, Lcom/adapty/internal/di/Dependencies$init$51;-><init>(Landroid/content/Context;)V

    move-object/from16 v54, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$52;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$52;

    move-object/from16 v55, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/LifecycleManager;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$53;

    invoke-direct {v6, v1}, Lcom/adapty/internal/di/Dependencies$init$53;-><init>(Landroid/content/Context;)V

    move-object/from16 v56, v7

    const/4 v7, 0x2

    invoke-static {v0, v6, v9, v7, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    move-object/from16 v57, v7

    sget-object v7, Lcom/adapty/internal/di/Dependencies$init$54;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$54;

    move-object/from16 v58, v8

    const/4 v8, 0x2

    invoke-direct {v6, v7, v9, v8, v9}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v7, Lkotlin/Pair;

    const-string v8, "cross_placement_info"

    invoke-direct {v7, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    sget-object v8, Lcom/adapty/internal/di/Dependencies$init$55;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$55;

    move-object/from16 v59, v10

    const/4 v10, 0x2

    invoke-direct {v6, v8, v9, v10, v9}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v8, Lkotlin/Pair;

    const-string v9, "product_pal_mapping"

    invoke-direct {v8, v9, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    sget-object v9, Lcom/adapty/internal/di/Dependencies$init$56;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$56;

    move-object/from16 v60, v11

    const/4 v11, 0x0

    invoke-direct {v6, v9, v11, v10, v11}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v9, Lkotlin/Pair;

    const-string v10, "validate_data"

    invoke-direct {v9, v10, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lcom/adapty/internal/di/DIObject;

    sget-object v10, Lcom/adapty/internal/di/Dependencies$init$57;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$57;

    move-object/from16 v61, v12

    const/4 v12, 0x2

    invoke-direct {v6, v10, v11, v12, v11}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v10, Lkotlin/Pair;

    const-string v11, "net_config"

    invoke-direct {v10, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v8, v9, v10}, [Lkotlin/Pair;

    move-result-object v6

    invoke-static {v6}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/domain/BasePlacementFetcher;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$58;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$58;

    const/4 v9, 0x0

    invoke-static {v0, v6, v9, v12, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/domain/PaywallInteractor;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$59;

    invoke-direct {v6, v2}, Lcom/adapty/internal/di/Dependencies$init$59;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    invoke-static {v0, v6, v9, v12, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/domain/OnboardingInteractor;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$60;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$60;

    invoke-static {v0, v6, v9, v12, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/domain/FlowInteractor;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$61;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$61;

    invoke-static {v0, v6, v9, v12, v9}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v9, Lkotlin/Pair;

    invoke-direct {v9, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/OfflineProfileManager;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$62;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$62;

    move-object/from16 v62, v7

    const/4 v7, 0x0

    invoke-static {v0, v6, v7, v12, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/domain/ProfileInteractor;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$63;

    invoke-direct {v6, v2}, Lcom/adapty/internal/di/Dependencies$init$63;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    move-object/from16 v63, v7

    const/4 v7, 0x0

    invoke-static {v0, v6, v7, v12, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$64;

    invoke-direct {v6, v2}, Lcom/adapty/internal/di/Dependencies$init$64;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    move-object/from16 v64, v7

    const/4 v7, 0x0

    invoke-static {v0, v6, v7, v12, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/domain/AuthInteractor;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$65;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$65;

    move-object/from16 v65, v7

    const/4 v7, 0x0

    invoke-static {v0, v6, v7, v12, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/domain/UserAcquisitionInteractor;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$66;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$66;

    move-object/from16 v66, v7

    const/4 v7, 0x0

    invoke-static {v0, v6, v7, v12, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/data/cloud/BrowserLauncher;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$67;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$67;

    move-object/from16 v67, v7

    const/4 v7, 0x0

    invoke-static {v0, v6, v7, v12, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/WebPaywallUrlCreator;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/internal/di/Dependencies$init$68;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$68;

    move-object/from16 v68, v7

    const/4 v7, 0x0

    invoke-static {v0, v6, v7, v12, v7}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/AdaptyInternal;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/internal/di/Dependencies$init$69;

    invoke-direct {v6, v2}, Lcom/adapty/internal/di/Dependencies$init$69;-><init>(Lcom/adapty/models/AdaptyConfig;)V

    const/4 v2, 0x0

    invoke-static {v0, v6, v2, v12, v2}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/internal/utils/ConnectivityHelper;

    invoke-virtual {v4, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    new-instance v5, Lcom/adapty/internal/di/Dependencies$init$70;

    invoke-direct {v5, v1}, Lcom/adapty/internal/di/Dependencies$init$70;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    invoke-static {v0, v5, v1, v12, v1}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v1

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v12, v59

    move-object/from16 v59, v10

    move-object/from16 v10, v19

    move-object/from16 v19, v24

    move-object/from16 v24, v13

    move-object/from16 v13, v17

    move-object/from16 v17, v20

    move-object/from16 v20, v12

    move-object/from16 v69, v2

    move-object/from16 v70, v5

    move-object/from16 v23, v60

    move-object/from16 v12, v61

    move-object/from16 v61, v9

    move-object/from16 v60, v11

    move-object/from16 v11, v16

    move-object/from16 v9, v18

    move-object/from16 v16, v21

    move-object/from16 v18, v22

    move-object/from16 v21, v25

    move-object/from16 v22, v26

    move-object/from16 v26, v27

    move-object/from16 v27, v28

    move-object/from16 v28, v29

    move-object/from16 v29, v30

    move-object/from16 v30, v31

    move-object/from16 v31, v32

    move-object/from16 v32, v33

    move-object/from16 v33, v34

    move-object/from16 v34, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v37

    move-object/from16 v37, v38

    move-object/from16 v38, v39

    move-object/from16 v39, v40

    move-object/from16 v40, v41

    move-object/from16 v41, v42

    move-object/from16 v42, v43

    move-object/from16 v43, v44

    move-object/from16 v44, v45

    move-object/from16 v45, v46

    move-object/from16 v46, v47

    move-object/from16 v47, v48

    move-object/from16 v48, v49

    move-object/from16 v49, v50

    move-object/from16 v50, v51

    move-object/from16 v51, v52

    move-object/from16 v52, v53

    move-object/from16 v53, v54

    move-object/from16 v54, v55

    move-object/from16 v55, v56

    move-object/from16 v56, v57

    move-object/from16 v25, v58

    move-object/from16 v57, v62

    move-object/from16 v62, v63

    move-object/from16 v63, v64

    move-object/from16 v64, v65

    move-object/from16 v65, v66

    move-object/from16 v66, v67

    move-object/from16 v67, v68

    move-object/from16 v68, v7

    move-object/from16 v58, v8

    filled-new-array/range {v9 .. v70}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v3, v1}, LfW0;->p0(Ljava/util/HashMap;Ljava/lang/Iterable;)V

    sget-object v1, Lcom/adapty/internal/di/Dependencies;->onInitialDepsCreated:Lte0;

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final inject(Ljava/lang/String;Lte0;)Lkotlin/Lazy;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lte0;",
            ")",
            "Lkotlin/Lazy;"
        }
    .end annotation

    sget-object p1, LOM0;->a:LOM0;

    invoke-static {}, Lbz0;->c0()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final injectInternal(Ljava/lang/String;Lte0;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lte0;",
            ")TT;"
        }
    .end annotation

    invoke-static {}, Lbz0;->c0()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "LXD0;",
            "Lte0;",
            ")TT;"
        }
    .end annotation

    const-string v0, "classOfT"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p3, :cond_0

    sget-object p3, Lcom/adapty/internal/di/Dependencies;->map:Ljava/util/HashMap;

    invoke-virtual {p3, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p2, Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.adapty.internal.di.DIObject<T of com.adapty.internal.di.Dependencies.resolve>"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/internal/di/DIObject;

    invoke-virtual {p1}, Lcom/adapty/internal/di/DIObject;->provide$adapty_release()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->map:Ljava/util/HashMap;

    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_1

    invoke-interface {p3}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/adapty/internal/di/DIObject;

    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p1, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v1}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/adapty/internal/di/Dependencies;->contribute(Lkotlin/Pair;)V

    invoke-virtual {p3}, Lcom/adapty/internal/di/DIObject;->provide$adapty_release()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Lcom/adapty/internal/di/DIObject;

    if-eqz v2, :cond_2

    check-cast v1, Lcom/adapty/internal/di/DIObject;

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_3

    invoke-interface {p3}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/adapty/internal/di/DIObject;

    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    invoke-static {v0}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-interface {v0, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lkotlin/Pair;

    invoke-direct {p1, p2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, p1}, Lcom/adapty/internal/di/Dependencies;->contribute(Lkotlin/Pair;)V

    invoke-virtual {p3}, Lcom/adapty/internal/di/DIObject;->provide$adapty_release()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-virtual {v1}, Lcom/adapty/internal/di/DIObject;->provide$adapty_release()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final setOnInitialDepsCreated(Lte0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    sput-object p1, Lcom/adapty/internal/di/Dependencies;->onInitialDepsCreated:Lte0;

    return-void
.end method

.method public final singleVariantDiObject(Lte0;Lcom/adapty/internal/di/DIObject$InitType;)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lte0;",
            "Lcom/adapty/internal/di/DIObject$InitType;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/di/DIObject<",
            "TT;>;>;"
        }
    .end annotation

    const-string v0, "initializer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initType"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/di/DIObject;

    invoke-direct {v0, p1, p2}, Lcom/adapty/internal/di/DIObject;-><init>(Lte0;Lcom/adapty/internal/di/DIObject$InitType;)V

    new-instance p1, Lkotlin/Pair;

    const/4 p2, 0x0

    invoke-direct {p1, p2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p1}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method
