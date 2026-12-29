.class public final Lcom/adapty/internal/utils/AppSetIdRetriever;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\nR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adapty/internal/utils/AppSetIdRetriever;",
        "",
        "Landroid/content/Context;",
        "appContext",
        "<init>",
        "(Landroid/content/Context;)V",
        "Ly90;",
        "",
        "getAppSetIdIfAvailable",
        "()Ly90;",
        "Landroid/content/Context;",
        "LaQ1;",
        "semaphore",
        "LaQ1;",
        "cachedAppSetId",
        "Ljava/lang/String;",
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
.field private final appContext:Landroid/content/Context;

.field private volatile cachedAppSetId:Ljava/lang/String;

.field private final semaphore:LaQ1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever;->appContext:Landroid/content/Context;

    sget p1, LfQ1;->a:I

    new-instance p1, LeQ1;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, LdQ1;-><init>(I)V

    iput-object p1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever;->semaphore:LaQ1;

    new-instance p1, Lcom/adapty/internal/utils/AppSetIdRetriever$1;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Lcom/adapty/internal/utils/AppSetIdRetriever$1;-><init>(Lcom/adapty/internal/utils/AppSetIdRetriever;LyF;)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method

.method public static final synthetic access$getAppContext$p(Lcom/adapty/internal/utils/AppSetIdRetriever;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/AppSetIdRetriever;->appContext:Landroid/content/Context;

    return-object p0
.end method

.method public static final synthetic access$getCachedAppSetId$p(Lcom/adapty/internal/utils/AppSetIdRetriever;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/AppSetIdRetriever;->cachedAppSetId:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getSemaphore$p(Lcom/adapty/internal/utils/AppSetIdRetriever;)LaQ1;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/AppSetIdRetriever;->semaphore:LaQ1;

    return-object p0
.end method

.method public static final synthetic access$setCachedAppSetId$p(Lcom/adapty/internal/utils/AppSetIdRetriever;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever;->cachedAppSetId:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final getAppSetIdIfAvailable()Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;-><init>(Lcom/adapty/internal/utils/AppSetIdRetriever;LyF;)V

    new-instance v1, LfK;

    invoke-direct {v1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object v1
.end method
