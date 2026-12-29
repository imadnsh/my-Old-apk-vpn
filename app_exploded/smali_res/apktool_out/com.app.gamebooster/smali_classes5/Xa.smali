.class public final LXa;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LYa;

.field public final synthetic h:Lc72;


# direct methods
.method public constructor <init>(LYa;Lc72;LyF;)V
    .locals 0

    iput-object p1, p0, LXa;->g:LYa;

    iput-object p2, p0, LXa;->h:Lc72;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LXa;

    iget-object v1, p0, LXa;->g:LYa;

    iget-object v2, p0, LXa;->h:Lc72;

    invoke-direct {v0, v1, v2, p1}, LXa;-><init>(LYa;Lc72;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LXa;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LXa;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LXa;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget-object v0, p0, LXa;->g:LYa;

    iget-object v1, v0, LYa;->e:LnX1;

    iget-object v2, v0, LYa;->a:Landroid/view/View;

    sget-object v3, LTG;->a:LTG;

    iget v4, p0, LXa;->f:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v4, :cond_1

    if-ne v4, v6, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_4

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LWa;

    invoke-direct {p1}, LWa;-><init>()V

    new-instance v4, LVa;

    new-instance v8, LSa;

    const/4 v9, 0x0

    iget-object v10, p0, LXa;->h:Lc72;

    invoke-direct {v8, v0, v10, v9}, LSa;-><init>(LYa;Lc72;I)V

    new-instance v9, LSa;

    const/4 v11, 0x1

    invoke-direct {v9, v0, v10, v11}, LSa;-><init>(LYa;Lc72;I)V

    invoke-direct {v4, p1, v8, v9, v2}, LVa;-><init>(LWa;LSa;LSa;Landroid/view/View;)V

    iget-object v8, v0, LYa;->b:Lkotlin/jvm/functions/Function1;

    if-eqz v8, :cond_3

    invoke-interface {v8, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LVa;

    if-nez v8, :cond_2

    goto :goto_0

    :cond_2
    move-object v4, v8

    :cond_3
    :goto_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v8

    invoke-virtual {v2}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object v9

    if-eqz v9, :cond_4

    invoke-virtual {v9}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v9

    goto :goto_1

    :cond_4
    move-object v9, v7

    :goto_1
    if-eq v8, v9, :cond_6

    iget-object v8, v0, LYa;->i:LG7;

    if-nez v8, :cond_5

    new-instance v8, LG7;

    const/4 v9, 0x1

    invoke-direct {v8, v0, v4, p1, v9}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v8, v0, LYa;->i:LG7;

    :cond_5
    invoke-virtual {v2, v8}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_2

    :cond_6
    new-instance v8, Lw90;

    invoke-direct {v8, v4}, Lw90;-><init>(LVa;)V

    invoke-virtual {v2, v8, v6}, Landroid/view/View;->startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    move-result-object v4

    if-nez v4, :cond_7

    return-object v5

    :cond_7
    iput-object v4, v0, LYa;->h:Landroid/view/ActionMode;

    :goto_2
    :try_start_1
    iput v6, p0, LXa;->f:I

    iget-object p1, p1, LWa;->a:Ljr;

    invoke-virtual {p1, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v3, :cond_8

    goto :goto_3

    :cond_8
    move-object p1, v5

    :goto_3
    if-ne p1, v3, :cond_9

    return-object v3

    :cond_9
    :goto_4
    invoke-virtual {v1}, LnX1;->a()V

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {v2}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object v1

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v1

    goto :goto_5

    :cond_a
    move-object v1, v7

    :goto_5
    if-eq p1, v1, :cond_c

    iget-object p1, v0, LYa;->j:Ljava/lang/Runnable;

    if-nez p1, :cond_b

    new-instance p1, Lk5;

    const/4 v1, 0x3

    invoke-direct {p1, v0, v1}, Lk5;-><init>(Ljava/lang/Object;I)V

    iput-object p1, v0, LYa;->j:Ljava/lang/Runnable;

    :cond_b
    invoke-virtual {v2, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_6

    :cond_c
    iget-object p1, v0, LYa;->h:Landroid/view/ActionMode;

    if-eqz p1, :cond_d

    invoke-virtual {p1}, Landroid/view/ActionMode;->finish()V

    :cond_d
    :goto_6
    iget-object p1, v0, LYa;->i:LG7;

    if-eqz p1, :cond_e

    invoke-virtual {v2, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_e
    iput-object v7, v0, LYa;->h:Landroid/view/ActionMode;

    return-object v5

    :goto_7
    invoke-virtual {v1}, LnX1;->a()V

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v2}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object v3

    if-eqz v3, :cond_f

    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v3

    goto :goto_8

    :cond_f
    move-object v3, v7

    :goto_8
    if-eq v1, v3, :cond_11

    iget-object v1, v0, LYa;->j:Ljava/lang/Runnable;

    if-nez v1, :cond_10

    new-instance v1, Lk5;

    const/4 v3, 0x3

    invoke-direct {v1, v0, v3}, Lk5;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, LYa;->j:Ljava/lang/Runnable;

    :cond_10
    invoke-virtual {v2, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_9

    :cond_11
    iget-object v1, v0, LYa;->h:Landroid/view/ActionMode;

    if-eqz v1, :cond_12

    invoke-virtual {v1}, Landroid/view/ActionMode;->finish()V

    :cond_12
    :goto_9
    iget-object v1, v0, LYa;->i:LG7;

    if-eqz v1, :cond_13

    invoke-virtual {v2, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_13
    iput-object v7, v0, LYa;->h:Landroid/view/ActionMode;

    throw p1
.end method
