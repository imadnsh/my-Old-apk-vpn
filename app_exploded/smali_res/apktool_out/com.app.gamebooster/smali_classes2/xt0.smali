.class public final Lxt0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lst0;


# direct methods
.method public constructor <init>(Lst0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lst0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lxt0;->g:Lst0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, Lxt0;

    iget-object v0, p0, Lxt0;->g:Lst0;

    invoke-direct {p1, v0, p2}, Lxt0;-><init>(Lst0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lxt0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lxt0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lxt0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTi2;->a:LTi2;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, Lxt0;->f:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v0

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

    iput v4, p0, Lxt0;->f:I

    const-wide/16 v5, 0x258

    invoke-static {v5, v6, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_3

    :cond_3
    :goto_0
    iget-object p1, p0, Lxt0;->g:Lst0;

    iget-boolean v2, p1, Lst0;->n:Z

    if-eqz v2, :cond_6

    iget-object v2, p1, Lst0;->q:Landroid/widget/RelativeLayout;

    if-eqz v2, :cond_6

    iput v3, p0, Lxt0;->f:I

    new-instance v3, LSq2;

    invoke-direct {v3}, LSq2;-><init>()V

    new-instance v4, Lut0;

    invoke-direct {v4, p1, v3}, Lut0;-><init>(Lst0;LSq2;)V

    iget-boolean p1, p1, Lst0;->d:Z

    const/4 v5, 0x0

    if-eqz p1, :cond_4

    move p1, v5

    goto :goto_1

    :cond_4
    sget p1, Lst0;->w:I

    :goto_1
    invoke-static {v2, p1, v5, v4}, Lst0;->b(Landroid/widget/RelativeLayout;IILut0;)Landroid/animation/ValueAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    iget-object p1, v3, LSq2;->a:Ljr;

    invoke-virtual {p1, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_2

    :cond_5
    move-object p1, v0

    :goto_2
    if-ne p1, v1, :cond_7

    :goto_3
    return-object v1

    :cond_6
    invoke-virtual {p1}, Lst0;->h()V

    iget-object p1, p1, Lst0;->s:LZr2;

    if-eqz p1, :cond_7

    iget-object v1, p1, LZr2;->a:LVr2;

    iget-object v2, v1, LVr2;->l:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iput-boolean v4, v1, LVr2;->m:Z

    iput-boolean v4, v1, LVr2;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    iget-object p1, p1, LZr2;->a:LVr2;

    invoke-virtual {p1}, LVr2;->e()V

    return-object v0

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1

    :cond_7
    return-object v0
.end method
