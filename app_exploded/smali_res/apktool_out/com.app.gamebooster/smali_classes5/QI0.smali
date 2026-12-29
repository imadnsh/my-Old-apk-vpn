.class public LQI0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final Companion:LNI0;


# instance fields
.field private completionRunnable:Ljava/lang/Runnable;

.field private final layoutCreateAnimation:Lf1;

.field private final layoutDeleteAnimation:Lf1;

.field private final layoutHandlers:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LeJ0;",
            ">;"
        }
    .end annotation
.end field

.field private final layoutUpdateAnimation:Lf1;

.field private maxAnimationDuration:J

.field private shouldAnimateLayout:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LNI0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LQI0;->Companion:LNI0;

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LZI0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LQI0;->layoutCreateAnimation:Lf1;

    new-instance v0, LdK0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LQI0;->layoutUpdateAnimation:Lf1;

    new-instance v0, LaJ0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LQI0;->layoutDeleteAnimation:Lf1;

    new-instance v0, Landroid/util/SparseArray;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    iput-object v0, p0, LQI0;->layoutHandlers:Landroid/util/SparseArray;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LQI0;->maxAnimationDuration:J

    return-void
.end method

.method public static a(Landroid/view/View;)V
    .locals 4

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    instance-of v1, p0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_0

    check-cast p0, Landroid/view/ViewGroup;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    :goto_0
    if-ge v0, v1, :cond_0

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    const-string v3, "getChildAt(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LQI0;->a(Landroid/view/View;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final synthetic access$getLayoutHandlers$p(LQI0;)Landroid/util/SparseArray;
    .locals 0

    iget-object p0, p0, LQI0;->layoutHandlers:Landroid/util/SparseArray;

    return-object p0
.end method


