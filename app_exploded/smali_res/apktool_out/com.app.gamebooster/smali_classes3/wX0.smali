.class public final LwX0;
.super LxX0;
.source "SourceFile"


# instance fields
.field public final a:LAX0;


# direct methods
.method public constructor <init>(LAX0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LwX0;->a:LAX0;

    return-void
.end method


# virtual methods
.method public b()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/ListenableFuture;"
        }
    .end annotation

    sget-object v0, LJU;->a:LAP;

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    new-instance v1, LtX0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LtX0;-><init>(LwX0;LyF;)V

    invoke-static {v0, v1}, Lth0;->c(LSG;Lkotlin/jvm/functions/Function2;)LvQ;

    move-result-object v0

    invoke-static {v0}, Lgw2;->h(LvQ;)Lyt;

    move-result-object v0

    return-object v0
.end method

.method public c(Landroid/net/Uri;Landroid/view/InputEvent;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Landroid/view/InputEvent;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture;"
        }
    .end annotation

    const-string v0, "attributionSource"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LJU;->a:LAP;

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    new-instance v1, LuX0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p2, v2}, LuX0;-><init>(LwX0;Landroid/net/Uri;Landroid/view/InputEvent;LyF;)V

    invoke-static {v0, v1}, Lth0;->c(LSG;Lkotlin/jvm/functions/Function2;)LvQ;

    move-result-object p1

    invoke-static {p1}, Lgw2;->h(LvQ;)Lyt;

    move-result-object p1

    return-object p1
.end method

.method public d(Landroid/net/Uri;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture;"
        }
    .end annotation

    const-string v0, "trigger"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LJU;->a:LAP;

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    new-instance v1, LvX0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, LvX0;-><init>(LwX0;Landroid/net/Uri;LyF;)V

    invoke-static {v0, v1}, Lth0;->c(LSG;Lkotlin/jvm/functions/Function2;)LvQ;

    move-result-object p1

    invoke-static {p1}, Lgw2;->h(LvQ;)Lyt;

    move-result-object p1

    return-object p1
.end method

.method public e(LYQ;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYQ;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture;"
        }
    .end annotation

    const-string v0, "deletionRequest"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public f(LMX1;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LMX1;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture;"
        }
    .end annotation

    const-string v0, "request"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public g(LAr2;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAr2;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture;"
        }
    .end annotation

    const-string v0, "request"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public h(LBr2;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LBr2;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture;"
        }
    .end annotation

    const-string v0, "request"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method
