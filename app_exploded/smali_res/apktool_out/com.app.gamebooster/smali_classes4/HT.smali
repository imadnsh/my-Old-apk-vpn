.class public final synthetic LHT;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LuX;
.implements LNY;
.implements Lcom/google/android/gms/tasks/Continuation;
.implements LsI;
.implements Lcom/google/firebase/platforminfo/LibraryVersionComponent$VersionExtractor;
.implements Lcom/google/android/gms/tasks/SuccessContinuation;
.implements Ls50;
.implements LE4;
.implements LBh0;
.implements Lzq0;
.implements LRq1;
.implements Ljavax/inject/Provider;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LHT;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(IIIII)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public apply(Ljava/lang/Object;)Z
    .locals 1

    check-cast p1, LOs;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method

.method public c(F)F
    .locals 12

    iget v0, p0, LHT;->a:I

    packed-switch v0, :pswitch_data_0

    return p1

    :pswitch_0
    sget-object v0, LOY;->g:LHT;

    float-to-double v1, p1

    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    cmpg-double v1, v1, v3

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x1

    const/high16 v4, 0x40000000    # 2.0f

    if-gez v1, :cond_0

    int-to-float v1, v3

    mul-float/2addr p1, v4

    sub-float/2addr v2, p1

    invoke-virtual {v0, v2}, LHT;->c(F)F

    move-result p1

    sub-float/2addr v1, p1

    div-float/2addr v1, v4

    goto :goto_0

    :cond_0
    int-to-float v1, v3

    mul-float/2addr p1, v4

    sub-float/2addr p1, v2

    invoke-virtual {v0, p1}, LHT;->c(F)F

    move-result p1

    add-float/2addr p1, v1

    div-float v1, p1, v4

    :goto_0
    return v1

    :pswitch_1
    const/4 v0, 0x1

    int-to-float v0, v0

    sget-object v1, LOY;->g:LHT;

    const/high16 v2, 0x3f800000    # 1.0f

    sub-float/2addr v2, p1

    invoke-virtual {v1, v2}, LHT;->c(F)F

    move-result p1

    sub-float/2addr v0, p1

    return v0

    :pswitch_2
    const v0, 0x3eba2e8c

    cmpg-float v0, p1, v0

    const/high16 v1, 0x40f20000    # 7.5625f

    if-gez v0, :cond_1

    mul-float/2addr v1, p1

    mul-float/2addr v1, p1

    goto :goto_2

    :cond_1
    const v0, 0x3f3a2e8c

    cmpg-float v0, p1, v0

    if-gez v0, :cond_2

    const v0, 0x3f0ba2e9

    sub-float/2addr p1, v0

    mul-float/2addr v1, p1

    mul-float/2addr v1, p1

    const/high16 p1, 0x3f400000    # 0.75f

    :goto_1
    add-float/2addr v1, p1

    goto :goto_2

    :cond_2
    const v0, 0x3f68ba2f

    cmpg-float v0, p1, v0

    if-gez v0, :cond_3

    const v0, 0x3f51745d

    sub-float/2addr p1, v0

    mul-float/2addr v1, p1

    mul-float/2addr v1, p1

    const/high16 p1, 0x3f700000    # 0.9375f

    goto :goto_1

    :cond_3
    const v0, 0x3f745d17

    sub-float/2addr p1, v0

    mul-float/2addr v1, p1

    mul-float/2addr v1, p1

    const/high16 p1, 0x3f7c0000    # 0.984375f

    goto :goto_1

    :goto_2
    return v1

    :pswitch_3
    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    const/high16 v1, 0x3f800000    # 1.0f

    cmpg-float v2, p1, v1

    if-nez v2, :cond_5

    move v0, v1

    goto :goto_3

    :cond_5
    cmpg-float v0, v0, p1

    const/high16 v2, 0x41320000    # 11.125f

    const/high16 v3, 0x41200000    # 10.0f

    const/high16 v4, 0x41a00000    # 20.0f

    const/high16 v5, 0x40000000    # 2.0f

    const-wide v6, 0x3ff657184ae74487L    # 1.3962634015954636

    if-gtz v0, :cond_6

    const/high16 v0, 0x3f000000    # 0.5f

    cmpg-float v0, p1, v0

    if-gtz v0, :cond_6

    float-to-double v0, v5

    mul-float/2addr p1, v4

    sub-float v3, p1, v3

    float-to-double v3, v3

    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v3

    double-to-float v3, v3

    float-to-double v3, v3

    sub-float/2addr p1, v2

    float-to-double v8, p1

    mul-double/2addr v8, v6

    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v5

    mul-double/2addr v5, v3

    neg-double v2, v5

    div-double/2addr v2, v0

    double-to-float v0, v2

    goto :goto_3

    :cond_6
    float-to-double v8, v5

    const/high16 v0, -0x3e600000    # -20.0f

    mul-float/2addr v0, p1

    add-float/2addr v0, v3

    float-to-double v10, v0

    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v10

    double-to-float v0, v10

    float-to-double v10, v0

    mul-float/2addr p1, v4

    sub-float/2addr p1, v2

    float-to-double v2, p1

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    move-result-wide v2

    mul-double/2addr v2, v10

    div-double/2addr v2, v8

    double-to-float p1, v2

    add-float v0, p1, v1

    :goto_3
    return v0

    :pswitch_4
    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-nez v1, :cond_7

    goto :goto_4

    :cond_7
    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v1, p1, v0

    if-nez v1, :cond_8

    goto :goto_4

    :cond_8
    const/high16 v1, 0x40000000    # 2.0f

    float-to-double v1, v1

    const/high16 v3, -0x3ee00000    # -10.0f

    mul-float/2addr v3, p1

    float-to-double v3, v3

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v1

    double-to-float v1, v1

    float-to-double v1, v1

    const/high16 v3, 0x41200000    # 10.0f

    mul-float/2addr p1, v3

    const/high16 v3, 0x3f400000    # 0.75f

    sub-float/2addr p1, v3

    float-to-double v3, p1

    const-wide v5, 0x4000c152382d7365L    # 2.0943951023931953

    mul-double/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    mul-double/2addr v3, v1

    float-to-double v0, v0

    add-double/2addr v3, v0

    double-to-float v0, v3

    :goto_4
    return v0

    :pswitch_5
    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-nez v1, :cond_9

    goto :goto_5

    :cond_9
    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v1, p1, v0

    if-nez v1, :cond_a

    goto :goto_5

    :cond_a
    const/high16 v0, 0x40000000    # 2.0f

    float-to-double v0, v0

    const/high16 v2, 0x41200000    # 10.0f

    mul-float/2addr p1, v2

    sub-float v2, p1, v2

    float-to-double v2, v2

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    double-to-float v0, v0

    neg-float v0, v0

    float-to-double v0, v0

    const/high16 v2, 0x412c0000    # 10.75f

    sub-float/2addr p1, v2

    float-to-double v2, p1

    const-wide v4, 0x4000c152382d7365L    # 2.0943951023931953

    mul-double/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    move-result-wide v2

    mul-double/2addr v2, v0

    double-to-float v0, v2

    :goto_5
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public e()[Lo50;
    .locals 5

    iget v0, p0, LHT;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    packed-switch v0, :pswitch_data_0

    new-instance v0, LNd0;

    sget-object v3, LRP;->b:LRP;

    const/16 v4, 0x20

    invoke-direct {v0, v4, v3}, LNd0;-><init>(ILRP;)V

    new-array v2, v2, [Lo50;

    aput-object v0, v2, v1

    return-object v2

    :pswitch_0
    new-instance v0, LEa0;

    invoke-direct {v0}, LEa0;-><init>()V

    new-array v2, v2, [Lo50;

    aput-object v0, v2, v1

    return-object v2

    :pswitch_1
    new-instance v0, LD80;

    invoke-direct {v0}, LD80;-><init>()V

    new-array v2, v2, [Lo50;

    aput-object v0, v2, v1

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x14
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public extract(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    iget v0, p0, LHT;->a:I

    check-cast p1, Landroid/content/Context;

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Lcom/google/firebase/FirebaseCommonRegistrar;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p1}, Lcom/google/firebase/FirebaseCommonRegistrar;->d(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_1
    invoke-static {p1}, Lcom/google/firebase/FirebaseCommonRegistrar;->b(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_2
    invoke-static {p1}, Lcom/google/firebase/FirebaseCommonRegistrar;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public get()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LHT;->a:I

    sparse-switch v0, :sswitch_data_0

    new-instance v0, Lcom/facebook/react/views/progressbar/ReactProgressBarViewManager;

    invoke-direct {v0}, Lcom/facebook/react/views/progressbar/ReactProgressBarViewManager;-><init>()V

    return-object v0

    :sswitch_0
    new-instance v0, Lcom/facebook/react/views/scroll/ReactHorizontalScrollContainerViewManager;

    invoke-direct {v0}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollContainerViewManager;-><init>()V

    return-object v0

    :sswitch_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    const/4 v2, 0x0

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    const/4 v1, 0x1

    invoke-static {v1, v1, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    sget-object v3, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v0, v3, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v3

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    if-nez v3, :cond_1

    move v2, v1

    :cond_1
    const/4 v0, 0x2

    const-string v1, "GainmapWorkaroundCalc"

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v4, "calculateNeedsGainmapDecodeWorkaround="

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    if-eqz v3, :cond_3

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    :cond_3
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :sswitch_data_0
    .sparse-switch
        0x18 -> :sswitch_1
        0x1c -> :sswitch_0
    .end sparse-switch
.end method

.method public onActivityResult(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LD4;

    invoke-static {p1}, Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;->h(LD4;)V

    return-void
.end method

.method public release()V
    .locals 0

    return-void
.end method

.method public then(Ljava/lang/Object;)Lcom/google/android/gms/tasks/Task;
    .locals 1

    .line 1
    iget v0, p0, LHT;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler$FetchResponse;

    invoke-static {p1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->f(Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler$FetchResponse;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Lcom/google/firebase/remoteconfig/internal/ConfigContainer;

    invoke-static {p1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->d(Lcom/google/firebase/remoteconfig/internal/ConfigContainer;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler$FetchResponse;

    invoke-static {p1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->g(Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler$FetchResponse;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public then(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 1

    .line 2
    iget v0, p0, LHT;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Lcom/google/firebase/messaging/FcmBroadcastProcessor;->c(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p1}, Lcom/google/firebase/messaging/FcmBroadcastProcessor;->d(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method
