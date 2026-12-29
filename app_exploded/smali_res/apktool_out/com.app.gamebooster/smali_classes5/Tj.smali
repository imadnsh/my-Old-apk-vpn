.class public final synthetic LTj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(JLandroid/app/Application;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LTj;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LTj;->b:J

    iput-object p3, p0, LTj;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;JI)V
    .locals 0

    .line 2
    iput p4, p0, LTj;->a:I

    iput-object p1, p0, LTj;->c:Ljava/lang/Object;

    iput-wide p2, p0, LTj;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LTj;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LTj;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/ob;

    iget-wide v1, p0, LTj;->b:J

    invoke-static {v0, v1, v2}, Lcom/ironsource/ob;->h(Lcom/ironsource/ob;J)V

    return-void

    :pswitch_0
    iget-wide v0, p0, LTj;->b:J

    iget-object v2, p0, LTj;->c:Ljava/lang/Object;

    check-cast v2, Landroid/app/Application;

    :try_start_0
    new-instance v3, Lro1;

    new-instance v4, Lcom/unity3d/coherence/f;

    invoke-direct {v4, v0, v1}, Lcom/unity3d/coherence/f;-><init>(J)V

    invoke-direct {v3, v4}, Lro1;-><init>(Lcom/unity3d/coherence/f;)V

    invoke-virtual {v2, v3}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    invoke-virtual {v2, v3}, Landroid/app/Application;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    const-string v0, "activity"

    invoke-virtual {v2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Landroid/app/ActivityManager$RunningAppProcessInfo;

    invoke-direct {v0}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    invoke-static {v0}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    iget v0, v0, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    const/16 v4, 0x64

    if-ne v0, v4, :cond_1

    move v2, v1

    :cond_1
    :goto_0
    iget-object v0, v3, Lro1;->a:Lcom/unity3d/coherence/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v1, v4}, Lcom/unity3d/coherence/f;->a(IILjava/lang/String;)V

    if-eqz v2, :cond_2

    iput-boolean v1, v3, Lro1;->c:Z

    const/4 v2, 0x2

    invoke-virtual {v0, v2, v1, v4}, Lcom/unity3d/coherence/f;->a(IILjava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_2
    return-void

    :pswitch_1
    iget-object v0, p0, LTj;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;

    iget-wide v1, p0, LTj;->b:J

    invoke-static {v0, v1, v2}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->a(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;J)V

    return-void

    :pswitch_2
    iget-object v0, p0, LTj;->c:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    iget-wide v1, p0, LTj;->b:J

    invoke-interface {v0, v1, v2}, LVj;->onAudioPositionAdvancing(J)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
