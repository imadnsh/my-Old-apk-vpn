.class public abstract Lw0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYW;
.implements LxQ;


# static fields
.field public static final q:Ljava/util/Map;

.field public static final r:Ljava/util/Map;

.field public static final s:Ljava/lang/Class;


# instance fields
.field public final a:LaX;

.field public final b:LyQ;

.field public final c:Ljava/util/concurrent/Executor;

.field public d:LIF;

.field public final e:LAc0;

.field public f:LZf0;

.field public g:LaM;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/Object;

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:LNJ;

.field public n:Ljava/lang/Object;

.field public o:Z

.field public p:Landroid/graphics/drawable/Drawable;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const-string v0, "component_tag"

    const-string v1, "drawee"

    invoke-static {v0, v1}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lw0;->q:Ljava/util/Map;

    const-string v0, "origin_sub"

    const-string v1, "shortcut"

    const-string v2, "origin"

    const-string v3, "memory_bitmap"

    invoke-static {v2, v3, v0, v1}, Lss0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lw0;->r:Ljava/util/Map;

    const-class v0, Lw0;

    sput-object v0, Lw0;->s:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(LyQ;Ljava/util/concurrent/Executor;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-boolean v0, LaX;->c:Z

    if-eqz v0, :cond_0

    new-instance v0, LaX;

    invoke-direct {v0}, LaX;-><init>()V

    goto :goto_0

    :cond_0
    sget-object v0, LaX;->b:LaX;

    :goto_0
    iput-object v0, p0, Lw0;->a:LaX;

    new-instance v0, LAc0;

    invoke-direct {v0}, LAc0;-><init>()V

    iput-object v0, p0, Lw0;->e:LAc0;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lw0;->o:Z

    iput-object p1, p0, Lw0;->b:LyQ;

    iput-object p2, p0, Lw0;->c:Ljava/util/concurrent/Executor;

    const/4 p1, 0x0

    invoke-virtual {p0, p1, p1}, Lw0;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a(LIF;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lw0;->d:LIF;

    instance-of v1, v0, Lv0;

    if-eqz v1, :cond_0

    check-cast v0, Lv0;

    invoke-virtual {v0, p1}, LBc0;->b(LIF;)V

    return-void

    :cond_0
    if-eqz v0, :cond_1

    invoke-static {}, Lpe0;->F()V

    new-instance v1, Lv0;

    invoke-direct {v1}, LBc0;-><init>()V

    invoke-virtual {v1, v0}, LBc0;->b(LIF;)V

    invoke-virtual {v1, p1}, LBc0;->b(LIF;)V

    invoke-static {}, Lpe0;->F()V

    iput-object v1, p0, Lw0;->d:LIF;

    return-void

    :cond_1
    iput-object p1, p0, Lw0;->d:LIF;

    return-void
.end method

.method public abstract b(Ljava/lang/Object;)Landroid/graphics/drawable/Drawable;
.end method

.method public final c()LIF;
    .locals 1

    iget-object v0, p0, Lw0;->d:LIF;

    if-nez v0, :cond_0

    sget-object v0, Llm;->a:Llm;

    :cond_0
    return-object v0
.end method

.method public abstract d(Ljava/lang/Object;)Ljr0;
.end method

.method public final e()LZf0;
    .locals 3

    iget-object v0, p0, Lw0;->f:LZf0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "mSettableDraweeHierarchy is null; Caller context: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lw0;->i:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final declared-synchronized f(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 4

    monitor-enter p0

    :try_start_0
    invoke-static {}, Lpe0;->F()V

    iget-object v0, p0, Lw0;->a:LaX;

    sget-object v1, LZW;->f:LZW;

    invoke-virtual {v0, v1}, LaX;->a(LZW;)V

    iget-boolean v0, p0, Lw0;->o:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lw0;->b:LyQ;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, LyQ;->b(LxQ;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lw0;->j:Z

    invoke-virtual {p0}, Lw0;->n()V

    iget-object v0, p0, Lw0;->d:LIF;

    instance-of v1, v0, Lv0;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    check-cast v0, Lv0;

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v1, v0, LBc0;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw p1

    :cond_1
    iput-object v2, p0, Lw0;->d:LIF;

    :goto_1
    iget-object v0, p0, Lw0;->f:LZf0;

    if-eqz v0, :cond_2

    iget-object v1, v0, LZf0;->f:LEc0;

    iget-object v3, v0, LZf0;->a:Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {v1, v3}, LEc0;->u(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, LZf0;->g()V

    iget-object v0, p0, Lw0;->f:LZf0;

    iget-object v0, v0, LZf0;->d:LyJ1;

    iput-object v2, v0, LyJ1;->d:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    iput-object v2, p0, Lw0;->f:LZf0;

    :cond_2
    iput-object v2, p0, Lw0;->g:LaM;

    sget-object v0, Lv50;->a:LW81;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, LW81;->m(I)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Lw0;->s:Ljava/lang/Class;

    const-string v1, "controller %x %s -> %s: initialize"

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v3, p0, Lw0;->h:Ljava/lang/String;

    invoke-static {v0, v1, v2, v3, p2}, Lv50;->n(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_3
    iput-object p2, p0, Lw0;->h:Ljava/lang/String;

    iput-object p1, p0, Lw0;->i:Ljava/lang/Object;

    invoke-static {}, Lpe0;->F()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit p0

    return-void

    :goto_2
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public final g(Ljava/lang/String;LNJ;)Z
    .locals 1

    if-nez p2, :cond_0

    iget-object v0, p0, Lw0;->m:LNJ;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lw0;->h:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lw0;->m:LNJ;

    if-ne p2, p1, :cond_1

    iget-boolean p1, p0, Lw0;->k:Z

    if-eqz p1, :cond_1

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final h(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 4

    sget-object v0, Lv50;->a:LW81;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, LW81;->m(I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v2, p0, Lw0;->h:Ljava/lang/String;

    sget-object v3, Lv50;->a:LW81;

    invoke-virtual {v3, v1}, LW81;->m(I)Z

    move-result v3

    if-eqz v3, :cond_0

    sget-object v3, Lw0;->s:Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    filled-new-array {v0, v2, p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x0

    const-string v0, "controller %x %s: %s: failure: %s"

    invoke-static {p2, v0, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, v3, p1}, LW81;->n(ILjava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 5

    sget-object v0, Lv50;->a:LW81;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, LW81;->m(I)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v2, p0, Lw0;->h:Ljava/lang/String;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    goto :goto_0

    :cond_0
    const-string v3, "<null>"

    :goto_0
    check-cast p1, LAN;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LAN;->A()Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object p1, p1, LAN;->b:LBT1;

    invoke-virtual {p1}, LBT1;->a()Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {v0, v2, p2, v3, p1}, [Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv50;->a:LW81;

    invoke-virtual {p2, v1}, LW81;->m(I)Z

    move-result p2

    if-eqz p2, :cond_2

    sget-object p2, Lw0;->s:Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    const-string v2, "controller %x %s: %s: image: %s %x"

    invoke-static {v0, v2, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p2, p1}, LW81;->n(ILjava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-void
.end method

.method public final j()LQ71;
    .locals 4

    iget-object v0, p0, Lw0;->f:LZf0;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    const/4 v2, 0x2

    invoke-virtual {v0, v2}, LZf0;->e(I)LPW;

    move-result-object v3

    instance-of v3, v3, LTL1;

    if-nez v3, :cond_0

    move-object v3, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v2}, LZf0;->f(I)LTL1;

    move-result-object v3

    iget-object v3, v3, LTL1;->d:LWL1;

    :goto_0
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    invoke-virtual {v0, v2}, LZf0;->e(I)LPW;

    move-result-object v3

    instance-of v3, v3, LTL1;

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0, v2}, LZf0;->f(I)LTL1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_2
    :goto_1
    iget-object v0, p0, Lw0;->f:LZf0;

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    iget-object v0, v0, LZf0;->d:LyJ1;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v1

    :goto_2
    iget-object v0, p0, Lw0;->i:Ljava/lang/Object;

    const-string v2, "componentAttribution"

    sget-object v3, Lw0;->q:Ljava/util/Map;

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "shortcutAttribution"

    sget-object v3, Lw0;->r:Ljava/util/Map;

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LQ71;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    :cond_4
    iput-object v0, v2, LQ71;->a:Ljava/lang/Object;

    return-object v2
.end method

.method public final k(Ljava/lang/String;LNJ;Ljava/lang/Throwable;Z)V
    .locals 3

    invoke-static {}, Lpe0;->F()V

    invoke-virtual {p0, p1, p2}, Lw0;->g(Ljava/lang/String;LNJ;)Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "ignore_old_datasource @ onFailure"

    invoke-virtual {p0, p1, p3}, Lw0;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-interface {p2}, LNJ;->close()Z

    invoke-static {}, Lpe0;->F()V

    return-void

    :cond_0
    if-eqz p4, :cond_1

    sget-object p1, LZW;->m:LZW;

    goto :goto_0

    :cond_1
    sget-object p1, LZW;->n:LZW;

    :goto_0
    iget-object p2, p0, Lw0;->a:LaX;

    invoke-virtual {p2, p1}, LaX;->a(LZW;)V

    iget-object p1, p0, Lw0;->e:LAc0;

    if-eqz p4, :cond_4

    const-string p2, "final_failed @ onFailure"

    invoke-virtual {p0, p2, p3}, Lw0;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p2, 0x0

    iput-object p2, p0, Lw0;->m:LNJ;

    const/4 p2, 0x1

    iput-boolean p2, p0, Lw0;->l:Z

    iget-object p4, p0, Lw0;->f:LZf0;

    if-eqz p4, :cond_3

    iget-object v0, p4, LZf0;->e:LK50;

    iget v1, v0, LK50;->r:I

    add-int/2addr v1, p2

    iput v1, v0, LK50;->r:I

    invoke-virtual {p4}, LZf0;->c()V

    const/4 v1, 0x5

    invoke-virtual {v0, v1}, LK50;->d(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {p4, v1}, LZf0;->b(I)V

    goto :goto_1

    :cond_2
    invoke-virtual {p4, p2}, LZf0;->b(I)V

    :goto_1
    invoke-virtual {v0}, LK50;->a()V

    :cond_3
    invoke-virtual {p0}, Lw0;->j()LQ71;

    move-result-object p2

    invoke-virtual {p0}, Lw0;->c()LIF;

    move-result-object p4

    iget-object v0, p0, Lw0;->h:Ljava/lang/String;

    invoke-interface {p4, v0, p3}, LIF;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p4, p0, Lw0;->h:Ljava/lang/String;

    invoke-virtual {p1, p4, p3, p2}, LAc0;->a(Ljava/lang/String;Ljava/lang/Throwable;LQ71;)V

    goto :goto_2

    :cond_4
    const-string p2, "intermediate_failed @ onFailure"

    invoke-virtual {p0, p2, p3}, Lw0;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0}, Lw0;->c()LIF;

    move-result-object p2

    iget-object p4, p0, Lw0;->h:Ljava/lang/String;

    invoke-interface {p2, p4, p3}, LIF;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p2, p0, Lw0;->h:Ljava/lang/String;

    invoke-virtual {p1, p2}, LAc0;->c(Ljava/lang/String;)V

    :goto_2
    invoke-static {}, Lpe0;->F()V

    return-void
.end method

.method public final l(Ljava/lang/String;LNJ;Ljava/lang/Object;FZZZ)V
    .locals 5

    :try_start_0
    invoke-static {}, Lpe0;->F()V

    invoke-virtual {p0, p1, p2}, Lw0;->g(Ljava/lang/String;LNJ;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string p1, "ignore_old_datasource @ onNewResult"

    invoke-virtual {p0, p3, p1}, Lw0;->i(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, LAN;

    invoke-static {p3}, LAN;->h(LAN;)V

    invoke-interface {p2}, LNJ;->close()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lpe0;->F()V

    return-void

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_0
    :try_start_1
    iget-object v0, p0, Lw0;->a:LaX;

    if-eqz p5, :cond_1

    sget-object v1, LZW;->k:LZW;

    goto :goto_0

    :cond_1
    sget-object v1, LZW;->l:LZW;

    :goto_0
    invoke-virtual {v0, v1}, LaX;->a(LZW;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {p0, p3}, Lw0;->b(Ljava/lang/Object;)Landroid/graphics/drawable/Drawable;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v1, p0, Lw0;->n:Ljava/lang/Object;

    iget-object v2, p0, Lw0;->p:Landroid/graphics/drawable/Drawable;

    iput-object p3, p0, Lw0;->n:Ljava/lang/Object;

    iput-object v0, p0, Lw0;->p:Landroid/graphics/drawable/Drawable;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const-string v3, "release_previous_result @ onNewResult"

    const/high16 v4, 0x3f800000    # 1.0f

    if-eqz p5, :cond_2

    :try_start_4
    const-string p4, "set_final_result @ onNewResult"

    invoke-virtual {p0, p3, p4}, Lw0;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p4, 0x0

    iput-object p4, p0, Lw0;->m:LNJ;

    invoke-virtual {p0}, Lw0;->e()LZf0;

    move-result-object p4

    invoke-virtual {p4, v0, v4, p6}, LZf0;->h(Landroid/graphics/drawable/Drawable;FZ)V

    invoke-virtual {p0, p1, p3, p2}, Lw0;->p(Ljava/lang/String;Ljava/lang/Object;LNJ;)V

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_2
    if-eqz p7, :cond_3

    const-string p4, "set_temporary_result @ onNewResult"

    invoke-virtual {p0, p3, p4}, Lw0;->i(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lw0;->e()LZf0;

    move-result-object p4

    invoke-virtual {p4, v0, v4, p6}, LZf0;->h(Landroid/graphics/drawable/Drawable;FZ)V

    invoke-virtual {p0, p1, p3, p2}, Lw0;->p(Ljava/lang/String;Ljava/lang/Object;LNJ;)V

    goto :goto_1

    :cond_3
    const-string p2, "set_intermediate_result @ onNewResult"

    invoke-virtual {p0, p3, p2}, Lw0;->i(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lw0;->e()LZf0;

    move-result-object p2

    invoke-virtual {p2, v0, p4, p6}, LZf0;->h(Landroid/graphics/drawable/Drawable;FZ)V

    invoke-virtual {p0, p3}, Lw0;->d(Ljava/lang/Object;)Ljr0;

    move-result-object p2

    invoke-virtual {p0}, Lw0;->c()LIF;

    move-result-object p4

    invoke-interface {p4, p2, p1}, LIF;->a(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p4, p0, Lw0;->e:LAc0;

    invoke-virtual {p4, p2, p1}, LAc0;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_1
    if-eqz v2, :cond_4

    if-eq v2, v0, :cond_4

    :try_start_5
    instance-of p1, v2, LXW;

    if-eqz p1, :cond_4

    check-cast v2, LXW;

    invoke-interface {v2}, LXW;->a()V

    :cond_4
    if-eqz v1, :cond_5

    if-eq v1, p3, :cond_5

    invoke-virtual {p0, v1, v3}, Lw0;->i(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, LAN;

    invoke-static {v1}, LAN;->h(LAN;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :cond_5
    invoke-static {}, Lpe0;->F()V

    return-void

    :goto_2
    if-eqz v2, :cond_6

    if-eq v2, v0, :cond_6

    :try_start_6
    instance-of p2, v2, LXW;

    if-eqz p2, :cond_6

    check-cast v2, LXW;

    invoke-interface {v2}, LXW;->a()V

    :cond_6
    if-eqz v1, :cond_7

    if-eq v1, p3, :cond_7

    invoke-virtual {p0, v1, v3}, Lw0;->i(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, LAN;

    invoke-static {v1}, LAN;->h(LAN;)V

    :cond_7
    throw p1

    :catch_0
    move-exception p4

    const-string p6, "drawable_failed @ onNewResult"

    invoke-virtual {p0, p3, p6}, Lw0;->i(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, LAN;

    invoke-static {p3}, LAN;->h(LAN;)V

    invoke-virtual {p0, p1, p2, p4, p5}, Lw0;->k(Ljava/lang/String;LNJ;Ljava/lang/Throwable;Z)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    invoke-static {}, Lpe0;->F()V

    return-void

    :goto_3
    invoke-static {}, Lpe0;->F()V

    throw p1
.end method

.method public final m()V
    .locals 3

    iget-object v0, p0, Lw0;->a:LaX;

    sget-object v1, LZW;->i:LZW;

    invoke-virtual {v0, v1}, LaX;->a(LZW;)V

    iget-object v0, p0, Lw0;->f:LZf0;

    if-eqz v0, :cond_0

    iget-object v1, v0, LZf0;->f:LEc0;

    iget-object v2, v0, LZf0;->a:Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {v1, v2}, LEc0;->u(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, LZf0;->g()V

    :cond_0
    invoke-virtual {p0}, Lw0;->n()V

    return-void
.end method

.method public final n()V
    .locals 4

    iget-boolean v0, p0, Lw0;->k:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, Lw0;->k:Z

    iput-boolean v1, p0, Lw0;->l:Z

    iget-object v1, p0, Lw0;->m:LNJ;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {v1}, LNJ;->close()Z

    iput-object v2, p0, Lw0;->m:LNJ;

    :cond_0
    iget-object v1, p0, Lw0;->p:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_1

    instance-of v3, v1, LXW;

    if-eqz v3, :cond_1

    check-cast v1, LXW;

    invoke-interface {v1}, LXW;->a()V

    :cond_1
    iput-object v2, p0, Lw0;->p:Landroid/graphics/drawable/Drawable;

    iget-object v1, p0, Lw0;->n:Ljava/lang/Object;

    if-eqz v1, :cond_2

    invoke-virtual {p0, v1}, Lw0;->d(Ljava/lang/Object;)Ljr0;

    const-string v1, "release"

    iget-object v3, p0, Lw0;->n:Ljava/lang/Object;

    invoke-virtual {p0, v3, v1}, Lw0;->i(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lw0;->n:Ljava/lang/Object;

    check-cast v1, LAN;

    invoke-static {v1}, LAN;->h(LAN;)V

    iput-object v2, p0, Lw0;->n:Ljava/lang/Object;

    :cond_2
    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lw0;->c()LIF;

    move-result-object v0

    iget-object v1, p0, Lw0;->h:Ljava/lang/String;

    invoke-interface {v0, v1}, LIF;->d(Ljava/lang/String;)V

    iget-object v0, p0, Lw0;->h:Ljava/lang/String;

    invoke-virtual {p0}, Lw0;->j()LQ71;

    move-result-object v1

    iget-object v2, p0, Lw0;->e:LAc0;

    invoke-virtual {v2, v1, v0}, LAc0;->e(LQ71;Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public final o(LNJ;Ljr0;)V
    .locals 2

    invoke-virtual {p0}, Lw0;->c()LIF;

    move-result-object p1

    iget-object p2, p0, Lw0;->h:Ljava/lang/String;

    iget-object v0, p0, Lw0;->i:Ljava/lang/Object;

    invoke-interface {p1, v0, p2}, LIF;->l(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lw0;->h:Ljava/lang/String;

    iget-object p2, p0, Lw0;->i:Ljava/lang/Object;

    invoke-virtual {p0}, Lw0;->j()LQ71;

    move-result-object v0

    iget-object v1, p0, Lw0;->e:LAc0;

    invoke-virtual {v1, p1, p2, v0}, LAc0;->f(Ljava/lang/String;Ljava/lang/Object;LQ71;)V

    return-void
.end method

.method public final p(Ljava/lang/String;Ljava/lang/Object;LNJ;)V
    .locals 2

    invoke-virtual {p0, p2}, Lw0;->d(Ljava/lang/Object;)Ljr0;

    move-result-object p2

    invoke-virtual {p0}, Lw0;->c()LIF;

    move-result-object p3

    iget-object v0, p0, Lw0;->p:Landroid/graphics/drawable/Drawable;

    instance-of v1, v0, Landroid/graphics/drawable/Animatable;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/graphics/drawable/Animatable;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-interface {p3, p1, p2, v0}, LIF;->j(Ljava/lang/String;Ljava/lang/Object;Landroid/graphics/drawable/Animatable;)V

    iget-object p3, p0, Lw0;->e:LAc0;

    invoke-virtual {p0}, Lw0;->j()LQ71;

    move-result-object v0

    invoke-virtual {p3, p1, p2, v0}, LAc0;->b(Ljava/lang/String;Ljava/lang/Object;LQ71;)V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    invoke-static {p0}, LC90;->j0(Ljava/lang/Object;)LjU;

    move-result-object v0

    const-string v1, "isAttached"

    iget-boolean v2, p0, Lw0;->j:Z

    invoke-virtual {v0, v1, v2}, LjU;->e(Ljava/lang/String;Z)V

    const-string v1, "isRequestSubmitted"

    iget-boolean v2, p0, Lw0;->k:Z

    invoke-virtual {v0, v1, v2}, LjU;->e(Ljava/lang/String;Z)V

    const-string v1, "hasFetchFailed"

    iget-boolean v2, p0, Lw0;->l:Z

    invoke-virtual {v0, v1, v2}, LjU;->e(Ljava/lang/String;Z)V

    iget-object v1, p0, Lw0;->n:Ljava/lang/Object;

    check-cast v1, LAN;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LAN;->A()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, LAN;->b:LBT1;

    invoke-virtual {v1}, LBT1;->a()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "fetchedImage"

    invoke-virtual {v0, v1, v2}, LjU;->d(ILjava/lang/String;)V

    iget-object v1, p0, Lw0;->a:LaX;

    iget-object v1, v1, LaX;->a:Ljava/util/concurrent/ArrayBlockingQueue;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "events"

    invoke-virtual {v0, v1, v2}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LjU;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
