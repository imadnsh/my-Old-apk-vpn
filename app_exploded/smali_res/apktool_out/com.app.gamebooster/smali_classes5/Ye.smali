.class public final LYe;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LZf0;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LYe;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, LYe;->d:Z

    .line 4
    iput-boolean v0, p0, LYe;->e:Z

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LYe;->f:Z

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, LYe;->b:Ljava/lang/Object;

    .line 7
    sget-boolean v0, LaX;->c:Z

    if-eqz v0, :cond_0

    new-instance v0, LaX;

    invoke-direct {v0}, LaX;-><init>()V

    goto :goto_0

    :cond_0
    sget-object v0, LaX;->b:LaX;

    .line 8
    :goto_0
    iput-object v0, p0, LYe;->c:Ljava/lang/Object;

    if-eqz p1, :cond_1

    .line 9
    invoke-virtual {p0, p1}, LYe;->j(LbX;)V

    :cond_1
    return-void
.end method

.method public synthetic constructor <init>(Landroid/widget/TextView;I)V
    .locals 0

    .line 1
    iput p2, p0, LYe;->a:I

    const/4 p2, 0x0

    iput-object p2, p0, LYe;->b:Ljava/lang/Object;

    iput-object p2, p0, LYe;->c:Ljava/lang/Object;

    const/4 p2, 0x0

    iput-boolean p2, p0, LYe;->d:Z

    iput-boolean p2, p0, LYe;->e:Z

    iput-object p1, p0, LYe;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    iget-object v0, p0, LYe;->g:Ljava/lang/Object;

    check-cast v0, Landroid/widget/CompoundButton;

    invoke-virtual {v0}, Landroid/widget/CompoundButton;->getButtonDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-boolean v2, p0, LYe;->d:Z

    if-nez v2, :cond_0

    iget-boolean v2, p0, LYe;->e:Z

    if-eqz v2, :cond_4

    :cond_0
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iget-boolean v2, p0, LYe;->d:Z

    if-eqz v2, :cond_1

    iget-object v2, p0, LYe;->b:Ljava/lang/Object;

    check-cast v2, Landroid/content/res/ColorStateList;

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    :cond_1
    iget-boolean v2, p0, LYe;->e:Z

    if-eqz v2, :cond_2

    iget-object v2, p0, LYe;->c:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    :cond_2
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    :cond_3
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_4
    return-void
.end method

.method public b()V
    .locals 3

    iget-object v0, p0, LYe;->g:Ljava/lang/Object;

    check-cast v0, LXe;

    invoke-virtual {v0}, Landroid/widget/CheckedTextView;->getCheckMarkDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-boolean v2, p0, LYe;->d:Z

    if-nez v2, :cond_0

    iget-boolean v2, p0, LYe;->e:Z

    if-eqz v2, :cond_4

    :cond_0
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iget-boolean v2, p0, LYe;->d:Z

    if-eqz v2, :cond_1

    iget-object v2, p0, LYe;->b:Ljava/lang/Object;

    check-cast v2, Landroid/content/res/ColorStateList;

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    :cond_1
    iget-boolean v2, p0, LYe;->e:Z

    if-eqz v2, :cond_2

    iget-object v2, p0, LYe;->c:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    :cond_2
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    :cond_3
    invoke-virtual {v0, v1}, LXe;->setCheckMarkDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_4
    return-void
.end method

