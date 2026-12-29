.class public final Lmb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN11;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LN11;)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Lmb;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmb;->b:Ljava/lang/Object;

    .line 5
    new-instance p1, Lne0;

    const/4 v0, 0x7

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Lne0;-><init>(IZ)V

    iput-object p1, p0, Lmb;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/Choreographer;Lkb;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lmb;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lmb;->b:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Lmb;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lte0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lmb;->a:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmb;->b:Ljava/lang/Object;

    .line 7
    new-instance p1, LyQ;

    invoke-direct {p1, v0}, LyQ;-><init>(I)V

    iput-object p1, p0, Lmb;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lmb;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_1
    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final get(LGG;)LFG;
    .locals 1

    iget v0, p0, Lmb;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p0, p1}, LsC2;->z(LFG;LGG;)LFG;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p0, p1}, LsC2;->z(LFG;LGG;)LFG;

    move-result-object p1

    return-object p1

    :pswitch_1
    invoke-static {p0, p1}, LsC2;->z(LFG;LGG;)LFG;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lmb;->a:I

    const/4 v1, 0x6

    const/4 v2, 0x7

    const/4 v3, 0x1

    packed-switch v0, :pswitch_data_0

    instance-of v0, p2, LPm1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LPm1;

    iget v1, v0, LPm1;->i:I

    const/high16 v4, -0x80000000

    and-int v5, v1, v4

    if-eqz v5, :cond_0

    sub-int/2addr v1, v4

    iput v1, v0, LPm1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LPm1;

    invoke-direct {v0, p0, p2}, LPm1;-><init>(Lmb;LyF;)V

    :goto_0
    iget-object p2, v0, LPm1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v4, v0, LPm1;->i:I

    const/4 v5, 0x2

    if-eqz v4, :cond_3

    if-eq v4, v3, :cond_2

    if-ne v4, v5, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LPm1;->f:Lkotlin/jvm/functions/Function1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lmb;->c:Ljava/lang/Object;

    check-cast p2, Lne0;

    iput-object p1, v0, LPm1;->f:Lkotlin/jvm/functions/Function1;

    iput v3, v0, LPm1;->i:I

    iget-object v4, p2, Lne0;->b:Ljava/lang/Object;

    monitor-enter v4

    :try_start_0
    iget-boolean v6, p2, Lne0;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v4

    if-eqz v6, :cond_4

    sget-object p2, LTi2;->a:LTi2;

    goto :goto_1

    :cond_4
    new-instance v4, Lnu;

    invoke-static {v0}, Lbv2;->y(LyF;)LyF;

    move-result-object v6

    invoke-direct {v4, v3, v6}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v4}, Lnu;->t()V

    iget-object v3, p2, Lne0;->b:Ljava/lang/Object;

    monitor-enter v3

    :try_start_1
    iget-object v6, p2, Lne0;->c:Ljava/lang/Object;

    check-cast v6, Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v3

    new-instance v3, Ld2;

    invoke-direct {v3, v2, p2, v4}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v3}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v4}, Lnu;->s()Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    goto :goto_1

    :cond_5
    sget-object p2, LTi2;->a:LTi2;

    :goto_1
    if-ne p2, v1, :cond_6

    goto :goto_3

    :cond_6
    :goto_2
    iget-object p2, p0, Lmb;->b:Ljava/lang/Object;

    check-cast p2, LN11;

    const/4 v2, 0x0

    iput-object v2, v0, LPm1;->f:Lkotlin/jvm/functions/Function1;

    iput v5, v0, LPm1;->i:I

    invoke-interface {p2, p1, v0}, LN11;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_7

    :goto_3
    move-object p2, v1

    :cond_7
    :goto_4
    return-object p2

    :catchall_0
    move-exception p1

    monitor-exit v3

    throw p1

    :catchall_1
    move-exception p1

    monitor-exit v4

    throw p1

    :pswitch_0
    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    invoke-direct {v0, v3, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    iget-object p2, p0, Lmb;->c:Ljava/lang/Object;

    check-cast p2, LyQ;

    new-instance v2, LMq;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v0, v2, LMq;->a:Lnu;

    iput-object p1, v2, LMq;->b:Lkotlin/jvm/functions/Function1;

    iget-object p1, p0, Lmb;->b:Ljava/lang/Object;

    check-cast p1, Lte0;

    invoke-virtual {p2, v2, p1}, LyQ;->a(Lsl;Lte0;)Lou;

    move-result-object p1

    new-instance p2, LH;

    invoke-direct {p2, p1, v1}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p2}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    return-object p1

    :pswitch_1
    iget-object v0, p0, Lmb;->c:Ljava/lang/Object;

    check-cast v0, Lkb;

    new-instance v4, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    invoke-direct {v4, v3, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v4}, Lnu;->t()V

    new-instance p2, Llb;

    invoke-direct {p2, v4, p0, p1}, Llb;-><init>(Lnu;Lmb;Lkotlin/jvm/functions/Function1;)V

    iget-object p1, v0, Lkb;->b:Landroid/view/Choreographer;

    iget-object v5, p0, Lmb;->b:Ljava/lang/Object;

    check-cast v5, Landroid/view/Choreographer;

    invoke-static {p1, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    iget-object p1, v0, Lkb;->d:Ljava/lang/Object;

    monitor-enter p1

    :try_start_2
    iget-object v2, v0, Lkb;->f:Ljava/util/ArrayList;

    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-boolean v2, v0, Lkb;->i:Z

    if-nez v2, :cond_8

    iput-boolean v3, v0, Lkb;->i:Z

    iget-object v2, v0, Lkb;->b:Landroid/view/Choreographer;

    iget-object v3, v0, Lkb;->j:Ljb;

    invoke-virtual {v2, v3}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_5

    :catchall_2
    move-exception p2

    goto :goto_6

    :cond_8
    :goto_5
    monitor-exit p1

    new-instance p1, Le3;

    invoke-direct {p1, v1, v0, p2}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, p1}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    goto :goto_7

    :goto_6
    monitor-exit p1

    throw p2

    :cond_9
    iget-object p1, p0, Lmb;->b:Ljava/lang/Object;

    check-cast p1, Landroid/view/Choreographer;

    invoke-virtual {p1, p2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    new-instance p1, Le3;

    invoke-direct {p1, v2, p0, p2}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, p1}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    :goto_7
    invoke-virtual {v4}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final minusKey(LGG;)LHG;
    .locals 1

    iget v0, p0, Lmb;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p0, p1}, LsC2;->H(LFG;LGG;)LHG;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p0, p1}, LsC2;->H(LFG;LGG;)LHG;

    move-result-object p1

    return-object p1

    :pswitch_1
    invoke-static {p0, p1}, LsC2;->H(LFG;LGG;)LHG;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final plus(LHG;)LHG;
    .locals 1

    iget v0, p0, Lmb;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p0, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p0, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    return-object p1

    :pswitch_1
    invoke-static {p0, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
