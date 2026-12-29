.class public Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;
.super Landroidx/work/Worker;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;->a:Z

    iput-boolean p1, p0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;->b:Z

    return-void
.end method


# virtual methods
.method public final doWork()LAP0;
    .locals 7

    const-string v0, "AkamaiWorker::onStartJob()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v0

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "protocol"

    invoke-virtual {v0, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v0, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    const-string v2, "host"

    invoke-virtual {v0, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v0, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    const-string v2, "sleep"

    const/4 v3, -0x1

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v4

    if-eq v4, v3, :cond_2

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v1, v2, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_2
    const-string v2, "testDuration"

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v4

    if-eq v4, v3, :cond_3

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v1, v2, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_3
    const-string v2, "port"

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v4

    if-eq v4, v3, :cond_4

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v1, v2, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_4
    const-string v2, "tcpNoDelay"

    const/4 v4, 0x1

    invoke-virtual {v0, v2, v4}, LsJ;->b(Ljava/lang/String;Z)Z

    move-result v5

    invoke-virtual {v1, v2, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const-string v2, "city"

    invoke-virtual {v0, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_5

    invoke-virtual {v0, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v2, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    const-string v2, "routerPing"

    invoke-virtual {v0, v2, v4}, LsJ;->b(Ljava/lang/String;Z)Z

    move-result v5

    invoke-virtual {v1, v2, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const-string v2, "pingCount"

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v5

    if-eq v5, v3, :cond_6

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v1, v2, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_6
    const-string v2, "pingTimeout"

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v5

    if-eq v5, v3, :cond_7

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v1, v2, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_7
    const-string v2, "pingDeadline"

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v5

    if-eq v5, v3, :cond_8

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v1, v2, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_8
    const-string v2, "pingSleep"

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v5

    if-eq v5, v3, :cond_9

    invoke-virtual {v0, v2, v3}, LsJ;->c(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_9
    new-instance v0, Lig;

    new-instance v2, LOw2;

    invoke-direct {v2, p0}, LOw2;-><init>(Ljava/lang/Object;)V

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v2, v0, Lig;->b:Ljava/lang/Object;

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iput-object v1, v0, Lig;->h:Ljava/lang/Object;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    iput-object v3, v0, Lig;->e:Ljava/lang/Object;

    invoke-virtual {v1}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v1, "SC_MAIN"

    :try_start_0
    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3}, LDz2;->B()Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v3

    if-eqz v3, :cond_a

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v5

    if-eqz v5, :cond_a

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v5

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getLocationHelper()Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;

    move-result-object v5

    if-eqz v5, :cond_a

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v5

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getLocationHelper()Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;

    move-result-object v5

    invoke-virtual {v5, v2}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->getType(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_a

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v3

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getLocationHelper()Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;

    move-result-object v3

    invoke-virtual {v3, v2}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->getType(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_a
    :goto_0
    invoke-static {v2, v1}, LOr2;->a(Landroid/content/Context;Ljava/lang/String;)Ltx2;

    move-result-object v1

    iput-object v1, v0, Lig;->g:Ljava/lang/Object;

    new-instance v3, LPH1;

    const/4 v5, 0x0

    invoke-direct {v3, v5, v0, v2}, LPH1;-><init>(ZLjava/lang/Object;Ljava/lang/Object;)V

    const-wide/16 v5, 0x2710

    invoke-interface {v1, v5, v6, v3}, Ltx2;->a(JLNw2;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    const-wide/32 v5, 0x927c0

    cmp-long v2, v2, v5

    if-gez v2, :cond_b

    iget-boolean v2, p0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;->a:Z

    if-nez v2, :cond_b

    iget-boolean v2, p0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;->b:Z

    if-nez v2, :cond_b

    goto :goto_1

    :cond_b
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "AkamaiWorker: FINISHED! isSuccess: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v3, p0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;->b:Z

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, " | isError: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v3, p0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;->a:Z

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, " | timeout: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    sub-long/2addr v5, v0

    const-wide/32 v0, 0x493e0

    cmp-long v0, v5, v0

    if-gez v0, :cond_c

    goto :goto_2

    :cond_c
    const/4 v4, 0x0

    :goto_2
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-boolean v0, p0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;->b:Z

    if-eqz v0, :cond_d

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    goto :goto_3

    :cond_d
    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    :goto_3
    return-object v0
.end method

.method public final getForegroundInfoAsync()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 2

    new-instance v0, Lm;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lm;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, LyB2;->v(Lwt;)Lyt;

    move-result-object v0

    return-object v0
.end method
