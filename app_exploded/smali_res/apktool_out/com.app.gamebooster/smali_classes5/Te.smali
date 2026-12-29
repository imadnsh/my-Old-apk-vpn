.class public final LTe;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ltz0;
.implements LRI0;


# instance fields
.field public a:I

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x20

    .line 6
    new-array v1, v0, [Lal0;

    iput-object v1, p0, LTe;->b:Ljava/lang/Object;

    .line 7
    new-array v1, v0, [F

    iput-object v1, p0, LTe;->c:Ljava/lang/Object;

    .line 8
    new-array v0, v0, [B

    iput-object v0, p0, LTe;->d:Ljava/lang/Object;

    .line 9
    sget-object v0, LYL1;->a:LP31;

    .line 10
    new-instance v0, LP31;

    invoke-direct {v0}, LP31;-><init>()V

    .line 11
    iput-object v0, p0, LTe;->e:Ljava/lang/Object;

    .line 12
    new-instance v0, LP31;

    invoke-direct {v0}, LP31;-><init>()V

    .line 13
    iput-object v0, p0, LTe;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, LTe;->a:I

    .line 3
    iput-object p1, p0, LTe;->b:Ljava/lang/Object;

    .line 4
    invoke-static {}, Lqf;->a()Lqf;

    move-result-object p1

    iput-object p1, p0, LTe;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public K(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 2

    iget-object v0, p0, LTe;->b:Ljava/lang/Object;

    check-cast v0, LwA0;

    iget-object v0, v0, LwA0;->c:LCA0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LCA0;->i:Ljava/util/HashSet;

    const-string v1, "JS_FEATURE_EVALUATE_WITHOUT_TRANSACTION_LIMIT"

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    new-instance v0, Lzg;

    const/16 v1, 0xe

    invoke-direct {v0, v1, p0, p1}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0}, LyB2;->v(Lwt;)Lyt;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance v0, Lzg;

    const/16 v1, 0xd

    invoke-direct {v0, v1, p0, p1}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0}, LyB2;->v(Lwt;)Lyt;

    move-result-object p1

    return-object p1
.end method

.method public a()V
    .locals 5

    iget-object v0, p0, LTe;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_6

    iget-object v2, p0, LTe;->d:Ljava/lang/Object;

    check-cast v2, Lpu;

    if-eqz v2, :cond_4

    iget-object v2, p0, LTe;->f:Ljava/lang/Object;

    check-cast v2, Lpu;

    if-nez v2, :cond_0

    new-instance v2, Lpu;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, p0, LTe;->f:Ljava/lang/Object;

    :cond_0
    iget-object v2, p0, LTe;->f:Ljava/lang/Object;

    check-cast v2, Lpu;

    const/4 v3, 0x0

    iput-object v3, v2, Lpu;->c:Ljava/lang/Object;

    const/4 v4, 0x0

    iput-boolean v4, v2, Lpu;->b:Z

    iput-object v3, v2, Lpu;->d:Ljava/lang/Object;

    iput-boolean v4, v2, Lpu;->a:Z

    sget-object v3, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v0}, Lpn2;->c(Landroid/view/View;)Landroid/content/res/ColorStateList;

    move-result-object v3

    const/4 v4, 0x1

    if-eqz v3, :cond_1

    iput-boolean v4, v2, Lpu;->b:Z

    iput-object v3, v2, Lpu;->c:Ljava/lang/Object;

    :cond_1
    invoke-static {v0}, Lpn2;->d(Landroid/view/View;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v3

    if-eqz v3, :cond_2

    iput-boolean v4, v2, Lpu;->a:Z

    iput-object v3, v2, Lpu;->d:Ljava/lang/Object;

    :cond_2
    iget-boolean v3, v2, Lpu;->b:Z

    if-nez v3, :cond_3

    iget-boolean v3, v2, Lpu;->a:Z

    if-eqz v3, :cond_4

    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v0

    invoke-static {v1, v2, v0}, Lqf;->e(Landroid/graphics/drawable/Drawable;Lpu;[I)V

    return-void

    :cond_4
    iget-object v2, p0, LTe;->e:Ljava/lang/Object;

    check-cast v2, Lpu;

    if-eqz v2, :cond_5

    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v0

    invoke-static {v1, v2, v0}, Lqf;->e(Landroid/graphics/drawable/Drawable;Lpu;[I)V

    return-void

    :cond_5
    iget-object v2, p0, LTe;->d:Ljava/lang/Object;

    check-cast v2, Lpu;

    if-eqz v2, :cond_6

    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v0

    invoke-static {v1, v2, v0}, Lqf;->e(Landroid/graphics/drawable/Drawable;Lpu;[I)V

    :cond_6
    return-void
.end method

.method public b()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public c(Landroidx/javascriptengine/IsolateTerminatedException;)V
    .locals 3

    iget-object v0, p0, LTe;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LTe;->e:Ljava/lang/Object;

    check-cast v1, Ljava/util/Set;

    sget-object v2, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    iput-object v2, p0, LTe;->e:Ljava/lang/Object;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lut;

    invoke-virtual {v1, p1}, Lut;->b(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public close()V
    .locals 3

    :try_start_0
    iget-object v0, p0, LTe;->d:Ljava/lang/Object;

    check-cast v0, LRm0;

    check-cast v0, LPm0;

    invoke-virtual {v0}, LPm0;->f()V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_0

    :catch_2
    move-exception v0

    goto :goto_1

    :goto_0
    const-string v1, "IsolateUsableState"

    const-string v2, "Exception was thrown during close()"

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    invoke-virtual {p0, v0}, LTe;->g(Ljava/lang/Exception;)LFr;

    goto :goto_2

    :goto_1
    invoke-virtual {p0, v0}, LTe;->g(Ljava/lang/Exception;)LFr;

    :goto_2
    new-instance v0, Landroidx/javascriptengine/IsolateTerminatedException;

    const-string v1, "isolate closed"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LTe;->c(Landroidx/javascriptengine/IsolateTerminatedException;)V

    return-void
.end method

.method public d()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, LTe;->e:Ljava/lang/Object;

    check-cast v0, Lpu;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lpu;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/ColorStateList;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public e()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    iget-object v0, p0, LTe;->e:Ljava/lang/Object;

    check-cast v0, Lpu;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lpu;->d:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/PorterDuff$Mode;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public f(Lut;ILjava/lang/String;)V
    .locals 3

    if-eqz p2, :cond_2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_1

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    new-instance v0, Landroidx/javascriptengine/JavaScriptException;

    const-string v1, "Unknown error: code "

    const-string v2, ": "

    invoke-static {p2, v1, v2, p3}, LxM;->c(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Lut;->b(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    new-instance p2, Landroidx/javascriptengine/DataInputException;

    invoke-direct {p2, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lut;->b(Ljava/lang/Throwable;)V

    return-void

    :cond_1
    new-instance p2, LFr;

    const/4 v0, 0x3

    invoke-direct {p2, v0, p3}, LFr;-><init>(ILjava/lang/String;)V

    iget-object p3, p0, LTe;->b:Ljava/lang/Object;

    check-cast p3, LwA0;

    invoke-virtual {p3, p2}, LwA0;->h(LFr;)Z

    invoke-virtual {p2}, LFr;->a()Landroidx/javascriptengine/IsolateTerminatedException;

    move-result-object p2

    invoke-virtual {p1, p2}, Lut;->b(Ljava/lang/Throwable;)V

    return-void

    :cond_2
    new-instance p2, Landroidx/javascriptengine/EvaluationFailedException;

    invoke-direct {p2, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lut;->b(Ljava/lang/Throwable;)V

    return-void
.end method

.method public g(Ljava/lang/Exception;)LFr;
    .locals 2

    iget-object v0, p0, LTe;->b:Ljava/lang/Object;

    check-cast v0, LwA0;

    iget-object v1, v0, LwA0;->c:LCA0;

    invoke-virtual {v1, p1}, LCA0;->h(Ljava/lang/Exception;)V

    invoke-virtual {v0}, LwA0;->i()LFr;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1
.end method

.method public h(Landroid/util/AttributeSet;I)V
    .locals 11

    iget-object v0, p0, LTe;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v4, Lcw1;->A:[I

    const/4 v9, 0x0

    invoke-static {p2, v9, v1, p1, v4}, LpI1;->n(IILandroid/content/Context;Landroid/util/AttributeSet;[I)LpI1;

    move-result-object v1

    iget-object v2, v1, LpI1;->c:Ljava/lang/Object;

    move-object v10, v2

    check-cast v10, Landroid/content/res/TypedArray;

    iget-object v2, p0, LTe;->b:Ljava/lang/Object;

    check-cast v2, Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    iget-object v5, v1, LpI1;->c:Ljava/lang/Object;

    move-object v6, v5

    check-cast v6, Landroid/content/res/TypedArray;

    const/4 v8, 0x0

    move-object v5, p1

    move v7, p2

    invoke-static/range {v2 .. v8}, Lxn2;->p(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    :try_start_0
    invoke-virtual {v10, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p1

    const/4 p2, -0x1

    if-eqz p1, :cond_0

    invoke-virtual {v10, v9, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, LTe;->a:I

    iget-object p1, p0, LTe;->c:Ljava/lang/Object;

    check-cast p1, Lqf;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    iget v3, p0, LTe;->a:I

    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v4, p1, Lqf;->a:LXH1;

    invoke-virtual {v4, v3, v2}, LXH1;->f(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit p1

    if-eqz v2, :cond_0

    invoke-virtual {p0, v2}, LTe;->m(Landroid/content/res/ColorStateList;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object p2, v0

    :try_start_3
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw p2

    :cond_0
    :goto_0
    const/4 p1, 0x1

    invoke-virtual {v10, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v1, p1}, LpI1;->f(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-static {v0, p1}, Lpn2;->i(Landroid/view/View;Landroid/content/res/ColorStateList;)V

    :cond_1
    const/4 p1, 0x2

    invoke-virtual {v10, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v10, p1, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    const/4 p2, 0x0

    invoke-static {p1, p2}, LWW;->c(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object p1

    invoke-static {v0, p1}, Lpn2;->j(Landroid/view/View;Landroid/graphics/PorterDuff$Mode;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_2
    invoke-virtual {v1}, LpI1;->p()V

    return-void

    :goto_1
    invoke-virtual {v1}, LpI1;->p()V

    throw p1
.end method

.method public i()V
    .locals 3

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v0, p0, LTe;->c:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/ViewGroupManager;

    iget-object v1, p0, LTe;->d:Ljava/lang/Object;

    check-cast v1, Landroid/view/ViewGroup;

    iget-object v2, p0, LTe;->b:Ljava/lang/Object;

    check-cast v2, Landroid/view/View;

    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/uimanager/ViewGroupManager;->removeView(Landroid/view/ViewGroup;Landroid/view/View;)V

    iget-object v0, p0, LTe;->f:Ljava/lang/Object;

    check-cast v0, LN61;

    invoke-virtual {v0, v2}, LN61;->dropView(Landroid/view/View;)V

    iget-object v1, p0, LTe;->e:Ljava/lang/Object;

    check-cast v1, Ljava/util/Set;

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v0}, LN61;->a(LN61;)Ljava/util/HashMap;

    move-result-object v0

    iget v1, p0, LTe;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public j()V
    .locals 1

    const/4 v0, -0x1

    iput v0, p0, LTe;->a:I

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LTe;->m(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p0}, LTe;->a()V

    return-void
.end method

.method public k(I)V
    .locals 3

    iput p1, p0, LTe;->a:I

    iget-object v0, p0, LTe;->c:Ljava/lang/Object;

    check-cast v0, Lqf;

    if-eqz v0, :cond_0

    iget-object v1, p0, LTe;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, Lqf;->a:LXH1;

    invoke-virtual {v2, p1, v1}, LXH1;->f(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, LTe;->m(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p0}, LTe;->a()V

    return-void
.end method

.method public l(Lut;)V
    .locals 2

    iget-object v0, p0, LTe;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LTe;->e:Ljava/lang/Object;

    check-cast v1, Ljava/util/Set;

    invoke-interface {v1, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public m(Landroid/content/res/ColorStateList;)V
    .locals 1

    if-eqz p1, :cond_1

    iget-object v0, p0, LTe;->d:Ljava/lang/Object;

    check-cast v0, Lpu;

    if-nez v0, :cond_0

    new-instance v0, Lpu;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LTe;->d:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, LTe;->d:Ljava/lang/Object;

    check-cast v0, Lpu;

    iput-object p1, v0, Lpu;->c:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lpu;->b:Z

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    iput-object p1, p0, LTe;->d:Ljava/lang/Object;

    :goto_0
    invoke-virtual {p0}, LTe;->a()V

    return-void
.end method

.method public n(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, LTe;->e:Ljava/lang/Object;

    check-cast v0, Lpu;

    if-nez v0, :cond_0

    new-instance v0, Lpu;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LTe;->e:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, LTe;->e:Ljava/lang/Object;

    check-cast v0, Lpu;

    iput-object p1, v0, Lpu;->c:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lpu;->b:Z

    invoke-virtual {p0}, LTe;->a()V

    return-void
.end method

.method public o(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    iget-object v0, p0, LTe;->e:Ljava/lang/Object;

    check-cast v0, Lpu;

    if-nez v0, :cond_0

    new-instance v0, Lpu;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LTe;->e:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, LTe;->e:Ljava/lang/Object;

    check-cast v0, Lpu;

    iput-object p1, v0, Lpu;->d:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lpu;->a:Z

    invoke-virtual {p0}, LTe;->a()V

    return-void
.end method

.method public z(LFr;)V
    .locals 2

    invoke-virtual {p1}, LFr;->a()Landroidx/javascriptengine/IsolateTerminatedException;

    move-result-object v0

    invoke-virtual {p0, v0}, LTe;->c(Landroidx/javascriptengine/IsolateTerminatedException;)V

    iget-object v0, p0, LTe;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    new-instance v1, Luz0;

    invoke-direct {v1, p1}, Luz0;-><init>(LFr;)V

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->forEach(Ljava/util/function/BiConsumer;)V

    return-void
.end method
