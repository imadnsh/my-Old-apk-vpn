.class public final LSj1;
.super Landroid/telephony/PhoneStateListener;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LSj1;->a:I

    iput-object p1, p0, LSj1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/telephony/PhoneStateListener;-><init>()V

    return-void
.end method


# virtual methods
.method public onCallStateChanged(ILjava/lang/String;)V
    .locals 2

    iget v0, p0, LSj1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/telephony/PhoneStateListener;->onCallStateChanged(ILjava/lang/String;)V

    return-void

    :pswitch_0
    invoke-super {p0, p1, p2}, Landroid/telephony/PhoneStateListener;->onCallStateChanged(ILjava/lang/String;)V

    iget-object p2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {p2, v0, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$202(Lcom/speedchecker/android/sdk/Models/Passive/PState;J)J

    :try_start_0
    iput p1, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onDataConnectionStateChanged(I)V
    .locals 3

    iget v0, p0, LSj1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onDataConnectionStateChanged(I)V

    return-void

    .line 1
    :pswitch_0
    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onDataConnectionStateChanged(I)V

    .line 2
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$302(Lcom/speedchecker/android/sdk/Models/Passive/PState;J)J

    .line 3
    :try_start_0
    iput p1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 4
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onDataConnectionStateChanged(II)V
    .locals 3

    iget v0, p0, LSj1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/telephony/PhoneStateListener;->onDataConnectionStateChanged(II)V

    return-void

    .line 5
    :pswitch_0
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lqw2;

    invoke-super {p0, p1, p2}, Landroid/telephony/PhoneStateListener;->onDataConnectionStateChanged(II)V

    const/4 p1, 0x1

    const/4 v1, 0x0

    .line 6
    :try_start_0
    iget-object v2, v0, Lqw2;->c:[Ljava/lang/Integer;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v2, v1

    .line 7
    iget-object p2, v0, Lqw2;->b:Landroid/telephony/TelephonyManager;

    invoke-virtual {p2, p0, v1}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-virtual {p2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object p2

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    if-ne p2, v0, :cond_0

    goto :goto_0

    :cond_0
    move p1, v1

    .line 9
    :goto_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p2

    if-eqz p2, :cond_2

    if-nez p1, :cond_2

    .line 10
    :goto_1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Looper;->quit()V

    goto :goto_3

    :catchall_0
    move-exception p2

    goto :goto_4

    :catch_0
    move-exception p2

    .line 11
    :try_start_1
    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-virtual {p2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object p2

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    if-ne p2, v0, :cond_1

    goto :goto_2

    :cond_1
    move p1, v1

    .line 13
    :goto_2
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p2

    if-eqz p2, :cond_2

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    :goto_3
    return-void

    .line 14
    :goto_4
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    if-ne v0, v2, :cond_3

    goto :goto_5

    :cond_3
    move p1, v1

    .line 15
    :goto_5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    if-eqz v0, :cond_4

    if-nez p1, :cond_4

    .line 16
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Looper;->quit()V

    .line 17
    :cond_4
    throw p2

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public onDisplayInfoChanged(Landroid/telephony/TelephonyDisplayInfo;)V
    .locals 5

    iget v0, p0, LSj1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onDisplayInfoChanged(Landroid/telephony/TelephonyDisplayInfo;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lqw2;

    const/4 v1, 0x1

    const/4 v2, 0x0

    :try_start_0
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1e

    if-lt v3, v4, :cond_0

    iget-object v3, v0, Lqw2;->c:[Ljava/lang/Integer;

    invoke-static {p1}, LS2;->f(Landroid/telephony/TelephonyDisplayInfo;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    aput-object p1, v3, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_6

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_0
    :goto_0
    iget-object p1, v0, Lqw2;->b:Landroid/telephony/TelephonyManager;

    invoke-virtual {p1, p0, v2}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    if-ne p1, v0, :cond_1

    goto :goto_1

    :cond_1
    move v1, v2

    :goto_1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    if-eqz p1, :cond_3

    if-nez v1, :cond_3

    :goto_2
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Looper;->quit()V

    goto :goto_5

    :goto_3
    :try_start_1
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    if-ne p1, v0, :cond_2

    goto :goto_4

    :cond_2
    move v1, v2

    :goto_4
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    if-eqz p1, :cond_3

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    :goto_5
    return-void

    :goto_6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v3

    if-ne v0, v3, :cond_4

    goto :goto_7

    :cond_4
    move v1, v2

    :goto_7
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    if-eqz v0, :cond_5

    if-nez v1, :cond_5

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->quit()V

    :cond_5
    throw p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public onServiceStateChanged(Landroid/telephony/ServiceState;)V
    .locals 14

    iget v0, p0, LSj1;->a:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onServiceStateChanged(Landroid/telephony/ServiceState;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lky2;

    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onServiceStateChanged(Landroid/telephony/ServiceState;)V

    if-eqz p1, :cond_0

    :try_start_0
    iget-object v1, v0, Lky2;->b:Lsy2;

    iget-object v1, v1, Lsy2;->C:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, Lky2;->b:Lsy2;

    iget-object v2, v2, Lsy2;->G:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, v0, Lky2;->b:Lsy2;

    iget-object v1, v1, Lsy2;->C:Ljava/util/HashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p1}, Landroid/telephony/ServiceState;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v0, Lky2;->b:Lsy2;

    iget-object v0, p1, Lsy2;->C:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lsy2;->G:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    return-void

    :pswitch_2
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, LFx2;

    iget-object v1, v0, LFx2;->f:Ljava/util/HashMap;

    iget-object v2, v0, LFx2;->d:Landroid/content/Context;

    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onServiceStateChanged(Landroid/telephony/ServiceState;)V

    :try_start_1
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v3

    invoke-static {v2, v3}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v4

    iget-object v5, v0, LFx2;->c:Ljava/lang/String;

    if-eqz v5, :cond_1

    invoke-virtual {v4, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_1

    iget-object v5, v0, LFx2;->e:Ljava/util/ArrayList;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, v0, LFx2;->c:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "|"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    iput-object v4, v0, LFx2;->c:Ljava/lang/String;

    if-eqz p1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iget-object v5, v0, LFx2;->a:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {p1}, Landroid/telephony/ServiceState;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v4, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, LFx2;->a:Ljava/lang/String;

    :cond_2
    sget-boolean p1, LRx2;->f:Z

    if-nez p1, :cond_3

    invoke-static {v2}, LSw2;->I(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_3

    invoke-static {v2, v3}, LSw2;->C(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Z

    move-result p1

    sput-boolean p1, LRx2;->e:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :goto_2
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_3
    :goto_3
    return-void

    :pswitch_3
    const v0, 0x7fffffff

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0x64

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Ly4;

    const/4 v3, 0x0

    :try_start_2
    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onServiceStateChanged(Landroid/telephony/ServiceState;)V

    invoke-virtual {p1}, Landroid/telephony/ServiceState;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "nrState=CONNECTED"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    const/4 v6, 0x1

    if-nez v5, :cond_5

    const-string v5, "nsaState=5"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_5

    const-string v5, "EnDc=true"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_4

    const-string v5, "5G Allocated=true"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_4

    goto :goto_4

    :cond_4
    move v5, v3

    goto :goto_5

    :cond_5
    :goto_4
    move v5, v6

    :goto_5
    const-string v7, "isNrAvailable=true"

    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_7

    const-string v7, "isNrAvailable = true"

    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    if-eqz v4, :cond_6

    goto :goto_6

    :cond_6
    move v4, v3

    goto :goto_7

    :cond_7
    :goto_6
    move v4, v6

    :goto_7
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    move-result-object v7

    array-length v8, v7
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    move v9, v3

    move v10, v9

    :goto_8
    if-ge v9, v8, :cond_a

    :try_start_4
    aget-object v11, v7, v9

    invoke-virtual {v11}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v12

    const-string v13, "getNrStatus"

    invoke-virtual {v12, v13}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v12

    if-nez v12, :cond_8

    invoke-virtual {v11}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v12

    const-string v13, "getNrState"

    invoke-virtual {v12, v13}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v12

    if-eqz v12, :cond_9

    :cond_8
    const/4 v12, 0x0

    invoke-virtual {v11, p1, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Integer;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    const/4 v12, 0x3

    if-ne v11, v12, :cond_9

    move v10, v6

    :cond_9
    add-int/lit8 v9, v9, 0x1

    goto :goto_8

    :catch_2
    move v10, v3

    :catch_3
    :cond_a
    if-eqz v5, :cond_b

    :try_start_5
    const-string p1, "onServiceStateChanged:: NSA (is5gActive)"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object p1, v2, Ly4;->d:Ljava/lang/Object;

    check-cast p1, [Ljava/lang/Integer;

    aput-object v1, p1, v3

    goto :goto_9

    :cond_b
    if-eqz v10, :cond_c

    const-string p1, "onServiceStateChanged:: NSA (getNrStatus || getNrState)"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object p1, v2, Ly4;->d:Ljava/lang/Object;

    check-cast p1, [Ljava/lang/Integer;

    aput-object v1, p1, v3

    goto :goto_9

    :cond_c
    if-eqz v4, :cond_d

    iget-object p1, v2, Ly4;->d:Ljava/lang/Object;

    check-cast p1, [Ljava/lang/Integer;

    const/16 v1, 0x65

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    aput-object v1, p1, v3

    goto :goto_9

    :cond_d
    iget-object p1, v2, Ly4;->d:Ljava/lang/Object;

    check-cast p1, [Ljava/lang/Integer;

    aput-object v0, p1, v3
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_9

    :catch_4
    iget-object p1, v2, Ly4;->d:Ljava/lang/Object;

    check-cast p1, [Ljava/lang/Integer;

    aput-object v0, p1, v3

    :goto_9
    iget-object p1, v2, Ly4;->c:Ljava/lang/Object;

    check-cast p1, Landroid/telephony/TelephonyManager;

    invoke-virtual {p1, p0, v3}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    return-void

    :pswitch_4
    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onServiceStateChanged(Landroid/telephony/ServiceState;)V

    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$102(Lcom/speedchecker/android/sdk/Models/Passive/PState;J)J

    :try_start_6
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {p1}, Landroid/telephony/ServiceState;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceStateStr:Ljava/lang/String;

    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {p1}, Landroid/telephony/ServiceState;->getState()I

    move-result v1

    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceState:I

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_11

    invoke-static {p1}, Ldy;->b(Landroid/telephony/ServiceState;)I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_e

    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    const-string v1, "FDD"

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    goto :goto_a

    :catch_5
    move-exception p1

    goto :goto_c

    :cond_e
    invoke-static {p1}, Ldy;->b(Landroid/telephony/ServiceState;)I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_f

    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    const-string v1, "TDD"

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    goto :goto_a

    :cond_f
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    const/4 v1, 0x0

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    :goto_a
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {p1}, Ldy;->x(Landroid/telephony/ServiceState;)I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_10

    const v1, 0x7fffffff

    goto :goto_b

    :cond_10
    invoke-static {p1}, Ldy;->x(Landroid/telephony/ServiceState;)I

    move-result v1

    :goto_b
    iput v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lChNumber:I

    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {p1}, Ldy;->u(Landroid/telephony/ServiceState;)[I

    move-result-object p1

    iput-object p1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCellBandwidths:[I
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    goto :goto_d

    :goto_c
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_11
    :goto_d
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_0
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public onSignalStrengthsChanged(Landroid/telephony/SignalStrength;)V
    .locals 11

    iget v0, p0, LSj1;->a:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onSignalStrengthsChanged(Landroid/telephony/SignalStrength;)V

    return-void

    :sswitch_0
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lky2;

    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onSignalStrengthsChanged(Landroid/telephony/SignalStrength;)V

    :try_start_0
    iget-object v1, v0, Lky2;->b:Lsy2;

    iget-object v1, v1, Lsy2;->E:Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;->insertSignalStrengthValue(Landroid/telephony/SignalStrength;)V

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, Lky2;->b:Lsy2;

    iget-object v2, v2, Lsy2;->H:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, v0, Lky2;->b:Lsy2;

    iget-object v1, v1, Lsy2;->D:Ljava/util/HashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, Lky2;->b:Lsy2;

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lsy2;->H:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    return-void

    :sswitch_1
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, LFx2;

    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onSignalStrengthsChanged(Landroid/telephony/SignalStrength;)V

    :try_start_1
    iget-object v1, v0, LFx2;->g:Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;->insertSignalStrengthValue(Landroid/telephony/SignalStrength;)V

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LFx2;->b:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, v0, LFx2;->h:Ljava/util/HashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, LFx2;->b:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_1
    :goto_1
    return-void

    :sswitch_2
    const v0, 0x7fffffff

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onSignalStrengthsChanged(Landroid/telephony/SignalStrength;)V

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-static {v2, v3, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$402(Lcom/speedchecker/android/sdk/Models/Passive/PState;J)J

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->resetSignals()V

    :try_start_2
    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrengthStr:Ljava/lang/String;

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iput-object p1, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrength:Landroid/telephony/SignalStrength;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    const/4 v4, 0x0

    if-lt v2, v3, :cond_30

    invoke-static {p1}, LOX0;->n(Landroid/telephony/SignalStrength;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x0

    move v2, v0

    move v3, v2

    move v5, v3

    move v6, v5

    move v7, v6

    :cond_2
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_3b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/telephony/CellSignalStrength;

    invoke-static {v8}, LOj1;->w(Landroid/telephony/CellSignalStrength;)Z

    move-result v9

    const/4 v10, 0x1

    if-eqz v9, :cond_d

    if-nez v0, :cond_d

    invoke-static {v8}, LOX0;->m(Landroid/telephony/CellSignalStrength;)Landroid/telephony/CellSignalStrengthNr;

    move-result-object v0

    invoke-static {v0}, LOX0;->f(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v8

    invoke-static {v8}, Ldu2;->g(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_3

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v0}, LOX0;->f(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v9

    iput v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_SINR:I

    goto :goto_3

    :catch_2
    move-exception p1

    goto/16 :goto_14

    :cond_3
    :goto_3
    invoke-static {v0}, LOX0;->t(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v8

    invoke-static {v8}, Ldu2;->f(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_4

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v0}, LOX0;->t(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v9

    iput v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRQ:I

    :cond_4
    invoke-static {v0}, LOX0;->w(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v8

    invoke-static {v8}, Ldu2;->e(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_5

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v0}, LOX0;->w(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v9

    iput v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRP:I

    goto :goto_4

    :cond_5
    invoke-static {v0}, LOX0;->y(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v8

    invoke-static {v8}, Ldu2;->e(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_6

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v0}, LOX0;->y(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v9

    iput v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRP:I

    :cond_6
    :goto_4
    invoke-static {v0}, LOX0;->A(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v8

    invoke-static {v8}, Ldu2;->d(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_7

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v0}, LOX0;->A(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v9

    iput v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_SINR:I

    :cond_7
    invoke-static {v0}, LOX0;->B(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v8

    invoke-static {v8}, Ldu2;->c(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_8

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v0}, LOX0;->B(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v9

    iput v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRQ:I

    :cond_8
    invoke-static {v0}, LOX0;->C(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v8

    invoke-static {v8}, Ldu2;->e(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_9

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v0}, LOX0;->C(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v9

    iput v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRP:I

    :cond_9
    invoke-static {v0}, LOX0;->D(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v8

    if-ltz v8, :cond_b

    const/4 v9, 0x4

    if-le v8, v9, :cond_a

    goto :goto_5

    :cond_a
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    goto :goto_6

    :cond_b
    :goto_5
    move-object v8, v4

    :goto_6
    if-eqz v8, :cond_c

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v0}, LOX0;->D(Landroid/telephony/CellSignalStrengthNr;)I

    move-result v0

    iput v0, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_LEVEL:I

    :cond_c
    move v0, v10

    goto/16 :goto_2

    :cond_d
    instance-of v9, v8, Landroid/telephony/CellSignalStrengthLte;

    if-eqz v9, :cond_18

    if-nez v2, :cond_18

    check-cast v8, Landroid/telephony/CellSignalStrengthLte;

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getRsrp()I

    move-result v9

    iput v9, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP_RAW:I

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getRsrq()I

    move-result v9

    iput v9, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ_RAW:I

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getRsrp()I

    move-result v2

    invoke-static {v2}, LVt2;->b(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_e

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getRsrp()I

    move-result v9

    iput v9, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    goto :goto_7

    :cond_e
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getAsuLevel()I

    move-result v2

    invoke-static {v2}, LVt2;->a(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_f

    goto :goto_7

    :cond_f
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getAsuLevel()I

    move-result v2

    invoke-static {v2}, LVt2;->a(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_10

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {v2}, LVt2;->b(I)Ljava/lang/Integer;

    move-result-object v2

    :cond_10
    if-nez v2, :cond_11

    move-object v2, v1

    :cond_11
    iget-object v9, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v9, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iput v2, v9, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    :goto_7
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getRsrq()I

    move-result v2

    invoke-static {v2}, LVt2;->d(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_12

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getRsrq()I

    move-result v9

    iput v9, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    :cond_12
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getRssnr()I

    move-result v2

    div-int/lit8 v2, v2, 0xa

    invoke-static {v2}, LVt2;->f(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_13

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getRssnr()I

    move-result v9

    div-int/lit8 v9, v9, 0xa

    iput v9, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSNR:I

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getRssnr()I

    move-result v9

    iput v9, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->SNR:I

    :cond_13
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getCqi()I

    move-result v2

    invoke-static {v2}, LVt2;->g(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_14

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getCqi()I

    move-result v9

    iput v9, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_CQI:I

    :cond_14
    invoke-static {v8}, LOX0;->e(Landroid/telephony/CellSignalStrengthLte;)I

    move-result v2

    invoke-static {v2}, LVt2;->e(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_15

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v8}, LOX0;->e(Landroid/telephony/CellSignalStrengthLte;)I

    move-result v9

    iput v9, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSI:I

    :cond_15
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getLevel()I

    move-result v2

    invoke-static {v2}, LVt2;->h(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_16

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getLevel()I

    move-result v9

    iput v9, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_LEVEL:I

    :cond_16
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getTimingAdvance()I

    move-result v2

    invoke-static {v2}, LVt2;->j(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_17

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthLte;->getTimingAdvance()I

    move-result v8

    iput v8, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_TIMING_ADVANCE:I

    :cond_17
    move v2, v10

    goto/16 :goto_2

    :cond_18
    instance-of v9, v8, Landroid/telephony/CellSignalStrengthWcdma;

    if-eqz v9, :cond_1d

    if-nez v3, :cond_1d

    check-cast v8, Landroid/telephony/CellSignalStrengthWcdma;

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v9, 0x1e

    if-lt v3, v9, :cond_19

    iget-object v3, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v8}, LS2;->e(Landroid/telephony/CellSignalStrengthWcdma;)I

    move-result v9

    iput v9, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_ECNO:I

    :cond_19
    iget-object v3, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthWcdma;->getDbm()I

    move-result v9

    iput v9, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP_RAW:I

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthWcdma;->getDbm()I

    move-result v3

    invoke-static {v3}, LKu2;->b(I)Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_1a

    iget-object v3, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthWcdma;->getDbm()I

    move-result v8

    iput v8, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    goto :goto_8

    :cond_1a
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthWcdma;->getAsuLevel()I

    move-result v3

    invoke-static {v3}, LKu2;->a(I)Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_1b

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {v3}, LKu2;->b(I)Ljava/lang/Integer;

    move-result-object v3

    :cond_1b
    if-nez v3, :cond_1c

    move-object v3, v1

    :cond_1c
    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iput v3, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    :goto_8
    move v3, v10

    goto/16 :goto_2

    :cond_1d
    instance-of v9, v8, Landroid/telephony/CellSignalStrengthCdma;

    if-eqz v9, :cond_25

    if-nez v5, :cond_25

    check-cast v8, Landroid/telephony/CellSignalStrengthCdma;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaDbm()I

    move-result v5

    invoke-static {v5}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_1e

    iget-object v5, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaDbm()I

    move-result v9

    iput v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    goto :goto_9

    :cond_1e
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoDbm()I

    move-result v5

    invoke-static {v5}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_1f

    iget-object v5, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoDbm()I

    move-result v9

    iput v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    goto :goto_9

    :cond_1f
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getDbm()I

    move-result v5

    invoke-static {v5}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_20

    iget-object v5, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoDbm()I

    move-result v9

    iput v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    :cond_20
    :goto_9
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaEcio()I

    move-result v5

    invoke-static {v5}, Lvt2;->c(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_21

    iget-object v5, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getCdmaEcio()I

    move-result v9

    iput v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    goto :goto_a

    :cond_21
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoEcio()I

    move-result v5

    invoke-static {v5}, Lvt2;->c(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_22

    iget-object v5, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoEcio()I

    move-result v9

    iput v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    :cond_22
    :goto_a
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoSnr()I

    move-result v5

    invoke-static {v5}, Lvt2;->d(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_23

    iget-object v5, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getEvdoSnr()I

    move-result v9

    iput v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lEVDO_SNR:I

    :cond_23
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getLevel()I

    move-result v5

    invoke-static {v5}, Lvt2;->b(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_24

    iget-object v5, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthCdma;->getLevel()I

    move-result v8

    iput v8, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_LEVEL:I

    :cond_24
    move v5, v10

    goto/16 :goto_2

    :cond_25
    invoke-static {v8}, LOj1;->C(Landroid/telephony/CellSignalStrength;)Z

    move-result v9

    if-eqz v9, :cond_29

    if-nez v6, :cond_29

    invoke-static {v8}, LOj1;->l(Landroid/telephony/CellSignalStrength;)Landroid/telephony/CellSignalStrengthTdscdma;

    move-result-object v6

    invoke-static {v6}, LOj1;->b(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v8

    invoke-static {v8}, LGu2;->a(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_26

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v6}, LOj1;->b(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v9

    iput v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_RSRP:I

    goto :goto_b

    :cond_26
    invoke-static {v6}, LOj1;->z(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v8

    invoke-static {v8}, LGu2;->a(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_27

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v6}, LOj1;->z(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v9

    iput v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_RSRP:I

    :cond_27
    :goto_b
    invoke-static {v6}, LOj1;->D(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v8

    invoke-static {v8}, LGu2;->b(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_28

    iget-object v8, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v6}, LOj1;->D(Landroid/telephony/CellSignalStrengthTdscdma;)I

    move-result v6

    iput v6, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_LEVEL:I

    :cond_28
    move v6, v10

    goto/16 :goto_2

    :cond_29
    instance-of v9, v8, Landroid/telephony/CellSignalStrengthGsm;

    if-eqz v9, :cond_2

    if-nez v7, :cond_2

    check-cast v8, Landroid/telephony/CellSignalStrengthGsm;

    iget-object v7, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthGsm;->getDbm()I

    move-result v9

    iput v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI_RAW:I

    iget-object v7, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v8}, LOX0;->d(Landroid/telephony/CellSignalStrengthGsm;)I

    move-result v9

    iput v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER_RAW:I

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthGsm;->getDbm()I

    move-result v7

    invoke-static {v7}, LNt2;->c(I)Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_2a

    iget-object v7, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthGsm;->getDbm()I

    move-result v9

    iput v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    goto :goto_c

    :cond_2a
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthGsm;->getAsuLevel()I

    move-result v7

    invoke-static {v7}, LNt2;->a(I)Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_2b

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    invoke-static {v7}, LNt2;->c(I)Ljava/lang/Integer;

    move-result-object v7

    :cond_2b
    if-nez v7, :cond_2c

    move-object v7, v1

    :cond_2c
    iget-object v9, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v9, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    iput v7, v9, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    :goto_c
    invoke-static {v8}, LOX0;->d(Landroid/telephony/CellSignalStrengthGsm;)I

    move-result v7

    invoke-static {v7}, LNt2;->b(I)Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_2d

    iget-object v7, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-static {v8}, LOX0;->d(Landroid/telephony/CellSignalStrengthGsm;)I

    move-result v9

    iput v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    :cond_2d
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthGsm;->getLevel()I

    move-result v7

    invoke-static {v7}, LNt2;->d(I)Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_2e

    iget-object v7, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthGsm;->getLevel()I

    move-result v9

    iput v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_LEVEL:I

    :cond_2e
    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthGsm;->getTimingAdvance()I

    move-result v7

    invoke-static {v7}, LNt2;->e(I)Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_2f

    iget-object v7, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v8}, Landroid/telephony/CellSignalStrengthGsm;->getTimingAdvance()I

    move-result v8

    iput v8, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_TIMING_ADVANCE:I

    :cond_2f
    move v7, v10

    goto/16 :goto_2

    :cond_30
    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->getGsmSignalStrength()I

    move-result v2

    invoke-static {v2}, LNt2;->a(I)Ljava/lang/Integer;

    move-result-object v2

    if-nez v2, :cond_31

    goto :goto_d

    :cond_31
    move-object v1, v2

    :goto_d
    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iget v2, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v2}, LSw2;->t(I)Z

    move-result v2

    if-eqz v2, :cond_36

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iput v3, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI_RAW:I

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->getGsmBitErrorRate()I

    move-result v3

    iput v3, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {v3}, LNt2;->c(I)Ljava/lang/Integer;

    move-result-object v3

    if-nez v3, :cond_32

    move v1, v0

    goto :goto_e

    :cond_32
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :goto_e
    iput v1, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    iget-object v1, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->getGsmBitErrorRate()I

    move-result v2

    invoke-static {v2}, LNt2;->b(I)Ljava/lang/Integer;

    move-result-object v2

    if-nez v2, :cond_33

    move v2, v0

    goto :goto_f

    :cond_33
    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->getGsmBitErrorRate()I

    move-result v2

    :goto_f
    iput v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    iget-object v1, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->getCdmaDbm()I

    move-result v2

    invoke-static {v2}, Lvt2;->a(I)Ljava/lang/Integer;

    move-result-object v2

    if-nez v2, :cond_34

    move v2, v0

    goto :goto_10

    :cond_34
    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->getCdmaDbm()I

    move-result v2

    :goto_10
    iput v2, v1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    iget-object v1, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->getCdmaEcio()I

    move-result v2

    invoke-static {v2}, Lvt2;->c(I)Ljava/lang/Integer;

    move-result-object v2

    if-nez v2, :cond_35

    goto :goto_11

    :cond_35
    invoke-virtual {p1}, Landroid/telephony/SignalStrength;->getCdmaEcio()I

    move-result v0

    :goto_11
    iput v0, v1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    goto/16 :goto_15

    :cond_36
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iget v0, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v0}, LSw2;->A(I)Z

    move-result v0

    if-eqz v0, :cond_37

    iget-object p1, p0, LSj1;->b:Ljava/lang/Object;

    check-cast p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP_RAW:I

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {p1}, LKu2;->b(I)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_3b

    iget-object p1, p0, LSj1;->b:Ljava/lang/Object;

    check-cast p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    goto/16 :goto_15

    :cond_37
    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iget v0, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v0}, LSw2;->H(I)Z

    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    if-eqz v0, :cond_3b

    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getLteRsrp"

    invoke-virtual {v0, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v1, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iput v1, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP_RAW:I

    invoke-static {v1}, LVt2;->b(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_38

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iput v1, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    goto :goto_12

    :catchall_0
    move-exception p1

    goto :goto_13

    :cond_38
    :goto_12
    const-string v1, "getLteRsrq"

    invoke-virtual {v0, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v1, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iput v1, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ_RAW:I

    invoke-static {v1}, LVt2;->d(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_39

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iput v1, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    :cond_39
    const-string v1, "getLteRssnr"

    invoke-virtual {v0, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v1, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    div-int/lit8 v1, v1, 0xa

    invoke-static {v1}, LVt2;->f(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_3a

    iget-object v2, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iput v1, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSNR:I

    :cond_3a
    const-string v1, "getLteCqi"

    invoke-virtual {v0, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {p1}, LVt2;->g(I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_3b

    iget-object v0, p0, LSj1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iput p1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_CQI:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_15

    :goto_13
    :try_start_4
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_15

    :goto_14
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_3b
    :goto_15
    return-void

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_2
        0x4 -> :sswitch_1
        0x5 -> :sswitch_0
    .end sparse-switch
.end method
