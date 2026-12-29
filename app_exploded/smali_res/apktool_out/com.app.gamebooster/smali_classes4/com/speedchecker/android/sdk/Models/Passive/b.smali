.class public final Lcom/speedchecker/android/sdk/Models/Passive/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/speedchecker/android/sdk/Models/Passive/PState;


# direct methods
.method public constructor <init>(Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/b;->a:Lcom/speedchecker/android/sdk/Models/Passive/PState;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/b;->a:Lcom/speedchecker/android/sdk/Models/Passive/PState;

    :cond_0
    const/4 v1, 0x0

    const/4 v2, 0x0

    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v3

    if-nez v3, :cond_4

    const-wide/16 v3, 0x3e8

    invoke-static {v3, v4}, LSw2;->m(J)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$500(Lcom/speedchecker/android/sdk/Models/Passive/PState;)J

    move-result-wide v5

    sub-long/2addr v3, v5

    const/16 v5, 0x7530

    int-to-long v5, v5

    cmp-long v3, v3, v5

    if-ltz v3, :cond_1

    const/4 v3, 0x1

    goto :goto_0

    :cond_1
    move v3, v2

    :goto_0
    if-nez v3, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$400(Lcom/speedchecker/android/sdk/Models/Passive/PState;)J

    move-result-wide v9

    sub-long/2addr v7, v9

    cmp-long v4, v7, v5

    if-ltz v4, :cond_3

    goto :goto_1

    :catchall_0
    move-exception v3

    goto :goto_3

    :catch_0
    move-exception v3

    goto :goto_2

    :cond_2
    :goto_1
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->resetSignals()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_3
    if-eqz v3, :cond_0

    :cond_4
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$600(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/TelephonyManager;

    move-result-object v3

    if-eqz v3, :cond_5

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$700(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/PhoneStateListener;

    move-result-object v3

    if-eqz v3, :cond_5

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$600(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/TelephonyManager;

    move-result-object v3

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$700(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/PhoneStateListener;

    move-result-object v4

    invoke-virtual {v3, v4, v2}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$702(Lcom/speedchecker/android/sdk/Models/Passive/PState;Landroid/telephony/PhoneStateListener;)Landroid/telephony/PhoneStateListener;

    iget-object v0, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->listenersLooperForPState:[Landroid/os/Looper;

    aget-object v0, v0, v2

    invoke-virtual {v0}, Landroid/os/Looper;->quit()V

    return-void

    :goto_2
    :try_start_1
    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$600(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/TelephonyManager;

    move-result-object v3

    if-eqz v3, :cond_5

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$700(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/PhoneStateListener;

    move-result-object v3

    if-eqz v3, :cond_5

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$600(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/TelephonyManager;

    move-result-object v3

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$700(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/PhoneStateListener;

    move-result-object v4

    invoke-virtual {v3, v4, v2}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$702(Lcom/speedchecker/android/sdk/Models/Passive/PState;Landroid/telephony/PhoneStateListener;)Landroid/telephony/PhoneStateListener;

    iget-object v0, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->listenersLooperForPState:[Landroid/os/Looper;

    aget-object v0, v0, v2

    invoke-virtual {v0}, Landroid/os/Looper;->quit()V

    :cond_5
    return-void

    :goto_3
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$600(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/TelephonyManager;

    move-result-object v4

    if-eqz v4, :cond_6

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$700(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/PhoneStateListener;

    move-result-object v4

    if-eqz v4, :cond_6

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$600(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/TelephonyManager;

    move-result-object v4

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$700(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/PhoneStateListener;

    move-result-object v5

    invoke-virtual {v4, v5, v2}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$702(Lcom/speedchecker/android/sdk/Models/Passive/PState;Landroid/telephony/PhoneStateListener;)Landroid/telephony/PhoneStateListener;

    iget-object v0, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->listenersLooperForPState:[Landroid/os/Looper;

    aget-object v0, v0, v2

    invoke-virtual {v0}, Landroid/os/Looper;->quit()V

    :cond_6
    throw v3
.end method
