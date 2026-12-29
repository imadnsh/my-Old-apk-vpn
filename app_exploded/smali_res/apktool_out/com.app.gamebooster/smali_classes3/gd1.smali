.class public final Lgd1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/util/Iterator;

.field public g:LiS0;

.field public h:I

.field public final synthetic i:Ljava/util/List;

.field public final synthetic j:Lhn0;

.field public final synthetic k:Ldd1;


# direct methods
.method public constructor <init>(Ljava/util/List;Lhn0;Ldd1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LiS0;",
            ">;",
            "Lhn0;",
            "Ldd1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lgd1;->i:Ljava/util/List;

    iput-object p2, p0, Lgd1;->j:Lhn0;

    iput-object p3, p0, Lgd1;->k:Ldd1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, Lgd1;

    iget-object v0, p0, Lgd1;->j:Lhn0;

    iget-object v1, p0, Lgd1;->k:Ldd1;

    iget-object v2, p0, Lgd1;->i:Ljava/util/List;

    invoke-direct {p1, v2, v0, v1, p2}, Lgd1;-><init>(Ljava/util/List;Lhn0;Ldd1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lgd1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lgd1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lgd1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lgd1;->h:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lgd1;->g:LiS0;

    iget-object v3, p0, Lgd1;->f:Ljava/util/Iterator;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lgd1;->i:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v3, p1

    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, LiS0;

    :try_start_1
    iget-object p1, p0, Lgd1;->j:Lhn0;

    iput-object v3, p0, Lgd1;->f:Ljava/util/Iterator;

    iput-object v1, p0, Lgd1;->g:LiS0;

    iput v2, p0, Lgd1;->h:I

    invoke-interface {p1, v1, p0}, Lhn0;->a(LiS0;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_2

    return-object v0

    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "failed to emit "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, LiS0;->b:Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    sget v1, Ldd1;->j:I

    iget-object v1, p0, Lgd1;->k:Ldd1;

    invoke-virtual {v1, p1}, Ldd1;->d(Ljava/lang/String;)V

    goto :goto_0

    :goto_2
    throw p1

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