# virtual methods
.method public applyLayoutUpdate(Landroid/view/View;IIII)V
    .locals 8

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    iget-object v1, p0, LQI0;->layoutHandlers:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LeJ0;

    if-eqz v1, :cond_1

    check-cast v1, LBq1;

    iget-object v2, v1, LBq1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v1, p2, p3, p4, p5}, LBq1;->a(IIII)V

    return-void

    :cond_0
    iget-object v1, p0, LQI0;->layoutHandlers:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->remove(I)V

    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, LQI0;->layoutUpdateAnimation:Lf1;

    :goto_0
    move-object v3, p1

    move v4, p2

    move v5, p3

    move v6, p4

    move v7, p5

    move-object v2, v1

    goto :goto_2

    :cond_3
    :goto_1
    iget-object v1, p0, LQI0;->layoutCreateAnimation:Lf1;

    goto :goto_0

    :goto_2
    invoke-virtual/range {v2 .. v7}, Lf1;->a(Landroid/view/View;IIII)Landroid/view/animation/Animation;

    move-result-object p1

    instance-of p2, p1, LeJ0;

    if-eqz p2, :cond_4

    new-instance p2, LOI0;

    invoke-direct {p2, p0, v0}, LOI0;-><init>(LQI0;I)V

    invoke-virtual {p1, p2}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    goto :goto_3

    :cond_4
    add-int p2, v4, v6

    add-int p3, v5, v7

    invoke-virtual {v3, v4, v5, p2, p3}, Landroid/view/View;->layout(IIII)V

    :goto_3
    if-eqz p1, :cond_6

    invoke-virtual {p1}, Landroid/view/animation/Animation;->getDuration()J

    move-result-wide p2

    iget-wide p4, p0, LQI0;->maxAnimationDuration:J

    cmp-long p4, p2, p4

    if-lez p4, :cond_5

    iput-wide p2, p0, LQI0;->maxAnimationDuration:J

    iget-object p4, p0, LQI0;->completionRunnable:Ljava/lang/Runnable;

    if-eqz p4, :cond_5

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->getUiThreadHandler()Landroid/os/Handler;

    move-result-object p4

    iget-object p5, p0, LQI0;->completionRunnable:Ljava/lang/Runnable;

    invoke-static {p5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p4, p5}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object p5, p0, LQI0;->completionRunnable:Ljava/lang/Runnable;

    invoke-static {p5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p4, p5, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_5
    invoke-virtual {v3, p1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    :cond_6
    return-void
.end method

.method public deleteView(Landroid/view/View;LRI0;)V
    .locals 7

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v1, p0, LQI0;->layoutDeleteAnimation:Lf1;

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v3

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v4

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v5

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v6

    move-object v2, p1

    invoke-virtual/range {v1 .. v6}, Lf1;->a(Landroid/view/View;IIII)Landroid/view/animation/Animation;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-static {v2}, LQI0;->a(Landroid/view/View;)V

    new-instance v0, LPI0;

    const/4 v1, 0x0

    invoke-direct {v0, p2, v1}, LPI0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    invoke-virtual {p1}, Landroid/view/animation/Animation;->getDuration()J

    move-result-wide v0

    iget-wide v3, p0, LQI0;->maxAnimationDuration:J

    cmp-long p2, v0, v3

    if-lez p2, :cond_1

    iget-object p2, p0, LQI0;->completionRunnable:Ljava/lang/Runnable;

    if-eqz p2, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->getUiThreadHandler()Landroid/os/Handler;

    move-result-object p2

    iget-object v3, p0, LQI0;->completionRunnable:Ljava/lang/Runnable;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v3, p0, LQI0;->completionRunnable:Ljava/lang/Runnable;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p2, v3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    iput-wide v0, p0, LQI0;->maxAnimationDuration:J

    :cond_1
    invoke-virtual {v2, p1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    return-void

    :cond_2
    check-cast p2, LTe;

    invoke-virtual {p2}, LTe;->i()V

    return-void
.end method

.method public final initializeFromConfig(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V
    .locals 4

    if-nez p1, :cond_0

    invoke-virtual {p0}, LQI0;->reset()V

    return-void

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LQI0;->shouldAnimateLayout:Z

    const-string v1, "duration"

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    :cond_1
    sget-object v1, LSI0;->a:LwN;

    sget-object v2, LSI0;->b:LSI0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LwN;->P(LSI0;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    iget-object v1, p0, LQI0;->layoutCreateAnimation:Lf1;

    invoke-static {v2}, LwN;->P(LSI0;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1, v0, v2}, Lf1;->c(ILcom/facebook/react/bridge/ReadableMap;)V

    iput-boolean v3, p0, LQI0;->shouldAnimateLayout:Z

    :cond_2
    sget-object v1, LSI0;->c:LSI0;

    invoke-static {v1}, LwN;->P(LSI0;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, LQI0;->layoutUpdateAnimation:Lf1;

    invoke-static {v1}, LwN;->P(LSI0;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, v0, v1}, Lf1;->c(ILcom/facebook/react/bridge/ReadableMap;)V

    iput-boolean v3, p0, LQI0;->shouldAnimateLayout:Z

    :cond_3
    sget-object v1, LSI0;->d:LSI0;

    invoke-static {v1}, LwN;->P(LSI0;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object v2, p0, LQI0;->layoutDeleteAnimation:Lf1;

    invoke-static {v1}, LwN;->P(LSI0;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, v0, p1}, Lf1;->c(ILcom/facebook/react/bridge/ReadableMap;)V

    iput-boolean v3, p0, LQI0;->shouldAnimateLayout:Z

    :cond_4
    iget-boolean p1, p0, LQI0;->shouldAnimateLayout:Z

    if-eqz p1, :cond_5

    if-eqz p2, :cond_5

    new-instance p1, LPP;

    const/16 v0, 0x16

    invoke-direct {p1, p2, v0}, LPP;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LQI0;->completionRunnable:Ljava/lang/Runnable;

    :cond_5
    return-void
.end method

.method public reset()V
    .locals 3

    iget-object v0, p0, LQI0;->layoutCreateAnimation:Lf1;

    const/4 v1, 0x0

    iput-object v1, v0, Lf1;->c:LEc;

    const/4 v2, 0x0

    iput v2, v0, Lf1;->d:I

    iput v2, v0, Lf1;->b:I

    iput-object v1, v0, Lf1;->a:Landroid/view/animation/Interpolator;

    iget-object v0, p0, LQI0;->layoutUpdateAnimation:Lf1;

    iput-object v1, v0, Lf1;->c:LEc;

    iput v2, v0, Lf1;->d:I

    iput v2, v0, Lf1;->b:I

    iput-object v1, v0, Lf1;->a:Landroid/view/animation/Interpolator;

    iget-object v0, p0, LQI0;->layoutDeleteAnimation:Lf1;

    iput-object v1, v0, Lf1;->c:LEc;

    iput v2, v0, Lf1;->d:I

    iput v2, v0, Lf1;->b:I

    iput-object v1, v0, Lf1;->a:Landroid/view/animation/Interpolator;

    iput-object v1, p0, LQI0;->completionRunnable:Ljava/lang/Runnable;

    iput-boolean v2, p0, LQI0;->shouldAnimateLayout:Z

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LQI0;->maxAnimationDuration:J

    iget-object v0, p0, LQI0;->layoutHandlers:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    const/4 v1, -0x1

    if-ge v1, v0, :cond_1

    iget-object v1, p0, LQI0;->layoutHandlers:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LeJ0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v1, LBq1;

    iget-object v1, v1, LBq1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, LQI0;->layoutHandlers:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->removeAt(I)V

    :goto_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public shouldAnimateLayout(Landroid/view/View;)Z
    .locals 2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    iget-boolean v1, p0, LQI0;->shouldAnimateLayout:Z

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-nez v1, :cond_2

    :cond_1
    iget-object v1, p0, LQI0;->layoutHandlers:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_3

    :cond_2
    const/4 p1, 0x1

    return p1

    :cond_3
    return v0
.end method
