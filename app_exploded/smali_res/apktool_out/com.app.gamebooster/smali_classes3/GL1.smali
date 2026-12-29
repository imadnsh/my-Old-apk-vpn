.class public final LGL1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lsl0;


# instance fields
.field public a:Z

.field public b:Z

.field public c:Z

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public final g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LHL1;LfG;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LGL1;->d:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, LGL1;->e:Ljava/lang/Object;

    .line 6
    new-instance p1, Le91;

    .line 7
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LGL1;->f:Ljava/lang/Object;

    .line 9
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LGL1;->g:Ljava/lang/Object;

    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, LGL1;->c:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/playcore_hsdp/zzg;Lcom/google/android/gms/internal/playcore_hsdp/zzg;ZZZ)V
    .locals 3

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    .line 1
    instance-of p6, p1, Landroid/app/Activity;

    if-eqz p6, :cond_0

    const/4 v0, 0x1

    .line 2
    :cond_0
    instance-of p6, p1, Landroid/app/Activity;

    const/4 v1, 0x0

    if-eqz p6, :cond_1

    move-object p6, p1

    check-cast p6, Landroid/app/Activity;

    new-instance v2, LpI1;

    invoke-direct {v2, p6}, LpI1;-><init>(Landroid/app/Activity;)V

    goto :goto_0

    :cond_1
    move-object v2, v1

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, LGL1;->h:Ljava/lang/Object;

    iput-object p1, p0, LGL1;->d:Ljava/lang/Object;

    iput-object p2, p0, LGL1;->e:Ljava/lang/Object;

    iput-object p3, p0, LGL1;->f:Ljava/lang/Object;

    iput-boolean p4, p0, LGL1;->a:Z

    iput-boolean p5, p0, LGL1;->b:Z

    iput-boolean v0, p0, LGL1;->c:Z

    iput-object v2, p0, LGL1;->g:Ljava/lang/Object;

    return-void
.end method

