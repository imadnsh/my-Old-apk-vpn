.class public final LM30;
.super LHm;
.source "SourceFile"

# interfaces
.implements LcI0;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 24

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sget-object v1, LE30;->b:LE30;

    new-instance v2, Lkotlin/Pair;

    const-string v3, "NativeAndroidOverlay"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LH30;->b:LH30;

    new-instance v3, Lkotlin/Pair;

    const-string v4, "NativeApkUpdater"

    invoke-direct {v3, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lx30;

    const/4 v4, 0x0

    invoke-direct {v1, v0, v4}, Lx30;-><init>(LM30;I)V

    new-instance v4, Lkotlin/Pair;

    const-string v5, "NativeAuth"

    invoke-direct {v4, v5, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lx30;

    const/4 v5, 0x1

    invoke-direct {v1, v0, v5}, Lx30;-><init>(LM30;I)V

    new-instance v5, Lkotlin/Pair;

    const-string v6, "NativeappNetwork"

    invoke-direct {v5, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LI30;->b:LI30;

    new-instance v6, Lkotlin/Pair;

    const-string v7, "NativeappDeviceInfo"

    invoke-direct {v6, v7, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LJ30;->b:LJ30;

    new-instance v7, Lkotlin/Pair;

    const-string v8, "NativeEventDispatch"

    invoke-direct {v7, v8, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lx30;

    const/4 v8, 0x2

    invoke-direct {v1, v0, v8}, Lx30;-><init>(LM30;I)V

    new-instance v8, Lkotlin/Pair;

    const-string v9, "NativeIcmpPing"

    invoke-direct {v8, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LK30;->b:LK30;

    new-instance v9, Lkotlin/Pair;

    const-string v10, "NativeLogging"

    invoke-direct {v9, v10, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LL30;->b:LL30;

    new-instance v10, Lkotlin/Pair;

    const-string v11, "NativeMgmNotifications"

    invoke-direct {v10, v11, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, Ly30;->b:Ly30;

    new-instance v11, Lkotlin/Pair;

    const-string v12, "NativeLocalNotifications"

    invoke-direct {v11, v12, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, Lz30;->b:Lz30;

    new-instance v12, Lkotlin/Pair;

    const-string v13, "NativeRamCleaner"

    invoke-direct {v12, v13, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lx30;

    const/4 v13, 0x3

    invoke-direct {v1, v0, v13}, Lx30;-><init>(LM30;I)V

    new-instance v13, Lkotlin/Pair;

    const-string v14, "NativeOptimization"

    invoke-direct {v13, v14, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LA30;->b:LA30;

    new-instance v14, Lkotlin/Pair;

    const-string v15, "NativePlatform"

    invoke-direct {v14, v15, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lx30;

    const/4 v15, 0x4

    invoke-direct {v1, v0, v15}, Lx30;-><init>(LM30;I)V

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v16, v2

    const-string v2, "NativeSession"

    invoke-direct {v15, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LB30;->b:LB30;

    new-instance v2, Lkotlin/Pair;

    move-object/from16 v17, v3

    const-string v3, "NativeSpeedTest"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LC30;->b:LC30;

    new-instance v3, Lkotlin/Pair;

    move-object/from16 v18, v2

    const-string v2, "NativeUser"

    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lx30;

    const/4 v2, 0x5

    invoke-direct {v1, v0, v2}, Lx30;-><init>(LM30;I)V

    new-instance v2, Lkotlin/Pair;

    move-object/from16 v19, v3

    const-string v3, "NativeVpn"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LD30;->b:LD30;

    new-instance v3, Lkotlin/Pair;

    move-object/from16 v20, v2

    const-string v2, "NativeConnectionStats"

    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lx30;

    const/4 v2, 0x6

    invoke-direct {v1, v0, v2}, Lx30;-><init>(LM30;I)V

    new-instance v2, Lkotlin/Pair;

    move-object/from16 v21, v3

    const-string v3, "NativeDnsOptimizer"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LF30;->b:LF30;

    new-instance v3, Lkotlin/Pair;

    move-object/from16 v22, v2

    const-string v2, "NativeWidget"

    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LG30;->b:LG30;

    new-instance v2, Lkotlin/Pair;

    move-object/from16 v23, v3

    const-string v3, "NativeWebView"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v3, v22

    move-object/from16 v22, v2

    move-object/from16 v2, v16

    move-object/from16 v16, v18

    move-object/from16 v18, v20

    move-object/from16 v20, v3

    move-object/from16 v3, v17

    move-object/from16 v17, v19

    move-object/from16 v19, v21

    move-object/from16 v21, v23

    filled-new-array/range {v2 .. v22}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    iput-object v1, v0, LM30;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()LjU;
    .locals 2

    sget-object v0, LwN;->g:LjU;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "KoinApplication has not been started"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final getModule(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;
    .locals 5

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reactContext"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LM30;->a:Ljava/lang/Object;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function1;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p0}, LM30;->a()LjU;

    move-result-object v2

    iget-object v2, v2, LjU;->b:Ljava/lang/Object;

    check-cast v2, LTs;

    iget-object v2, v2, LTs;->e:Ljava/lang/Object;

    check-cast v2, LsM1;

    const-class v3, LF51;

    sget-object v4, LIF1;->a:LJF1;

    invoke-static {v4, v3, v2, v1, v1}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF51;

    invoke-virtual {p2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "getFilesDir(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2, p1}, LF51;->a(Ljava/io/File;Ljava/lang/String;)V

    invoke-interface {v0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/bridge/NativeModule;

    return-object p1
.end method

.method public final getReactModuleInfoProvider()LyA1;
    .locals 2

    new-instance v0, LCg;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0
.end method
