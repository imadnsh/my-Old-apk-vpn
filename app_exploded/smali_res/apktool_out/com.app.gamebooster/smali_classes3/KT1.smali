.class public final LKT1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;
.implements LLd1;


# instance fields
.field public final a:LDM1;

.field public b:Z

.field public c:LZI;

.field public d:Z

.field public e:I

.field public f:I

.field public g:I

.field public final h:LIT1;

.field public final i:LIT1;

.field public j:Landroid/view/View;


# direct methods
.method public constructor <init>(LDM1;)V
    .locals 3

    const-string v0, "screen"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKT1;->a:LDM1;

    sget-object v0, LCG0;->n:LCG0;

    iput-object v0, p0, LKT1;->c:LZI;

    invoke-virtual {p1}, LDM1;->getSheetInitialDetentIndex()I

    move-result v0

    iput v0, p0, LKT1;->g:I

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object v0

    invoke-virtual {p1}, LDM1;->getSheetInitialDetentIndex()I

    move-result v1

    invoke-virtual {v0, v1}, LMT1;->e(I)I

    new-instance v0, LIT1;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LIT1;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LKT1;->h:LIT1;

    new-instance v1, LIT1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LIT1;-><init>(Ljava/lang/Object;I)V

    iput-object v1, p0, LKT1;->i:LIT1;

    invoke-virtual {p1}, LDM1;->getFragment()Landroidx/fragment/app/o;

    invoke-virtual {p1}, LDM1;->getFragment()Landroidx/fragment/app/o;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getLifecycle()LHN0;

    move-result-object v1

    invoke-virtual {v1, p0}, LHN0;->a(LWN0;)V

    invoke-virtual {p1}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t(LQp;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] Sheet delegate accepts screen with initialized sheet behaviour only."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static b(LKT1;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;LZI;I)V
    .locals 12

    const/4 v0, 0x2

    and-int/2addr p3, v0

    if-eqz p3, :cond_0

    sget-object p2, LCG0;->n:LCG0;

    :cond_0
    iget p3, p0, LKT1;->g:I

    iget-object v1, p0, LKT1;->i:LIT1;

    iget-object v2, p0, LKT1;->a:LDM1;

    invoke-virtual {p0}, LKT1;->e()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_16

    iget-boolean v4, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J:Z

    const/4 v5, 0x1

    if-eq v4, v5, :cond_1

    iput-boolean v5, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J:Z

    invoke-virtual {p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->N()V

    :cond_1
    iput-boolean v5, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->L:Z

    iget-object v4, p0, LKT1;->h:LIT1;

    invoke-virtual {p1, v4}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t(LQp;)V

    invoke-virtual {v2}, LDM1;->getFooter()LNM1;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v4, p1}, LNM1;->n(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V

    :cond_2
    instance-of v4, p2, LCG0;

    const-string v6, "[RNScreens] At least 3 detents required for halfExpandedRatio."

    const/4 v7, 0x3

    const-string v8, ". Expected at most 3."

    const-string v9, "[RNScreens] Invalid detent count "

    const/4 v10, 0x0

    if-eqz v4, :cond_8

    invoke-virtual {v2}, LDM1;->getSheetDetents()LMT1;

    move-result-object p2

    iget-object p2, p2, LMT1;->a:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    if-eq p2, v5, :cond_6

    if-eq p2, v0, :cond_5

    if-ne p2, v7, :cond_4

    invoke-virtual {v2}, LDM1;->getSheetDetents()LMT1;

    move-result-object p2

    invoke-virtual {p2, p3}, LMT1;->e(I)I

    move-result p2

    invoke-virtual {v2}, LDM1;->getSheetDetents()LMT1;

    move-result-object p3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p3, v10, v1}, LMT1;->b(II)I

    move-result p3

    invoke-virtual {v2}, LDM1;->getSheetDetents()LMT1;

    move-result-object v1

    iget-object v1, v1, LMT1;->a:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    if-lt v4, v7, :cond_3

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v4

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    div-double/2addr v4, v0

    double-to-float v0, v4

    invoke-virtual {v2}, LDM1;->getSheetDetents()LMT1;

    move-result-object v1

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v1, v4}, LMT1;->c(I)I

    move-result v1

    invoke-virtual {v2}, LDM1;->getSheetDetents()LMT1;

    move-result-object v4

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iget p0, p0, LKT1;->e:I

    invoke-virtual {v2}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result v5

    invoke-virtual {v4, v3, p0, v5}, LMT1;->a(IIZ)I

    move-result p0

    invoke-virtual {v2}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result v2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    move-object v3, p1

    invoke-static/range {v3 .. v9}, LeM;->v0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;)V

    return-void

    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-virtual {v2}, LDM1;->getSheetDetents()LMT1;

    move-result-object p1

    iget-object p1, p1, LMT1;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-static {p1, v9, v8}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    move-object v11, v2

    move-object v2, p1

    move-object p1, v11

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p0

    invoke-virtual {p0, p3}, LMT1;->e(I)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p2

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-virtual {p2, v10, p3}, LMT1;->b(II)I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p3, v0}, LMT1;->c(I)I

    move-result p3

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p1}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {v2, p0, p2, p3, p1}, LeM;->x0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V

    return-void

    :cond_6
    move-object v11, v2

    move-object v2, p1

    move-object p1, v11

    invoke-static {p1}, LCg2;->c0(LDM1;)Z

    move-result p0

    if-eqz p0, :cond_7

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LMT1;->d(LDM1;)I

    move-result p0

    goto :goto_0

    :cond_7
    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p0

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p0, p2}, LMT1;->c(I)I

    move-result p0

    :goto_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {p1}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {v2, p0, v5, p1}, LeM;->u0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;ZLjava/lang/Boolean;)V

    return-void

    :cond_8
    move-object v11, v2

    move-object v2, p1

    move-object p1, v11

    instance-of p3, p2, LKG0;

    if-eqz p3, :cond_f

    check-cast p2, LKG0;

    iget p0, p2, LKG0;->n:I

    if-eqz p0, :cond_9

    move v10, v5

    :cond_9
    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p0

    iget-object p0, p0, LMT1;->a:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    if-eq p0, v5, :cond_e

    if-eq p0, v0, :cond_c

    if-ne p0, v7, :cond_b

    if-eqz v10, :cond_a

    const/4 v7, 0x0

    const/16 v8, 0x3e

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v2 .. v8}, LeM;->w0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;I)V

    goto :goto_1

    :cond_a
    const/4 v7, 0x0

    const/16 v8, 0x3f

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v2 .. v8}, LeM;->w0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;I)V

    :goto_1
    invoke-virtual {v2, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t(LQp;)V

    return-void

    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p1

    iget-object p1, p1, LMT1;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-static {p1, v9, v8}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_c
    const/4 p0, 0x0

    if-eqz v10, :cond_d

    const/16 p1, 0xe

    invoke-static {v2, p0, p0, p0, p1}, LeM;->y0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;I)V

    goto :goto_2

    :cond_d
    const/16 p1, 0xf

    invoke-static {v2, p0, p0, p0, p1}, LeM;->y0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;I)V

    :goto_2
    invoke-virtual {v2, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t(LQp;)V

    return-void

    :cond_e
    invoke-virtual {v2, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t(LQp;)V

    return-void

    :cond_f
    instance-of p2, p2, LwG0;

    if-eqz p2, :cond_15

    iget-object p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Z:Ljava/util/ArrayList;

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p2

    iget-object p2, p2, LMT1;->a:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    if-eq p2, v5, :cond_13

    if-eq p2, v0, :cond_12

    if-ne p2, v7, :cond_11

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p2

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-virtual {p2, v10, p3}, LMT1;->b(II)I

    move-result p2

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p3

    iget-object p3, p3, LMT1;->a:Ljava/util/List;

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v1

    if-lt v1, v7, :cond_10

    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v4

    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    div-double/2addr v4, v0

    double-to-float p3, v4

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object v0

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, LMT1;->c(I)I

    move-result v0

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object v1

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iget p0, p0, LKT1;->e:I

    invoke-virtual {p1}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result v4

    invoke-virtual {v1, v3, p0, v4}, LMT1;->a(IIZ)I

    move-result p0

    invoke-virtual {p1}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result p1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const/4 v6, 0x1

    move-object v0, v2

    move-object v2, p2

    invoke-static/range {v0 .. v6}, LeM;->w0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;I)V

    return-void

    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_11
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p1

    iget-object p1, p1, LMT1;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-static {p1, v9, v8}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_12
    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p0

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p0, v10, p2}, LMT1;->b(II)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p2

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-virtual {p2, p3}, LMT1;->c(I)I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {p1}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {v2, p0, p2, p1, v5}, LeM;->y0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;I)V

    return-void

    :cond_13
    invoke-static {p1}, LCg2;->c0(LDM1;)Z

    move-result p0

    if-eqz p0, :cond_14

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LMT1;->d(LDM1;)I

    move-result p0

    goto :goto_3

    :cond_14
    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p0

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p0, p2}, LMT1;->c(I)I

    move-result p0

    :goto_3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {p1}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {v2, p0, v10, p1}, LeM;->u0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;ZLjava/lang/Boolean;)V

    return-void

    :cond_15
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_16
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "[RNScreens] Failed to find window height during bottom sheet behaviour configuration"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final a(Landroid/animation/AnimatorSet;ZLaN1;)V
    .locals 4

    new-instance v0, LGM1;

    new-instance v1, LOw2;

    const-string v2, "screen"

    iget-object v3, p0, LKT1;->a:LDM1;

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v3, v1, LOw2;->a:Ljava/lang/Object;

    if-eqz p2, :cond_0

    sget-object p2, LEM1;->a:LEM1;

    goto :goto_0

    :cond_0
    sget-object p2, LEM1;->b:LEM1;

    :goto_0
    invoke-direct {v0, p3, v1, p2}, LGM1;-><init>(LaN1;LOw2;LEM1;)V

    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    new-instance p2, Lv3;

    const/4 p3, 0x5

    invoke-direct {p2, p0, p3}, Lv3;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method

