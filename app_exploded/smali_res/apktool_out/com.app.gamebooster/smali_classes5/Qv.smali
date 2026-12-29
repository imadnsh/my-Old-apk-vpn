.class public final LQv;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LhQ1;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LhQ1;Ljava/lang/Object;LyF;)V
    .locals 0

    iput-object p1, p0, LQv;->h:LhQ1;

    iput-object p2, p0, LQv;->i:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LQv;

    iget-object v1, p0, LQv;->h:LhQ1;

    iget-object v2, p0, LQv;->i:Ljava/lang/Object;

    invoke-direct {v0, v1, v2, p2}, LQv;-><init>(LhQ1;Ljava/lang/Object;LyF;)V

    iput-object p1, v0, LQv;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LQv;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LQv;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LQv;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LQv;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LQv;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object p1, p0, LQv;->h:LhQ1;

    iget-object v1, p0, LQv;->i:Ljava/lang/Object;

    :try_start_1
    iput v3, p0, LQv;->f:I

    invoke-interface {p1, p0, v1}, LhQ1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    move-object p1, v2

    goto :goto_2

    :goto_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_2
    instance-of v0, p1, LiI1;

    if-nez v0, :cond_3

    goto :goto_3

    :cond_3
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    new-instance v2, LLv;

    invoke-direct {v2, p1}, LLv;-><init>(Ljava/lang/Throwable;)V

    :goto_3
    new-instance p1, LNv;

    invoke-direct {p1, v2}, LNv;-><init>(Ljava/lang/Object;)V

    return-object p1
.end method
