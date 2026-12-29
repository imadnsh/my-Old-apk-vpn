.class public final LVh0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LYE1;

.field public final synthetic g:LQh0;

.field public final synthetic h:LTE1;


# direct methods
.method public constructor <init>(LYE1;LQh0;LTE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYE1;",
            "LQh0;",
            "LTE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LVh0;->f:LYE1;

    iput-object p2, p0, LVh0;->g:LQh0;

    iput-object p3, p0, LVh0;->h:LTE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LVh0;

    iget-object v0, p0, LVh0;->g:LQh0;

    iget-object v1, p0, LVh0;->h:LTE1;

    iget-object v2, p0, LVh0;->f:LYE1;

    invoke-direct {p1, v2, v0, v1, p2}, LVh0;-><init>(LYE1;LQh0;LTE1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LVh0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LVh0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LVh0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LQh0$b;

    iget-object v0, p0, LVh0;->f:LYE1;

    iget-object v1, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v1, LQh0;

    invoke-direct {p1, v1}, LQh0$b;-><init>(LQh0;)V

    new-instance v1, Lcom/google/android/gms/common/api/GoogleApiClient$Builder;

    iget-object v2, p0, LVh0;->g:LQh0;

    iget-object v3, v2, LQh0;->a:LWl0;

    iget-object v4, v2, LQh0;->b:Lum0;

    check-cast v3, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v3, v3, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v1, v3}, Lcom/google/android/gms/common/api/GoogleApiClient$Builder;-><init>(Landroid/content/Context;)V

    sget-object v3, Lcom/google/android/gms/location/LocationServices;->API:Lcom/google/android/gms/common/api/Api;

    invoke-virtual {v1, v3}, Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->addApi(Lcom/google/android/gms/common/api/Api;)Lcom/google/android/gms/common/api/GoogleApiClient$Builder;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->addConnectionCallbacks(Lcom/google/android/gms/common/api/GoogleApiClient$ConnectionCallbacks;)Lcom/google/android/gms/common/api/GoogleApiClient$Builder;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->addOnConnectionFailedListener(Lcom/google/android/gms/common/api/GoogleApiClient$OnConnectionFailedListener;)Lcom/google/android/gms/common/api/GoogleApiClient$Builder;

    move-result-object p1

    iget-object v1, v2, LQh0;->c:LQh0$c;

    iget-object v1, v1, LQh0$c;->a:Landroid/os/Handler;

    invoke-virtual {p1, v1}, Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->setHandler(Landroid/os/Handler;)Lcom/google/android/gms/common/api/GoogleApiClient$Builder;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->build()Lcom/google/android/gms/common/api/GoogleApiClient;

    move-result-object p1

    new-instance v1, LYh0;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v1, p1}, LYh0;-><init>(Lcom/google/android/gms/common/api/GoogleApiClient;)V

    iget-object v3, v1, LYh0;->a:Lcom/google/android/gms/common/api/GoogleApiClient;

    const/4 v5, 0x0

    :try_start_0
    iget-object v6, v1, LYh0;->b:Ljava/lang/Class;

    const-string v7, "blockingConnect"

    invoke-virtual {v6, v7, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    invoke-virtual {v6, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    const-string v7, "null cannot be cast to non-null type com.google.android.gms.common.ConnectionResult"

    invoke-static {v6, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lcom/google/android/gms/common/ConnectionResult;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v6

    invoke-virtual {v6}, Ljava/lang/Throwable;->printStackTrace()V

    move-object v6, v5

    :goto_0
    if-eqz v6, :cond_1

    invoke-virtual {v6}, Lcom/google/android/gms/common/ConnectionResult;->isSuccess()Z

    move-result v7

    const/4 v8, 0x1

    if-ne v7, v8, :cond_1

    iget-object v5, v2, LQh0;->h:Landroid/location/Location;

    if-nez v5, :cond_0

    move-object v5, v4

    check-cast v5, Lmf0;

    invoke-virtual {v5, p1}, Lmf0;->b(Lcom/google/android/gms/common/api/GoogleApiClient;)Landroid/location/Location;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {v2, p1}, LQh0;->a(LQh0;Landroid/location/Location;)V

    :cond_0
    iget-object p1, v0, LYE1;->a:Ljava/lang/Object;

    check-cast p1, LQh0;

    new-instance v5, LQh0$d;

    iget-object v2, v2, LQh0;->a:LWl0;

    invoke-direct {v5, v2, p1, v3, v4}, LQh0$d;-><init>(LWl0;LQh0;Lcom/google/android/gms/common/api/GoogleApiClient;Lum0;)V

    iput-object v5, p1, LQh0;->g:LQh0$d;

    iget-object p1, v0, LYE1;->a:Ljava/lang/Object;

    check-cast p1, LQh0;

    iput-object v1, p1, LQh0;->f:LYh0;

    iget-object p1, p0, LVh0;->h:LTE1;

    iput-boolean v8, p1, LTE1;->a:Z

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "GMSLocationController connection to GoogleApiService failed: ("

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-eqz v6, :cond_2

    invoke-virtual {v6}, Lcom/google/android/gms/common/ConnectionResult;->getErrorCode()I

    move-result v0

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    goto :goto_1

    :cond_2
    move-object v1, v5

    :goto_1
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ") "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v6, :cond_3

    invoke-virtual {v6}, Lcom/google/android/gms/common/ConnectionResult;->getErrorMessage()Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_3
    move-object v0, v5

    :goto_2
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v5}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
