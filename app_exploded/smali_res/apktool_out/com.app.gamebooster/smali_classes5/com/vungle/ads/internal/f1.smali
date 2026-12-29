.class public final Lcom/vungle/ads/internal/f1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/Map;

.field public final b:Landroid/os/Handler;

.field public final c:Landroid/graphics/Rect;

.field public final d:Landroid/view/ViewTreeObserver$OnPreDrawListener;

.field public final e:Lcom/vungle/ads/internal/e1;

.field public f:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 7
    new-instance v0, Ljava/util/WeakHashMap;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Ljava/util/WeakHashMap;-><init>(I)V

    .line 8
    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/vungle/ads/internal/f1;-><init>(Ljava/util/WeakHashMap;Landroid/os/Handler;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/WeakHashMap;Landroid/os/Handler;)V
    .locals 1

    const-string v0, "trackedViews"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "visibilityHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    .line 3
    iput-object p2, p0, Lcom/vungle/ads/internal/f1;->b:Landroid/os/Handler;

    .line 4
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/f1;->c:Landroid/graphics/Rect;

    .line 5
    new-instance p1, Lhm;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, Lhm;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lcom/vungle/ads/internal/f1;->d:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    .line 6
    new-instance p1, Lcom/vungle/ads/internal/e1;

    invoke-direct {p1, p0}, Lcom/vungle/ads/internal/e1;-><init>(Lcom/vungle/ads/internal/f1;)V

    iput-object p1, p0, Lcom/vungle/ads/internal/f1;->e:Lcom/vungle/ads/internal/e1;

    return-void
.end method

