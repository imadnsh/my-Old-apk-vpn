.class public final Lio/sentry/android/core/SentryInitProvider;
.super Lio/sentry/android/core/Z;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lio/sentry/android/core/Z;-><init>()V

    return-void
.end method


# virtual methods
.method public final attachInfo(Landroid/content/Context;Landroid/content/pm/ProviderInfo;)V
    .locals 2

    const-class v0, Lio/sentry/android/core/SentryInitProvider;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p2, Landroid/content/pm/ProviderInfo;->authority:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2}, Landroid/content/ContentProvider;->attachInfo(Landroid/content/Context;Landroid/content/pm/ProviderInfo;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "An applicationId is required to fulfill the manifest placeholder."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getType(Landroid/net/Uri;)Ljava/lang/String;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public final onCreate()Z
    .locals 7

    invoke-static {p0}, Lio/sentry/android/core/performance/g;->e(Landroid/content/ContentProvider;)V

    new-instance v0, Lio/sentry/android/core/T;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lio/sentry/android/core/T;-><init>(I)V

    invoke-virtual {p0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    sget-object v1, Lio/sentry/t2;->FATAL:Lio/sentry/t2;

    const-string v3, "App. Context from ContentProvider is null"

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v3, v4}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {p0}, Lio/sentry/android/core/performance/g;->f(Landroid/content/ContentProvider;)V

    return v2

    :cond_0
    const/4 v3, 0x1

    :try_start_0
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x21

    if-lt v4, v5, :cond_1

    sget-object v4, Lio/sentry/android/core/S;->d:Lvy2;

    invoke-virtual {v4, v1}, Lvy2;->g(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/content/pm/ApplicationInfo;

    goto :goto_0

    :cond_1
    sget-object v4, Lio/sentry/android/core/S;->e:Lvy2;

    invoke-virtual {v4, v1}, Lvy2;->g(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/content/pm/ApplicationInfo;

    :goto_0
    if-eqz v4, :cond_2

    iget-object v4, v4, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    goto :goto_1

    :cond_2
    const/4 v4, 0x0

    :goto_1
    if-eqz v4, :cond_3

    const-string v5, "io.sentry.auto-init"

    invoke-static {v4, v0, v5, v3}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v4

    goto :goto_3

    :cond_3
    :goto_2
    move v4, v3

    goto :goto_4

    :goto_3
    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v6, "Failed to read auto-init from android manifest metadata."

    invoke-virtual {v0, v5, v6, v4}, Lio/sentry/android/core/T;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :goto_4
    if-eqz v4, :cond_6

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    const-string v5, ".test"

    invoke-virtual {v4, v5}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_5

    :try_start_1
    const-string v4, "activity"

    invoke-virtual {v1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/app/ActivityManager;

    invoke-virtual {v4}, Landroid/app/ActivityManager;->getAppTasks()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/app/ActivityManager$AppTask;

    invoke-virtual {v5}, Landroid/app/ActivityManager$AppTask;->getTaskInfo()Landroid/app/ActivityManager$RecentTaskInfo;

    move-result-object v5

    invoke-static {v5}, Lio/sentry/android/core/P;->b(Landroid/app/ActivityManager$RecentTaskInfo;)Landroid/content/Intent;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v5

    if-eqz v5, :cond_4

    invoke-virtual {v5}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v5

    const-string v6, "androidx.compose.ui.tooling.PreviewActivity"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v5, :cond_4

    move v2, v3

    :catchall_1
    :cond_5
    if-nez v2, :cond_6

    new-instance v2, Lio/sentry/android/core/x0;

    const/4 v4, 0x0

    invoke-direct {v2, v4}, Lio/sentry/android/core/x0;-><init>(I)V

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/z0;->b(Landroid/content/Context;Lio/sentry/R1;Lio/sentry/android/core/T;)V

    invoke-static {}, Lio/sentry/r2;->d()Lio/sentry/r2;

    move-result-object v0

    const-string v1, "AutoInit"

    invoke-virtual {v0, v1}, Lio/sentry/r2;->a(Ljava/lang/String;)V

    :cond_6
    invoke-static {p0}, Lio/sentry/android/core/performance/g;->f(Landroid/content/ContentProvider;)V

    return v3
.end method

.method public final shutdown()V
    .locals 0

    invoke-static {}, Lio/sentry/S1;->b()V

    return-void
.end method
