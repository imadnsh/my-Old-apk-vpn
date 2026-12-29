.class public final LLB1;
.super LC2;
.source "SourceFile"


# instance fields
.field public final synthetic d:I

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LLB1;->d:I

    .line 2
    invoke-direct {p0}, LC2;-><init>()V

    .line 3
    const-class v0, LLB1;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LLB1;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LLB1;->d:I

    iput-object p1, p0, LLB1;->e:Ljava/lang/Object;

    invoke-direct {p0}, LC2;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 10

    iget v0, p0, LLB1;->d:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    invoke-super {p0, p1, p2}, LC2;->c(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    return-void

    :pswitch_1
    invoke-super {p0, p1, p2}, LC2;->c(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    iget-object p1, p0, LLB1;->e:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/material/internal/CheckableImageButton;

    iget-boolean p1, p1, Lcom/google/android/material/internal/CheckableImageButton;->d:Z

    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    return-void

    :pswitch_2
    const-string v0, "host"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "event"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, LC2;->c(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    instance-of v0, p1, Lwy1;

    if-eqz v0, :cond_a

    const v1, 0x7f0a0012

    invoke-virtual {p1, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Lcom/facebook/react/bridge/ReadableMap;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-nez v1, :cond_1

    goto/16 :goto_5

    :cond_1
    const-string v2, "itemCount"

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    instance-of v1, p1, Landroid/view/ViewGroup;

    if-eqz v1, :cond_2

    move-object v1, p1

    check-cast v1, Landroid/view/ViewGroup;

    goto :goto_1

    :cond_2
    move-object v1, v3

    :goto_1
    const/4 v2, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    goto :goto_2

    :cond_3
    move-object v1, v3

    :goto_2
    instance-of v4, v1, Landroid/view/ViewGroup;

    if-eqz v4, :cond_4

    check-cast v1, Landroid/view/ViewGroup;

    goto :goto_3

    :cond_4
    move-object v1, v3

    :goto_3
    if-nez v1, :cond_5

    goto/16 :goto_5

    :cond_5
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    move-object v5, v3

    :goto_4
    if-ge v2, v4, :cond_b

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    if-eqz v0, :cond_b

    move-object v7, p1

    check-cast v7, Lwy1;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v7, v6}, Lwy1;->c(Landroid/view/View;)Z

    move-result v7

    const v8, 0x7f0a0013

    invoke-virtual {v6, v8}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v8

    const-string v9, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap"

    invoke-static {v8, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Lcom/facebook/react/bridge/ReadableMap;

    instance-of v9, v6, Landroid/view/ViewGroup;

    if-nez v9, :cond_6

    goto :goto_5

    :cond_6
    check-cast v6, Landroid/view/ViewGroup;

    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    if-eqz v7, :cond_8

    const-string v5, "itemIndex"

    if-nez v3, :cond_7

    invoke-interface {v8, v5}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    :cond_7
    invoke-interface {v8, v5}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :cond_8
    if-eqz v3, :cond_9

    if-eqz v5, :cond_9

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-virtual {p2, v6}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-virtual {p2, v6}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    :cond_9
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_a
    iget-object p2, p0, LLB1;->e:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    new-instance v0, Lcom/facebook/react/bridge/AssertionException;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/facebook/react/bridge/AssertionException;-><init>(Ljava/lang/String;)V

    invoke-static {p2, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_b
    :goto_5
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public final d(LY2;Landroid/view/View;)V
    .locals 8

    iget v0, p0, LLB1;->d:I

    const/4 v1, 0x1

    iget-object v2, p0, LLB1;->e:Ljava/lang/Object;

    iget-object v3, p0, LC2;->a:Landroid/view/View$AccessibilityDelegate;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p1, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {v3, p2, v0}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    check-cast v2, Lcom/google/android/material/internal/NavigationMenuItemView;

    iget-boolean p2, v2, Lcom/google/android/material/internal/NavigationMenuItemView;->x:Z

    invoke-virtual {p1, p2}, LY2;->m(Z)V

    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v0, 0x7f13012b

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LY2;->t(Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p1, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {v3, p2, v0}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    check-cast v2, LHW0;

    iget-object p2, v2, LHW0;->l:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    move-result p2

    if-nez p2, :cond_0

    const p2, 0x7f1301e8

    invoke-virtual {v2, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    const p2, 0x7f1301e5

    invoke-virtual {v2, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object p2

    :goto_0
    new-instance v0, LT2;

    const/16 v1, 0x10

    invoke-direct {v0, v1, p2}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {p1, v0}, LY2;->b(LT2;)V

    return-void

    :pswitch_1
    iget-object v0, p1, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {v3, p2, v0}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    check-cast v2, Lcom/google/android/material/button/MaterialButtonToggleGroup;

    sget v0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->s:I

    instance-of v0, p2, Lcom/google/android/material/button/MaterialButton;

    const/4 v3, 0x0

    const/4 v4, -0x1

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    move v0, v3

    move v5, v0

    :goto_1
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v6

    if-ge v0, v6, :cond_4

    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    if-ne v6, p2, :cond_2

    move v4, v5

    goto :goto_2

    :cond_2
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    instance-of v6, v6, Lcom/google/android/material/button/MaterialButton;

    if-eqz v6, :cond_3

    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v6

    const/16 v7, 0x8

    if-eq v6, v7, :cond_3

    add-int/lit8 v5, v5, 0x1

    :cond_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_4
    :goto_2
    check-cast p2, Lcom/google/android/material/button/MaterialButton;

    iget-boolean p2, p2, Lcom/google/android/material/button/MaterialButton;->u:Z

    invoke-static {v3, v1, v4, v1, p2}, LOw2;->v(IIIIZ)LOw2;

    move-result-object p2

    invoke-virtual {p1, p2}, LY2;->q(LOw2;)V

    return-void

    :pswitch_2
    iget-object v0, p1, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {v3, p2, v0}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    check-cast v2, Lcom/google/android/material/internal/CheckableImageButton;

    iget-boolean p2, v2, Lcom/google/android/material/internal/CheckableImageButton;->e:Z

    invoke-virtual {p1, p2}, LY2;->m(Z)V

    iget-boolean p1, v2, Lcom/google/android/material/internal/CheckableImageButton;->d:Z

    invoke-virtual {v0, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    return-void

    :pswitch_3
    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroid/widget/TextView;

    iget-object p2, p1, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {v3, v2, p2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    invoke-virtual {p1, v1}, LY2;->s(Z)V

    return-void

    :pswitch_4
    const-string v0, "host"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {v3, p2, v0}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    instance-of v1, p2, Lwy1;

    if-eqz v1, :cond_8

    invoke-static {p2}, Lty1;->b(Landroid/view/View;)Lty1;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {p1, v2, v3}, Lvy1;->B(LY2;Lty1;Landroid/content/Context;)V

    :cond_5
    const v2, 0x7f0a0012

    invoke-virtual {p2, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Lcom/facebook/react/bridge/ReadableMap;

    if-eqz v3, :cond_6

    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    goto :goto_3

    :cond_6
    const/4 v2, 0x0

    :goto_3
    if-eqz v2, :cond_7

    const-string v3, "rowCount"

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v3

    const-string v4, "columnCount"

    invoke-interface {v2, v4}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v4

    const-string v5, "hierarchical"

    invoke-interface {v2, v5}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    invoke-static {v3, v4, v2}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZ)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    :cond_7
    if-eqz v1, :cond_9

    check-cast p2, Lwy1;

    invoke-interface {p2}, Lwy1;->getScrollEnabled()Z

    move-result p2

    invoke-virtual {p1, p2}, LY2;->u(Z)V

    goto :goto_4

    :cond_8
    check-cast v2, Ljava/lang/String;

    new-instance p1, Lcom/facebook/react/bridge/AssertionException;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p2

    const-string v0, "ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: "

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/AssertionException;-><init>(Ljava/lang/String;)V

    invoke-static {v2, p1}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_9
    :goto_4
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
