.class public Lyy2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# instance fields
.field public final synthetic a:I

.field public b:Z

.field public c:Z

.field public d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lyy2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private b(Z)V
    .locals 0

    return-void
.end method

.method private c(Z)V
    .locals 0

    return-void
.end method

.method private final e(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method private final f(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method private final g(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method private final h(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method private final i(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method private final j(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method private final k(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method private final l(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method private final m(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method private final n(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 0

    iget p1, p0, Lyy2;->a:I

    return-void
.end method

.method public d()Z
    .locals 1

    iget v0, p0, Lyy2;->a:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    iget p1, p0, Lyy2;->a:I

    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 0

    iget p1, p0, Lyy2;->a:I

    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 0

    iget p1, p0, Lyy2;->a:I

    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    iget p1, p0, Lyy2;->a:I

    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    iget p1, p0, Lyy2;->a:I

    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 1

    iget p1, p0, Lyy2;->a:I

    packed-switch p1, :pswitch_data_0

    iget-boolean p1, p0, Lyy2;->c:Z

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    iput-boolean v0, p0, Lyy2;->c:Z

    iget-boolean p1, p0, Lyy2;->b:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0, v0}, Lyy2;->a(Z)V

    iget-object p1, p0, Lyy2;->d:Ljava/lang/Object;

    check-cast p1, Lny2;

    if-eqz p1, :cond_0

    invoke-interface {p1, v0}, Lny2;->a(Z)V

    :cond_0
    return-void

    :pswitch_0
    iget-boolean p1, p0, Lyy2;->c:Z

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    iput-boolean v0, p0, Lyy2;->c:Z

    iget-boolean p1, p0, Lyy2;->b:Z

    if-eqz p1, :cond_1

    invoke-virtual {p0, v0}, Lyy2;->a(Z)V

    iget-object p1, p0, Lyy2;->d:Ljava/lang/Object;

    check-cast p1, Lmy2;

    if-eqz p1, :cond_1

    invoke-interface {p1, v0}, Lmy2;->a(Z)V

    :cond_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 1

    iget p1, p0, Lyy2;->a:I

    packed-switch p1, :pswitch_data_0

    new-instance p1, Landroid/app/ActivityManager$RunningAppProcessInfo;

    invoke-direct {p1}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    invoke-static {p1}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    iget p1, p1, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    const/16 v0, 0x64

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lyy2;->d()Z

    move-result p1

    if-eqz p1, :cond_1

    :goto_0
    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    iget-boolean v0, p0, Lyy2;->c:Z

    if-eq v0, p1, :cond_2

    iput-boolean p1, p0, Lyy2;->c:Z

    iget-boolean v0, p0, Lyy2;->b:Z

    if-eqz v0, :cond_2

    invoke-virtual {p0, p1}, Lyy2;->a(Z)V

    iget-object v0, p0, Lyy2;->d:Ljava/lang/Object;

    check-cast v0, Lny2;

    if-eqz v0, :cond_2

    invoke-interface {v0, p1}, Lny2;->a(Z)V

    :cond_2
    return-void

    :pswitch_0
    new-instance p1, Landroid/app/ActivityManager$RunningAppProcessInfo;

    invoke-direct {p1}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    invoke-static {p1}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    iget p1, p1, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    const/16 v0, 0x64

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p0}, Lyy2;->d()Z

    move-result p1

    if-eqz p1, :cond_4

    :goto_2
    const/4 p1, 0x1

    goto :goto_3

    :cond_4
    const/4 p1, 0x0

    :goto_3
    iget-boolean v0, p0, Lyy2;->c:Z

    if-eq v0, p1, :cond_5

    iput-boolean p1, p0, Lyy2;->c:Z

    iget-boolean v0, p0, Lyy2;->b:Z

    if-eqz v0, :cond_5

    invoke-virtual {p0, p1}, Lyy2;->a(Z)V

    iget-object v0, p0, Lyy2;->d:Ljava/lang/Object;

    check-cast v0, Lmy2;

    if-eqz v0, :cond_5

    invoke-interface {v0, p1}, Lmy2;->a(Z)V

    :cond_5
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
