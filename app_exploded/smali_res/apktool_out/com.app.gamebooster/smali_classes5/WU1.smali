.class public final LWU1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LjH1;
.implements LzV1;


# static fields
.field public static final B:Z


# instance fields
.field public A:I

.field public final a:Ljava/lang/String;

.field public final b:Ls02;

.field public final c:Ljava/lang/Object;

.field public final d:LoH1;

.field public final e:Lvh0;

.field public final f:Ljava/lang/Object;

.field public final g:Ljava/lang/Class;

.field public final h:LJm;

.field public final i:I

.field public final j:I

.field public final k:Lbs1;

.field public final l:Lh62;

.field public final m:Ljava/util/List;

.field public final n:La91;

.field public final o:Lv9;

.field public p:LJH1;

.field public q:LjU;

.field public r:J

.field public volatile s:LS00;

.field public t:Landroid/graphics/drawable/Drawable;

.field public u:Landroid/graphics/drawable/Drawable;

.field public v:Landroid/graphics/drawable/Drawable;

.field public w:I

.field public x:I

.field public y:Z

.field public final z:Ljava/lang/RuntimeException;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "GlideRequest"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    sput-boolean v0, LWU1;->B:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lvh0;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;LJm;IILbs1;Lh62;Ljava/util/ArrayList;LoH1;LS00;La91;)V
    .locals 1

    sget-object p1, LY51;->e:Lv9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-boolean v0, LWU1;->B:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, LWU1;->a:Ljava/lang/String;

    new-instance v0, Ls02;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LWU1;->b:Ls02;

    iput-object p3, p0, LWU1;->c:Ljava/lang/Object;

    iput-object p2, p0, LWU1;->e:Lvh0;

    iput-object p4, p0, LWU1;->f:Ljava/lang/Object;

    iput-object p5, p0, LWU1;->g:Ljava/lang/Class;

    iput-object p6, p0, LWU1;->h:LJm;

    iput p7, p0, LWU1;->i:I

    iput p8, p0, LWU1;->j:I

    iput-object p9, p0, LWU1;->k:Lbs1;

    iput-object p10, p0, LWU1;->l:Lh62;

    iput-object p11, p0, LWU1;->m:Ljava/util/List;

    iput-object p12, p0, LWU1;->d:LoH1;

    iput-object p13, p0, LWU1;->s:LS00;

    iput-object p14, p0, LWU1;->n:La91;

    iput-object p1, p0, LWU1;->o:Lv9;

    const/4 p1, 0x1

    iput p1, p0, LWU1;->A:I

    iget-object p1, p0, LWU1;->z:Ljava/lang/RuntimeException;

    if-nez p1, :cond_1

    iget-object p1, p2, Lvh0;->h:LAh0;

    const-class p2, Lsh0;

    iget-object p1, p1, LAh0;->a:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Glide request origin trace"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, LWU1;->z:Ljava/lang/RuntimeException;

    :cond_1
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 3

    iget-object v0, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, LWU1;->A:I

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final b()Z
    .locals 3

    iget-object v0, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, LWU1;->A:I

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final c()V
    .locals 3

    iget-boolean v0, p0, LWU1;->y:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LWU1;->b:Ls02;

    invoke-virtual {v0}, Ls02;->a()V

    iget-object v0, p0, LWU1;->l:Lh62;

    invoke-interface {v0, p0}, Lh62;->b(LWU1;)V

    iget-object v0, p0, LWU1;->q:LjU;

    if-eqz v0, :cond_0

    iget-object v1, v0, LjU;->d:Ljava/lang/Object;

    check-cast v1, LS00;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, LjU;->b:Ljava/lang/Object;

    check-cast v2, LW00;

    iget-object v0, v0, LjU;->c:Ljava/lang/Object;

    check-cast v0, LWU1;

    invoke-virtual {v2, v0}, LW00;->h(LWU1;)V

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    iput-object v0, p0, LWU1;->q:LjU;

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_0
    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final clear()V
    .locals 5

    iget-object v0, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, LWU1;->y:Z

    if-nez v1, :cond_5

    iget-object v1, p0, LWU1;->b:Ls02;

    invoke-virtual {v1}, Ls02;->a()V

    iget v1, p0, LWU1;->A:I

    const/4 v2, 0x6

    if-ne v1, v2, :cond_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, LWU1;->c()V

    iget-object v1, p0, LWU1;->p:LJH1;

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    iput-object v3, p0, LWU1;->p:LJH1;

    goto :goto_0

    :cond_1
    move-object v1, v3

    :goto_0
    iget-object v3, p0, LWU1;->d:LoH1;

    if-eqz v3, :cond_2

    invoke-interface {v3, p0}, LoH1;->c(LjH1;)Z

    move-result v3

    if-eqz v3, :cond_3

    :cond_2
    iget-object v3, p0, LWU1;->l:Lh62;

    invoke-virtual {p0}, LWU1;->f()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    invoke-interface {v3, v4}, Lh62;->e(Landroid/graphics/drawable/Drawable;)V

    :cond_3
    iput v2, p0, LWU1;->A:I

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_4

    iget-object v0, p0, LWU1;->s:LS00;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LS00;->f(LJH1;)V

    :cond_4
    return-void

    :cond_5
    :try_start_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :goto_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public final d()Z
    .locals 3

    iget-object v0, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, LWU1;->A:I

    const/4 v2, 0x6

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final e(LjH1;)Z
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    instance-of v2, v0, LWU1;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    return v3

    :cond_0
    iget-object v2, v1, LWU1;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget v4, v1, LWU1;->i:I

    iget v5, v1, LWU1;->j:I

    iget-object v6, v1, LWU1;->f:Ljava/lang/Object;

    iget-object v7, v1, LWU1;->g:Ljava/lang/Class;

    iget-object v8, v1, LWU1;->h:LJm;

    iget-object v9, v1, LWU1;->k:Lbs1;

    iget-object v10, v1, LWU1;->m:Ljava/util/List;

    if-eqz v10, :cond_1

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v10

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_1
    move v10, v3

    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v0, LWU1;

    iget-object v11, v0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v11

    :try_start_1
    iget v2, v0, LWU1;->i:I

    iget v12, v0, LWU1;->j:I

    iget-object v13, v0, LWU1;->f:Ljava/lang/Object;

    iget-object v14, v0, LWU1;->g:Ljava/lang/Class;

    iget-object v15, v0, LWU1;->h:LJm;

    move/from16 v16, v3

    iget-object v3, v0, LWU1;->k:Lbs1;

    iget-object v0, v0, LWU1;->m:Ljava/util/List;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    goto :goto_1

    :catchall_1
    move-exception v0

    goto :goto_4

    :cond_2
    move/from16 v0, v16

    :goto_1
    monitor-exit v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v4, v2, :cond_7

    if-ne v5, v12, :cond_7

    sget-object v2, Lfl2;->a:[C

    const/4 v2, 0x1

    if-nez v6, :cond_4

    if-nez v13, :cond_3

    move v4, v2

    goto :goto_2

    :cond_3
    move/from16 v4, v16

    goto :goto_2

    :cond_4
    invoke-virtual {v6, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    :goto_2
    if-eqz v4, :cond_7

    invoke-virtual {v7, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    if-nez v8, :cond_6

    if-nez v15, :cond_5

    move v4, v2

    goto :goto_3

    :cond_5
    move/from16 v4, v16

    goto :goto_3

    :cond_6
    invoke-virtual {v8, v15}, LJm;->e(LJm;)Z

    move-result v4

    :goto_3
    if-eqz v4, :cond_7

    if-ne v9, v3, :cond_7

    if-ne v10, v0, :cond_7

    return v2

    :cond_7
    return v16

    :goto_4
    :try_start_2
    monitor-exit v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0

    :goto_5
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method public final f()Landroid/graphics/drawable/Drawable;
    .locals 1

    iget-object v0, p0, LWU1;->u:Landroid/graphics/drawable/Drawable;

    if-nez v0, :cond_0

    iget-object v0, p0, LWU1;->h:LJm;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    iput-object v0, p0, LWU1;->u:Landroid/graphics/drawable/Drawable;

    :cond_0
    iget-object v0, p0, LWU1;->u:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public final g(Ljava/lang/String;)V
    .locals 1

    const-string v0, " this: "

    invoke-static {p1, v0}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, LWU1;->a:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "GlideRequest"

    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final h(Lcom/bumptech/glide/load/engine/GlideException;I)V
    .locals 4

    const-string v0, "Load failed for ["

    iget-object v1, p0, LWU1;->b:Ls02;

    invoke-virtual {v1}, Ls02;->a()V

    iget-object v1, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p0, LWU1;->e:Lvh0;

    iget v2, v2, Lvh0;->i:I

    if-gt v2, p2, :cond_0

    const-string p2, "Glide"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LWU1;->f:Ljava/lang/Object;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "] with dimensions ["

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, LWU1;->w:I

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "x"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, LWU1;->x:I

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "]"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0, p1}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 p2, 0x4

    if-gt v2, p2, :cond_0

    invoke-virtual {p1}, Lcom/bumptech/glide/load/engine/GlideException;->d()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :cond_0
    :goto_0
    const/4 p1, 0x0

    iput-object p1, p0, LWU1;->q:LjU;

    const/4 p2, 0x5

    iput p2, p0, LWU1;->A:I

    iget-object p2, p0, LWU1;->d:LoH1;

    if-eqz p2, :cond_1

    invoke-interface {p2, p0}, LoH1;->f(LjH1;)V

    :cond_1
    const/4 p2, 0x1

    iput-boolean p2, p0, LWU1;->y:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    :try_start_1
    iget-object v2, p0, LWU1;->m:Ljava/util/List;

    if-eqz v2, :cond_5

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_4

    iget-object p2, p0, LWU1;->d:LoH1;

    if-eqz p2, :cond_3

    invoke-interface {p2}, LoH1;->getRoot()LoH1;

    move-result-object p2

    invoke-interface {p2}, LoH1;->a()Z

    :cond_3
    throw p1

    :catchall_1
    move-exception p1

    goto :goto_5

    :cond_4
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_5
    :goto_1
    iget-object v2, p0, LWU1;->d:LoH1;

    if-eqz v2, :cond_7

    invoke-interface {v2, p0}, LoH1;->h(LjH1;)Z

    move-result v2

    if-eqz v2, :cond_6

    goto :goto_2

    :cond_6
    move p2, v0

    :cond_7
    :goto_2
    if-nez p2, :cond_8

    goto :goto_4

    :cond_8
    iget-object p2, p0, LWU1;->f:Ljava/lang/Object;

    if-nez p2, :cond_a

    iget-object p2, p0, LWU1;->v:Landroid/graphics/drawable/Drawable;

    if-nez p2, :cond_9

    iget-object p2, p0, LWU1;->h:LJm;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LWU1;->v:Landroid/graphics/drawable/Drawable;

    :cond_9
    iget-object p2, p0, LWU1;->v:Landroid/graphics/drawable/Drawable;

    goto :goto_3

    :cond_a
    move-object p2, p1

    :goto_3
    if-nez p2, :cond_c

    iget-object p2, p0, LWU1;->t:Landroid/graphics/drawable/Drawable;

    if-nez p2, :cond_b

    iget-object p2, p0, LWU1;->h:LJm;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LWU1;->t:Landroid/graphics/drawable/Drawable;

    :cond_b
    iget-object p2, p0, LWU1;->t:Landroid/graphics/drawable/Drawable;

    :cond_c
    if-nez p2, :cond_d

    invoke-virtual {p0}, LWU1;->f()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    :cond_d
    iget-object p1, p0, LWU1;->l:Lh62;

    invoke-interface {p1, p2}, Lh62;->h(Landroid/graphics/drawable/Drawable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_4
    :try_start_2
    iput-boolean v0, p0, LWU1;->y:Z

    monitor-exit v1

    return-void

    :goto_5
    iput-boolean v0, p0, LWU1;->y:Z

    throw p1

    :goto_6
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final i(LJH1;IZ)V
    .locals 6

    const-string p3, "Expected to receive an object of "

    const-string v0, "Expected to receive a Resource<R> with an object of "

    iget-object v1, p0, LWU1;->b:Ls02;

    invoke-virtual {v1}, Ls02;->a()V

    const/4 v1, 0x0

    :try_start_0
    iget-object v2, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    iput-object v1, p0, LWU1;->q:LjU;

    const/4 v3, 0x5

    if-nez p1, :cond_0

    new-instance p1, Lcom/bumptech/glide/load/engine/GlideException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p3, p0, LWU1;->g:Ljava/lang/Class;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, " inside, but instead got null."

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/bumptech/glide/load/engine/GlideException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1, v3}, LWU1;->h(Lcom/bumptech/glide/load/engine/GlideException;I)V

    monitor-exit v2

    return-void

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    invoke-interface {p1}, LJH1;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-object v4, p0, LWU1;->g:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v4

    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    iget-object p3, p0, LWU1;->d:LoH1;

    if-eqz p3, :cond_3

    invoke-interface {p3, p0}, LoH1;->i(LjH1;)Z

    move-result p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz p3, :cond_2

    goto :goto_1

    :cond_2
    :try_start_2
    iput-object v1, p0, LWU1;->p:LJH1;

    const/4 p2, 0x4

    iput p2, p0, LWU1;->A:I

    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_0
    iget-object p2, p0, LWU1;->s:LS00;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LS00;->f(LJH1;)V

    return-void

    :catchall_1
    move-exception p2

    move-object v1, p1

    move-object p1, p2

    goto :goto_5

    :cond_3
    :goto_1
    :try_start_3
    invoke-virtual {p0, p1, v0, p2}, LWU1;->k(LJH1;Ljava/lang/Object;I)V

    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    return-void

    :cond_4
    :goto_2
    :try_start_4
    iput-object v1, p0, LWU1;->p:LJH1;

    new-instance p2, Lcom/bumptech/glide/load/engine/GlideException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p3, p0, LWU1;->g:Ljava/lang/Class;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, " but instead got "

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    goto :goto_3

    :cond_5
    const-string p3, ""

    :goto_3
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string/jumbo p3, "{"

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string/jumbo p3, "} inside Resource{"

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string/jumbo p3, "}."

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v0, :cond_6

    const-string p3, ""

    goto :goto_4

    :cond_6
    const-string p3, " To indicate failure return a null Resource object, rather than a Resource object containing null data."

    :goto_4
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Lcom/bumptech/glide/load/engine/GlideException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p2, v3}, LWU1;->h(Lcom/bumptech/glide/load/engine/GlideException;I)V

    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_0

    :goto_5
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :catchall_2
    move-exception p1

    if-eqz v1, :cond_7

    iget-object p2, p0, LWU1;->s:LS00;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LS00;->f(LJH1;)V

    :cond_7
    throw p1
.end method

.method public final isRunning()Z
    .locals 3

    iget-object v0, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, LWU1;->A:I

    const/4 v2, 0x2

    if-eq v1, v2, :cond_1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final j()V
    .locals 7

    iget-object v0, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, LWU1;->y:Z

    if-nez v1, :cond_f

    iget-object v1, p0, LWU1;->b:Ls02;

    invoke-virtual {v1}, Ls02;->a()V

    sget v1, LwS0;->b:I

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v1

    iput-wide v1, p0, LWU1;->r:J

    iget-object v1, p0, LWU1;->f:Ljava/lang/Object;

    const/4 v2, 0x3

    const/4 v3, 0x5

    if-nez v1, :cond_3

    iget v1, p0, LWU1;->i:I

    iget v4, p0, LWU1;->j:I

    invoke-static {v1, v4}, Lfl2;->i(II)Z

    move-result v1

    if-eqz v1, :cond_0

    iget v1, p0, LWU1;->i:I

    iput v1, p0, LWU1;->w:I

    iget v1, p0, LWU1;->j:I

    iput v1, p0, LWU1;->x:I

    goto :goto_0

    :catchall_0
    move-exception v1

    goto/16 :goto_4

    :cond_0
    :goto_0
    iget-object v1, p0, LWU1;->v:Landroid/graphics/drawable/Drawable;

    if-nez v1, :cond_1

    iget-object v1, p0, LWU1;->h:LJm;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    iput-object v1, p0, LWU1;->v:Landroid/graphics/drawable/Drawable;

    :cond_1
    iget-object v1, p0, LWU1;->v:Landroid/graphics/drawable/Drawable;

    if-nez v1, :cond_2

    move v2, v3

    :cond_2
    new-instance v1, Lcom/bumptech/glide/load/engine/GlideException;

    const-string v3, "Received null model"

    invoke-direct {v1, v3}, Lcom/bumptech/glide/load/engine/GlideException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1, v2}, LWU1;->h(Lcom/bumptech/glide/load/engine/GlideException;I)V

    monitor-exit v0

    return-void

    :cond_3
    iget v1, p0, LWU1;->A:I

    const/4 v4, 0x2

    if-eq v1, v4, :cond_e

    const/4 v5, 0x4

    const/4 v6, 0x0

    if-ne v1, v5, :cond_4

    iget-object v1, p0, LWU1;->p:LJH1;

    invoke-virtual {p0, v1, v3, v6}, LWU1;->i(LJH1;IZ)V

    monitor-exit v0

    return-void

    :cond_4
    iget-object v1, p0, LWU1;->m:Ljava/util/List;

    if-nez v1, :cond_5

    goto :goto_2

    :cond_5
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_6

    goto :goto_1

    :cond_6
    new-instance v1, Ljava/lang/ClassCastException;

    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    throw v1

    :cond_7
    :goto_2
    iput v2, p0, LWU1;->A:I

    iget v1, p0, LWU1;->i:I

    iget v3, p0, LWU1;->j:I

    invoke-static {v1, v3}, Lfl2;->i(II)Z

    move-result v1

    if-eqz v1, :cond_8

    iget v1, p0, LWU1;->i:I

    iget v3, p0, LWU1;->j:I

    invoke-virtual {p0, v1, v3}, LWU1;->l(II)V

    goto :goto_3

    :cond_8
    iget-object v1, p0, LWU1;->l:Lh62;

    invoke-interface {v1, p0}, Lh62;->f(LWU1;)V

    :goto_3
    iget v1, p0, LWU1;->A:I

    if-eq v1, v4, :cond_9

    if-ne v1, v2, :cond_c

    :cond_9
    iget-object v1, p0, LWU1;->d:LoH1;

    if-eqz v1, :cond_a

    invoke-interface {v1, p0}, LoH1;->h(LjH1;)Z

    move-result v1

    if-eqz v1, :cond_b

    :cond_a
    const/4 v6, 0x1

    :cond_b
    if-eqz v6, :cond_c

    iget-object v1, p0, LWU1;->l:Lh62;

    invoke-virtual {p0}, LWU1;->f()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-interface {v1, v2}, Lh62;->d(Landroid/graphics/drawable/Drawable;)V

    :cond_c
    sget-boolean v1, LWU1;->B:Z

    if-eqz v1, :cond_d

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "finished run method in "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p0, LWU1;->r:J

    invoke-static {v2, v3}, LwS0;->a(J)D

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, LWU1;->g(Ljava/lang/String;)V

    :cond_d
    monitor-exit v0

    return-void

    :cond_e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Cannot restart a running request"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_f
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :goto_4
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final k(LJH1;Ljava/lang/Object;I)V
    .locals 3

    iget-object v0, p0, LWU1;->d:LoH1;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LoH1;->getRoot()LoH1;

    move-result-object v1

    invoke-interface {v1}, LoH1;->a()Z

    :cond_0
    const/4 v1, 0x4

    iput v1, p0, LWU1;->A:I

    iput-object p1, p0, LWU1;->p:LJH1;

    iget-object p1, p0, LWU1;->e:Lvh0;

    iget p1, p1, Lvh0;->i:I

    const/4 v1, 0x3

    if-gt p1, v1, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "Finished loading "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " from "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p3}, Lvk;->z(I)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " for "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p3, p0, LWU1;->f:Ljava/lang/Object;

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, " with size ["

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p3, p0, LWU1;->w:I

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, "x"

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p3, p0, LWU1;->x:I

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, "] in "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LWU1;->r:J

    invoke-static {v1, v2}, LwS0;->a(J)D

    move-result-wide v1

    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p3, " ms"

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p3, "Glide"

    invoke-static {p3, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    if-eqz v0, :cond_2

    invoke-interface {v0, p0}, LoH1;->g(LjH1;)V

    :cond_2
    const/4 p1, 0x1

    iput-boolean p1, p0, LWU1;->y:Z

    const/4 p1, 0x0

    :try_start_0
    iget-object p3, p0, LWU1;->m:Ljava/util/List;

    if-eqz p3, :cond_5

    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_4

    const/4 p2, 0x0

    throw p2

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_4
    new-instance p2, Ljava/lang/ClassCastException;

    invoke-direct {p2}, Ljava/lang/ClassCastException;-><init>()V

    throw p2

    :cond_5
    :goto_0
    iget-object p3, p0, LWU1;->n:La91;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p3, p0, LWU1;->l:Lh62;

    invoke-interface {p3, p2}, Lh62;->c(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean p1, p0, LWU1;->y:Z

    return-void

    :goto_1
    iput-boolean p1, p0, LWU1;->y:Z

    throw p2
.end method

.method public final l(II)V
    .locals 22

    move-object/from16 v1, p0

    move/from16 v0, p1

    move/from16 v2, p2

    const-string v3, "finished onSizeReady in "

    const-string v4, "finished setup for calling load in "

    const-string v5, "Got onSizeReady in "

    iget-object v6, v1, LWU1;->b:Ls02;

    invoke-virtual {v6}, Ls02;->a()V

    iget-object v6, v1, LWU1;->c:Ljava/lang/Object;

    monitor-enter v6

    :try_start_0
    sget-boolean v20, LWU1;->B:Z

    if-eqz v20, :cond_0

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v8, v1, LWU1;->r:J

    invoke-static {v8, v9}, LwS0;->a(J)D

    move-result-wide v8

    invoke-virtual {v7, v8, v9}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, LWU1;->g(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v3, v1

    move-object v1, v6

    goto/16 :goto_4

    :cond_0
    :goto_0
    iget v5, v1, LWU1;->A:I

    const/4 v7, 0x3

    if-eq v5, v7, :cond_1

    monitor-exit v6

    return-void

    :cond_1
    const/4 v5, 0x2

    iput v5, v1, LWU1;->A:I

    iget-object v7, v1, LWU1;->h:LJm;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/high16 v7, -0x80000000

    const/high16 v8, 0x3f800000    # 1.0f

    if-ne v0, v7, :cond_2

    goto :goto_1

    :cond_2
    int-to-float v0, v0

    mul-float/2addr v0, v8

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    :goto_1
    iput v0, v1, LWU1;->w:I

    if-ne v2, v7, :cond_3

    move v0, v2

    goto :goto_2

    :cond_3
    int-to-float v0, v2

    mul-float/2addr v8, v0

    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    move-result v0

    :goto_2
    iput v0, v1, LWU1;->x:I

    if-eqz v20, :cond_4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v7, v1, LWU1;->r:J

    invoke-static {v7, v8}, LwS0;->a(J)D

    move-result-wide v7

    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, LWU1;->g(Ljava/lang/String;)V

    :cond_4
    iget-object v2, v1, LWU1;->s:LS00;

    move-object v0, v3

    iget-object v3, v1, LWU1;->e:Lvh0;

    iget-object v4, v1, LWU1;->f:Ljava/lang/Object;

    iget-object v7, v1, LWU1;->h:LJm;

    move v8, v5

    iget-object v5, v7, LJm;->g:LKF0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v9, v6

    :try_start_1
    iget v6, v1, LWU1;->w:I

    iget v10, v1, LWU1;->x:I

    move v11, v8

    iget-object v8, v7, LJm;->k:Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    move-object v12, v9

    :try_start_2
    iget-object v9, v1, LWU1;->g:Ljava/lang/Class;

    move v13, v10

    iget-object v10, v1, LWU1;->k:Lbs1;

    move v14, v11

    iget-object v11, v7, LJm;->b:LnU;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    move-object v15, v12

    :try_start_3
    iget-object v12, v7, LJm;->j:LVs;

    move/from16 v16, v13

    iget-boolean v13, v7, LJm;->h:Z

    move/from16 v17, v14

    iget-boolean v14, v7, LJm;->n:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    move-object/from16 v18, v15

    :try_start_4
    iget-object v15, v7, LJm;->i:LBg1;

    move-object/from16 p1, v0

    iget-boolean v0, v7, LJm;->d:Z

    iget-boolean v7, v7, LJm;->o:Z

    move/from16 v19, v0

    iget-object v0, v1, LWU1;->o:Lv9;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    move/from16 v21, v19

    move-object/from16 v19, v0

    move/from16 v0, v17

    move/from16 v17, v7

    move/from16 v7, v16

    move/from16 v16, v21

    move-object/from16 v21, v18

    move-object/from16 v18, v1

    move-object/from16 v1, v21

    :try_start_5
    invoke-virtual/range {v2 .. v19}, LS00;->a(Lvh0;Ljava/lang/Object;LKF0;IILjava/lang/Class;Ljava/lang/Class;Lbs1;LnU;LVs;ZZLBg1;ZZLWU1;Lv9;)LjU;

    move-result-object v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    move-object/from16 v3, v18

    :try_start_6
    iput-object v2, v3, LWU1;->q:LjU;

    iget v2, v3, LWU1;->A:I

    if-eq v2, v0, :cond_5

    const/4 v0, 0x0

    iput-object v0, v3, LWU1;->q:LjU;

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_4

    :cond_5
    :goto_3
    if-eqz v20, :cond_6

    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v2, p1

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v4, v3, LWU1;->r:J

    invoke-static {v4, v5}, LwS0;->a(J)D

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, LWU1;->g(Ljava/lang/String;)V

    :cond_6
    monitor-exit v1

    return-void

    :catchall_2
    move-exception v0

    move-object/from16 v3, v18

    goto :goto_4

    :catchall_3
    move-exception v0

    move-object v3, v1

    move-object/from16 v1, v18

    goto :goto_4

    :catchall_4
    move-exception v0

    move-object v3, v1

    move-object v1, v15

    goto :goto_4

    :catchall_5
    move-exception v0

    move-object v3, v1

    move-object v1, v12

    goto :goto_4

    :catchall_6
    move-exception v0

    move-object v3, v1

    move-object v1, v9

    :goto_4
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    throw v0
.end method

.method public final pause()V
    .locals 2

    iget-object v0, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0}, LWU1;->isRunning()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, LWU1;->clear()V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, LWU1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LWU1;->f:Ljava/lang/Object;

    iget-object v2, p0, LWU1;->g:Ljava/lang/Class;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "[model="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", transcodeClass="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method
