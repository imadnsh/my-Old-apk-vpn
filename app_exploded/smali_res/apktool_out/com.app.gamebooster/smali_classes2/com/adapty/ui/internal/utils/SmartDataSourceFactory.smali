.class public final Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMJ;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;",
        "LMJ;",
        "Landroid/content/Context;",
        "context",
        "LDs;",
        "cache",
        "<init>",
        "(Landroid/content/Context;LDs;)V",
        "LOJ;",
        "createDataSource",
        "()LOJ;",
        "Landroid/content/Context;",
        "LyO;",
        "httpFactory",
        "LyO;",
        "LGs;",
        "cacheFactory",
        "LGs;",
        "adapty-ui-video_release"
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
.field private final cacheFactory:LGs;

.field private final context:Landroid/content/Context;

.field private final httpFactory:LyO;


# direct methods
.method public constructor <init>(Landroid/content/Context;LDs;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cache"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->context:Landroid/content/Context;

    new-instance p1, LyO;

    invoke-direct {p1}, LyO;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p1, LyO;->d:Z

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->httpFactory:LyO;

    new-instance v0, LGs;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LS60;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LGs;->b:LS60;

    iput-object p2, v0, LGs;->a:LDs;

    iput-object p1, v0, LGs;->c:LyO;

    const/4 p1, 0x2

    iput p1, v0, LGs;->d:I

    iput-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->cacheFactory:LGs;

    return-void
.end method

.method public static final synthetic access$getCacheFactory$p(Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;)LGs;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->cacheFactory:LGs;

    return-object p0
.end method

.method public static final synthetic access$getContext$p(Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->context:Landroid/content/Context;

    return-object p0
.end method


# virtual methods
.method public createDataSource()LOJ;
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;-><init>(Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;)V

    return-object v0
.end method
