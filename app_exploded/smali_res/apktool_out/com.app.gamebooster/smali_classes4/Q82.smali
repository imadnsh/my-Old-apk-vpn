.class public final LQ82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUo1;


# instance fields
.field public final a:Landroid/view/View;

.field public final b:LjU;

.field public final c:LuC;

.field public d:Z

.field public e:Lkotlin/jvm/functions/Function1;

.field public f:Lkotlin/jvm/functions/Function1;

.field public g:LB82;

.field public h:LZr0;

.field public final i:Ljava/util/ArrayList;

.field public final j:Ljava/lang/Object;

.field public k:Landroid/graphics/Rect;

.field public final l:LaI;

.field public final m:LX31;

.field public n:LeA1;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 5

    new-instance v0, LjU;

    invoke-direct {v0, p1}, LjU;-><init>(Landroid/view/View;)V

    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v1

    new-instance v2, LuC;

    const/4 v3, 0x3

    invoke-direct {v2, v1, v3}, LuC;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ82;->a:Landroid/view/View;

    iput-object v0, p0, LQ82;->b:LjU;

    iput-object v2, p0, LQ82;->c:LuC;

    sget-object p1, LLj1;->z:LLj1;

    iput-object p1, p0, LQ82;->e:Lkotlin/jvm/functions/Function1;

    sget-object p1, LLj1;->A:LLj1;

    iput-object p1, p0, LQ82;->f:Lkotlin/jvm/functions/Function1;

    new-instance p1, LB82;

    sget-wide v1, Lv92;->b:J

    const/4 v3, 0x4

    const-string v4, ""

    invoke-direct {p1, v4, v1, v2, v3}, LB82;-><init>(Ljava/lang/String;JI)V

    iput-object p1, p0, LQ82;->g:LB82;

    sget-object p1, LZr0;->g:LZr0;

    iput-object p1, p0, LQ82;->h:LZr0;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LQ82;->i:Ljava/util/ArrayList;

    sget-object p1, LOM0;->c:LOM0;

    new-instance v1, Lma;

    const/16 v2, 0x1c

    invoke-direct {v1, p0, v2}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LQ82;->j:Ljava/lang/Object;

    new-instance p1, LaI;

    invoke-direct {p1, p2, v0}, LaI;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;LjU;)V

    iput-object p1, p0, LQ82;->l:LaI;

    new-instance p1, LX31;

    const/16 p2, 0x10

    new-array p2, p2, [LP82;

    invoke-direct {p1, p2}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, LQ82;->m:LX31;

    return-void
.end method


# virtual methods
.method public final a(LB82;LZr0;LIb;LjG;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LQ82;->d:Z

    iput-object p1, p0, LQ82;->g:LB82;

    iput-object p2, p0, LQ82;->h:LZr0;

    iput-object p3, p0, LQ82;->e:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, LQ82;->f:Lkotlin/jvm/functions/Function1;

    sget-object p1, LP82;->a:LP82;

    invoke-virtual {p0, p1}, LQ82;->i(LP82;)V

    return-void
.end method

.method public final b()V
    .locals 1

    sget-object v0, LP82;->a:LP82;

    invoke-virtual {p0, v0}, LQ82;->i(LP82;)V

    return-void
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, LQ82;->d:Z

    sget-object v0, LLj1;->B:LLj1;

    iput-object v0, p0, LQ82;->e:Lkotlin/jvm/functions/Function1;

    sget-object v0, LLj1;->C:LLj1;

    iput-object v0, p0, LQ82;->f:Lkotlin/jvm/functions/Function1;

    const/4 v0, 0x0

    iput-object v0, p0, LQ82;->k:Landroid/graphics/Rect;

    sget-object v0, LP82;->b:LP82;

    invoke-virtual {p0, v0}, LQ82;->i(LP82;)V

    return-void
.end method

.method public final d(LB82;LB82;)V
    .locals 12

    iget-object v0, p0, LQ82;->g:LB82;

    iget-wide v0, v0, LB82;->b:J

    iget-wide v2, p2, LB82;->b:J

    invoke-static {v0, v1, v2, v3}, Lv92;->b(JJ)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, LQ82;->g:LB82;

    iget-object v0, v0, LB82;->c:Lv92;

    iget-object v2, p2, LB82;->c:Lv92;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    iput-object p2, p0, LQ82;->g:LB82;

    iget-object v2, p0, LQ82;->i:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    move v3, v1

    :goto_2
    if-ge v3, v2, :cond_3

    iget-object v4, p0, LQ82;->i:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/ref/WeakReference;

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LZD1;

    if-eqz v4, :cond_2

    iput-object p2, v4, LZD1;->d:LB82;

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_3
    iget-object v2, p0, LQ82;->l:LaI;

    iget-object v3, v2, LaI;->c:Ljava/lang/Object;

    monitor-enter v3

    const/4 v4, 0x0

    :try_start_0
    iput-object v4, v2, LaI;->j:LB82;

    iput-object v4, v2, LaI;->l:Lvd1;

    iput-object v4, v2, LaI;->k:Le92;

    sget-object v5, Li3;->J:Li3;

    iput-object v5, v2, LaI;->m:Lkotlin/jvm/functions/Function1;

    iput-object v4, v2, LaI;->n:LiE1;

    iput-object v4, v2, LaI;->o:LiE1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, -0x1

    if-eqz v2, :cond_6

    if-eqz v0, :cond_e

    iget-object p1, p0, LQ82;->b:LjU;

    iget-wide v0, p2, LB82;->b:J

    invoke-static {v0, v1}, Lv92;->f(J)I

    move-result v6

    iget-wide v0, p2, LB82;->b:J

    invoke-static {v0, v1}, Lv92;->e(J)I

    move-result v7

    iget-object p2, p0, LQ82;->g:LB82;

    iget-object p2, p2, LB82;->c:Lv92;

    if-eqz p2, :cond_4

    iget-wide v0, p2, Lv92;->a:J

    invoke-static {v0, v1}, Lv92;->f(J)I

    move-result p2

    move v8, p2

    goto :goto_3

    :cond_4
    move v8, v3

    :goto_3
    iget-object p2, p0, LQ82;->g:LB82;

    iget-object p2, p2, LB82;->c:Lv92;

    if-eqz p2, :cond_5

    iget-wide v0, p2, Lv92;->a:J

    invoke-static {v0, v1}, Lv92;->e(J)I

    move-result v3

    :cond_5
    move v9, v3

    iget-object p2, p1, LjU;->c:Ljava/lang/Object;

    invoke-interface {p2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p2

    move-object v4, p2

    check-cast v4, Landroid/view/inputmethod/InputMethodManager;

    iget-object p1, p1, LjU;->b:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, Landroid/view/View;

    invoke-virtual/range {v4 .. v9}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    return-void

    :cond_6
    if-eqz p1, :cond_8

    iget-object v0, p1, LB82;->a:Lwd;

    iget-object v0, v0, Lwd;->b:Ljava/lang/String;

    iget-object v2, p2, LB82;->a:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    iget-wide v4, p1, LB82;->b:J

    iget-wide v6, p2, LB82;->b:J

    invoke-static {v4, v5, v6, v7}, Lv92;->b(JJ)Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object p1, p1, LB82;->c:Lv92;

    iget-object p2, p2, LB82;->c:Lv92;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    :cond_7
    iget-object p1, p0, LQ82;->b:LjU;

    iget-object p2, p1, LjU;->c:Ljava/lang/Object;

    invoke-interface {p2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/view/inputmethod/InputMethodManager;

    iget-object p1, p1, LjU;->b:Ljava/lang/Object;

    check-cast p1, Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    return-void

    :cond_8
    iget-object p1, p0, LQ82;->i:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    :goto_4
    if-ge v1, p1, :cond_e

    iget-object p2, p0, LQ82;->i:Ljava/util/ArrayList;

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/ref/WeakReference;

    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LZD1;

    if-eqz p2, :cond_d

    iget-object v0, p0, LQ82;->g:LB82;

    iget-object v2, p0, LQ82;->b:LjU;

    iget-boolean v4, p2, LZD1;->h:Z

    if-nez v4, :cond_9

    goto :goto_7

    :cond_9
    iput-object v0, p2, LZD1;->d:LB82;

    iget-boolean v4, p2, LZD1;->f:Z

    if-eqz v4, :cond_a

    iget p2, p2, LZD1;->e:I

    invoke-static {v0}, LY51;->V(LB82;)Landroid/view/inputmethod/ExtractedText;

    move-result-object v4

    iget-object v5, v2, LjU;->c:Ljava/lang/Object;

    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/inputmethod/InputMethodManager;

    iget-object v6, v2, LjU;->b:Ljava/lang/Object;

    check-cast v6, Landroid/view/View;

    invoke-virtual {v5, v6, p2, v4}, Landroid/view/inputmethod/InputMethodManager;->updateExtractedText(Landroid/view/View;ILandroid/view/inputmethod/ExtractedText;)V

    :cond_a
    iget-object p2, v0, LB82;->c:Lv92;

    iget-wide v4, v0, LB82;->b:J

    if-eqz p2, :cond_b

    iget-wide v6, p2, Lv92;->a:J

    invoke-static {v6, v7}, Lv92;->f(J)I

    move-result p2

    move v10, p2

    goto :goto_5

    :cond_b
    move v10, v3

    :goto_5
    iget-object p2, v0, LB82;->c:Lv92;

    if-eqz p2, :cond_c

    iget-wide v6, p2, Lv92;->a:J

    invoke-static {v6, v7}, Lv92;->e(J)I

    move-result p2

    move v11, p2

    goto :goto_6

    :cond_c
    move v11, v3

    :goto_6
    invoke-static {v4, v5}, Lv92;->f(J)I

    move-result v8

    invoke-static {v4, v5}, Lv92;->e(J)I

    move-result v9

    iget-object p2, v2, LjU;->c:Ljava/lang/Object;

    invoke-interface {p2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p2

    move-object v6, p2

    check-cast v6, Landroid/view/inputmethod/InputMethodManager;

    iget-object p2, v2, LjU;->b:Ljava/lang/Object;

    move-object v7, p2

    check-cast v7, Landroid/view/View;

    invoke-virtual/range {v6 .. v11}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    :cond_d
    :goto_7
    add-int/lit8 v1, v1, 0x1

    goto :goto_4

    :cond_e
    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    monitor-exit v3

    throw p1
.end method

.method public final e()V
    .locals 1

    sget-object v0, LP82;->d:LP82;

    invoke-virtual {p0, v0}, LQ82;->i(LP82;)V

    return-void
.end method

.method public final f(LiE1;)V
    .locals 4

    new-instance v0, Landroid/graphics/Rect;

    iget v1, p1, LiE1;->a:F

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result v1

    iget v2, p1, LiE1;->b:F

    invoke-static {v2}, Lfk0;->l0(F)I

    move-result v2

    iget v3, p1, LiE1;->c:F

    invoke-static {v3}, Lfk0;->l0(F)I

    move-result v3

    iget p1, p1, LiE1;->d:F

    invoke-static {p1}, Lfk0;->l0(F)I

    move-result p1

    invoke-direct {v0, v1, v2, v3, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v0, p0, LQ82;->k:Landroid/graphics/Rect;

    iget-object p1, p0, LQ82;->i:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LQ82;->k:Landroid/graphics/Rect;

    if-eqz p1, :cond_0

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    iget-object p1, p0, LQ82;->a:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    :cond_0
    return-void
.end method

.method public final g()V
    .locals 1

    sget-object v0, LP82;->c:LP82;

    invoke-virtual {p0, v0}, LQ82;->i(LP82;)V

    return-void
.end method

.method public final h(LB82;Lvd1;Le92;LJ72;LiE1;LiE1;)V
    .locals 2

    iget-object v0, p0, LQ82;->l:LaI;

    iget-object v1, v0, LaI;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iput-object p1, v0, LaI;->j:LB82;

    iput-object p2, v0, LaI;->l:Lvd1;

    iput-object p3, v0, LaI;->k:Le92;

    iput-object p4, v0, LaI;->m:Lkotlin/jvm/functions/Function1;

    iput-object p5, v0, LaI;->n:LiE1;

    iput-object p6, v0, LaI;->o:LiE1;

    iget-boolean p1, v0, LaI;->e:Z

    if-nez p1, :cond_0

    iget-boolean p1, v0, LaI;->d:Z

    if-eqz p1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v0}, LaI;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1

    throw p1
.end method

.method public final i(LP82;)V
    .locals 1

    iget-object v0, p0, LQ82;->m:LX31;

    invoke-virtual {v0, p1}, LX31;->b(Ljava/lang/Object;)V

    iget-object p1, p0, LQ82;->n:LeA1;

    if-nez p1, :cond_0

    new-instance p1, LeA1;

    const/16 v0, 0x18

    invoke-direct {p1, p0, v0}, LeA1;-><init>(Ljava/lang/Object;I)V

    iget-object v0, p0, LQ82;->c:LuC;

    invoke-virtual {v0, p1}, LuC;->execute(Ljava/lang/Runnable;)V

    iput-object p1, p0, LQ82;->n:LeA1;

    :cond_0
    return-void
.end method
