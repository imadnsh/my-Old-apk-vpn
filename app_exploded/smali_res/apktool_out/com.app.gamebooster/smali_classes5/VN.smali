.class public final LVN;
.super Landroid/os/Handler;
.source "SourceFile"


# instance fields
.field public final synthetic a:LWN;


# direct methods
.method public constructor <init>(LWN;Landroid/os/Looper;)V
    .locals 0

    iput-object p1, p0, LVN;->a:LWN;

    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 9

    iget-object v0, p0, LVN;->a:LWN;

    iget-object v1, v0, LWN;->b:LS30;

    iget-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v2, Landroid/util/Pair;

    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    iget p1, p1, Landroid/os/Message;->what:I

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eq p1, v7, :cond_5

    if-eq p1, v6, :cond_0

    goto/16 :goto_5

    :cond_0
    iget-object p1, v0, LWN;->h:Landroidx/media3/common/util/CopyOnWriteMultiset;

    iget-object v6, v0, LWN;->w:LQ30;

    if-ne v3, v6, :cond_9

    invoke-virtual {v0}, LWN;->h()Z

    move-result v3

    if-nez v3, :cond_1

    goto/16 :goto_5

    :cond_1
    iput-object v5, v0, LWN;->w:LQ30;

    instance-of v3, v2, Ljava/lang/Exception;

    if-nez v3, :cond_4

    instance-of v3, v2, Ljava/lang/NoSuchMethodError;

    if-eqz v3, :cond_2

    goto :goto_3

    :cond_2
    :try_start_0
    check-cast v2, [B

    iget-object v3, v0, LWN;->u:[B

    invoke-interface {v1, v3, v2}, LS30;->k([B[B)[B

    move-result-object v1

    iget-object v2, v0, LWN;->v:[B

    if-eqz v2, :cond_3

    if-eqz v1, :cond_3

    array-length v2, v1

    if-eqz v2, :cond_3

    iput-object v1, v0, LWN;->v:[B

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_2

    :cond_3
    :goto_0
    const/4 v1, 0x4

    iput v1, v0, LWN;->o:I

    invoke-virtual {p1}, Landroidx/media3/common/util/CopyOnWriteMultiset;->elementSet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LrX;

    invoke-virtual {v1}, LrX;->a()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_2
    invoke-virtual {v0, v7, p1}, LWN;->j(ZLjava/lang/Throwable;)V

    goto :goto_5

    :cond_4
    :goto_3
    check-cast v2, Ljava/lang/Throwable;

    invoke-virtual {v0, v4, v2}, LWN;->j(ZLjava/lang/Throwable;)V

    goto :goto_5

    :cond_5
    iget-object p1, v0, LWN;->c:LbA2;

    iget-object v8, v0, LWN;->x:LR30;

    if-ne v3, v8, :cond_9

    iget v3, v0, LWN;->o:I

    if-eq v3, v6, :cond_6

    invoke-virtual {v0}, LWN;->h()Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_5

    :cond_6
    iput-object v5, v0, LWN;->x:LR30;

    instance-of v0, v2, Ljava/lang/Exception;

    if-eqz v0, :cond_7

    check-cast v2, Ljava/lang/Exception;

    invoke-virtual {p1, v2, v4}, LbA2;->R(Ljava/lang/Exception;Z)V

    goto :goto_5

    :cond_7
    :try_start_1
    check-cast v2, [B

    invoke-interface {v1, v2}, LS30;->f([B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    iput-object v5, p1, LbA2;->b:Ljava/lang/Object;

    iget-object p1, p1, LbA2;->a:Ljava/lang/Object;

    check-cast p1, Ljava/util/HashSet;

    invoke-static {p1}, Lns0;->q(Ljava/util/Collection;)Lns0;

    move-result-object v0

    invoke-virtual {p1}, Ljava/util/HashSet;->clear()V

    invoke-virtual {v0, v4}, Lns0;->s(I)Ljs0;

    move-result-object p1

    :cond_8
    :goto_4
    invoke-virtual {p1}, Ljs0;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {p1}, Ljs0;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LWN;

    invoke-virtual {v0}, LWN;->k()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-virtual {v0, v7}, LWN;->g(Z)V

    goto :goto_4

    :catch_2
    move-exception v0

    invoke-virtual {p1, v0, v7}, LbA2;->R(Ljava/lang/Exception;Z)V

    :cond_9
    :goto_5
    return-void
.end method
