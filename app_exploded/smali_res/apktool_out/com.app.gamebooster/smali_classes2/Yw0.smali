.class public final LYw0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLd1;
.implements Lcom/facebook/react/bridge/LifecycleEventListener;


# static fields
.field public static final a:LYw0;

.field public static final b:Ljava/util/HashSet;

.field public static c:Ljava/lang/ref/WeakReference;

.field public static d:Z

.field public static e:Z

.field public static final f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LYw0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LYw0;->a:LYw0;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    sput-object v0, LYw0;->b:Ljava/util/HashSet;

    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, LYw0;->c:Ljava/lang/ref/WeakReference;

    const/4 v0, 0x1

    sput-boolean v0, LYw0;->f:Z

    return-void
.end method


# virtual methods
.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 3

    const-string v0, "v"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-boolean v0, LYw0;->f:Z

    if-eqz v0, :cond_0

    invoke-static {p1, p2}, Lxn2;->k(Landroid/view/View;LQt2;)LQt2;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p2

    :goto_0
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v1, LYw0;->b:Ljava/util/HashSet;

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LLd1;

    invoke-interface {v0, p1, p2}, LLd1;->j(Landroid/view/View;LQt2;)LQt2;

    move-result-object v0

    const-string v2, "onApplyWindowInsets(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    return-object v0
.end method

.method public final onHostDestroy()V
    .locals 3

    sget-object v0, LYw0;->c:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    sget-boolean v1, LYw0;->d:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lpn2;->m(Landroid/view/View;LLd1;)V

    sput-boolean v2, LYw0;->d:Z

    sget-object v0, LYw0;->c:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->clear()V

    :cond_0
    sput-boolean v2, LYw0;->e:Z

    return-void
.end method

.method public final onHostPause()V
    .locals 0

    return-void
.end method

.method public final onHostResume()V
    .locals 0

    return-void
.end method