.method public final c()Landroid/view/inputmethod/InputMethodManager;
    .locals 2

    iget-object v0, p0, LKT1;->a:LDM1;

    invoke-virtual {v0}, LDM1;->getReactContext()LS92;

    move-result-object v0

    const-string v1, "input_method"

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Landroid/view/inputmethod/InputMethodManager;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final d()Ljava/lang/Integer;
    .locals 4

    iget-object v0, p0, LKT1;->a:LDM1;

    invoke-virtual {v0}, LDM1;->getContainer()LHM1;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {v0}, LDM1;->getReactContext()LS92;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    if-eqz v1, :cond_1

    iget v0, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    const/4 v3, 0x0

    if-lt v1, v2, :cond_3

    const-string v1, "window"

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Landroid/view/WindowManager;

    if-eqz v1, :cond_2

    check-cast v0, Landroid/view/WindowManager;

    goto :goto_0

    :cond_2
    move-object v0, v3

    :goto_0
    if-eqz v0, :cond_3

    invoke-static {v0}, LS2;->k(Landroid/view/WindowManager;)Landroid/view/WindowMetrics;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0}, LpA2;->d(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_3
    return-object v3
.end method

.method public final e()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, LKT1;->a:LDM1;

    invoke-virtual {v0}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LKT1;->d()Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, LKT1;->d()Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget v1, p0, LKT1;->e:I

    sub-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final f(F)V
    .locals 10

    iget v0, p0, LKT1;->f:I

    invoke-virtual {p0}, LKT1;->e()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_2

    iget-object v2, p0, LKT1;->a:LDM1;

    invoke-static {v2}, LCg2;->c0(LDM1;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v2}, LDM1;->getContentWrapper()LKM1;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    sub-int/2addr v1, v3

    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, LDM1;->getSheetDetents()LMT1;

    move-result-object v3

    iget-object v3, v3, LMT1;->a:Ljava/util/List;

    invoke-static {v3}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v4

    const-wide/16 v6, 0x0

    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    invoke-static/range {v4 .. v9}, Lfk0;->p(DDD)D

    move-result-wide v3

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v5

    int-to-double v5, v5

    mul-double/2addr v3, v5

    double-to-int v3, v3

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    sub-int/2addr v1, v3

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    :goto_1
    int-to-float v0, v0

    sub-float/2addr p1, v0

    invoke-virtual {v2, p1}, Landroid/view/View;->setTranslationY(F)V

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] Failed to find window height during bottom sheet behaviour configuration"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 8

    sget-object v0, LCG0;->n:LCG0;

    const-string v1, "v"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p2, LQt2;->a:LMt2;

    const/16 v1, 0x8

    invoke-virtual {p1, v1}, LMt2;->q(I)Z

    move-result v2

    invoke-virtual {p1, v1}, LMt2;->g(I)LSw0;

    move-result-object v1

    const-string v3, "getInsets(...)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v4, 0x207

    invoke-virtual {p1, v4}, LMt2;->g(I)LSw0;

    move-result-object v5

    invoke-static {v5, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0x80

    invoke-virtual {p1, v6}, LMt2;->g(I)LSw0;

    move-result-object p1

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget v3, v5, LSw0;->b:I

    iget p1, p1, LSw0;->b:I

    invoke-static {v3, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, LKT1;->e:I

    const/4 p1, 0x4

    const/4 v6, 0x0

    iget-object v7, p0, LKT1;->a:LDM1;

    if-eqz v2, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LKT1;->b:Z

    new-instance v0, LKG0;

    iget v1, v1, LSw0;->d:I

    invoke-direct {v0, v1}, LKG0;-><init>(I)V

    iput-object v0, p0, LKT1;->c:LZI;

    invoke-virtual {v7}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v1, p0, LKT1;->c:LZI;

    invoke-static {p0, v0, v1, p1}, LKT1;->b(LKT1;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;LZI;I)V

    goto :goto_1

    :cond_0
    invoke-virtual {v7}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v1

    if-eqz v1, :cond_2

    iget-boolean v7, p0, LKT1;->b:Z

    if-eqz v7, :cond_1

    sget-object v7, LwG0;->n:LwG0;

    invoke-static {p0, v1, v7, p1}, LKT1;->b(LKT1;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;LZI;I)V

    goto :goto_0

    :cond_1
    iget-object v7, p0, LKT1;->c:LZI;

    invoke-virtual {v7, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_2

    invoke-static {p0, v1, v0, p1}, LKT1;->b(LKT1;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;LZI;I)V

    :cond_2
    :goto_0
    iput-object v0, p0, LKT1;->c:LZI;

    iput-boolean v6, p0, LKT1;->b:Z

    :cond_3
    :goto_1
    if-nez v2, :cond_4

    iget v6, v5, LSw0;->d:I

    :cond_4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x22

    if-lt p1, v0, :cond_5

    new-instance p1, LDt2;

    invoke-direct {p1, p2}, LDt2;-><init>(LQt2;)V

    goto :goto_2

    :cond_5
    const/16 v0, 0x1f

    if-lt p1, v0, :cond_6

    new-instance p1, LCt2;

    invoke-direct {p1, p2}, LCt2;-><init>(LQt2;)V

    goto :goto_2

    :cond_6
    const/16 v0, 0x1e

    if-lt p1, v0, :cond_7

    new-instance p1, LBt2;

    invoke-direct {p1, p2}, LBt2;-><init>(LQt2;)V

    goto :goto_2

    :cond_7
    const/16 v0, 0x1d

    if-lt p1, v0, :cond_8

    new-instance p1, LAt2;

    invoke-direct {p1, p2}, LAt2;-><init>(LQt2;)V

    goto :goto_2

    :cond_8
    new-instance p1, Lyt2;

    invoke-direct {p1, p2}, Lyt2;-><init>(LQt2;)V

    :goto_2
    iget p2, v5, LSw0;->a:I

    iget v0, v5, LSw0;->c:I

    invoke-static {p2, v3, v0, v6}, LSw0;->c(IIII)LSw0;

    move-result-object p2

    invoke-virtual {p1, v4, p2}, LEt2;->c(ILSw0;)V

    invoke-virtual {p1}, LEt2;->b()LQt2;

    move-result-object p1

    const-string p2, "build(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public final onStateChanged(LXN0;LEN0;)V
    .locals 4

    sget-object p1, LJT1;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p1, p1, p2

    iget-object p2, p0, LKT1;->a:LDM1;

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq p1, v2, :cond_7

    const/4 v3, 0x2

    if-eq p1, v3, :cond_4

    const/4 p2, 0x3

    if-eq p1, p2, :cond_3

    const/4 p2, 0x4

    if-eq p1, p2, :cond_2

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object p1, p0, LKT1;->j:Landroid/view/View;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    invoke-virtual {p0}, LKT1;->c()Landroid/view/inputmethod/InputMethodManager;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2, p1, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    :cond_1
    iput-object v0, p0, LKT1;->j:Landroid/view/View;

    return-void

    :cond_2
    sget-object p1, LYw0;->b:Ljava/util/HashSet;

    invoke-virtual {p1, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    return-void

    :cond_3
    sget-object p1, LYw0;->a:LYw0;

    sget-object p1, LYw0;->b:Ljava/util/HashSet;

    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-void

    :cond_4
    sget-object p1, LYw0;->a:LYw0;

    invoke-virtual {p2}, LDM1;->getReactContext()LS92;

    move-result-object p2

    iget-object p2, p2, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p2}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p2

    const-string v0, "getDecorView(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-boolean v0, LYw0;->d:Z

    if-eqz v0, :cond_5

    sget-object v0, LYw0;->c:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_b

    :cond_5
    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p2, p1}, Lpn2;->m(Landroid/view/View;LLd1;)V

    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object p1, LYw0;->c:Ljava/lang/ref/WeakReference;

    sput-boolean v2, LYw0;->d:Z

    return-void

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "[RNScreens] Attempt to access activity on detached context"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    invoke-virtual {p2}, LDM1;->getReactContext()LS92;

    move-result-object p1

    iget-object p1, p1, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    if-nez p1, :cond_8

    goto :goto_1

    :cond_8
    invoke-virtual {p1}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_b

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    if-eqz p1, :cond_a

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_a

    sget-object v3, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object p1

    if-nez p1, :cond_9

    goto :goto_0

    :cond_9
    const/16 v0, 0x8

    iget-object p1, p1, LQt2;->a:LMt2;

    invoke-virtual {p1, v0}, LMt2;->q(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :goto_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    iput-object v2, p0, LKT1;->j:Landroid/view/View;

    :cond_a
    invoke-virtual {p2}, Landroid/view/View;->requestFocus()Z

    invoke-virtual {p0}, LKT1;->c()Landroid/view/inputmethod/InputMethodManager;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-virtual {v2}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object p2

    invoke-virtual {p1, p2, v1}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    :cond_b
    :goto_1
    return-void
.end method
