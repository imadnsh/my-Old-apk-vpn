.class public final Lr6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:J

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/adjust/sdk/AdjustInstance;Landroid/content/Context;Ljava/lang/Object;JI)V
    .locals 0

    .line 1
    iput p6, p0, Lr6;->a:I

    iput-object p1, p0, Lr6;->d:Ljava/lang/Object;

    iput-object p2, p0, Lr6;->b:Ljava/lang/Object;

    iput-object p3, p0, Lr6;->e:Ljava/lang/Object;

    iput-wide p4, p0, Lr6;->c:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lte0;Lcom/app/gamebooster/features/overlay/OverlayService;JLkotlin/jvm/functions/Function1;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lr6;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr6;->b:Ljava/lang/Object;

    iput-object p2, p0, Lr6;->e:Ljava/lang/Object;

    iput-wide p3, p0, Lr6;->c:J

    iput-object p5, p0, Lr6;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget v0, p0, Lr6;->a:I

    const/4 v1, 0x0

    iget-object v2, p0, Lr6;->b:Ljava/lang/Object;

    iget-object v3, p0, Lr6;->d:Ljava/lang/Object;

    iget-wide v4, p0, Lr6;->c:J

    iget-object v6, p0, Lr6;->e:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v6, Lcom/app/gamebooster/features/overlay/OverlayService;

    :try_start_0
    invoke-static {}, Lcom/app/gamebooster/SoftrouterService;->isSoftrouterStarted()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    instance-of v7, v0, LiI1;

    if-eqz v7, :cond_0

    move-object v0, v1

    :cond_0
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sub-long/2addr v0, v4

    const-wide/16 v4, 0x1f40

    cmp-long v0, v0, v4

    if-ltz v0, :cond_1

    check-cast v3, Lkotlin/jvm/functions/Function1;

    const-string v0, "Could not end connection. Try again."

    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    iget-object v0, v6, Lcom/app/gamebooster/features/overlay/OverlayService;->q:Landroid/os/Handler;

    const-wide/16 v1, 0x1f4

    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_1

    :cond_2
    check-cast v2, Lte0;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    sget v0, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v6}, Lcom/app/gamebooster/features/overlay/OverlayService;->f()V

    invoke-virtual {v6}, Landroid/app/Service;->stopSelf()V

    :goto_1
    return-void

    :pswitch_0
    check-cast v2, Landroid/content/Context;

    invoke-static {v2}, Lcom/adjust/sdk/Util;->getAttributionFromAttributionFile(Landroid/content/Context;)Lcom/adjust/sdk/AdjustAttribution;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v3, Landroid/os/Handler;

    invoke-virtual {v2}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v3, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, Lpf0;

    const/16 v4, 0x14

    invoke-direct {v2, p0, v1, v0, v4}, Lpf0;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {v3, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_2

    :cond_3
    check-cast v6, Lcom/adjust/sdk/OnAttributionReadListener;

    check-cast v3, Lcom/adjust/sdk/AdjustInstance;

    invoke-static {v3}, Lcom/adjust/sdk/AdjustInstance;->e(Lcom/adjust/sdk/AdjustInstance;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v4, v5, v6, v0, v2}, Lcom/adjust/sdk/ActivityHandler;->queueGetAttributionWithTimeout(JLcom/adjust/sdk/OnAttributionReadListener;Ljava/util/ArrayList;Landroid/content/Context;)V

    :goto_2
    return-void

    :pswitch_1
    check-cast v2, Landroid/content/Context;

    invoke-static {v2}, Lcom/adjust/sdk/Util;->getAdidFromActivityStateFile(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v3, Landroid/os/Handler;

    invoke-virtual {v2}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v3, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, Lpf0;

    const/16 v4, 0x13

    invoke-direct {v2, p0, v1, v0, v4}, Lpf0;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {v3, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_3

    :cond_4
    check-cast v6, Lcom/adjust/sdk/OnAdidReadListener;

    check-cast v3, Lcom/adjust/sdk/AdjustInstance;

    invoke-static {v3}, Lcom/adjust/sdk/AdjustInstance;->d(Lcom/adjust/sdk/AdjustInstance;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v4, v5, v6, v0, v2}, Lcom/adjust/sdk/ActivityHandler;->queueGetAdidWithTimeout(JLcom/adjust/sdk/OnAdidReadListener;Ljava/util/ArrayList;Landroid/content/Context;)V

    :goto_3
    return-void

    :pswitch_2
    check-cast v2, Landroid/content/Context;

    invoke-static {v2}, Lcom/adjust/sdk/SharedPreferencesManager;->getDefaultInstance(Landroid/content/Context;)Lcom/adjust/sdk/SharedPreferencesManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adjust/sdk/SharedPreferencesManager;->getThirdPartySharingResult()Lcom/adjust/sdk/AdjustThirdPartySharingResult;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v3, Landroid/os/Handler;

    invoke-virtual {v2}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v3, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, Lpf0;

    const/16 v4, 0x12

    invoke-direct {v2, p0, v1, v0, v4}, Lpf0;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {v3, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_4

    :cond_5
    check-cast v6, Lcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;

    check-cast v3, Lcom/adjust/sdk/AdjustInstance;

    invoke-static {v3}, Lcom/adjust/sdk/AdjustInstance;->f(Lcom/adjust/sdk/AdjustInstance;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v4, v5, v6, v0, v2}, Lcom/adjust/sdk/ActivityHandler;->queueGetThirdPartySharingSettingsWithTimeout(JLcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;Ljava/util/ArrayList;Landroid/content/Context;)V

    :goto_4
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
