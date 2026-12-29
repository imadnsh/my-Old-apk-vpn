.class public final synthetic Lrj1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/app/gamebooster/features/overlay/OverlayService;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/features/overlay/OverlayService;ZI)V
    .locals 0

    iput p3, p0, Lrj1;->a:I

    iput-object p1, p0, Lrj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    iput-boolean p2, p0, Lrj1;->c:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lrj1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lrj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-object v1, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->g:Landroid/view/WindowManager$LayoutParams;

    if-nez v1, :cond_0

    goto :goto_2

    :cond_0
    iget-boolean v2, p0, Lrj1;->c:Z

    if-eqz v2, :cond_1

    iget v3, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    and-int/lit8 v3, v3, -0x11

    goto :goto_0

    :cond_1
    iget v3, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    or-int/lit8 v3, v3, 0x10

    :goto_0
    const/4 v4, 0x1

    const/4 v5, -0x1

    if-eqz v2, :cond_2

    move v6, v5

    goto :goto_1

    :cond_2
    move v6, v4

    :goto_1
    if-eqz v2, :cond_3

    move v4, v5

    :cond_3
    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    if-ne v2, v3, :cond_4

    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    if-ne v2, v6, :cond_4

    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    if-eq v2, v4, :cond_6

    :cond_4
    iput v3, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    iput v6, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    iput v4, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    iget-object v2, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->f:Landroidx/compose/ui/platform/ComposeView;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    if-eqz v3, :cond_6

    iget-object v0, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v0, :cond_5

    invoke-interface {v0, v2, v1}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_2

    :cond_5
    const-string v0, "windowManager"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :cond_6
    :goto_2
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lrj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-object v1, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->g:Landroid/view/WindowManager$LayoutParams;

    if-nez v1, :cond_7

    goto :goto_7

    :cond_7
    iget-boolean v2, p0, Lrj1;->c:Z

    if-eqz v2, :cond_8

    const/16 v3, 0x12

    goto :goto_3

    :cond_8
    const/4 v3, 0x0

    :goto_3
    iget v4, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    if-eqz v2, :cond_9

    and-int/lit8 v4, v4, -0x11

    goto :goto_4

    :cond_9
    or-int/lit8 v4, v4, 0x10

    :goto_4
    if-eqz v2, :cond_a

    or-int/lit8 v4, v4, 0x4

    goto :goto_5

    :cond_a
    and-int/lit8 v4, v4, -0x5

    :goto_5
    const/4 v5, 0x1

    const/4 v6, -0x1

    if-eqz v2, :cond_b

    move v7, v6

    goto :goto_6

    :cond_b
    move v7, v5

    :goto_6
    if-eqz v2, :cond_c

    move v5, v6

    :cond_c
    invoke-static {v1}, LjY0;->a(Landroid/view/WindowManager$LayoutParams;)I

    move-result v2

    if-ne v2, v3, :cond_d

    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    if-ne v2, v4, :cond_d

    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    if-ne v2, v7, :cond_d

    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    if-eq v2, v5, :cond_f

    :cond_d
    invoke-static {v1, v3}, LjY0;->x(Landroid/view/WindowManager$LayoutParams;I)V

    iput v4, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    iput v7, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    iput v5, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    iget-object v2, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->f:Landroidx/compose/ui/platform/ComposeView;

    if-eqz v2, :cond_f

    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    if-eqz v3, :cond_f

    iget-object v0, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v0, :cond_e

    invoke-interface {v0, v2, v1}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_7

    :cond_e
    const-string v0, "windowManager"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :cond_f
    :goto_7
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
