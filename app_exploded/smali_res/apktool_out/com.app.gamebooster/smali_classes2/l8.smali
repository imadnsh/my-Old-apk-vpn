.class public final Ll8;
.super Lg11;
.source "SourceFile"

# interfaces
.implements Luq;
.implements LOP1;
.implements LTF0;
.implements LnJ0;
.implements Lze2;
.implements LJQ;


# instance fields
.field public final a:Lt7;

.field public final synthetic b:Landroidx/compose/ui/platform/AndroidComposeView;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 1

    iput-object p1, p0, Ll8;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-direct {p0}, Lg11;-><init>()V

    new-instance p1, Lt7;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, Lt7;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Ll8;->a:Lt7;

    return-void
.end method


# virtual methods
.method public final J(LYP1;)V
    .locals 0

    return-void
.end method

.method public final L(Landroid/view/KeyEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final T(Landroid/view/KeyEvent;)Z
    .locals 8

    sget-object v0, LPa0;->a:[I

    invoke-static {p1}, LQF0;->D(Landroid/view/KeyEvent;)J

    move-result-wide v0

    sget-wide v2, LLF0;->b:J

    invoke-static {v0, v1, v2, v3}, LLF0;->a(JJ)Z

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x2

    if-eqz v2, :cond_0

    new-instance v0, LHa0;

    invoke-direct {v0, v4}, LHa0;-><init>(I)V

    goto/16 :goto_5

    :cond_0
    sget-wide v5, LLF0;->c:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v0, LHa0;

    invoke-direct {v0, v3}, LHa0;-><init>(I)V

    goto/16 :goto_5

    :cond_1
    sget-wide v5, LLF0;->p:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {p1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    move-result v0

    if-eqz v0, :cond_2

    move v0, v4

    goto :goto_0

    :cond_2
    move v0, v3

    :goto_0
    new-instance v1, LHa0;

    invoke-direct {v1, v0}, LHa0;-><init>(I)V

    move-object v0, v1

    goto/16 :goto_5

    :cond_3
    sget-wide v5, LLF0;->g:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_4

    new-instance v0, LHa0;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LHa0;-><init>(I)V

    goto/16 :goto_5

    :cond_4
    sget-wide v5, LLF0;->f:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_5

    new-instance v0, LHa0;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LHa0;-><init>(I)V

    goto/16 :goto_5

    :cond_5
    sget-wide v5, LLF0;->d:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_d

    sget-wide v5, LLF0;->C:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_6

    goto :goto_4

    :cond_6
    sget-wide v5, LLF0;->e:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_c

    sget-wide v5, LLF0;->D:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_7

    goto :goto_3

    :cond_7
    sget-wide v5, LLF0;->h:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_b

    sget-wide v5, LLF0;->r:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_b

    sget-wide v5, LLF0;->E:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_8

    goto :goto_2

    :cond_8
    sget-wide v5, LLF0;->a:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_a

    sget-wide v5, LLF0;->u:J

    invoke-static {v0, v1, v5, v6}, LLF0;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_9

    goto :goto_1

    :cond_9
    const/4 v0, 0x0

    goto :goto_5

    :cond_a
    :goto_1
    new-instance v0, LHa0;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LHa0;-><init>(I)V

    goto :goto_5

    :cond_b
    :goto_2
    new-instance v0, LHa0;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LHa0;-><init>(I)V

    goto :goto_5

    :cond_c
    :goto_3
    new-instance v0, LHa0;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LHa0;-><init>(I)V

    goto :goto_5

    :cond_d
    :goto_4
    new-instance v0, LHa0;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LHa0;-><init>(I)V

    :goto_5
    const/4 v1, 0x0

    if-eqz v0, :cond_15

    iget v2, v0, LHa0;->a:I

    invoke-static {p1}, LQF0;->F(Landroid/view/KeyEvent;)I

    move-result p1

    if-ne p1, v4, :cond_15

    iget-object p1, p0, Ll8;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v5

    check-cast v5, LVa0;

    invoke-virtual {v5}, LVa0;->f()Ljb0;

    move-result-object v5

    if-eqz v5, :cond_e

    iget-boolean v5, v5, Ljb0;->a:Z

    if-ne v5, v3, :cond_e

    invoke-virtual {p1, v2}, Landroidx/compose/ui/platform/AndroidComposeView;->t(I)Z

    move-result v5

    if-eqz v5, :cond_e

    goto :goto_7

    :cond_e
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getEmbeddedViewFocusRect()LiE1;

    move-result-object v5

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v6

    new-instance v7, Lt7;

    invoke-direct {v7, v0, v3}, Lt7;-><init>(Ljava/lang/Object;I)V

    check-cast v6, LVa0;

    invoke-virtual {v6, v2, v5, v7}, LVa0;->e(ILiE1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_6

    :cond_f
    move v0, v3

    :goto_6
    if-eqz v0, :cond_10

    :goto_7
    return v3

    :cond_10
    if-ne v2, v3, :cond_11

    goto :goto_8

    :cond_11
    if-ne v2, v4, :cond_12

    goto :goto_8

    :cond_12
    move v3, v1

    :goto_8
    if-eqz v3, :cond_15

    invoke-static {v2}, LPa0;->c(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :cond_13
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    const-string v5, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v3, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getView()Landroid/view/View;

    move-result-object v5

    invoke-virtual {v0, v3, v5, v4}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_14

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    :cond_14
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object p1

    check-cast p1, LVa0;

    invoke-virtual {p1, v2}, LVa0;->h(I)Z

    move-result p1

    return p1

    :cond_15
    return v1
.end method

.method public final c()Ljava/lang/Object;
    .locals 1

    const-string v0, "androidx.compose.ui.layout.WindowInsetsRulers"

    return-object v0
.end method

.method public final i0(Lk91;Lf3;LAF;)Ljava/lang/Object;
    .locals 2

    const-wide/16 v0, 0x0

    invoke-virtual {p1, v0, v1}, Lk91;->W(J)J

    move-result-wide v0

    invoke-virtual {p2}, Lf3;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LiE1;

    if-eqz p1, :cond_0

    invoke-virtual {p1, v0, v1}, LiE1;->i(J)LiE1;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    new-instance p2, Landroid/graphics/Rect;

    iget p3, p1, LiE1;->a:F

    float-to-int p3, p3

    iget v0, p1, LiE1;->b:F

    float-to-int v0, v0

    iget v1, p1, LiE1;->c:F

    float-to-int v1, v1

    iget p1, p1, LiE1;->d:F

    float-to-int p1, p1

    invoke-direct {p2, p3, v0, v1, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    const/4 p1, 0x0

    iget-object p3, p0, Ll8;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p3, p2, p1}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;Z)Z

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 6

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget v1, p2, Leo1;->a:I

    iget v2, p2, Leo1;->b:I

    new-instance v5, Lk8;

    const/4 p3, 0x0

    invoke-direct {v5, p2, p3}, Lk8;-><init>(Leo1;I)V

    sget-object v3, Lt00;->a:Lt00;

    iget-object v4, p0, Ll8;->a:Lt7;

    move-object v0, p1

    invoke-interface/range {v0 .. v5}, LpX0;->j0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
