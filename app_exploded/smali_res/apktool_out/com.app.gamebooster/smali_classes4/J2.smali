.class public abstract LJ2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW01;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x2

    .line 11
    new-array v0, v0, [I

    iput-object v0, p0, LJ2;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, LJ2;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LJ2;->b:Ljava/lang/Object;

    .line 4
    new-instance p1, Ly62;

    .line 5
    const-string v0, "Universal"

    const-string v1, "Module"

    .line 6
    invoke-static {v0, p2, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 7
    invoke-direct {p1, p2}, Ly62;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, LJ2;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ2;->a:Ljava/lang/Object;

    iput-object p2, p0, LJ2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lof;)V
    .locals 0

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ2;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public G(LTs;)LV01;
    .locals 5

    new-instance v0, LJv1;

    iget-object v1, p0, LJ2;->a:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    iget-object v2, p0, LJ2;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Class;

    const-class v3, Ljava/io/File;

    invoke-virtual {p1, v3, v2}, LTs;->Q(Ljava/lang/Class;Ljava/lang/Class;)LV01;

    move-result-object v3

    const-class v4, Landroid/net/Uri;

    invoke-virtual {p1, v4, v2}, LTs;->Q(Ljava/lang/Class;Ljava/lang/Class;)LV01;

    move-result-object p1

    invoke-direct {v0, v1, v3, p1, v2}, LJv1;-><init>(Landroid/content/Context;LV01;LV01;Ljava/lang/Class;)V

    return-object v0
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, LJ2;->a:Ljava/lang/Object;

    check-cast v0, Llf;

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v1, p0, LJ2;->b:Ljava/lang/Object;

    check-cast v1, Lof;

    iget-object v1, v1, Lof;->k:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v0, 0x0

    iput-object v0, p0, LJ2;->a:Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public abstract d()Landroid/content/IntentFilter;
.end method

.method public abstract e(I)[I
.end method

.method public abstract f()I
.end method

.method public g(Landroid/view/MenuItem;)Landroid/view/MenuItem;
    .locals 2

    instance-of v0, p1, Lu32;

    if-eqz v0, :cond_2

    check-cast p1, Lu32;

    iget-object v0, p0, LJ2;->b:Ljava/lang/Object;

    check-cast v0, LcU1;

    if-nez v0, :cond_0

    new-instance v0, LcU1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LcU1;-><init>(I)V

    iput-object v0, p0, LJ2;->b:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, LJ2;->b:Ljava/lang/Object;

    check-cast v0, LcU1;

    invoke-virtual {v0, p1}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/MenuItem;

    if-nez v0, :cond_1

    new-instance v0, LzZ0;

    iget-object v1, p0, LJ2;->a:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-direct {v0, v1, p1}, LzZ0;-><init>(Landroid/content/Context;Lu32;)V

    iget-object v1, p0, LJ2;->b:Ljava/lang/Object;

    check-cast v1, LcU1;

    invoke-virtual {v1, p1, v0}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-object v0

    :cond_2
    return-object p1
.end method

.method public h(II)[I
    .locals 2

    if-ltz p1, :cond_1

    if-ltz p2, :cond_1

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LJ2;->b:Ljava/lang/Object;

    check-cast v0, [I

    const/4 v1, 0x0

    aput p1, v0, v1

    const/4 p1, 0x1

    aput p2, v0, p1

    return-object v0

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LJ2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "text"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public abstract j()V
.end method

.method public abstract k(I)[I
.end method

.method public l()V
    .locals 3

    invoke-virtual {p0}, LJ2;->c()V

    invoke-virtual {p0}, LJ2;->d()Landroid/content/IntentFilter;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/IntentFilter;->countActions()I

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, LJ2;->a:Ljava/lang/Object;

    check-cast v1, Llf;

    if-nez v1, :cond_1

    new-instance v1, Llf;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Llf;-><init>(Ljava/lang/Object;I)V

    iput-object v1, p0, LJ2;->a:Ljava/lang/Object;

    :cond_1
    iget-object v1, p0, LJ2;->b:Ljava/lang/Object;

    check-cast v1, Lof;

    iget-object v1, v1, Lof;->k:Landroid/content/Context;

    iget-object v2, p0, LJ2;->a:Ljava/lang/Object;

    check-cast v2, Llf;

    invoke-virtual {v1, v2, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    return-void
.end method
