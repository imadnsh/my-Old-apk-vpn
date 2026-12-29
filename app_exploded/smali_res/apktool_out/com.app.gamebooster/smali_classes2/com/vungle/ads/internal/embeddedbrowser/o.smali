.class public final Lcom/vungle/ads/internal/embeddedbrowser/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lcom/vungle/ads/internal/embeddedbrowser/o;

.field public static final b:Lkotlin/Lazy;

.field public static c:Lcom/vungle/ads/internal/embeddedbrowser/i;

.field public static d:Ljava/lang/ref/WeakReference;

.field public static e:Ljava/lang/ref/WeakReference;

.field public static f:I

.field public static volatile g:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/o;

    invoke-direct {v0}, Lcom/vungle/ads/internal/embeddedbrowser/o;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->a:Lcom/vungle/ads/internal/embeddedbrowser/o;

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/l;->a:Lcom/vungle/ads/internal/embeddedbrowser/l;

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->b:Lkotlin/Lazy;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a()Landroid/os/Handler;
    .locals 1

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->b:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;

    return-object v0
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/k;)Ljava/lang/Object;
    .locals 3

    .line 3
    invoke-static {}, Lcom/vungle/ads/internal/util/a0;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/k;->invoke()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 4
    :cond_0
    new-instance v0, Ljava/util/concurrent/FutureTask;

    new-instance v1, Lnr;

    const/16 v2, 0xd

    invoke-direct {v1, p0, v2}, Lnr;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v1}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 5
    new-instance p0, Lcom/vungle/ads/internal/embeddedbrowser/n;

    invoke-direct {p0, v0}, Lcom/vungle/ads/internal/embeddedbrowser/n;-><init>(Ljava/util/concurrent/FutureTask;)V

    invoke-static {p0}, Lcom/vungle/ads/internal/util/a0;->a(Lte0;)V

    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final a(Lte0;)Ljava/lang/Object;
    .locals 1

    const-string v0, "$tmp0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->d:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public static b()Lcom/vungle/ads/internal/embeddedbrowser/i;
    .locals 2

    .line 2
    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->c:Lcom/vungle/ads/internal/embeddedbrowser/i;

    const/4 v1, 0x0

    .line 3
    sput-object v1, Lcom/vungle/ads/internal/embeddedbrowser/o;->c:Lcom/vungle/ads/internal/embeddedbrowser/i;

    return-object v0
.end method

.method public static b(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->d:Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-ne v0, p0, :cond_1

    .line 5
    sput-object v1, Lcom/vungle/ads/internal/embeddedbrowser/o;->d:Ljava/lang/ref/WeakReference;

    .line 6
    sput-object v1, Lcom/vungle/ads/internal/embeddedbrowser/o;->e:Ljava/lang/ref/WeakReference;

    const/4 p0, 0x0

    .line 7
    sput-boolean p0, Lcom/vungle/ads/internal/embeddedbrowser/o;->g:Z

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    const-string v0, "owner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    sget-object v0, Lcom/vungle/ads/internal/util/a0;->a:Landroid/os/Handler;

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/j;

    invoke-direct {v0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/j;-><init>(Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/vungle/ads/internal/util/a0;->a(Lte0;)V

    return-void
.end method

.method public final a(Landroid/content/Context;Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/Object;Ljava/lang/String;Lte0;)Z
    .locals 9

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "policy"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Lcom/vungle/ads/internal/embeddedbrowser/k;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object v7, p6

    move-object/from16 v8, p7

    invoke-direct/range {v1 .. v8}, Lcom/vungle/ads/internal/embeddedbrowser/k;-><init>(Landroid/content/Context;Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/Object;Ljava/lang/String;Lte0;)V

    invoke-static {v1}, Lcom/vungle/ads/internal/embeddedbrowser/o;->a(Lcom/vungle/ads/internal/embeddedbrowser/k;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 1

    const-string v0, "owner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/util/a0;->a:Landroid/os/Handler;

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/m;

    invoke-direct {v0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/m;-><init>(Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/vungle/ads/internal/util/a0;->a(Lte0;)V

    return-void
.end method

.method public final c()Z
    .locals 1

    sget-boolean v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->g:Z

    return v0
.end method
