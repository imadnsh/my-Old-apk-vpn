.class public final LCz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public b:Z

.field public c:I

.field public final synthetic d:Landroid/widget/FrameLayout;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/FrameLayout;I)V
    .locals 0

    iput p2, p0, LCz1;->a:I

    iput-object p1, p0, LCz1;->d:Landroid/widget/FrameLayout;

    const/4 p1, 0x0

    iput-boolean p1, p0, LCz1;->b:Z

    iput p1, p0, LCz1;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    iget v0, p0, LCz1;->a:I

    const-class v1, Lcom/facebook/react/animated/NativeAnimatedModule;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x3

    iget-object v5, p0, LCz1;->d:Landroid/widget/FrameLayout;

    const/4 v6, 0x0

    const-wide/16 v7, 0x14

    const/4 v9, 0x1

    packed-switch v0, :pswitch_data_0

    check-cast v5, LKB1;

    iget-boolean v0, v5, LKB1;->f:Z

    if-eqz v0, :cond_0

    iput-boolean v6, v5, LKB1;->f:Z

    iput v6, p0, LCz1;->c:I

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v5, p0, v7, v8}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    goto :goto_0

    :cond_0
    invoke-static {v5}, LbC1;->l(Landroid/view/ViewGroup;)V

    iget v0, p0, LCz1;->c:I

    add-int/2addr v0, v9

    iput v0, p0, LCz1;->c:I

    if-lt v0, v4, :cond_2

    iput-object v3, v5, LKB1;->k:LCz1;

    iget-boolean v0, v5, LKB1;->n:Z

    if-eqz v0, :cond_1

    sget-object v0, LvN1;->f:LvN1;

    invoke-static {v5, v0, v2, v2}, LbC1;->c(Landroid/view/ViewGroup;LvN1;FF)V

    :cond_1
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v0, :cond_4

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/animated/NativeAnimatedModule;

    if-eqz v0, :cond_4

    invoke-virtual {v5}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/animated/NativeAnimatedModule;->userDrivenScrollEnded(I)V

    goto :goto_0

    :cond_2
    iget-boolean v0, v5, LKB1;->j:Z

    if-eqz v0, :cond_3

    iget-boolean v0, p0, LCz1;->b:Z

    if-nez v0, :cond_3

    iput-boolean v9, p0, LCz1;->b:Z

    invoke-virtual {v5, v6}, LKB1;->f(I)V

    :cond_3
    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v5, p0, v7, v8}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    :cond_4
    :goto_0
    return-void

    :pswitch_0
    check-cast v5, LDz1;

    iget-boolean v0, v5, LDz1;->f:Z

    if-eqz v0, :cond_5

    iput-boolean v6, v5, LDz1;->f:Z

    iput v6, p0, LCz1;->c:I

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v5, p0, v7, v8}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    goto :goto_1

    :cond_5
    invoke-static {v5}, LbC1;->l(Landroid/view/ViewGroup;)V

    iget v0, p0, LCz1;->c:I

    add-int/2addr v0, v9

    iput v0, p0, LCz1;->c:I

    if-lt v0, v4, :cond_7

    iput-object v3, v5, LDz1;->k:LCz1;

    iget-boolean v0, v5, LDz1;->n:Z

    if-eqz v0, :cond_6

    sget-object v0, LvN1;->f:LvN1;

    invoke-static {v5, v0, v2, v2}, LbC1;->c(Landroid/view/ViewGroup;LvN1;FF)V

    :cond_6
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v0, :cond_9

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/animated/NativeAnimatedModule;

    if-eqz v0, :cond_9

    invoke-virtual {v5}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/animated/NativeAnimatedModule;->userDrivenScrollEnded(I)V

    goto :goto_1

    :cond_7
    iget-boolean v0, v5, LDz1;->j:Z

    if-eqz v0, :cond_8

    iget-boolean v0, p0, LCz1;->b:Z

    if-nez v0, :cond_8

    iput-boolean v9, p0, LCz1;->b:Z

    invoke-virtual {v5, v6}, LDz1;->g(I)V

    :cond_8
    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v5, p0, v7, v8}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    :cond_9
    :goto_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
