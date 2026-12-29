.class public final LZC1;
.super LTC1;
.source "SourceFile"

# interfaces
.implements LZB1;
.implements LWB1;
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public a:Lup2;

.field public b:Lxp2;

.field public c:LO01;

.field public d:D

.field public final e:Z

.field public final f:Z

.field public final g:LYC1;

.field public h:Landroid/view/ViewGroup;

.field public final i:Landroid/graphics/Rect;

.field public final j:Landroid/graphics/Rect;

.field public final k:Landroid/graphics/Rect;

.field public l:I

.field public m:I

.field public n:Z


# direct methods
.method public constructor <init>(LS92;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    sget-object p1, Lxp2;->a:Lxp2;

    iput-object p1, p0, LZC1;->b:Lxp2;

    sget-object p1, LZI;->f:LIA1;

    check-cast p1, LJA1;

    invoke-virtual {p1}, LJA1;->virtualViewPrerenderRatio()D

    move-result-wide v0

    iput-wide v0, p0, LZC1;->d:D

    invoke-virtual {p1}, LJA1;->enableVirtualViewDebugFeatures()Z

    move-result v0

    iput-boolean v0, p0, LZC1;->e:Z

    invoke-virtual {p1}, LJA1;->enableVirtualViewWindowFocusDetection()Z

    move-result p1

    iput-boolean p1, p0, LZC1;->f:Z

    new-instance p1, LYC1;

    invoke-direct {p1, p0}, LYC1;-><init>(LZC1;)V

    iput-object p1, p0, LZC1;->g:LYC1;

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, LZC1;->i:Landroid/graphics/Rect;

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, LZC1;->j:Landroid/graphics/Rect;

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, LZC1;->k:Landroid/graphics/Rect;

    return-void
.end method

.method private final getParentScrollView()Landroid/view/ViewGroup;
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LZC1;->l(Z)Landroid/view/ViewGroup;

    move-result-object v0

    return-object v0
.end method

.method public static k(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z
    .locals 2

    iget v0, p0, Landroid/graphics/Rect;->top:I

    iget v1, p1, Landroid/graphics/Rect;->bottom:I

    if-ge v0, v1, :cond_2

    iget v0, p1, Landroid/graphics/Rect;->top:I

    iget v1, p0, Landroid/graphics/Rect;->bottom:I

    if-lt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Landroid/graphics/Rect;->left:I

    iget v1, p1, Landroid/graphics/Rect;->right:I

    if-ge v0, v1, :cond_2

    iget p1, p1, Landroid/graphics/Rect;->left:I

    iget p0, p0, Landroid/graphics/Rect;->right:I

    if-lt p1, p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final getDebugLogEnabled$ReactAndroid_release()Z
    .locals 1

    iget-boolean v0, p0, LZC1;->e:Z

    return v0
.end method

.method public final getDetectWindowFocus$ReactAndroid_release()Z
    .locals 1

    iget-boolean v0, p0, LZC1;->f:Z

    return v0
.end method

.method public final getMode$ReactAndroid_release()Lup2;
    .locals 1

    iget-object v0, p0, LZC1;->a:Lup2;

    return-object v0
.end method

.method public final getModeChangeEmitter$ReactAndroid_release()LO01;
    .locals 1

    iget-object v0, p0, LZC1;->c:LO01;

    return-object v0
.end method

.method public final getNativeId$ReactAndroid_release()Ljava/lang/String;
    .locals 2

    const v0, 0x7f0a0359

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/String;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getPrerenderRatio$ReactAndroid_release()D
    .locals 2

    iget-wide v0, p0, LZC1;->d:D

    return-wide v0
.end method

.method public final getRenderState$ReactAndroid_release()Lxp2;
    .locals 1

    iget-object v0, p0, LZC1;->b:Lxp2;

    return-object v0
.end method

.method public final i(Z)V
    .locals 13

    iget-object v0, p0, LZC1;->c:LO01;

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v0, p0, LZC1;->h:Landroid/view/ViewGroup;

    if-nez v0, :cond_1

    goto/16 :goto_3

    :cond_1
    iget-boolean v1, p0, LZC1;->n:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    iput v2, p0, LZC1;->l:I

    iput v2, p0, LZC1;->m:I

    iput-boolean v2, p0, LZC1;->n:Z

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_3

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    instance-of v3, v1, Landroid/view/View;

    if-eqz v3, :cond_2

    iget v3, p0, LZC1;->l:I

    move-object v4, v1

    check-cast v4, Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    move-result v5

    add-int/2addr v5, v3

    iput v5, p0, LZC1;->l:I

    iget v3, p0, LZC1;->m:I

    invoke-virtual {v4}, Landroid/view/View;->getTop()I

    move-result v4

    add-int/2addr v4, v3

    iput v4, p0, LZC1;->m:I

    :cond_2
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    move-result v1

    iget v3, p0, LZC1;->l:I

    add-int/2addr v1, v3

    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result v3

    iget v4, p0, LZC1;->m:I

    add-int/2addr v3, v4

    invoke-virtual {p0}, Landroid/view/View;->getRight()I

    move-result v4

    iget v5, p0, LZC1;->l:I

    add-int/2addr v4, v5

    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    move-result v5

    iget v6, p0, LZC1;->m:I

    add-int/2addr v5, v6

    iget-object v6, p0, LZC1;->j:Landroid/graphics/Rect;

    invoke-virtual {v6, v1, v3, v4, v5}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v1, p0, LZC1;->k:Landroid/graphics/Rect;

    invoke-virtual {v0, v1}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    invoke-virtual {v6}, Landroid/graphics/Rect;->width()I

    move-result v0

    const-string v3, " threshold="

    const-string v4, " ["

    const-string v5, "ReactVirtualView:dispatchOnModeChangeIfNeeded"

    const-string v7, "]"

    const-string v8, "]["

    if-nez v0, :cond_4

    invoke-virtual {v6}, Landroid/graphics/Rect;->height()I

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    invoke-virtual {v1}, Landroid/graphics/Rect;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_5
    invoke-virtual {p0}, LZC1;->getDebugLogEnabled$ReactAndroid_release()Z

    move-result p1

    if-eqz p1, :cond_f

    invoke-virtual {v6}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "empty rects target="

    invoke-static {v1, p1, v3, v0}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p0}, LZC1;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v5, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_6
    if-eqz p1, :cond_8

    iget-object p1, p0, LZC1;->i:Landroid/graphics/Rect;

    invoke-virtual {p1}, Landroid/graphics/Rect;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p0}, LZC1;->getDebugLogEnabled$ReactAndroid_release()Z

    move-result p1

    if-eqz p1, :cond_f

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p1

    invoke-virtual {p0}, LZC1;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "no rect change ["

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v5, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_7
    invoke-virtual {p1, v6}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    :cond_8
    invoke-static {v6, v1}, LZC1;->k(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z

    move-result p1

    if-eqz p1, :cond_b

    iget-boolean p1, p0, LZC1;->f:Z

    if-eqz p1, :cond_a

    invoke-virtual {p0}, Landroid/view/View;->hasWindowFocus()Z

    move-result p1

    if-eqz p1, :cond_9

    sget-object p1, Lup2;->b:Lup2;

    goto :goto_2

    :cond_9
    sget-object p1, Lup2;->c:Lup2;

    goto :goto_2

    :cond_a
    sget-object p1, Lup2;->b:Lup2;

    goto :goto_2

    :cond_b
    iget-wide v9, p0, LZC1;->d:D

    const-wide/16 v11, 0x0

    cmpl-double p1, v9, v11

    if-lez p1, :cond_c

    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result p1

    neg-int p1, p1

    int-to-double v9, p1

    iget-wide v11, p0, LZC1;->d:D

    mul-double/2addr v9, v11

    double-to-int p1, v9

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v0

    neg-int v0, v0

    int-to-double v9, v0

    iget-wide v11, p0, LZC1;->d:D

    mul-double/2addr v9, v11

    double-to-int v0, v9

    invoke-virtual {v1, p1, v0}, Landroid/graphics/Rect;->inset(II)V

    invoke-static {v6, v1}, LZC1;->k(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z

    move-result p1

    goto :goto_1

    :cond_c
    move p1, v2

    :goto_1
    if-eqz p1, :cond_d

    sget-object p1, Lup2;->c:Lup2;

    goto :goto_2

    :cond_d
    sget-object p1, Lup2;->d:Lup2;

    invoke-virtual {v1}, Landroid/graphics/Rect;->setEmpty()V

    :goto_2
    invoke-virtual {p0}, LZC1;->getDebugLogEnabled$ReactAndroid_release()Z

    move-result v0

    if-eqz v0, :cond_e

    iget-object v0, p0, LZC1;->a:Lup2;

    invoke-virtual {v6}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    move-result-object v10

    new-instance v11, Ljava/lang/StringBuilder;

    const-string v12, "mode="

    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " target="

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v3

    invoke-virtual {p0}, LZC1;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    move-result-object v9

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v5, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_e
    iget-object v0, p0, LZC1;->a:Lup2;

    if-ne p1, v0, :cond_10

    :cond_f
    :goto_3
    return-void

    :cond_10
    iput-object p1, p0, LZC1;->a:Lup2;

    invoke-virtual {p0}, LZC1;->getDebugLogEnabled$ReactAndroid_release()Z

    move-result v3

    if-eqz v3, :cond_11

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, "->"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v5

    invoke-virtual {p0}, LZC1;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    move-result-object v9

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "ReactVirtualView:Mode change"

    invoke-static {v4, v3}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_11
    invoke-virtual {p0}, LZC1;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "VirtualView::mode change "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " -> "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ", nativeID="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lje0;->i(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/4 v3, 0x1

    if-eqz p1, :cond_14

    if-eq p1, v3, :cond_13

    const/4 v0, 0x2

    if-ne p1, v0, :cond_12

    sget-object p1, Lup2;->d:Lup2;

    iget-object v0, p0, LZC1;->c:LO01;

    if-eqz v0, :cond_17

    check-cast v0, LAd1;

    invoke-virtual {v0, p1, v6, v1, v2}, LAd1;->u(Lup2;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V

    goto :goto_4

    :cond_12
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_13
    sget-object p1, Lup2;->b:Lup2;

    if-eq v0, p1, :cond_17

    sget-object p1, Lup2;->c:Lup2;

    iget-object v0, p0, LZC1;->c:LO01;

    if-eqz v0, :cond_17

    check-cast v0, LAd1;

    invoke-virtual {v0, p1, v6, v1, v2}, LAd1;->u(Lup2;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V

    goto :goto_4

    :cond_14
    iget-object p1, p0, LZC1;->b:Lxp2;

    sget-object v2, Lxp2;->a:Lxp2;

    if-ne p1, v2, :cond_15

    sget-object p1, Lup2;->b:Lup2;

    iget-object v0, p0, LZC1;->c:LO01;

    if-eqz v0, :cond_17

    check-cast v0, LAd1;

    invoke-virtual {v0, p1, v6, v1, v3}, LAd1;->u(Lup2;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V

    goto :goto_4

    :cond_15
    sget-object v2, Lup2;->c:Lup2;

    if-ne v0, v2, :cond_16

    sget-object v0, Lxp2;->b:Lxp2;

    if-ne p1, v0, :cond_16

    goto :goto_4

    :cond_16
    sget-object p1, Lup2;->b:Lup2;

    iget-object v0, p0, LZC1;->c:LO01;

    if-eqz v0, :cond_17

    check-cast v0, LAd1;

    invoke-virtual {v0, p1, v6, v1, v3}, LAd1;->u(Lup2;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V

    :cond_17
    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void
.end method

.method public final l(Z)Landroid/view/ViewGroup;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_4

    instance-of v1, v0, LKB1;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/ViewGroup;

    return-object v0

    :cond_0
    instance-of v1, v0, LDz1;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/view/ViewGroup;

    return-object v0

    :cond_1
    instance-of v1, v0, LAB1;

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    instance-of v1, v0, Landroid/view/View;

    if-eqz v1, :cond_3

    move-object v1, v0

    check-cast v1, Landroid/view/View;

    invoke-virtual {v1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    if-eqz p1, :cond_3

    invoke-virtual {v1, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    :cond_3
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_4
    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 4

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    invoke-direct {p0}, LZC1;->getParentScrollView()Landroid/view/ViewGroup;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, p0, LZC1;->n:Z

    sget-object v1, LbC1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    sget-object v1, LbC1;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, LZC1;->h:Landroid/view/ViewGroup;

    invoke-virtual {p0}, LZC1;->getDebugLogEnabled$ReactAndroid_release()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p0}, LZC1;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, " ["

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "]["

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "]"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ReactVirtualView:onAttachedToWindow"

    invoke-static {v1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    iget-boolean v0, p0, LZC1;->f:Z

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, LZC1;->g:LYC1;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    :cond_2
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LZC1;->i(Z)V

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 4

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    sget-object v0, LbC1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, LPB1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LPB1;-><init>(LZC1;I)V

    new-instance v2, LQB1;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, LQB1;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v0, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->removeIf(Ljava/util/function/Predicate;)Z

    sget-object v0, LbC1;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, LPB1;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LPB1;-><init>(LZC1;I)V

    new-instance v2, LQB1;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, LQB1;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v0, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->removeIf(Ljava/util/function/Predicate;)Z

    iget-boolean v0, p0, LZC1;->f:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, LZC1;->g:LYC1;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LZC1;->l(Z)Landroid/view/ViewGroup;

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, LTC1;->onLayout(ZIIII)V

    move p2, p1

    move-object p1, p0

    if-eqz p2, :cond_0

    const/4 p2, 0x1

    iput-boolean p2, p1, LZC1;->n:Z

    const/4 p2, 0x0

    invoke-virtual {p0, p2}, LZC1;->i(Z)V

    :cond_0
    return-void
.end method

.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    iget-boolean p1, p0, LZC1;->n:Z

    const/4 p4, 0x1

    if-nez p1, :cond_1

    if-ne p6, p2, :cond_1

    if-eq p7, p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    move p1, p4

    :goto_1
    iput-boolean p1, p0, LZC1;->n:Z

    invoke-virtual {p0, p4}, LZC1;->i(Z)V

    return-void
.end method

.method public final recycleView$ReactAndroid_release()V
    .locals 4

    sget-object v0, LbC1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, LPB1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LPB1;-><init>(LZC1;I)V

    new-instance v2, LQB1;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, LQB1;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v0, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->removeIf(Ljava/util/function/Predicate;)Z

    sget-object v0, LbC1;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, LPB1;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LPB1;-><init>(LZC1;I)V

    new-instance v2, LQB1;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, LQB1;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v0, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->removeIf(Ljava/util/function/Predicate;)Z

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LZC1;->l(Z)Landroid/view/ViewGroup;

    const/4 v1, 0x0

    iput-object v1, p0, LZC1;->a:Lup2;

    iput-object v1, p0, LZC1;->c:LO01;

    iget-object v2, p0, LZC1;->i:Landroid/graphics/Rect;

    invoke-virtual {v2}, Landroid/graphics/Rect;->setEmpty()V

    iput-object v1, p0, LZC1;->h:Landroid/view/ViewGroup;

    iput v0, p0, LZC1;->l:I

    iput v0, p0, LZC1;->m:I

    iput-boolean v0, p0, LZC1;->n:Z

    return-void
.end method

.method public final setMode$ReactAndroid_release(Lup2;)V
    .locals 0

    iput-object p1, p0, LZC1;->a:Lup2;

    return-void
.end method

.method public final setModeChangeEmitter$ReactAndroid_release(LO01;)V
    .locals 0

    iput-object p1, p0, LZC1;->c:LO01;

    return-void
.end method

.method public final setPrerenderRatio$ReactAndroid_release(D)V
    .locals 0

    iput-wide p1, p0, LZC1;->d:D

    return-void
.end method

.method public final setRenderState$ReactAndroid_release(Lxp2;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LZC1;->b:Lxp2;

    return-void
.end method
