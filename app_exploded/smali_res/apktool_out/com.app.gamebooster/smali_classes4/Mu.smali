.class public final LMu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V
    .locals 0

    .line 1
    iput p1, p0, LMu;->a:I

    iput-object p2, p0, LMu;->b:Ljava/lang/Object;

    iput-object p3, p0, LMu;->c:Ljava/lang/Object;

    iput-object p4, p0, LMu;->d:Ljava/lang/Object;

    iput-object p5, p0, LMu;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p5, p0, LMu;->a:I

    iput-object p1, p0, LMu;->e:Ljava/lang/Object;

    iput-object p2, p0, LMu;->b:Ljava/lang/Object;

    iput-object p3, p0, LMu;->c:Ljava/lang/Object;

    iput-object p4, p0, LMu;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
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


# virtual methods
.method public final run()V
    .locals 10

    iget v0, p0, LMu;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LMu;->b:Ljava/lang/Object;

    check-cast v0, LsB2;

    iget-object v1, p0, LMu;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LMu;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, LMu;->e:Ljava/lang/Object;

    check-cast v3, Landroid/os/Bundle;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "HsdpClientImpl"

    :try_start_0
    iget-object v5, v0, LsB2;->b:LGB2;

    iget-object v5, v5, LGB2;->k:Landroid/os/IInterface;

    check-cast v5, LaC2;

    if-nez v5, :cond_0

    goto :goto_2

    :cond_0
    iget-object v6, v0, LsB2;->a:Landroid/content/Context;

    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    iget-object v0, v0, LsB2;->d:LmB2;

    check-cast v5, LUB2;

    invoke-virtual {v5}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zza()Landroid/os/Parcel;

    move-result-object v7

    invoke-virtual {v7, v6}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {v7, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {v7, v2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-static {v7, v3}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzc(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v7, v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzd(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 v0, 0x2

    invoke-virtual {v5, v0, v7}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zzb(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1

    :goto_0
    const-string v1, "Failed to call hsdpService.show"

    invoke-static {v4, v1, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_2

    :goto_1
    const-string v1, "hsdpService is dead"

    invoke-static {v4, v1, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_2
    return-void

    :pswitch_0
    iget-object v0, p0, LMu;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LMu;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LMu;->b:Ljava/lang/Object;

    check-cast v2, Landroid/app/Activity;

    iget-object v3, p0, LMu;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/Map;

    invoke-static {v0, v1, v3}, LXo2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v2, v0, v1}, LMu;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, LMu;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LnS1;

    const-string v0, "Ignoring setProgressAsync(...). WorkSpec ("

    iget-object v2, p0, LMu;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/UUID;

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v4

    sget-object v5, Ljv2;->c:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Updating progress for "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " ("

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, LMu;->c:Ljava/lang/Object;

    check-cast v2, LsJ;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v7, ")"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v4, p0, LMu;->e:Ljava/lang/Object;

    check-cast v4, Ljv2;

    iget-object v6, v4, Ljv2;->a:Landroidx/work/impl/WorkDatabase;

    iget-object v4, v4, Ljv2;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v6}, LuJ1;->beginTransaction()V

    :try_start_1
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v6

    check-cast v6, Lsv2;

    invoke-virtual {v6, v3}, Lsv2;->l(Ljava/lang/String;)Lpv2;

    move-result-object v6

    if-eqz v6, :cond_2

    iget-object v6, v6, Lpv2;->b:LVu2;

    sget-object v7, LVu2;->b:LVu2;

    if-ne v6, v7, :cond_1

    new-instance v0, Lhv2;

    invoke-direct {v0, v3, v2}, Lhv2;-><init>(Ljava/lang/String;LsJ;)V

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->workProgressDao()Liv2;

    move-result-object v2

    check-cast v2, LRQ1;

    invoke-virtual {v2, v0}, LRQ1;->h(Lhv2;)V

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_1
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ") is not in a RUNNING state."

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v5, v0}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    :goto_3
    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LnS1;->h(Ljava/lang/Object;)Z

    invoke-virtual {v4}, LuJ1;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_4
    invoke-virtual {v4}, LuJ1;->endTransaction()V

    goto :goto_6

    :cond_2
    :try_start_2
    const-string v0, "Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result."

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_5
    :try_start_3
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    sget-object v3, Ljv2;->c:Ljava/lang/String;

    const-string v5, "Error updating Worker progress"

    invoke-virtual {v2, v3, v5, v0}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v1, v0}, LnS1;->i(Ljava/lang/Throwable;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_4

    :goto_6
    return-void

    :catchall_1
    move-exception v0

    invoke-virtual {v4}, LuJ1;->endTransaction()V

    throw v0

    :pswitch_2
    iget-object v0, p0, LMu;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    iget-object v1, p0, LMu;->c:Ljava/lang/Object;

    check-cast v1, Lut2;

    iget-object v2, p0, LMu;->d:Ljava/lang/Object;

    check-cast v2, Lmt2;

    invoke-static {v0, v1, v2}, Lqt2;->i(Landroid/view/View;Lut2;Lmt2;)V

    iget-object v0, p0, LMu;->e:Ljava/lang/Object;

    check-cast v0, Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void

    :pswitch_3
    iget-object v0, p0, LMu;->b:Ljava/lang/Object;

    check-cast v0, Lpw1;

    iget-object v1, p0, LMu;->e:Ljava/lang/Object;

    check-cast v1, Lpw1;

    iget-object v2, v1, Lpw1;->h:Lcom/reactnativecommunity/webview/a;

    if-nez v2, :cond_3

    goto :goto_7

    :cond_3
    iget-object v3, p0, LMu;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v0, v3}, Lcom/reactnativecommunity/webview/a;->a(Landroid/webkit/WebView;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v7

    iget-object v2, p0, LMu;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const-string v3, "data"

    invoke-interface {v7, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, v1, Lpw1;->g:Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;

    if-eqz v2, :cond_4

    new-instance v0, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v0}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    const-string v2, "nativeEvent"

    invoke-virtual {v0, v2, v7}, Lcom/facebook/react/bridge/WritableNativeMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v2, "messagingModuleName"

    iget-object v3, v1, Lpw1;->f:Ljava/lang/String;

    invoke-virtual {v0, v2, v3}, Lcom/facebook/react/bridge/WritableNativeMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, v1, Lpw1;->g:Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;

    invoke-interface {v1, v0}, Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;->onMessage(Lcom/facebook/react/bridge/WritableMap;)V

    goto :goto_7

    :cond_4
    new-instance v4, Lsy1;

    invoke-static {v0}, LLV1;->F(Landroid/view/View;)I

    move-result v5

    invoke-static {v0}, LAw1;->a(Landroid/webkit/WebView;)I

    move-result v6

    const/16 v8, 0x8

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v9}, Lsy1;-><init>(IILcom/facebook/react/bridge/WritableMap;IZ)V

    invoke-virtual {v1, v0, v4}, Lpw1;->a(Landroid/webkit/WebView;Ld20;)V

    :goto_7
    return-void

    :pswitch_4
    iget-object v0, p0, LMu;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/adjust/sdk/InstallReferrer;

    :try_start_4
    iget-object v0, p0, LMu;->b:Ljava/lang/Object;

    iget-object v2, p0, LMu;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/reflect/Method;

    iget-object v3, p0, LMu;->d:Ljava/lang/Object;

    check-cast v3, [Ljava/lang/Object;

    invoke-static {v1, v0, v2, v3}, Lcom/adjust/sdk/InstallReferrer;->b(Lcom/adjust/sdk/InstallReferrer;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_8

    :catchall_2
    move-exception v0

    invoke-static {v1}, Lcom/adjust/sdk/InstallReferrer;->a(Lcom/adjust/sdk/InstallReferrer;)Lcom/adjust/sdk/InstallReferrerReadListener;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v2, v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v2, "invoke error (%s) thrown by (%s)"

    invoke-static {v2, v0}, Lcom/adjust/sdk/Util;->formatString(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, Lcom/adjust/sdk/InstallReferrerReadListener;->onFail(Ljava/lang/String;)V

    :goto_8
    return-void

    :pswitch_5
    iget-object v0, p0, LMu;->e:Ljava/lang/Object;

    check-cast v0, LxZ1;

    iget-object v0, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v0, LOu;

    iget-object v1, p0, LMu;->c:Ljava/lang/Object;

    check-cast v1, LvZ0;

    iget-object v2, p0, LMu;->b:Ljava/lang/Object;

    check-cast v2, LNu;

    if-eqz v2, :cond_5

    const/4 v3, 0x1

    iput-boolean v3, v0, LOu;->A:Z

    iget-object v2, v2, LNu;->b:LpZ0;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, LpZ0;->c(Z)V

    iput-boolean v3, v0, LOu;->A:Z

    :cond_5
    invoke-virtual {v1}, LvZ0;->isEnabled()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v1}, LvZ0;->hasSubMenu()Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p0, LMu;->d:Ljava/lang/Object;

    check-cast v0, LpZ0;

    const/4 v2, 0x4

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, LpZ0;->q(Landroid/view/MenuItem;LIZ0;I)Z

    :cond_6
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
