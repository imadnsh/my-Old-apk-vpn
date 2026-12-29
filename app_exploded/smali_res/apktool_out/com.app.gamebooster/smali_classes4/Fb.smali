.class public final synthetic LFb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLd1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LFb;->a:I

    iput-object p1, p0, LFb;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 9

    iget v0, p0, LFb;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFb;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/ui/l;

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/ui/l;->a(Lcom/vungle/ads/internal/ui/l;Landroid/view/View;LQt2;)LQt2;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LFb;->b:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/reanimated/keyboard/WindowsInsetsManager;

    invoke-static {v0, p1, p2}, Lcom/swmansion/reanimated/keyboard/WindowsInsetsManager;->a(Lcom/swmansion/reanimated/keyboard/WindowsInsetsManager;Landroid/view/View;LQt2;)LQt2;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object p1, p0, LFb;->b:Ljava/lang/Object;

    check-cast p1, LD42;

    iget-object v0, p1, LD42;->b:Ljava/util/ArrayList;

    iget-object v1, p2, LQt2;->a:LMt2;

    const/16 v2, 0x207

    invoke-virtual {v1, v2}, LMt2;->g(I)LSw0;

    move-result-object v3

    const/16 v4, 0x40

    invoke-virtual {v1, v4}, LMt2;->g(I)LSw0;

    move-result-object v5

    invoke-static {v3, v5}, LSw0;->b(LSw0;LSw0;)LSw0;

    move-result-object v3

    invoke-virtual {v1, v2}, LMt2;->h(I)LSw0;

    move-result-object v2

    invoke-virtual {v1, v4}, LMt2;->h(I)LSw0;

    move-result-object v1

    invoke-static {v2, v1}, LSw0;->b(LSw0;LSw0;)LSw0;

    move-result-object v1

    iget-object v2, p1, LD42;->c:LSw0;

    invoke-virtual {v3, v2}, LSw0;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p1, LD42;->d:LSw0;

    invoke-virtual {v1, v2}, LSw0;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    :cond_0
    iput-object v3, p1, LD42;->c:LSw0;

    iput-object v1, p1, LD42;->d:LSw0;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    :goto_0
    if-ltz p1, :cond_2

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKt1;

    iget-object v1, v1, LKt1;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-gez v2, :cond_1

    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_1
    invoke-static {v2, v1}, Lt92;->h(ILjava/util/ArrayList;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1

    :cond_2
    return-object p2

    :pswitch_2
    iget-object v0, p0, LFb;->b:Ljava/lang/Object;

    check-cast v0, LaN1;

    const-string v1, "<unused var>"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p2}, LaN1;->q(LQt2;)V

    return-object p2

    :pswitch_3
    iget-object v0, p0, LFb;->b:Ljava/lang/Object;

    check-cast v0, LKT1;

    const-string v1, "<unused var>"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p1, 0x8

    iget-object v1, p2, LQt2;->a:LMt2;

    invoke-virtual {v1, p1}, LMt2;->g(I)LSw0;

    move-result-object p1

    iget p1, p1, LSw0;->d:I

    iput p1, v0, LKT1;->f:I

    iget-boolean p1, v0, LKT1;->d:Z

    if-nez p1, :cond_3

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, LKT1;->f(F)V

    :cond_3
    return-object p2

    :pswitch_4
    iget-object v0, p0, LFb;->b:Ljava/lang/Object;

    check-cast v0, LHB1;

    const-string v1, "<unused var>"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p1, 0x287

    iget-object p2, p2, LQt2;->a:LMt2;

    invoke-virtual {p2, p1}, LMt2;->g(I)LSw0;

    move-result-object p1

    const-string p2, "getInsets(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, v0, LHB1;->b:Lt02;

    if-eqz p2, :cond_4

    new-instance v0, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v0}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    iget v1, p1, LSw0;->a:I

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "left"

    invoke-virtual {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    iget v1, p1, LSw0;->b:I

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "top"

    invoke-virtual {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    iget v1, p1, LSw0;->d:I

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "bottom"

    invoke-virtual {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    iget p1, p1, LSw0;->c:I

    int-to-float p1, p1

    invoke-static {p1}, Lth0;->W(F)F

    move-result p1

    float-to-double v1, p1

    const-string p1, "right"

    invoke-virtual {v0, p1, v1, v2}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    invoke-interface {p2, v0}, Lt02;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    goto :goto_1

    :cond_4
    iget-object p2, v0, LHB1;->a:LS92;

    new-instance v1, LGB1;

    invoke-direct {v1, v0, p1, p2}, LGB1;-><init>(LHB1;LSw0;LS92;)V

    invoke-virtual {p2, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnNativeModulesQueueThread(Ljava/lang/Runnable;)V

    :goto_1
    sget-object p1, LQt2;->b:LQt2;

    return-object p1

    :pswitch_5
    iget-object v0, p0, LFb;->b:Ljava/lang/Object;

    check-cast v0, LIG;

    const-string v1, "p0"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p1, p2}, LIG;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LQt2;

    return-object p1

    :pswitch_6
    iget-object v0, p0, LFb;->b:Ljava/lang/Object;

    check-cast v0, LcZ;

    const-string v1, "v"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p2, LQt2;->a:LMt2;

    iget-object v2, v0, LcZ;->a:LS92;

    invoke-static {v2}, LpY0;->n(Lcom/facebook/react/bridge/ReactContext;)Landroid/view/ViewGroup;

    move-result-object v3

    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    invoke-direct {v4, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    iget-boolean v5, v0, LcZ;->e:Z

    const/4 v6, 0x0

    if-nez v5, :cond_5

    invoke-static {v2}, LpY0;->t(Lcom/facebook/react/bridge/ReactContext;)I

    move-result v2

    const/16 v5, 0x10

    if-ne v2, v5, :cond_5

    iget-boolean v2, v0, LcZ;->d:Z

    if-nez v2, :cond_5

    const/4 v2, 0x1

    goto :goto_2

    :cond_5
    move v2, v6

    :goto_2
    const/4 v5, 0x2

    invoke-virtual {v1, v5}, LMt2;->g(I)LSw0;

    move-result-object v5

    const-string v7, "getInsets(...)"

    invoke-static {v5, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v8, 0x207

    invoke-virtual {v1, v8}, LMt2;->g(I)LSw0;

    move-result-object v8

    invoke-static {v8, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v2, :cond_6

    move v1, v6

    goto :goto_3

    :cond_6
    const/16 v2, 0x8

    invoke-virtual {v1, v2}, LMt2;->g(I)LSw0;

    move-result-object v1

    iget v1, v1, LSw0;->d:I

    :goto_3
    iget v2, v5, LSw0;->a:I

    iget-boolean v7, v0, LcZ;->b:Z

    if-eqz v7, :cond_7

    goto :goto_4

    :cond_7
    iget v6, v8, LSw0;->b:I

    :goto_4
    iget v7, v5, LSw0;->c:I

    iget-boolean v0, v0, LcZ;->c:Z

    if-eqz v0, :cond_8

    goto :goto_5

    :cond_8
    iget v0, v5, LSw0;->d:I

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    :goto_5
    invoke-virtual {v4, v2, v6, v7, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    if-eqz v3, :cond_9

    invoke-virtual {v3, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_9
    invoke-static {p1, p2}, Lxn2;->k(Landroid/view/View;LQt2;)LQt2;

    move-result-object p1

    return-object p1

    :pswitch_7
    iget-object v0, p0, LFb;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;

    invoke-static {v0, p1, p2}, Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;->b(Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;Landroid/view/View;LQt2;)LQt2;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
