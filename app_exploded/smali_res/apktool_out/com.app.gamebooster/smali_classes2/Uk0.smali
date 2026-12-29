.class public final LUk0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lkotlinx/coroutines/sync/Mutex;

.field public g:LOk0;

.field public h:LTE1;

.field public i:LYE1;

.field public j:LTE1;

.field public k:I

.field public final synthetic l:LOk0;

.field public final synthetic m:LTE1;

.field public final synthetic n:LYE1;


# direct methods
.method public constructor <init>(LOk0;LTE1;LYE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOk0;",
            "LTE1;",
            "LYE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LUk0;->l:LOk0;

    iput-object p2, p0, LUk0;->m:LTE1;

    iput-object p3, p0, LUk0;->n:LYE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LUk0;

    iget-object v0, p0, LUk0;->m:LTE1;

    iget-object v1, p0, LUk0;->n:LYE1;

    iget-object v2, p0, LUk0;->l:LOk0;

    invoke-direct {p1, v2, v0, v1, p2}, LUk0;-><init>(LOk0;LTE1;LYE1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LUk0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LUk0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LUk0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    const-string v0, "Huawei LocationServices getFusedLocationProviderClient failed! "

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, LUk0;->k:I

    const/4 v3, 0x1

    const/4 v4, 0x2

    const/4 v5, 0x0

    if-eqz v2, :cond_2

    if-eq v2, v3, :cond_1

    if-ne v2, v4, :cond_0

    iget-object v0, p0, LUk0;->j:LTE1;

    iget-object v1, p0, LUk0;->i:LYE1;

    iget-object v2, p0, LUk0;->h:LTE1;

    iget-object v3, p0, LUk0;->g:LOk0;

    iget-object v4, p0, LUk0;->f:Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v2, p0, LUk0;->i:LYE1;

    iget-object v3, p0, LUk0;->h:LTE1;

    iget-object v6, p0, LUk0;->g:LOk0;

    iget-object v7, p0, LUk0;->f:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v6

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LUk0;->l:LOk0;

    iget-object v2, p1, LOk0;->c:Lj41;

    iput-object v2, p0, LUk0;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, p0, LUk0;->g:LOk0;

    iget-object v6, p0, LUk0;->m:LTE1;

    iput-object v6, p0, LUk0;->h:LTE1;

    iget-object v7, p0, LUk0;->n:LYE1;

    iput-object v7, p0, LUk0;->i:LYE1;

    iput v3, p0, LUk0;->k:I

    invoke-virtual {v2, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_3

    goto :goto_2

    :cond_3
    move-object v3, v7

    move-object v7, v2

    move-object v2, v3

    move-object v3, v6

    :goto_0
    :try_start_1
    iget-object v6, p1, LOk0;->e:Lcom/huawei/hms/location/FusedLocationProviderClient;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez v6, :cond_4

    :try_start_2
    iget-object v6, p1, LOk0;->a:LWl0;

    check-cast v6, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v6, v6, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v6}, Lcom/huawei/hms/location/LocationServices;->getFusedLocationProviderClient(Landroid/content/Context;)Lcom/huawei/hms/location/FusedLocationProviderClient;

    move-result-object v6

    iput-object v6, p1, LOk0;->e:Lcom/huawei/hms/location/FusedLocationProviderClient;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    move-object v4, v7

    goto/16 :goto_5

    :catch_0
    move-exception p1

    :try_start_3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v5}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    iput-boolean p1, v3, LTE1;->a:Z

    goto :goto_4

    :cond_4
    :goto_1
    new-instance v0, LUq2;

    invoke-direct {v0}, LUq2;-><init>()V

    iget-object v6, p1, LOk0;->e:Lcom/huawei/hms/location/FusedLocationProviderClient;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6}, Lcom/huawei/hms/location/FusedLocationProviderClient;->getLastLocation()Lcom/huawei/hmf/tasks/Task;

    move-result-object v6

    new-instance v8, LPk0;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v6, v8}, Lcom/huawei/hmf/tasks/Task;->addOnSuccessListener(Lcom/huawei/hmf/tasks/OnSuccessListener;)Lcom/huawei/hmf/tasks/Task;

    move-result-object v6

    new-instance v8, LQk0;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v6, v8}, Lcom/huawei/hmf/tasks/Task;->addOnFailureListener(Lcom/huawei/hmf/tasks/OnFailureListener;)Lcom/huawei/hmf/tasks/Task;

    iput-object v7, p0, LUk0;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, p0, LUk0;->g:LOk0;

    iput-object v3, p0, LUk0;->h:LTE1;

    iput-object v2, p0, LUk0;->i:LYE1;

    iput-object v3, p0, LUk0;->j:LTE1;

    iput v4, p0, LUk0;->k:I

    iget-object v0, v0, LUq2;->a:Ljr;

    invoke-virtual {v0, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-ne v0, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    move-object v1, v2

    move-object v2, v3

    move-object v4, v7

    move-object v3, p1

    move-object p1, v0

    move-object v0, v2

    :goto_3
    :try_start_4
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, v0, LTE1;->a:Z

    iget-boolean p1, v2, LTE1;->a:Z

    if-eqz p1, :cond_6

    iget-object p1, v3, LOk0;->d:LF20;

    new-instance v0, LTk0;

    invoke-direct {v0, v3}, LTk0;-><init>(LOk0;)V

    invoke-virtual {p1, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    new-instance p1, LOk0$b;

    iget-object v0, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LOk0;

    iget-object v1, v3, LOk0;->a:LWl0;

    iget-object v2, v3, LOk0;->e:Lcom/huawei/hms/location/FusedLocationProviderClient;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p1, v0, v1, v2}, LOk0$b;-><init>(LOk0;LWl0;Lcom/huawei/hms/location/FusedLocationProviderClient;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_6
    move-object v7, v4

    :goto_4
    check-cast v7, Lj41;

    invoke-virtual {v7, v5}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_5
    check-cast v4, Lj41;

    invoke-virtual {v4, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method
