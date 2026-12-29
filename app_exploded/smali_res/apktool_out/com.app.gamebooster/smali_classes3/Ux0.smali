.class public final LUx0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LXE1;

.field public final synthetic h:LXE1;

.field public final synthetic i:LWx0;

.field public final synthetic j:J


# direct methods
.method public constructor <init>(LXE1;LXE1;LWx0;JLyF;)V
    .locals 0

    iput-object p1, p0, LUx0;->g:LXE1;

    iput-object p2, p0, LUx0;->h:LXE1;

    iput-object p3, p0, LUx0;->i:LWx0;

    iput-wide p4, p0, LUx0;->j:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LUx0;

    iget-object v3, p0, LUx0;->i:LWx0;

    iget-wide v4, p0, LUx0;->j:J

    iget-object v1, p0, LUx0;->g:LXE1;

    iget-object v2, p0, LUx0;->h:LXE1;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LUx0;-><init>(LXE1;LXE1;LWx0;JLyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LUx0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LUx0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LUx0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, LUx0;->i:LWx0;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, LUx0;->f:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LUx0;->g:LXE1;

    iget-wide v5, p1, LXE1;->a:J

    iget-object p1, p0, LUx0;->h:LXE1;

    iget-wide v7, p1, LXE1;->a:J

    cmp-long p1, v5, v7

    if-ltz p1, :cond_4

    iput v4, p0, LUx0;->f:I

    invoke-static {p0}, Lap2;->c(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    iget-wide v1, p0, LUx0;->j:J

    iget-object p1, v0, LWx0;->b:Lmb;

    iget-object p1, p1, Lmb;->c:Ljava/lang/Object;

    check-cast p1, LyQ;

    new-instance v3, La9;

    const/4 v4, 0x1

    invoke-direct {v3, v1, v2, v4}, La9;-><init>(JI)V

    invoke-virtual {p1, v3}, LyQ;->e(Lkotlin/jvm/functions/Function1;)V

    iget-object p1, v0, LWx0;->c:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iput-wide v1, v0, LWx0;->e:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    goto :goto_3

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0

    :cond_4
    sub-long/2addr v7, v5

    const-wide/32 v4, 0xf4240

    div-long/2addr v7, v4

    iput v3, p0, LUx0;->f:I

    invoke-static {v7, v8, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_1
    return-object v1

    :cond_5
    :goto_2
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    iget-object p1, v0, LWx0;->b:Lmb;

    iget-object p1, p1, Lmb;->c:Ljava/lang/Object;

    check-cast p1, LyQ;

    new-instance v3, La9;

    const/4 v4, 0x1

    invoke-direct {v3, v1, v2, v4}, La9;-><init>(JI)V

    invoke-virtual {p1, v3}, LyQ;->e(Lkotlin/jvm/functions/Function1;)V

    iget-object p1, v0, LWx0;->c:Ljava/lang/Object;

    monitor-enter p1

    :try_start_1
    iput-wide v1, v0, LWx0;->e:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p1

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_1
    move-exception v0

    monitor-exit p1

    throw v0
.end method
