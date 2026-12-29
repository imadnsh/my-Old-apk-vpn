.class public final Lo8;
.super LC2;
.source "SourceFile"


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroid/view/ViewGroup;

.field public final synthetic f:Landroid/view/ViewGroup;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LOe;Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lo8;->d:I

    .line 2
    iput-object p3, p0, Lo8;->g:Ljava/lang/Object;

    iput-object p1, p0, Lo8;->e:Landroid/view/ViewGroup;

    iput-object p2, p0, Lo8;->f:Landroid/view/ViewGroup;

    invoke-direct {p0}, LC2;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lo8;->d:I

    iput-object p1, p0, Lo8;->e:Landroid/view/ViewGroup;

    iput-object p2, p0, Lo8;->g:Ljava/lang/Object;

    iput-object p3, p0, Lo8;->f:Landroid/view/ViewGroup;

    .line 1
    invoke-direct {p0}, LC2;-><init>()V

    return-void
.end method


# virtual methods
.method public final d(LY2;Landroid/view/View;)V
    .locals 8

    iget v0, p0, Lo8;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lo8;->g:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    iget-object v1, p0, LC2;->a:Landroid/view/View$AccessibilityDelegate;

    iget-object v2, p1, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {v1, p2, v2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    const-class p2, Landroid/widget/ScrollView;

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LY2;->n(Ljava/lang/CharSequence;)V

    iget-object p2, p0, Lo8;->e:Landroid/view/ViewGroup;

    check-cast p2, LOe;

    invoke-virtual {p2}, LOe;->getTotalScrollRange()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, Lo8;->f:Landroid/view/ViewGroup;

    check-cast v1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    invoke-static {v0, v1}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->u(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_5

    invoke-virtual {p2, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, LNe;

    iget v4, v4, LNe;->a:I

    if-eqz v4, :cond_4

    invoke-virtual {v0}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->x()I

    move-result v2

    invoke-virtual {p2}, LOe;->getTotalScrollRange()I

    move-result v3

    neg-int v3, v3

    const/4 v4, 0x1

    if-eq v2, v3, :cond_2

    sget-object v2, LT2;->k:LT2;

    invoke-virtual {p1, v2}, LY2;->b(LT2;)V

    invoke-virtual {p1, v4}, LY2;->u(Z)V

    :cond_2
    invoke-virtual {v0}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->x()I

    move-result v0

    if-eqz v0, :cond_5

    const/4 v0, -0x1

    invoke-virtual {v1, v0}, Landroid/view/View;->canScrollVertically(I)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p2}, LOe;->getDownNestedPreScrollRange()I

    move-result p2

    neg-int p2, p2

    if-eqz p2, :cond_5

    sget-object p2, LT2;->l:LT2;

    invoke-virtual {p1, p2}, LY2;->b(LT2;)V

    invoke-virtual {p1, v4}, LY2;->u(Z)V

    goto :goto_1

    :cond_3
    sget-object p2, LT2;->l:LT2;

    invoke-virtual {p1, p2}, LY2;->b(LT2;)V

    invoke-virtual {p1, v4}, LY2;->u(Z)V

    goto :goto_1

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_5
    :goto_1
    return-void

    :pswitch_0
    iget-object v0, p0, Lo8;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, p0, Lo8;->f:Landroid/view/ViewGroup;

    check-cast v1, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v2, p1, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v3, p0, LC2;->a:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {v3, p2, v2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    iget-object p2, p0, Lo8;->e:Landroid/view/ViewGroup;

    check-cast p2, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v3, p2, Landroidx/compose/ui/platform/AndroidComposeView;->y:LC8;

    invoke-virtual {v3}, LC8;->v()Z

    move-result v4

    if-eqz v4, :cond_6

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setVisibleToUser(Z)V

    :cond_6
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v4

    :goto_2
    const/4 v5, 0x0

    if-eqz v4, :cond_8

    iget-object v6, v4, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    const/16 v7, 0x8

    invoke-virtual {v6, v7}, LqN;->e(I)Z

    move-result v6

    if-eqz v6, :cond_7

    goto :goto_3

    :cond_7
    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v4

    goto :goto_2

    :cond_8
    move-object v4, v5

    :goto_3
    if-eqz v4, :cond_9

    iget v4, v4, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :cond_9
    const/4 v4, -0x1

    if-eqz v5, :cond_a

    invoke-virtual {p2}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()LTP1;

    move-result-object v6

    invoke-virtual {v6}, LTP1;->a()LQP1;

    move-result-object v6

    iget v6, v6, LQP1;->g:I

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v7

    if-ne v7, v6, :cond_b

    :cond_a
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :cond_b
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    iput v5, p1, LY2;->b:I

    invoke-virtual {v2, v1, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;I)V

    iget p1, v0, Landroidx/compose/ui/node/LayoutNode;->b:I

    iget-object v0, v3, LC8;->C:Ln31;

    invoke-virtual {v0, p1}, Ln31;->d(I)I

    move-result v0

    if-eq v0, v4, :cond_d

    invoke-virtual {p2}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v5

    invoke-static {v5, v0}, Laz0;->H(LDb;I)Lyb;

    move-result-object v5

    if-eqz v5, :cond_c

    invoke-virtual {v2, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalBefore(Landroid/view/View;)V

    goto :goto_4

    :cond_c
    invoke-virtual {v2, v1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalBefore(Landroid/view/View;I)V

    :goto_4
    iget-object v0, v3, LC8;->E:Ljava/lang/String;

    invoke-static {p2, p1, v2, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->b(Landroidx/compose/ui/platform/AndroidComposeView;ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V

    :cond_d
    iget-object v0, v3, LC8;->D:Ln31;

    invoke-virtual {v0, p1}, Ln31;->d(I)I

    move-result v0

    if-eq v0, v4, :cond_f

    invoke-virtual {p2}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v4

    invoke-static {v4, v0}, Laz0;->H(LDb;I)Lyb;

    move-result-object v4

    if-eqz v4, :cond_e

    invoke-virtual {v2, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalAfter(Landroid/view/View;)V

    goto :goto_5

    :cond_e
    invoke-virtual {v2, v1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalAfter(Landroid/view/View;I)V

    :goto_5
    iget-object v0, v3, LC8;->F:Ljava/lang/String;

    invoke-static {p2, p1, v2, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->b(Landroidx/compose/ui/platform/AndroidComposeView;ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V

    :cond_f
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public g(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 8

    iget v0, p0, Lo8;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LC2;->g(Landroid/view/View;ILandroid/os/Bundle;)Z

    move-result p1

    return p1

    :pswitch_0
    iget-object v0, p0, Lo8;->f:Landroid/view/ViewGroup;

    move-object v2, v0

    check-cast v2, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    iget-object v0, p0, Lo8;->g:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    iget-object v0, p0, Lo8;->e:Landroid/view/ViewGroup;

    check-cast v0, LOe;

    const/16 v3, 0x1000

    const/4 v7, 0x1

    const/4 v4, 0x0

    if-ne p2, v3, :cond_0

    invoke-virtual {v0, v4}, LOe;->setExpanded(Z)V

    goto :goto_0

    :cond_0
    const/16 v3, 0x2000

    if-ne p2, v3, :cond_4

    invoke-virtual {v1}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->x()I

    move-result p1

    if-eqz p1, :cond_2

    move p1, v4

    invoke-static {v1, v2}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->u(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Landroid/view/View;

    move-result-object v4

    const/4 p2, -0x1

    invoke-virtual {v4, p2}, Landroid/view/View;->canScrollVertically(I)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {v0}, LOe;->getDownNestedPreScrollRange()I

    move-result p2

    neg-int v5, p2

    if-eqz v5, :cond_3

    iget-object p2, p0, Lo8;->e:Landroid/view/ViewGroup;

    move-object v3, p2

    check-cast v3, LOe;

    filled-new-array {p1, p1}, [I

    move-result-object v6

    invoke-virtual/range {v1 .. v6}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->y(Landroidx/coordinatorlayout/widget/CoordinatorLayout;LOe;Landroid/view/View;I[I)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v7}, LOe;->setExpanded(Z)V

    goto :goto_0

    :cond_2
    move p1, v4

    :cond_3
    move v7, p1

    goto :goto_0

    :cond_4
    invoke-super {p0, p1, p2, p3}, LC2;->g(Landroid/view/View;ILandroid/os/Bundle;)Z

    move-result v7

    :goto_0
    return v7

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