.method public static f(Ljava/lang/String;Lql0;Ljava/util/Map;LRB2;Landroid/app/Activity;)V
    .locals 10

    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    invoke-static {p4, v0}, Lmv2;->b(Landroid/app/Activity;I)I

    move-result v6

    invoke-static {p4}, Lmv2;->c(Landroid/app/Activity;)I

    move-result v7

    move-object v1, p3

    check-cast v1, LnC2;

    iget-object p3, v1, LnC2;->b:Landroid/app/Activity;

    invoke-virtual {p3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p3}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p3

    invoke-virtual {p3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v5

    if-eqz v5, :cond_1

    new-instance v3, LiC2;

    move-object v8, p1

    move-object v9, p2

    move-object v2, v1

    move-object v1, v3

    move-object v3, p0

    invoke-direct/range {v1 .. v9}, LiC2;-><init>(LnC2;Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;IILql0;Ljava/util/Map;)V

    move-object p0, v1

    move-object v1, v2

    iget-object p1, v1, LnC2;->a:LGB2;

    if-nez p1, :cond_0

    const-string p0, "HpoaClientImpl"

    const-string p1, "HPOA service is not available"

    invoke-static {p0, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    const-string p2, "appId"

    invoke-virtual {v2, p2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "callerId"

    invoke-virtual {v2, p2, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "windowToken"

    invoke-virtual {v2, p2, v5}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    new-instance v0, Ly4;

    const/16 v5, 0xa

    const/4 v4, 0x0

    move-object v3, p0

    invoke-direct/range {v0 .. v5}, Ly4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V

    invoke-virtual {p1, v0}, LGB2;->a(Ljava/lang/Runnable;)V

    return-void

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Window token is null, cannot open HPOA service."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, LGL1;->f:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/internal/playcore_hsdp/zzg;

    invoke-interface {v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzg;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LqC2;

    check-cast v0, LsB2;

    iget-object v1, v0, LsB2;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LxB2;

    if-nez v1, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "No active overlay for target package: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ". Please call show() first."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "HsdpClientImpl"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_0
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    iget-object v2, v0, LsB2;->a:Landroid/content/Context;

    const-string v3, "callingPackage"

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "targetPackage"

    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "sdkVersion"

    const-string v2, "2.0.0"

    invoke-virtual {v1, p1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "requestTimestampMs"

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    invoke-virtual {v1, p1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    iget-object p1, v0, LsB2;->b:LGB2;

    new-instance v2, Lhy2;

    const/16 v3, 0xe

    invoke-direct {v2, v3, v0, v1}, Lhy2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v2}, LGB2;->a(Ljava/lang/Runnable;)V

    :goto_0
    invoke-virtual {p0}, LGL1;->d()V

    return-void
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;Lql0;Ljava/util/Map;Z)V
    .locals 13

    move-object/from16 v2, p3

    move-object/from16 v6, p4

    iget-object v0, p0, LGL1;->e:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/internal/playcore_hsdp/zzg;

    iget-object v1, p0, LGL1;->d:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-static {p1, p2, v3, v6}, LXo2;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object v3

    iget-boolean v4, p0, LGL1;->b:Z

    const/high16 v5, 0x40000

    const-string v7, "HsdpDeepLinkServiceImpl"

    if-eqz v4, :cond_6

    invoke-virtual {v3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    const-string p2, "errorMessage"

    const-string v0, "Deeplink URL is null."

    invoke-virtual {p1, p2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v2, p1}, Lql0;->onError(Landroid/os/Bundle;)V

    return-void

    :cond_0
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v8

    instance-of v0, v1, Landroid/app/Activity;

    if-nez v0, :cond_3

    new-instance v0, Landroid/content/Intent;

    const-class v2, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "target_package_name"

    invoke-virtual {v0, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "referrer"

    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "auto_trigger"

    move/from16 v9, p5

    invoke-virtual {v0, p1, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const-string p1, "deeplink_url"

    invoke-virtual {v0, p1, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    if-eqz v6, :cond_2

    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {p1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    const-string p2, "extra_query_params_bundle"

    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    :cond_2
    invoke-virtual {v0, v5}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const/high16 p1, 0x10000000

    invoke-virtual {v0, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const-string p1, "Starting HSDP Shim Activity."

    invoke-static {v7, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {v1, v0}, LGL1;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    return-void

    :cond_3
    move/from16 v9, p5

    iget-object v0, p0, LGL1;->f:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/internal/playcore_hsdp/zzg;

    move-object v3, v1

    check-cast v3, Landroid/app/Activity;

    invoke-interface {v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzg;->zza()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LqC2;

    check-cast v1, LsB2;

    iget-object v1, v1, LsB2;->b:LGB2;

    iget-object v1, v1, LGB2;->k:Landroid/os/IInterface;

    check-cast v1, LaC2;

    if-eqz v1, :cond_4

    invoke-interface {v1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v1

    invoke-interface {v1}, Landroid/os/IBinder;->isBinderAlive()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, LGL1;->e()V

    :goto_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzg;->zza()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, LqC2;

    invoke-virtual {v3}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v10

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    invoke-static {v3, v0}, Lmv2;->b(Landroid/app/Activity;I)I

    move-result v11

    invoke-static {v3}, Lmv2;->c(Landroid/app/Activity;)I

    move-result v12

    iget-boolean v0, p0, LGL1;->c:Z

    if-nez v0, :cond_5

    new-instance v0, LuB2;

    move-object v1, p0

    move-object v4, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v6}, LuB2;-><init>(LGL1;Lql0;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    goto :goto_2

    :cond_5
    new-instance v0, LwB2;

    move-object v1, p0

    move-object v4, p1

    move-object v5, p2

    move-object/from16 v2, p3

    move-object/from16 v6, p4

    invoke-direct/range {v0 .. v6}, LwB2;-><init>(LGL1;Lql0;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    :goto_2
    move-object v1, v7

    check-cast v1, LsB2;

    move-object v2, p1

    move-object v3, v8

    move v7, v9

    move-object v4, v10

    move v5, v11

    move v6, v12

    move-object v8, v0

    invoke-virtual/range {v1 .. v8}, LsB2;->a(Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;IIZLql0;)V

    return-void

    :cond_6
    move-object v8, v6

    move-object v6, v2

    move-object v2, p2

    iget-object v9, p0, LGL1;->g:Ljava/lang/Object;

    check-cast v9, LpI1;

    check-cast v1, Landroid/app/Activity;

    if-eqz v9, :cond_9

    const/high16 v9, 0x20000000

    invoke-virtual {v3, v9}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v3, v5}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v5

    const/high16 v9, 0x10000

    invoke-virtual {v5, v3, v9}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    move-result-object v5

    const/4 v9, 0x0

    if-eqz v5, :cond_7

    invoke-virtual {p0}, LGL1;->e()V

    const-string p2, "HSDP Activity found."

    invoke-static {v7, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {v1, v3, v9}, LGL1;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V

    invoke-interface {v6}, Lql0;->onDeepLinkStarted()V

    invoke-interface {v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzg;->zza()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LRB2;

    invoke-static {p1, v6, v8, p2, v1}, LGL1;->f(Ljava/lang/String;Lql0;Ljava/util/Map;LRB2;Landroid/app/Activity;)V

    return-void

    :cond_7
    iget-boolean v3, p0, LGL1;->a:Z

    if-eqz v3, :cond_8

    const-string p2, "HSDP Activity not found. Ignoring error and still showing HPOA affordance."

    invoke-static {v7, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-interface {v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzg;->zza()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LRB2;

    invoke-static {p1, v6, v8, p2, v1}, LGL1;->f(Ljava/lang/String;Lql0;Ljava/util/Map;LRB2;Landroid/app/Activity;)V

    return-void

    :cond_8
    invoke-static {p1, p2, v8}, LXo2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object p1

    invoke-static {v1, p1, v9}, LGL1;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V

    return-void

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "hsdpLoadingPanel cannot be null when using activity-based HSDP."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public c()V
    .locals 3

    iget-object v0, p0, LGL1;->d:Ljava/lang/Object;

    check-cast v0, LHL1;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v1

    check-cast v1, LZN0;

    iget-object v1, v1, LZN0;->d:LFN0;

    sget-object v2, LFN0;->b:LFN0;

    if-ne v1, v2, :cond_1

    iget-boolean v1, p0, LGL1;->a:Z

    if-nez v1, :cond_0

    iget-object v1, p0, LGL1;->e:Ljava/lang/Object;

    check-cast v1, LfG;

    invoke-virtual {v1}, LfG;->invoke()Ljava/lang/Object;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    new-instance v1, La3;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, La3;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, LHN0;->a(LWN0;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LGL1;->a:Z

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "SavedStateRegistry was already attached."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Restarter must be created only during owner\'s initialization stage"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public d()V
    .locals 2

    iget-boolean v0, p0, LGL1;->c:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LGL1;->d:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, LGL1;->g:Ljava/lang/Object;

    check-cast v1, LpI1;

    check-cast v0, Landroid/app/Activity;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, LpI1;->u()V

    iget-object v1, p0, LGL1;->h:Ljava/lang/Object;

    check-cast v1, LtB2;

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    iget-object v1, p0, LGL1;->h:Ljava/lang/Object;

    check-cast v1, LtB2;

    invoke-virtual {v0, v1}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    const/4 v0, 0x0

    iput-object v0, p0, LGL1;->h:Ljava/lang/Object;

    :cond_1
    :goto_0
    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "hsdpLoadingPanel cannot be null when loading panel is enabled."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public e()V
    .locals 23

    move-object/from16 v1, p0

    iget-boolean v0, v1, LGL1;->c:Z

    if-nez v0, :cond_0

    goto/16 :goto_e

    :cond_0
    iget-object v0, v1, LGL1;->d:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v2, v1, LGL1;->g:Ljava/lang/Object;

    check-cast v2, LpI1;

    check-cast v0, Landroid/app/Activity;

    if-eqz v2, :cond_15

    iget-object v3, v2, LpI1;->d:Ljava/lang/Object;

    check-cast v3, Landroid/view/View;

    if-nez v3, :cond_14

    iget-object v3, v1, LGL1;->h:Ljava/lang/Object;

    check-cast v3, LtB2;

    if-eqz v3, :cond_1

    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v3

    iget-object v4, v1, LGL1;->h:Ljava/lang/Object;

    check-cast v4, LtB2;

    invoke-virtual {v3, v4}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    :cond_1
    new-instance v3, LtB2;

    invoke-direct {v3, v1, v0}, LtB2;-><init>(LGL1;Landroid/app/Activity;)V

    iput-object v3, v1, LGL1;->h:Ljava/lang/Object;

    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    iget-object v3, v1, LGL1;->h:Ljava/lang/Object;

    check-cast v3, LtB2;

    invoke-virtual {v0, v3}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    const-string v3, "x"

    const-string v4, "com.android.vending"

    iget-object v0, v2, LpI1;->b:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Landroid/app/Activity;

    const-string v6, "contentFrame size: "

    const-string v7, "Successfully added view to WindowManager. loadingView size: "

    const-string v8, "screenHeight: "

    const-string v0, "try to showLoading"

    const-string v9, "HsdpLoadingPanel"

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, v2, LpI1;->d:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_2

    goto/16 :goto_e

    :cond_2
    const-string v0, "showLoading"

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {v5}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const v10, 0x7f0d052a

    const/4 v11, 0x0

    invoke-virtual {v0, v10, v11}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v10

    if-nez v10, :cond_3

    const-string v0, "Failed to inflate loading panel layout."

    invoke-static {v9, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_3
    iput-object v10, v2, LpI1;->d:Ljava/lang/Object;

    move-object v0, v10

    check-cast v0, Lcom/google/android/play/core/hsdp/service/HsdpLoadingPanelContainer;

    new-instance v12, LK82;

    const/16 v13, 0xf

    invoke-direct {v12, v2, v13}, LK82;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v12}, Lcom/google/android/play/core/hsdp/service/HsdpLoadingPanelContainer;->setOnConfigurationChangedListener(Ljava/lang/Runnable;)V

    const v0, 0x7f0a01d2

    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    const/4 v12, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0, v12}, Landroid/view/View;->setVisibility(I)V

    :cond_4
    :try_start_0
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Ljava/lang/String;)Landroid/content/res/Resources;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object v13, v0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v13, "Error getting resources for com.android.vending"

    invoke-static {v9, v13, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object v13, v11

    :goto_0
    const v0, 0x7f0a028c

    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v14, v0

    check-cast v14, Landroid/widget/ImageView;

    const-string v15, "drawable"

    if-nez v14, :cond_5

    goto :goto_1

    :cond_5
    if-eqz v13, :cond_6

    :try_start_1
    const-string v0, "product_logo_play_prism_color_24"

    invoke-virtual {v13, v0, v15, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v5}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v11

    invoke-virtual {v13, v0, v11}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v14, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    const-string v0, "Successfully loaded Play Prism icon as drawable from com.android.vending."

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    const-string v11, "Error loading Play Prism icon from com.android.vending."

    invoke-static {v9, v11, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_6
    const v0, 0x7f0801bc

    :try_start_2
    invoke-virtual {v14, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    const-string v0, "Successfully loaded Play Prism icon from local resources."

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_4

    :goto_1
    const v0, 0x7f0a02c2

    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v11, v0

    check-cast v11, Landroid/widget/ImageButton;

    const/4 v14, 0x1

    if-nez v11, :cond_7

    goto/16 :goto_9

    :cond_7
    invoke-virtual {v2}, LpI1;->v()Z

    move-result v0

    if-eqz v0, :cond_8

    const v0, 0x7f0600ab

    goto :goto_2

    :cond_8
    const v0, 0x7f0600ac

    :goto_2
    invoke-virtual {v5, v0}, Landroid/content/Context;->getColor(I)I

    move-result v16

    if-eqz v13, :cond_c

    :try_start_3
    invoke-virtual {v2}, LpI1;->v()Z

    move-result v0

    if-eqz v0, :cond_9

    const-string v0, "grey_500"

    goto :goto_3

    :cond_9
    const-string v0, "grey_700"

    :goto_3
    const-string v12, "color"

    invoke-virtual {v13, v0, v12, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {v5}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v12

    invoke-virtual {v13, v0, v12}, Landroid/content/res/Resources;->getColor(ILandroid/content/res/Resources$Theme;)I

    move-result v16

    goto :goto_4

    :cond_a
    const-string v0, "Could not load grey_500/grey_700 color from com.android.vending, falling back to local resources."

    invoke-static {v9, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :goto_4
    const-string v0, "gs_close_rond100_vd_theme_24"

    invoke-virtual {v13, v0, v15, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {v5}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v4

    invoke-virtual {v13, v0, v4}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    move v12, v14

    move/from16 v4, v16

    goto :goto_7

    :catch_2
    move-exception v0

    goto :goto_6

    :cond_b
    const-string v0, "Drawable resource \'gs_close_rond100_vd_theme_24\' not found in com.android.vending"

    invoke-static {v9, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_2

    :cond_c
    :goto_5
    move/from16 v4, v16

    const/4 v0, 0x0

    const/4 v12, 0x0

    goto :goto_7

    :goto_6
    const-string v4, "Error loading dismiss icon from com.android.vending."

    invoke-static {v9, v4, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_5

    :goto_7
    if-nez v0, :cond_d

    const v0, 0x1080038

    invoke-static {v0, v5}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    const/4 v12, 0x0

    :cond_d
    if-eqz v0, :cond_13

    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    invoke-virtual {v11, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    new-instance v0, Lu3;

    invoke-direct {v0, v2}, Lu3;-><init>(LpI1;)V

    invoke-virtual {v11, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    if-eq v14, v12, :cond_e

    const-string v0, "local resources."

    goto :goto_8

    :cond_e
    const-string v0, "com.android.vending."

    :goto_8
    const-string v4, "Successfully loaded and tinted dismiss icon from "

    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :goto_9
    const v0, 0x7f0a0128

    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/FrameLayout;

    if-nez v4, :cond_f

    const-string v4, "content_frame not found in the layout."

    invoke-static {v9, v4}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_b

    :cond_f
    new-instance v11, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v11}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v12, 0x0

    invoke-virtual {v11, v12}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/16 v12, 0x1c

    invoke-static {v5, v12}, Lmv2;->b(Landroid/app/Activity;I)I

    move-result v13

    int-to-float v13, v13

    invoke-static {v5, v12}, Lmv2;->b(Landroid/app/Activity;I)I

    move-result v15

    int-to-float v15, v15

    invoke-static {v5, v12}, Lmv2;->b(Landroid/app/Activity;I)I

    move-result v0

    int-to-float v0, v0

    invoke-static {v5, v12}, Lmv2;->b(Landroid/app/Activity;I)I

    move-result v12

    int-to-float v12, v12

    move/from16 v18, v14

    const/16 v14, 0x8

    new-array v14, v14, [F

    const/16 v17, 0x0

    aput v13, v14, v17

    aput v15, v14, v18

    const/4 v13, 0x2

    aput v0, v14, v13

    const/4 v0, 0x3

    aput v12, v14, v0

    const/4 v0, 0x4

    const/4 v12, 0x0

    aput v12, v14, v0

    const/4 v0, 0x5

    aput v12, v14, v0

    const/4 v0, 0x6

    aput v12, v14, v0

    const/4 v0, 0x7

    aput v12, v14, v0

    invoke-virtual {v11, v14}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadii([F)V

    invoke-virtual {v2}, LpI1;->v()Z

    move-result v0

    if-eqz v0, :cond_10

    const v0, 0x7f060037

    goto :goto_a

    :cond_10
    const v0, 0x7f06003a

    :goto_a
    invoke-virtual {v5, v0}, Landroid/content/Context;->getColor(I)I

    move-result v0

    invoke-virtual {v11, v0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    invoke-virtual {v4, v11}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    move/from16 v11, v18

    invoke-virtual {v4, v11}, Landroid/view/View;->setClipToOutline(Z)V

    :goto_b
    const v0, 0x7f0a028b

    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_11

    const/4 v12, 0x0

    invoke-virtual {v0, v12}, Landroid/view/View;->setVisibility(I)V

    :cond_11
    :try_start_4
    invoke-static {v5}, Lmv2;->c(Landroid/app/Activity;)I

    move-result v0

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v11, 0x7f07044b

    invoke-virtual {v4, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v4

    new-instance v17, Landroid/view/WindowManager$LayoutParams;

    const/16 v21, 0x28

    const/16 v22, -0x3

    const/16 v18, -0x1

    const/16 v19, -0x2

    const/16 v20, 0x2

    invoke-direct/range {v17 .. v22}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    move-object/from16 v12, v17

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    invoke-virtual {v13, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v11

    invoke-static {v5}, Lmv2;->c(Landroid/app/Activity;)I

    move-result v13

    int-to-float v13, v13

    const v14, 0x3f19999a    # 0.6f

    mul-float/2addr v13, v14

    float-to-int v13, v13

    invoke-static {v11, v13}, Ljava/lang/Math;->min(II)I

    move-result v11

    iput v11, v12, Landroid/view/WindowManager$LayoutParams;->height:I

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    invoke-virtual {v11}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v11

    iget v11, v11, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v13, 0x280

    if-le v11, v13, :cond_12

    invoke-static {v5, v13}, Lmv2;->b(Landroid/app/Activity;I)I

    move-result v5

    iput v5, v12, Landroid/view/WindowManager$LayoutParams;->width:I

    goto :goto_c

    :catch_3
    move-exception v0

    goto :goto_d

    :cond_12
    :goto_c
    const/16 v5, 0x51

    iput v5, v12, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iget v5, v12, Landroid/view/WindowManager$LayoutParams;->y:I

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", loadingUiHeight: "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", wmParams.y: "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, v2, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/view/WindowManager;

    invoke-interface {v0, v10, v12}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {v10}, Landroid/view/View;->getHeight()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const v0, 0x7f0a0128

    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    if-eqz v0, :cond_14

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_e

    :goto_d
    const-string v3, "Error adding view to WindowManager"

    invoke-static {v9, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 v3, 0x0

    iput-object v3, v2, LpI1;->d:Ljava/lang/Object;

    goto :goto_e

    :cond_13
    const/4 v3, 0x0

    const-string v0, "Failed to load dismiss button."

    invoke-static {v9, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    iput-object v3, v2, LpI1;->d:Ljava/lang/Object;

    goto :goto_e

    :catch_4
    move-exception v0

    const-string v3, "Error loading Play Prism icon from local resources."

    invoke-static {v9, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v0, "Failed to load Play Prism icon."

    invoke-static {v9, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v3, 0x0

    iput-object v3, v2, LpI1;->d:Ljava/lang/Object;

    :cond_14
    :goto_e
    return-void

    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "hsdpLoadingPanel cannot be null when enabling loading panel."

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
