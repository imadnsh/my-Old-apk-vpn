.class public final synthetic Lpj1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/app/gamebooster/features/overlay/OverlayService;


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V
    .locals 0

    iput p2, p0, Lpj1;->a:I

    iput-object p1, p0, Lpj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, Lpj1;->a:I

    sget-object v1, LTi2;->a:LTi2;

    iget-object v2, p0, Lpj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    sget v0, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    new-instance v0, LLi1;

    invoke-direct {v0, p1}, LLi1;-><init>(I)V

    iget-object p1, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    invoke-virtual {p1, v0}, Lgz2;->m(LRi1;)V

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    iget-boolean p1, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->o:Z

    if-eqz p1, :cond_0

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->o()V

    :cond_0
    return-object v1

    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget-object v0, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    new-instance v3, LPi1;

    invoke-direct {v3, p1}, LPi1;-><init>(I)V

    invoke-virtual {v0, v3}, Lgz2;->m(LRi1;)V

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->h()V

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    iget-boolean p1, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->o:Z

    if-eqz p1, :cond_1

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->o()V

    :cond_1
    return-object v1

    :pswitch_1
    check-cast p1, Le40;

    iget-object v0, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->j:Lg02;

    invoke-virtual {v0, p1}, Lg02;->j(Ljava/lang/Object;)V

    if-nez p1, :cond_2

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->b()V

    goto/16 :goto_3

    :cond_2
    iget-boolean p1, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->n:Z

    if-eqz p1, :cond_a

    iget-object p1, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->c:Landroid/view/ViewGroup;

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    goto :goto_0

    :cond_3
    move-object p1, v0

    :goto_0
    if-nez p1, :cond_4

    goto/16 :goto_3

    :cond_4
    iget-object p1, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->h:Landroidx/compose/ui/platform/ComposeView;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    goto :goto_1

    :cond_5
    move-object p1, v0

    :goto_1
    const-string v3, "windowManager"

    if-nez p1, :cond_8

    new-instance v4, Landroid/view/WindowManager$LayoutParams;

    const/16 v8, 0x108

    const/4 v9, -0x3

    const/4 v5, -0x1

    const/4 v6, -0x1

    const/16 v7, 0x7f6

    invoke-direct/range {v4 .. v9}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    const p1, 0x800033

    iput p1, v4, Landroid/view/WindowManager$LayoutParams;->gravity:I

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1f

    if-lt p1, v5, :cond_6

    iget p1, v4, Landroid/view/WindowManager$LayoutParams;->flags:I

    or-int/lit8 p1, p1, 0x4

    iput p1, v4, Landroid/view/WindowManager$LayoutParams;->flags:I

    invoke-static {v4}, LjY0;->w(Landroid/view/WindowManager$LayoutParams;)V

    :cond_6
    new-instance p1, Loj1;

    const/4 v5, 0x2

    invoke-direct {p1, v2, v5}, Loj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    new-instance v5, LwB;

    const/4 v6, 0x1

    const v7, -0xb315069

    invoke-direct {v5, p1, v6, v7}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {v2, v5}, Lcom/app/gamebooster/features/overlay/OverlayService;->g(LwB;)Landroidx/compose/ui/platform/ComposeView;

    move-result-object p1

    iput-object v4, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->i:Landroid/view/WindowManager$LayoutParams;

    iput-object p1, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->h:Landroidx/compose/ui/platform/ComposeView;

    iget-object v2, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v2, :cond_7

    invoke-interface {v2, p1, v4}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_3

    :cond_7
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_8
    iget-object p1, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->h:Landroidx/compose/ui/platform/ComposeView;

    if-eqz p1, :cond_a

    iget-object v4, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->i:Landroid/view/WindowManager$LayoutParams;

    if-eqz v4, :cond_a

    :try_start_0
    iget-object v2, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v2, :cond_9

    invoke-interface {v2, p1, v4}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :cond_9
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_2
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :cond_a
    :goto_3
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
