.class public final synthetic LV7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LV7;->a:I

    iput-object p1, p0, LV7;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget v0, p0, LV7;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lorg/koin/androidx/scope/RetainedScopeActivity;

    sget-object v1, LIF1;->a:LJF1;

    const-class v2, LuM1;

    invoke-virtual {v1, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getViewModelStore()Lto2;

    move-result-object v3

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getDefaultViewModelProviderFactory()Lro2;

    move-result-object v4

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getDefaultViewModelCreationExtras()LtH;

    move-result-object v5

    const-string v6, "store"

    invoke-static {v3, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "factory"

    invoke-static {v4, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "extras"

    invoke-static {v5, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v6, LRQ1;

    invoke-direct {v6, v3, v4, v5}, LRQ1;-><init>(Lto2;Lro2;LtH;)V

    invoke-interface {v2}, LXD0;->h()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1

    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3, v2}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object v2

    check-cast v2, LuM1;

    iget-object v3, v2, LuM1;->a:LsM1;

    if-nez v3, :cond_0

    invoke-static {v0}, Lpe0;->z(Landroidx/appcompat/app/AppCompatActivity;)LjU;

    move-result-object v3

    invoke-static {v0}, LHP;->y(Landroidx/appcompat/app/AppCompatActivity;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, LJg2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-direct {v5, v0}, LJg2;-><init>(LXD0;)V

    const/4 v0, 0x0

    invoke-virtual {v3, v4, v5, v0}, LjU;->i(Ljava/lang/String;LJg2;Lorg/koin/androidx/scope/ScopeActivity;)LsM1;

    move-result-object v0

    iput-object v0, v2, LuM1;->a:LsM1;

    :cond_0
    iget-object v0, v2, LuM1;->a:LsM1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Local and anonymous classes can not be ViewModels"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lorg/koin/androidx/scope/ScopeActivity;

    invoke-static {v0}, Lpe0;->z(Landroidx/appcompat/app/AppCompatActivity;)LjU;

    move-result-object v1

    invoke-static {v0}, LHP;->y(Landroidx/appcompat/app/AppCompatActivity;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "scopeId"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, LTs;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LsM1;

    if-nez v1, :cond_2

    invoke-static {v0}, Lpe0;->z(Landroidx/appcompat/app/AppCompatActivity;)LjU;

    move-result-object v1

    invoke-static {v0}, LHP;->y(Landroidx/appcompat/app/AppCompatActivity;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, LJg2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    sget-object v5, LIF1;->a:LJF1;

    invoke-virtual {v5, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-direct {v3, v4}, LJg2;-><init>(LXD0;)V

    invoke-virtual {v1, v2, v3, v0}, LjU;->i(Ljava/lang/String;LJg2;Lorg/koin/androidx/scope/ScopeActivity;)LsM1;

    move-result-object v1

    new-instance v2, LkB;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iget-object v3, v1, LsM1;->g:Ljava/util/LinkedHashSet;

    invoke-interface {v3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    new-instance v2, LlB;

    invoke-direct {v2, v1}, LlB;-><init>(LsM1;)V

    invoke-virtual {v0, v2}, LHN0;->a(LWN0;)V

    :cond_2
    return-object v1

    :pswitch_1
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/CommonTokenNumberProvider;->a(Lcom/unity3d/ads/core/data/repository/SessionRepository;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/CommonInitAwaitingGetHeaderBiddingToken;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/CommonInitAwaitingGetHeaderBiddingToken;->a(Lcom/unity3d/ads/core/domain/CommonInitAwaitingGetHeaderBiddingToken;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0

    :pswitch_4
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lry;

    new-instance v1, Ljava/io/File;

    invoke-virtual {v0}, Lry;->f()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    const-string v2, ".clipboard"

    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    return-object v1

    :pswitch_5
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/BufferedOutputStream;

    invoke-virtual {v0}, Ljava/io/BufferedOutputStream;->flush()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_6
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, LiE1;

    return-object v0

    :pswitch_7
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lwd;

    return-object v0

    :pswitch_8
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/work/BackgroundWorker;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/work/BackgroundWorker;->a(Lcom/unity3d/ads/core/domain/work/BackgroundWorker;)Landroidx/work/WorkManager;

    move-result-object v0

    return-object v0

    :pswitch_9
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    return-object v0

    :pswitch_a
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lje;

    iget-object v1, v0, Lje;->b:Lmg2;

    iget-object v0, v0, Lje;->a:LzF0;

    if-eqz v1, :cond_3

    invoke-interface {v1, v0}, Lmg2;->a(LzF0;)Llg2;

    move-result-object v1

    if-nez v1, :cond_4

    :cond_3
    sget-object v1, Log2;->a:Log2;

    invoke-virtual {v1, v0}, Log2;->a(LzF0;)Llg2;

    move-result-object v1

    :cond_4
    return-object v1

    :pswitch_b
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/datasource/AndroidUnityBootConfigDataSource;

    invoke-static {v0}, Lcom/unity3d/ads/core/data/datasource/AndroidUnityBootConfigDataSource;->a(Lcom/unity3d/ads/core/data/datasource/AndroidUnityBootConfigDataSource;)Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_c
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lc72;

    invoke-interface {v0}, Lc72;->x()Lb72;

    move-result-object v0

    return-object v0

    :pswitch_d
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, LEa;

    invoke-static {v0}, Laz0;->u(LHW;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_e
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, LDa;

    iget-object v0, v0, LDa;->j:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_f
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/repository/AndroidMediationRepository;

    invoke-static {v0}, Lcom/unity3d/ads/core/data/repository/AndroidMediationRepository;->a(Lcom/unity3d/ads/core/data/repository/AndroidMediationRepository;)LUx;

    move-result-object v0

    return-object v0

    :pswitch_10
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/adquality/AndroidInitializeAdQuality;->a(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_11
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/datasource/AndroidGoogleAppIdDataSource;

    invoke-static {v0}, Lcom/unity3d/ads/core/data/datasource/AndroidGoogleAppIdDataSource;->a(Lcom/unity3d/ads/core/data/datasource/AndroidGoogleAppIdDataSource;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_12
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/AndroidGetIsAdActivity;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/AndroidGetIsAdActivity;->a(Lcom/unity3d/ads/core/domain/AndroidGetIsAdActivity;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_13
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/AndroidGetInitModuleListeners;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/AndroidGetInitModuleListeners;->a(Lcom/unity3d/ads/core/domain/AndroidGetInitModuleListeners;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_14
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/AndroidGetClientInfo;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/AndroidGetClientInfo;->a(Lcom/unity3d/ads/core/domain/AndroidGetClientInfo;)LTx;

    move-result-object v0

    return-object v0

    :pswitch_15
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;->a(Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;)Ldw0;

    move-result-object v0

    return-object v0

    :pswitch_16
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer;

    invoke-static {v0}, Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer;->b(Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer;)Lcom/unity3d/ads/core/data/model/AdObject;

    move-result-object v0

    return-object v0

    :pswitch_17
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/repository/AndroidDiagnosticEventRepository;

    invoke-static {v0}, Lcom/unity3d/ads/core/data/repository/AndroidDiagnosticEventRepository;->b(Lcom/unity3d/ads/core/data/repository/AndroidDiagnosticEventRepository;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_18
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/attribution/AndroidAttribution;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/attribution/AndroidAttribution;->a(Lcom/unity3d/ads/core/domain/attribution/AndroidAttribution;)Landroid/adservices/measurement/MeasurementManager;

    move-result-object v0

    return-object v0

    :pswitch_19
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/datasource/AndroidAdQualityVersionDataSource;

    invoke-static {v0}, Lcom/unity3d/ads/core/data/datasource/AndroidAdQualityVersionDataSource;->c(Lcom/unity3d/ads/core/data/datasource/AndroidAdQualityVersionDataSource;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_1a
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/NoSuchMethodError;

    invoke-static {v0}, Lcom/unity3d/ads/core/data/datasource/AndroidAdQualityVersionDataSource;->d(Ljava/lang/NoSuchMethodError;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_1b
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/ClassNotFoundException;

    invoke-static {v0}, Lcom/unity3d/ads/core/data/datasource/AndroidAdQualityVersionDataSource;->b(Ljava/lang/ClassNotFoundException;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_1c
    iget-object v0, p0, LV7;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/NoClassDefFoundError;

    invoke-static {v0}, Lcom/unity3d/ads/core/data/datasource/AndroidAdQualityVersionDataSource;->a(Ljava/lang/NoClassDefFoundError;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