.method public c()V
    .locals 11

    iget-boolean v0, p0, LYe;->d:Z

    if-eqz v0, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-object v0, p0, LYe;->c:Ljava/lang/Object;

    check-cast v0, LaX;

    sget-object v1, LZW;->g:LZW;

    invoke-virtual {v0, v1}, LaX;->a(LZW;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LYe;->d:Z

    iget-object v2, p0, LYe;->b:Ljava/lang/Object;

    check-cast v2, LYW;

    if-eqz v2, :cond_b

    move-object v3, v2

    check-cast v3, Lw0;

    iget-object v2, v3, Lw0;->f:LZf0;

    if-eqz v2, :cond_b

    invoke-static {}, Lpe0;->F()V

    const/4 v2, 0x2

    sget-object v4, Lv50;->a:LW81;

    invoke-virtual {v4, v2}, LW81;->m(I)Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object v2, Lw0;->s:Ljava/lang/Class;

    const-string v4, "controller %x %s: onAttach: %s"

    invoke-static {v3}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v6, v3, Lw0;->h:Ljava/lang/String;

    iget-boolean v7, v3, Lw0;->k:Z

    if-eqz v7, :cond_1

    const-string v7, "request already submitted"

    goto :goto_0

    :cond_1
    const-string v7, "request needs submit"

    :goto_0
    invoke-static {v2, v4, v5, v6, v7}, Lv50;->n(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    iget-object v2, v3, Lw0;->a:LaX;

    invoke-virtual {v2, v1}, LaX;->a(LZW;)V

    iget-object v1, v3, Lw0;->f:LZf0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v3, Lw0;->b:LyQ;

    invoke-virtual {v1, v3}, LyQ;->b(LxQ;)V

    iput-boolean v0, v3, Lw0;->j:Z

    iget-boolean v0, v3, Lw0;->k:Z

    if-nez v0, :cond_a

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lpe0;->F()V

    move-object v1, v3

    check-cast v1, Lao1;

    invoke-static {}, Lpe0;->F()V

    :try_start_0
    iget-object v0, v1, Lao1;->u:LdZ0;

    const/4 v2, 0x0

    if-eqz v0, :cond_4

    iget-object v4, v1, Lao1;->v:LEo;

    if-nez v4, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {v0, v4}, LdZ0;->get(Ljava/lang/Object;)LAN;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LVy;

    invoke-interface {v4}, LVy;->W()LMv1;

    move-result-object v4

    check-cast v4, Lts0;

    iget-boolean v4, v4, Lts0;->c:Z

    if-nez v4, :cond_5

    invoke-virtual {v0}, LAN;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    :goto_1
    invoke-static {}, Lpe0;->F()V

    move-object v6, v2

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :cond_5
    invoke-static {}, Lpe0;->F()V

    move-object v6, v0

    :goto_2
    const/4 v0, 0x0

    const/4 v4, 0x1

    if-eqz v6, :cond_6

    invoke-static {}, Lpe0;->F()V

    iput-object v2, v3, Lw0;->m:LNJ;

    iput-boolean v4, v3, Lw0;->k:Z

    iput-boolean v0, v3, Lw0;->l:Z

    iget-object v0, v3, Lw0;->a:LaX;

    sget-object v2, LZW;->s:LZW;

    invoke-virtual {v0, v2}, LaX;->a(LZW;)V

    iget-object v0, v3, Lw0;->m:LNJ;

    invoke-virtual {v3, v6}, Lw0;->d(Ljava/lang/Object;)Ljr0;

    move-result-object v2

    invoke-virtual {v3, v0, v2}, Lw0;->o(LNJ;Ljr0;)V

    monitor-enter v1

    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    iget-object v4, v3, Lw0;->h:Ljava/lang/String;

    iget-object v5, v3, Lw0;->m:LNJ;

    const/4 v9, 0x1

    const/4 v10, 0x1

    const/high16 v7, 0x3f800000    # 1.0f

    const/4 v8, 0x1

    invoke-virtual/range {v3 .. v10}, Lw0;->l(Ljava/lang/String;LNJ;Ljava/lang/Object;FZZZ)V

    invoke-static {}, Lpe0;->F()V

    invoke-static {}, Lpe0;->F()V

    goto/16 :goto_5

    :catchall_1
    move-exception v0

    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0

    :cond_6
    iget-object v5, v3, Lw0;->a:LaX;

    sget-object v6, LZW;->j:LZW;

    invoke-virtual {v5, v6}, LaX;->a(LZW;)V

    iget-object v5, v3, Lw0;->f:LZf0;

    iget-object v6, v5, LZf0;->e:LK50;

    const/4 v7, 0x3

    invoke-virtual {v6, v7}, LK50;->d(I)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    if-nez v7, :cond_7

    goto :goto_3

    :cond_7
    iget v7, v6, LK50;->r:I

    add-int/2addr v7, v4

    iput v7, v6, LK50;->r:I

    const/4 v7, 0x0

    invoke-virtual {v5, v7}, LZf0;->i(F)V

    invoke-virtual {v6}, LK50;->c()V

    invoke-virtual {v6}, LK50;->a()V

    :goto_3
    iput-boolean v4, v3, Lw0;->k:Z

    iput-boolean v0, v3, Lw0;->l:Z

    invoke-static {}, Lpe0;->F()V

    sget-object v0, Lv50;->a:LW81;

    const/4 v4, 0x2

    invoke-virtual {v0, v4}, LW81;->m(I)Z

    move-result v0

    if-eqz v0, :cond_8

    const-class v0, Lao1;

    const-string v5, "controller %x: getDataSource"

    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v0, v5, v6}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_8
    iget-object v0, v1, Lao1;->w:Lm32;

    invoke-interface {v0}, Lm32;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LNJ;

    invoke-static {}, Lpe0;->F()V

    iput-object v0, v3, Lw0;->m:LNJ;

    invoke-virtual {v3, v0, v2}, Lw0;->o(LNJ;Ljr0;)V

    sget-object v0, Lv50;->a:LW81;

    invoke-virtual {v0, v4}, LW81;->m(I)Z

    move-result v0

    if-eqz v0, :cond_9

    sget-object v0, Lw0;->s:Ljava/lang/Class;

    const-string v1, "controller %x %s: submitRequest: dataSource: %x"

    invoke-static {v3}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v4, v3, Lw0;->h:Ljava/lang/String;

    iget-object v5, v3, Lw0;->m:LNJ;

    invoke-static {v5}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v0, v1, v2, v4, v5}, Lv50;->n(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_9
    iget-object v0, v3, Lw0;->h:Ljava/lang/String;

    iget-object v1, v3, Lw0;->m:LNJ;

    invoke-interface {v1}, LNJ;->a()Z

    move-result v1

    new-instance v2, Lu0;

    invoke-direct {v2, v3, v0, v1}, Lu0;-><init>(Lw0;Ljava/lang/String;Z)V

    iget-object v0, v3, Lw0;->m:LNJ;

    iget-object v1, v3, Lw0;->c:Ljava/util/concurrent/Executor;

    check-cast v0, Lt0;

    invoke-virtual {v0, v2, v1}, Lt0;->k(LHK;Ljava/util/concurrent/Executor;)V

    invoke-static {}, Lpe0;->F()V

    goto :goto_5

    :goto_4
    invoke-static {}, Lpe0;->F()V

    throw v0

    :cond_a
    :goto_5
    invoke-static {}, Lpe0;->F()V

    :cond_b
    :goto_6
    return-void
.end method

.method public d()V
    .locals 1

    iget-boolean v0, p0, LYe;->e:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LYe;->f:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LYe;->c()V

    return-void

    :cond_0
    invoke-virtual {p0}, LYe;->e()V

    return-void
.end method

.method public e()V
    .locals 7

    iget-boolean v0, p0, LYe;->d:Z

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object v0, p0, LYe;->c:Ljava/lang/Object;

    check-cast v0, LaX;

    sget-object v1, LZW;->h:LZW;

    invoke-virtual {v0, v1}, LaX;->a(LZW;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, LYe;->d:Z

    invoke-virtual {p0}, LYe;->f()Z

    move-result v2

    if-eqz v2, :cond_6

    iget-object v2, p0, LYe;->b:Ljava/lang/Object;

    check-cast v2, LYW;

    check-cast v2, Lw0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lpe0;->F()V

    const/4 v3, 0x2

    sget-object v4, Lv50;->a:LW81;

    invoke-virtual {v4, v3}, LW81;->m(I)Z

    move-result v3

    if-eqz v3, :cond_1

    sget-object v3, Lw0;->s:Ljava/lang/Class;

    const-string v4, "controller %x %s: onDetach"

    invoke-static {v2}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v6, v2, Lw0;->h:Ljava/lang/String;

    invoke-static {v3, v4, v5, v6}, Lv50;->m(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_1
    iget-object v3, v2, Lw0;->a:LaX;

    invoke-virtual {v3, v1}, LaX;->a(LZW;)V

    iput-boolean v0, v2, Lw0;->j:Z

    iget-object v1, v2, Lw0;->b:LyQ;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-virtual {v3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v4

    if-ne v3, v4, :cond_4

    iget-object v3, v1, LyQ;->b:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-object v4, v1, LyQ;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    monitor-exit v3

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_2
    iget-object v4, v1, LyQ;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v1, LyQ;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v4, 0x1

    if-ne v2, v4, :cond_3

    move v0, v4

    :cond_3
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_5

    iget-object v0, v1, LyQ;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    iget-object v1, v1, LyQ;->f:Ljava/lang/Object;

    check-cast v1, LW3;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_1

    :goto_0
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_4
    invoke-virtual {v2}, Lw0;->m()V

    :cond_5
    :goto_1
    invoke-static {}, Lpe0;->F()V

    :cond_6
    :goto_2
    return-void
.end method

.method public f()Z
    .locals 2

    iget-object v0, p0, LYe;->b:Ljava/lang/Object;

    check-cast v0, LYW;

    if-eqz v0, :cond_0

    check-cast v0, Lw0;

    iget-object v0, v0, Lw0;->f:LZf0;

    iget-object v1, p0, LYe;->g:Ljava/lang/Object;

    check-cast v1, LbX;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public g(Landroid/util/AttributeSet;I)V
    .locals 10

    iget-object v0, p0, LYe;->g:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroid/widget/CompoundButton;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v8, 0x0

    sget-object v3, Lcw1;->m:[I

    invoke-static {p2, v8, v0, p1, v3}, LpI1;->n(IILandroid/content/Context;Landroid/util/AttributeSet;[I)LpI1;

    move-result-object v9

    iget-object v0, v9, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/TypedArray;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    iget-object v4, v9, LpI1;->c:Ljava/lang/Object;

    move-object v5, v4

    check-cast v5, Landroid/content/res/TypedArray;

    const/4 v7, 0x0

    move-object v4, p1

    move v6, p2

    invoke-static/range {v1 .. v7}, Lxn2;->p(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    const/4 p1, 0x1

    :try_start_0
    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-virtual {v0, p1, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    :try_start_1
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p1, p2}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/CompoundButton;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :catch_0
    :cond_0
    :try_start_2
    invoke-virtual {v0, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {v0, v8, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p1, p2}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/CompoundButton;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_1
    :goto_0
    const/4 p1, 0x2

    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-virtual {v9, p1}, LpI1;->f(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/CompoundButton;->setButtonTintList(Landroid/content/res/ColorStateList;)V

    :cond_2
    const/4 p1, 0x3

    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_3

    const/4 p2, -0x1

    invoke-virtual {v0, p1, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    const/4 p2, 0x0

    invoke-static {p1, p2}, LWW;->c(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/CompoundButton;->setButtonTintMode(Landroid/graphics/PorterDuff$Mode;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_3
    invoke-virtual {v9}, LpI1;->p()V

    return-void

    :goto_1
    invoke-virtual {v9}, LpI1;->p()V

    throw p1
.end method

.method public h(Z)V
    .locals 2

    iget-boolean v0, p0, LYe;->f:Z

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYe;->c:Ljava/lang/Object;

    check-cast v0, LaX;

    if-eqz p1, :cond_1

    sget-object v1, LZW;->q:LZW;

    goto :goto_0

    :cond_1
    sget-object v1, LZW;->r:LZW;

    :goto_0
    invoke-virtual {v0, v1}, LaX;->a(LZW;)V

    iput-boolean p1, p0, LYe;->f:Z

    invoke-virtual {p0}, LYe;->d()V

    return-void
.end method

.method public i(LYW;)V
    .locals 4

    iget-object v0, p0, LYe;->c:Ljava/lang/Object;

    check-cast v0, LaX;

    iget-boolean v1, p0, LYe;->d:Z

    if-eqz v1, :cond_0

    invoke-virtual {p0}, LYe;->e()V

    :cond_0
    invoke-virtual {p0}, LYe;->f()Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v2, LZW;->d:LZW;

    invoke-virtual {v0, v2}, LaX;->a(LZW;)V

    iget-object v2, p0, LYe;->b:Ljava/lang/Object;

    check-cast v2, LYW;

    const/4 v3, 0x0

    check-cast v2, Lao1;

    invoke-virtual {v2, v3}, Lao1;->s(LbX;)V

    :cond_1
    iput-object p1, p0, LYe;->b:Ljava/lang/Object;

    if-eqz p1, :cond_2

    sget-object p1, LZW;->c:LZW;

    invoke-virtual {v0, p1}, LaX;->a(LZW;)V

    iget-object p1, p0, LYe;->b:Ljava/lang/Object;

    check-cast p1, LYW;

    iget-object v0, p0, LYe;->g:Ljava/lang/Object;

    check-cast v0, LbX;

    check-cast p1, Lao1;

    invoke-virtual {p1, v0}, Lao1;->s(LbX;)V

    goto :goto_0

    :cond_2
    sget-object p1, LZW;->e:LZW;

    invoke-virtual {v0, p1}, LaX;->a(LZW;)V

    :goto_0
    if-eqz v1, :cond_3

    invoke-virtual {p0}, LYe;->c()V

    :cond_3
    return-void
.end method

.method public j(LbX;)V
    .locals 3

    iget-object v0, p0, LYe;->c:Ljava/lang/Object;

    check-cast v0, LaX;

    sget-object v1, LZW;->a:LZW;

    invoke-virtual {v0, v1}, LaX;->a(LZW;)V

    invoke-virtual {p0}, LYe;->f()Z

    move-result v0

    iget-object v1, p0, LYe;->g:Ljava/lang/Object;

    check-cast v1, LbX;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    check-cast v1, LZf0;

    iget-object v1, v1, LZf0;->d:LyJ1;

    :goto_0
    if-eqz v1, :cond_1

    iput-object v2, v1, LyJ1;->e:LYe;

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LYe;->g:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LZf0;

    iget-object v1, v1, LZf0;->d:LyJ1;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    goto :goto_2

    :cond_3
    :goto_1
    const/4 v1, 0x1

    :goto_2
    invoke-virtual {p0, v1}, LYe;->h(Z)V

    iget-object v1, p0, LYe;->g:Ljava/lang/Object;

    check-cast v1, LbX;

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    check-cast v1, LZf0;

    iget-object v2, v1, LZf0;->d:LyJ1;

    :goto_3
    if-eqz v2, :cond_5

    iput-object p0, v2, LyJ1;->e:LYe;

    :cond_5
    if-eqz v0, :cond_6

    iget-object v0, p0, LYe;->b:Ljava/lang/Object;

    check-cast v0, LYW;

    check-cast v0, Lao1;

    invoke-virtual {v0, p1}, Lao1;->s(LbX;)V

    :cond_6
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget v0, p0, LYe;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-static {p0}, LC90;->j0(Ljava/lang/Object;)LjU;

    move-result-object v0

    const-string v1, "controllerAttached"

    iget-boolean v2, p0, LYe;->d:Z

    invoke-virtual {v0, v1, v2}, LjU;->e(Ljava/lang/String;Z)V

    const-string v1, "holderAttached"

    iget-boolean v2, p0, LYe;->e:Z

    invoke-virtual {v0, v1, v2}, LjU;->e(Ljava/lang/String;Z)V

    const-string v1, "drawableVisible"

    iget-boolean v2, p0, LYe;->f:Z

    invoke-virtual {v0, v1, v2}, LjU;->e(Ljava/lang/String;Z)V

    iget-object v1, p0, LYe;->c:Ljava/lang/Object;

    check-cast v1, LaX;

    iget-object v1, v1, LaX;->a:Ljava/util/concurrent/ArrayBlockingQueue;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "events"

    invoke-virtual {v0, v1, v2}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LjU;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
