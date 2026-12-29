.class public final Lao1;
.super Lw0;
.source "SourceFile"


# instance fields
.field public final t:LHS;

.field public final u:LdZ0;

.field public v:LEo;

.field public w:Lm32;

.field public x:Z


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;LyQ;LqN;La91;Lxi2;LdZ0;)V
    .locals 0

    invoke-direct {p0, p2, p5}, Lw0;-><init>(LyQ;Ljava/util/concurrent/Executor;)V

    new-instance p2, LHS;

    invoke-direct {p2, p1, p3, p4}, LHS;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object p2, p0, Lao1;->t:LHS;

    iput-object p6, p0, Lao1;->u:LdZ0;

    return-void
.end method

.method public static q(Landroid/graphics/drawable/Drawable;)LTL1;
    .locals 3

    if-nez p0, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p0, LTL1;

    if-eqz v0, :cond_1

    check-cast p0, LTL1;

    return-object p0

    :cond_1
    instance-of v0, p0, LPW;

    if-eqz v0, :cond_2

    check-cast p0, LPW;

    invoke-interface {p0}, LPW;->q()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    invoke-static {p0}, Lao1;->q(Landroid/graphics/drawable/Drawable;)LTL1;

    move-result-object p0

    return-object p0

    :cond_2
    instance-of v0, p0, LK50;

    if-eqz v0, :cond_4

    check-cast p0, LK50;

    iget-object v0, p0, LK50;->c:[Landroid/graphics/drawable/Drawable;

    array-length v0, v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_4

    invoke-virtual {p0, v1}, LK50;->d(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-static {v2}, Lao1;->q(Landroid/graphics/drawable/Drawable;)LTL1;

    move-result-object v2

    if-eqz v2, :cond_3

    return-object v2

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)Landroid/graphics/drawable/Drawable;
    .locals 3

    check-cast p1, LAN;

    const-string v0, "Unrecognized image class: "

    :try_start_0
    invoke-static {}, Lpe0;->F()V

    invoke-static {p1}, LAN;->C(LAN;)Z

    move-result v1

    invoke-static {v1}, LGa2;->o(Z)V

    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVy;

    invoke-virtual {p0, p1}, Lao1;->r(LVy;)V

    iget-object v1, p0, Lao1;->t:LHS;

    invoke-virtual {v1, p1}, LHS;->b(LVy;)Landroid/graphics/drawable/Drawable;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    invoke-static {}, Lpe0;->F()V

    return-object v1

    :cond_0
    :try_start_1
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    invoke-static {}, Lpe0;->F()V

    throw p1
.end method

.method public final d(Ljava/lang/Object;)Ljr0;
    .locals 4

    check-cast p1, LAN;

    invoke-static {p1}, LAN;->C(LAN;)Z

    move-result v0

    invoke-static {v0}, LGa2;->o(Z)V

    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVy;

    check-cast p1, Lim;

    iget-object v0, p1, Lim;->b:Ljr0;

    if-nez v0, :cond_0

    new-instance v0, Ljr0;

    invoke-interface {p1}, LVy;->getWidth()I

    move-result v1

    invoke-interface {p1}, LVy;->getHeight()I

    move-result v2

    invoke-interface {p1}, LVy;->E()I

    invoke-virtual {p1}, Lim;->W()LMv1;

    iget-object v3, p1, Lim;->a:Ljava/util/HashMap;

    invoke-direct {v0, v1, v2, v3}, Ljr0;-><init>(IILjava/util/Map;)V

    iput-object v0, p1, Lim;->b:Ljr0;

    :cond_0
    iget-object p1, p1, Lim;->b:Ljr0;

    return-object p1
.end method

.method public final r(LVy;)V
    .locals 4

    iget-boolean v0, p0, Lao1;->x:Z

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v0, p0, Lw0;->g:LaM;

    if-nez v0, :cond_1

    new-instance v0, LaM;

    invoke-direct {v0}, LaM;-><init>()V

    new-instance v1, Lvr0;

    invoke-direct {v1, v0}, Lvr0;-><init>(LaM;)V

    invoke-virtual {p0, v1}, Lw0;->a(LIF;)V

    iput-object v0, p0, Lw0;->g:LaM;

    iget-object v1, p0, Lw0;->f:LZf0;

    if-eqz v1, :cond_1

    iget-object v1, v1, LZf0;->d:LyJ1;

    iput-object v0, v1, LyJ1;->d:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_1
    iget-object v0, p0, Lw0;->g:LaM;

    if-eqz v0, :cond_7

    iget-object v1, p0, Lw0;->h:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    const-string v1, "none"

    :goto_0
    iput-object v1, v0, LaM;->a:Ljava/lang/String;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    iget-object v1, p0, Lw0;->f:LZf0;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    iget-object v1, v1, LZf0;->d:LyJ1;

    invoke-static {v1}, Lao1;->q(Landroid/graphics/drawable/Drawable;)LTL1;

    move-result-object v1

    if-eqz v1, :cond_3

    iget-object v1, v1, LTL1;->d:LWL1;

    goto :goto_1

    :cond_3
    move-object v1, v2

    :goto_1
    iput-object v1, v0, LaM;->e:LWL1;

    iget-object v1, p0, Lw0;->i:Ljava/lang/Object;

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    :goto_2
    if-eqz v2, :cond_5

    const-string v1, "cc"

    iget-object v3, v0, LaM;->f:Ljava/util/HashMap;

    invoke-virtual {v3, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    if-eqz p1, :cond_6

    invoke-interface {p1}, LVy;->getWidth()I

    move-result v1

    invoke-interface {p1}, LVy;->getHeight()I

    move-result v2

    iput v1, v0, LaM;->b:I

    iput v2, v0, LaM;->c:I

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    invoke-interface {p1}, LVy;->E()I

    move-result p1

    iput p1, v0, LaM;->d:I

    return-void

    :cond_6
    invoke-virtual {v0}, LaM;->b()V

    :cond_7
    :goto_3
    return-void
.end method

.method public final s(LbX;)V
    .locals 4

    const/4 v0, 0x2

    sget-object v1, Lv50;->a:LW81;

    invoke-virtual {v1, v0}, LW81;->m(I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, Lw0;->h:Ljava/lang/String;

    sget-object v2, Lw0;->s:Ljava/lang/Class;

    const-string v3, "controller %x %s: setHierarchy: %s"

    invoke-static {v2, v3, v0, v1, p1}, Lv50;->n(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    if-eqz p1, :cond_1

    sget-object v0, LZW;->a:LZW;

    goto :goto_0

    :cond_1
    sget-object v0, LZW;->b:LZW;

    :goto_0
    iget-object v1, p0, Lw0;->a:LaX;

    invoke-virtual {v1, v0}, LaX;->a(LZW;)V

    iget-boolean v0, p0, Lw0;->k:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lw0;->b:LyQ;

    invoke-virtual {v0, p0}, LyQ;->b(LxQ;)V

    invoke-virtual {p0}, Lw0;->m()V

    :cond_2
    iget-object v0, p0, Lw0;->f:LZf0;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    iget-object v0, v0, LZf0;->d:LyJ1;

    iput-object v1, v0, LyJ1;->d:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    iput-object v1, p0, Lw0;->f:LZf0;

    :cond_3
    if-eqz p1, :cond_5

    instance-of v0, p1, LZf0;

    if-eqz v0, :cond_4

    check-cast p1, LZf0;

    iput-object p1, p0, Lw0;->f:LZf0;

    iget-object v0, p0, Lw0;->g:LaM;

    iget-object p1, p1, LZf0;->d:LyJ1;

    iput-object v0, p1, LyJ1;->d:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    goto :goto_1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :cond_5
    :goto_1
    invoke-virtual {p0, v1}, Lao1;->r(LVy;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    invoke-static {p0}, LC90;->j0(Ljava/lang/Object;)LjU;

    move-result-object v0

    const-string v1, "super"

    invoke-super {p0}, Lw0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "dataSourceSupplier"

    iget-object v2, p0, Lao1;->w:Lm32;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LjU;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
