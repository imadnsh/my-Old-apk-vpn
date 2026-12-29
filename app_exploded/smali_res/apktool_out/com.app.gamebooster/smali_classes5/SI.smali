.class public final LSI;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LSI;->a:I

    iput-object p1, p0, LSI;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final doFrame(J)V
    .locals 3

    iget v0, p0, LSI;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p0, LSI;->b:Ljava/lang/Object;

    check-cast p1, LHM1;

    const/4 p2, 0x0

    iput-boolean p2, p1, LHM1;->e:Z

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p2

    const/high16 v0, 0x40000000    # 2.0f

    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-static {v1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroid/view/View;->measure(II)V

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result v2

    invoke-virtual {p1, p2, v0, v1, v2}, Landroid/view/View;->layout(IIII)V

    return-void

    :pswitch_0
    iget-object v0, p0, LSI;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object v0, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LSI;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object v0, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LSI;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object v0, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->l:LGA0;

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    iput-boolean v1, v0, LGA0;->b:Z

    :cond_1
    iget-object v0, p0, LSI;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/core/JavaTimerManager;

    new-instance v1, LGA0;

    invoke-direct {v1, v0, p1, p2}, LGA0;-><init>(Lcom/facebook/react/modules/core/JavaTimerManager;J)V

    iput-object v1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->l:LGA0;

    iget-object p1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p1, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnJSQueueThread(Ljava/lang/Runnable;)Z

    iget-object p1, p0, LSI;->b:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object p1, p1, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    sget-object p2, LXy1;->e:LXy1;

    invoke-virtual {p1, p2, p0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    :goto_0
    return-void

    :pswitch_1
    iget-object p1, p0, LSI;->b:Ljava/lang/Object;

    check-cast p1, LTI;

    const/4 p2, 0x0

    iput-boolean p2, p1, LTI;->d0:Z

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p2

    const/high16 v0, -0x80000000

    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-static {v1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroid/view/View;->measure(II)V

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result v2

    invoke-virtual {p1, p2, v0, v1, v2}, Landroid/view/View;->layout(IIII)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
