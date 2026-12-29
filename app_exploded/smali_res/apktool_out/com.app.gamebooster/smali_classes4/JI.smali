.class public final LJI;
.super LQI;
.source "SourceFile"


# instance fields
.field public final b:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public c:Ljava/lang/String;

.field public final d:LQz0;

.field public final e:LQz0;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJI;->b:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance p1, LQz0;

    const/16 v0, 0xb

    invoke-direct {p1, v0}, LQz0;-><init>(I)V

    iput-object p1, p0, LJI;->d:LQz0;

    new-instance p1, LQz0;

    invoke-direct {p1, v0}, LQz0;-><init>(I)V

    iput-object p1, p0, LJI;->e:LQz0;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, LJI;->c:Ljava/lang/String;

    if-eqz v0, :cond_0

    iget-object v0, p0, LJI;->b:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0, p0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LJI;->c:Ljava/lang/String;

    iget-object v1, p0, LJI;->d:LQz0;

    iput-object v0, v1, LQz0;->b:Ljava/lang/Object;

    iget-object v1, v1, LQz0;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedList;

    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    iget-object v1, p0, LJI;->e:LQz0;

    iput-object v0, v1, LQz0;->b:Ljava/lang/Object;

    iget-object v0, v1, LQz0;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedList;

    invoke-virtual {v0}, Ljava/util/LinkedList;->clear()V

    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, LJI;->c:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, LJI;->a()V

    :cond_0
    iget-object v0, p0, LJI;->c:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LJI;->b:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1, p0}, LGI;->a(Landroid/content/Context;Ljava/lang/String;LQI;)Z

    iput-object p1, p0, LJI;->c:Ljava/lang/String;

    :cond_1
    return-void
.end method

.method public final onBindingDied(Landroid/content/ComponentName;)V
    .locals 1

    const-string v0, "componentName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "getPackageName(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LJI;->c:Ljava/lang/String;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LJI;->a()V

    :cond_0
    return-void
.end method

.method public final onCustomTabsServiceConnected(Landroid/content/ComponentName;LGI;)V
    .locals 1

    const-string v0, "componentName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "getPackageName(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LJI;->c:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LJI;->d:LQz0;

    invoke-virtual {p1, p2}, LQz0;->F(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    const-string v0, "componentName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "getPackageName(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LJI;->c:Ljava/lang/String;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LJI;->a()V

    :cond_0
    return-void
.end method
