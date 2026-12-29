.class public final LRz0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public final synthetic a:Landroid/view/MotionEvent;

.field public final synthetic b:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public final synthetic c:Z

.field public final synthetic d:LSz0;


# direct methods
.method public constructor <init>(LSz0;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRz0;->d:LSz0;

    iput-object p2, p0, LRz0;->a:Landroid/view/MotionEvent;

    iput-object p3, p0, LRz0;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    iput-boolean p4, p0, LRz0;->c:Z

    return-void
.end method


# virtual methods
.method public final doFrame(J)V
    .locals 2

    iget-object p1, p0, LRz0;->d:LSz0;

    iget-wide p1, p1, LSz0;->i:J

    iget-object v0, p0, LRz0;->a:Landroid/view/MotionEvent;

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v0

    cmp-long p1, p1, v0

    if-eqz p1, :cond_0

    iget-object p1, p0, LRz0;->d:LSz0;

    iget-object p2, p0, LRz0;->a:Landroid/view/MotionEvent;

    iget-object v0, p0, LRz0;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    iget-boolean v1, p0, LRz0;->c:Z

    invoke-virtual {p1, p2, v0, v1}, LSz0;->d(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    :cond_0
    iget-object p1, p0, LRz0;->d:LSz0;

    const/4 p2, 0x1

    iput-boolean p2, p1, LSz0;->j:Z

    return-void
.end method
