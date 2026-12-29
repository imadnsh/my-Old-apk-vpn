.class public final Lan;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lbn;

.field public final synthetic h:LZm;


# direct methods
.method public constructor <init>(Lbn;LZm;LyF;)V
    .locals 0

    iput-object p1, p0, Lan;->g:Lbn;

    iput-object p2, p0, Lan;->h:LZm;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, Lan;

    iget-object v1, p0, Lan;->g:Lbn;

    iget-object v2, p0, Lan;->h:LZm;

    invoke-direct {v0, v1, v2, p1}, Lan;-><init>(Lbn;LZm;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lan;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lan;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lan;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lan;->h:LZm;

    iget-object v1, p0, Lan;->g:Lbn;

    iget-object v1, v1, Lbn;->c:LOl1;

    sget-object v2, LTG;->a:LTG;

    iget v3, p0, Lan;->f:I

    const/4 v4, 0x0

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x1

    if-eqz v3, :cond_1

    if-ne v3, v6, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    invoke-virtual {v1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    iput v6, p0, Lan;->f:I

    iget-object p1, v0, LZm;->b:Ljr;

    invoke-virtual {p1, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v2, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v5

    :goto_0
    if-ne p1, v2, :cond_3

    return-object v2

    :cond_3
    :goto_1
    invoke-virtual {v1, v4}, LOl1;->setValue(Ljava/lang/Object;)V

    return-object v5

    :goto_2
    invoke-virtual {v1, v4}, LOl1;->setValue(Ljava/lang/Object;)V

    throw p1
.end method
