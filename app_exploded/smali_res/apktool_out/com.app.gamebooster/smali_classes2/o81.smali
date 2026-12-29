.class public final Lo81;
.super LjE;
.source "SourceFile"


# instance fields
.field public final f:Landroid/net/ConnectivityManager;

.field public final g:LW4;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lev2;)V
    .locals 0

    invoke-direct {p0, p1, p2}, LjE;-><init>(Landroid/content/Context;Lev2;)V

    iget-object p1, p0, LjE;->b:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    const-string p2, "connectivity"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type android.net.ConnectivityManager"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/net/ConnectivityManager;

    iput-object p1, p0, Lo81;->f:Landroid/net/ConnectivityManager;

    new-instance p1, LW4;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LW4;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lo81;->g:LW4;

    return-void
.end method


# virtual methods
.method public final g()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lo81;->f:Landroid/net/ConnectivityManager;

    invoke-static {v0}, Lp81;->a(Landroid/net/ConnectivityManager;)Ln81;

    move-result-object v0

    return-object v0
.end method

.method public final i()V
    .locals 4

    const-string v0, "Received exception while registering network callback"

    :try_start_0
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    sget-object v2, Lp81;->a:Ljava/lang/String;

    const-string v3, "Registering network callback"

    invoke-virtual {v1, v2, v3}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lo81;->f:Landroid/net/ConnectivityManager;

    iget-object v2, p0, Lo81;->g:LW4;

    invoke-static {v1, v2}, LJ71;->a(Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v1

    goto :goto_0

    :catch_1
    move-exception v1

    goto :goto_1

    :goto_0
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    sget-object v3, Lp81;->a:Ljava/lang/String;

    invoke-virtual {v2, v3, v0, v1}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :goto_1
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    sget-object v3, Lp81;->a:Ljava/lang/String;

    invoke-virtual {v2, v3, v0, v1}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method

.method public final j()V
    .locals 4

    const-string v0, "Received exception while unregistering network callback"

    :try_start_0
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    sget-object v2, Lp81;->a:Ljava/lang/String;

    const-string v3, "Unregistering network callback"

    invoke-virtual {v1, v2, v3}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lo81;->f:Landroid/net/ConnectivityManager;

    iget-object v2, p0, Lo81;->g:LW4;

    invoke-static {v1, v2}, LH71;->c(Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v1

    goto :goto_0

    :catch_1
    move-exception v1

    goto :goto_1

    :goto_0
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    sget-object v3, Lp81;->a:Ljava/lang/String;

    invoke-virtual {v2, v3, v0, v1}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :goto_1
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    sget-object v3, Lp81;->a:Ljava/lang/String;

    invoke-virtual {v2, v3, v0, v1}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method
