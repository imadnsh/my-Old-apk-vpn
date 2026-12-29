.class public final Lyv;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Ly90;

.field public final synthetic h:LiQ1;

.field public final synthetic i:LeQ1;


# direct methods
.method public constructor <init>(Ly90;LiQ1;LeQ1;LyF;)V
    .locals 0

    iput-object p1, p0, Lyv;->g:Ly90;

    iput-object p2, p0, Lyv;->h:LiQ1;

    iput-object p3, p0, Lyv;->i:LeQ1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, Lyv;

    iget-object v0, p0, Lyv;->h:LiQ1;

    iget-object v1, p0, Lyv;->i:LeQ1;

    iget-object v2, p0, Lyv;->g:Ly90;

    invoke-direct {p1, v2, v0, v1, p2}, Lyv;-><init>(Ly90;LiQ1;LeQ1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lyv;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lyv;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lyv;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lyv;->f:I

    iget-object v2, p0, Lyv;->i:LeQ1;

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

    :try_start_1
    iget-object p1, p0, Lyv;->g:Ly90;

    iget-object v1, p0, Lyv;->h:LiQ1;

    iput v3, p0, Lyv;->f:I

    invoke-interface {p1, v1, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    invoke-virtual {v2}, LdQ1;->c()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_1
    invoke-virtual {v2}, LdQ1;->c()V

    throw p1
.end method
