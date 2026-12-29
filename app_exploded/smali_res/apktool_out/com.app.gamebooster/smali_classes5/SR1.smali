.class public final LSR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Throwable;

.field public g:I

.field public final synthetic h:LLC;

.field public final synthetic i:LVg;

.field public final synthetic j:Landroid/content/Context;

.field public final synthetic k:LVD1;

.field public final synthetic l:LOb2;


# direct methods
.method public constructor <init>(LLC;LVg;Landroid/content/Context;LVD1;LOb2;LyF;)V
    .locals 0

    iput-object p1, p0, LSR1;->h:LLC;

    iput-object p2, p0, LSR1;->i:LVg;

    iput-object p3, p0, LSR1;->j:Landroid/content/Context;

    iput-object p4, p0, LSR1;->k:LVD1;

    iput-object p5, p0, LSR1;->l:LOb2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LSR1;

    iget-object v4, p0, LSR1;->k:LVD1;

    iget-object v5, p0, LSR1;->l:LOb2;

    iget-object v1, p0, LSR1;->h:LLC;

    iget-object v2, p0, LSR1;->i:LVg;

    iget-object v3, p0, LSR1;->j:Landroid/content/Context;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LSR1;-><init>(LLC;LVg;Landroid/content/Context;LVD1;LOb2;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LSR1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LSR1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LSR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LSR1;->g:I

    sget-object v2, LTi2;->a:LTi2;

    iget-object v3, p0, LSR1;->j:Landroid/content/Context;

    iget-object v4, p0, LSR1;->i:LVg;

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v6, :cond_1

    if-ne v1, v5, :cond_0

    iget-object v0, p0, LSR1;->f:Ljava/lang/Throwable;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v2

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, p0, LSR1;->h:LLC;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LTg;

    invoke-direct {v1, v3, v4}, LTg;-><init>(Landroid/content/Context;LVg;)V

    new-instance v7, LwB;

    const v8, -0x6a59fc91

    invoke-direct {v7, v1, v6, v8}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {p1, v7}, LLC;->A(Lkotlin/jvm/functions/Function2;)V

    iget-object p1, p0, LSR1;->k:LVD1;

    iput v6, p0, LSR1;->g:I

    invoke-virtual {p1, p0}, LVD1;->M(LP32;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_4

    goto :goto_1

    :goto_0
    iput-object p1, p0, LSR1;->f:Ljava/lang/Throwable;

    iput v5, p0, LSR1;->g:I

    invoke-virtual {v4, v3, p1}, LVg;->a(Landroid/content/Context;Ljava/lang/Throwable;)V

    if-ne v2, v0, :cond_3

    :goto_1
    return-object v0

    :cond_3
    move-object v0, p1

    :goto_2
    const-string p1, "Error in recomposition coroutine"

    invoke-static {p1, v0}, LHP;->b(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    move-result-object p1

    iget-object v0, p0, LSR1;->l:LOb2;

    invoke-static {v0, p1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    :catch_0
    :cond_4
    return-object v2
.end method