.method public static final synthetic a(Lcom/vungle/ads/internal/f1;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    return-object p0
.end method

.method public static final a(Lcom/vungle/ads/internal/f1;Landroid/view/View;)V
    .locals 4

    .line 34
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    .line 35
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_7

    .line 36
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/d1;

    if-nez v0, :cond_0

    goto :goto_1

    .line 37
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    .line 38
    invoke-virtual {v0}, Lcom/vungle/ads/internal/d1;->d()Landroid/view/ViewTreeObserver;

    move-result-object v2

    if-ne v2, v1, :cond_1

    goto :goto_1

    .line 39
    :cond_1
    iget-object v2, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/vungle/ads/internal/d1;

    if-nez p1, :cond_2

    goto :goto_0

    .line 40
    :cond_2
    iget-object v2, p1, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    const/4 v3, 0x0

    .line 41
    iput-object v3, p1, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    .line 42
    invoke-virtual {v2}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result p1

    if-eqz p1, :cond_4

    .line 43
    iget-object p1, p0, Lcom/vungle/ads/internal/f1;->d:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v2, p1}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 44
    :cond_4
    :goto_0
    invoke-virtual {v1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result p1

    if-nez p1, :cond_5

    .line 45
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "f1"

    const-string v0, "ViewTreeObserver of the tracked view\'s window is not alive, falling back to polling"

    invoke-static {p1, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 46
    :cond_5
    iget-object p1, p0, Lcom/vungle/ads/internal/f1;->d:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v1, p1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 47
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/d1;->a(Landroid/view/ViewTreeObserver;)V

    .line 48
    :goto_1
    iget-boolean p1, p0, Lcom/vungle/ads/internal/f1;->f:Z

    if-eqz p1, :cond_6

    goto :goto_2

    :cond_6
    const/4 p1, 0x1

    .line 49
    iput-boolean p1, p0, Lcom/vungle/ads/internal/f1;->f:Z

    .line 50
    iget-object p1, p0, Lcom/vungle/ads/internal/f1;->b:Landroid/os/Handler;

    iget-object p0, p0, Lcom/vungle/ads/internal/f1;->e:Lcom/vungle/ads/internal/e1;

    const-wide/16 v0, 0x64

    invoke-virtual {p1, p0, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_7
    :goto_2
    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/f1;Landroid/view/View;I)Z
    .locals 5

    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    if-eqz p1, :cond_5

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    .line 5
    :goto_0
    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_2

    .line 6
    move-object v2, v1

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v3

    if-eqz v3, :cond_1

    .line 7
    sget-boolean p0, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Parent visibility is not visible: "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "ImpressionTracker"

    invoke-static {p1, p0}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    return v0

    .line 8
    :cond_1
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    goto :goto_0

    .line 9
    :cond_2
    iget-object v1, p0, Lcom/vungle/ads/internal/f1;->c:Landroid/graphics/Rect;

    invoke-virtual {p1, v1}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_1

    .line 10
    :cond_3
    iget-object v1, p0, Lcom/vungle/ads/internal/f1;->c:Landroid/graphics/Rect;

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v1

    int-to-long v1, v1

    iget-object p0, p0, Lcom/vungle/ads/internal/f1;->c:Landroid/graphics/Rect;

    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    move-result p0

    int-to-long v3, p0

    mul-long/2addr v1, v3

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p0

    int-to-long v3, p0

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p0

    int-to-long p0, p0

    mul-long/2addr v3, p0

    const-wide/16 p0, 0x0

    cmp-long p0, v3, p0

    if-gtz p0, :cond_4

    goto :goto_1

    :cond_4
    const/16 p0, 0x64

    int-to-long p0, p0

    mul-long/2addr p0, v1

    int-to-long v1, p2

    mul-long/2addr v1, v3

    cmp-long p0, p0, v1

    if-ltz p0, :cond_5

    const/4 p0, 0x1

    return p0

    :cond_5
    :goto_1
    return v0
.end method

.method public static final b(Lcom/vungle/ads/internal/f1;)V
    .locals 3

    .line 6
    iget-boolean v0, p0, Lcom/vungle/ads/internal/f1;->f:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/vungle/ads/internal/f1;->f:Z

    .line 8
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->b:Landroid/os/Handler;

    iget-object p0, p0, Lcom/vungle/ads/internal/f1;->e:Lcom/vungle/ads/internal/e1;

    const-wide/16 v1, 0x64

    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public static final b(Lcom/vungle/ads/internal/f1;Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/vungle/ads/internal/d1;

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p1, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    .line 3
    iput-object v1, p1, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    .line 4
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 5
    iget-object p0, p0, Lcom/vungle/ads/internal/f1;->d:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public static final synthetic c(Lcom/vungle/ads/internal/f1;)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/vungle/ads/internal/f1;->f:Z

    return-void
.end method

.method public static final d(Lcom/vungle/ads/internal/f1;)Z
    .locals 4

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lcom/vungle/ads/internal/f1;->f:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v1, p0, Lcom/vungle/ads/internal/f1;->f:Z

    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->b:Landroid/os/Handler;

    iget-object p0, p0, Lcom/vungle/ads/internal/f1;->e:Lcom/vungle/ads/internal/e1;

    const-wide/16 v2, 0x64

    invoke-virtual {v0, p0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :goto_0
    return v1
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 58
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    .line 59
    invoke-virtual {p0, v1}, Lcom/vungle/ads/internal/f1;->a(Landroid/view/View;)V

    goto :goto_0

    .line 60
    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->b:Landroid/os/Handler;

    iget-object v1, p0, Lcom/vungle/ads/internal/f1;->e:Lcom/vungle/ads/internal/e1;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const/4 v0, 0x0

    .line 61
    iput-boolean v0, p0, Lcom/vungle/ads/internal/f1;->f:Z

    return-void
.end method

.method public final a(Landroid/view/View;)V
    .locals 3

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/d1;

    if-nez v0, :cond_0

    goto :goto_0

    .line 52
    :cond_0
    iget-object v1, v0, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    .line 53
    iput-object v2, v0, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    .line 54
    invoke-virtual {v1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 55
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->d:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v1, v0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 56
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/d1;

    if-eqz v0, :cond_3

    .line 57
    invoke-virtual {v0}, Lcom/vungle/ads/internal/d1;->a()Landroid/view/View$OnAttachStateChangeListener;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_3
    return-void
.end method

.method public final a(Landroid/view/View;Lcom/vungle/ads/internal/c1;)V
    .locals 5

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    iget-object v0, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/d1;

    if-nez v0, :cond_8

    .line 13
    new-instance v0, Lcom/vungle/ads/internal/d1;

    new-instance v1, Lcom/vungle/ads/internal/b1;

    invoke-direct {v1, p0}, Lcom/vungle/ads/internal/b1;-><init>(Lcom/vungle/ads/internal/f1;)V

    invoke-direct {v0, v1}, Lcom/vungle/ads/internal/d1;-><init>(Lcom/vungle/ads/internal/b1;)V

    .line 14
    iget-object v1, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    invoke-virtual {v0}, Lcom/vungle/ads/internal/d1;->a()Landroid/view/View$OnAttachStateChangeListener;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 16
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_6

    .line 17
    iget-object v1, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/vungle/ads/internal/d1;

    if-nez v1, :cond_0

    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v2

    .line 19
    invoke-virtual {v1}, Lcom/vungle/ads/internal/d1;->d()Landroid/view/ViewTreeObserver;

    move-result-object v3

    if-ne v3, v2, :cond_1

    goto :goto_1

    .line 20
    :cond_1
    iget-object v3, p0, Lcom/vungle/ads/internal/f1;->a:Ljava/util/Map;

    invoke-interface {v3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/vungle/ads/internal/d1;

    if-nez p1, :cond_2

    goto :goto_0

    .line 21
    :cond_2
    iget-object v3, p1, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    if-nez v3, :cond_3

    goto :goto_0

    :cond_3
    const/4 v4, 0x0

    .line 22
    iput-object v4, p1, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    .line 23
    invoke-virtual {v3}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result p1

    if-eqz p1, :cond_4

    .line 24
    iget-object p1, p0, Lcom/vungle/ads/internal/f1;->d:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v3, p1}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 25
    :cond_4
    :goto_0
    invoke-virtual {v2}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result p1

    if-nez p1, :cond_5

    .line 26
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "f1"

    const-string v1, "ViewTreeObserver of the tracked view\'s window is not alive, falling back to polling"

    invoke-static {p1, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 27
    :cond_5
    iget-object p1, p0, Lcom/vungle/ads/internal/f1;->d:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v2, p1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 28
    invoke-virtual {v1, v2}, Lcom/vungle/ads/internal/d1;->a(Landroid/view/ViewTreeObserver;)V

    .line 29
    :cond_6
    :goto_1
    iget-boolean p1, p0, Lcom/vungle/ads/internal/f1;->f:Z

    if-eqz p1, :cond_7

    goto :goto_2

    :cond_7
    const/4 p1, 0x1

    .line 30
    iput-boolean p1, p0, Lcom/vungle/ads/internal/f1;->f:Z

    .line 31
    iget-object p1, p0, Lcom/vungle/ads/internal/f1;->b:Landroid/os/Handler;

    iget-object v1, p0, Lcom/vungle/ads/internal/f1;->e:Lcom/vungle/ads/internal/e1;

    const-wide/16 v2, 0x64

    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 32
    :cond_8
    :goto_2
    invoke-virtual {v0}, Lcom/vungle/ads/internal/d1;->e()V

    .line 33
    invoke-virtual {v0, p2}, Lcom/vungle/ads/internal/d1;->a(Lcom/vungle/ads/internal/c1;)V

    return-void
.end method
