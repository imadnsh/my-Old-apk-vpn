.class public final LQG0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lkotlinx/coroutines/sync/Mutex;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/Object;

.field public j:Lcom/oblador/keychain/KeychainModule;

.field public k:Ljava/lang/Object;

.field public l:Lcom/facebook/react/bridge/Promise;

.field public m:I

.field public n:I

.field public final synthetic o:Lcom/oblador/keychain/KeychainModule;

.field public final synthetic p:Ljava/lang/String;

.field public final synthetic q:Ljava/lang/String;

.field public final synthetic r:Lcom/facebook/react/bridge/ReadableMap;

.field public final synthetic s:Ljava/lang/String;

.field public final synthetic t:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public constructor <init>(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;LyF;)V
    .locals 0

    iput-object p1, p0, LQG0;->o:Lcom/oblador/keychain/KeychainModule;

    iput-object p2, p0, LQG0;->p:Ljava/lang/String;

    iput-object p3, p0, LQG0;->q:Ljava/lang/String;

    iput-object p4, p0, LQG0;->r:Lcom/facebook/react/bridge/ReadableMap;

    iput-object p5, p0, LQG0;->s:Ljava/lang/String;

    iput-object p6, p0, LQG0;->t:Lcom/facebook/react/bridge/Promise;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 8

    new-instance v0, LQG0;

    iget-object v5, p0, LQG0;->s:Ljava/lang/String;

    iget-object v6, p0, LQG0;->t:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, LQG0;->o:Lcom/oblador/keychain/KeychainModule;

    iget-object v2, p0, LQG0;->p:Ljava/lang/String;

    iget-object v3, p0, LQG0;->q:Ljava/lang/String;

    iget-object v4, p0, LQG0;->r:Lcom/facebook/react/bridge/ReadableMap;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, LQG0;-><init>(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LQG0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LQG0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LQG0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v7, p0

    sget-object v8, LTG;->a:LTG;

    iget v0, v7, LQG0;->n:I

    const/4 v1, 0x2

    const-string v9, "RNKeychainManager"

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_2

    if-eq v0, v3, :cond_1

    if-ne v0, v1, :cond_0

    iget-object v0, v7, LQG0;->l:Lcom/facebook/react/bridge/Promise;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v7, LQG0;->k:Ljava/lang/Object;

    check-cast v0, LFw;

    iget-object v1, v7, LQG0;->j:Lcom/oblador/keychain/KeychainModule;

    check-cast v1, LTO1;

    iget-object v1, v7, LQG0;->i:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    iget-object v2, v7, LQG0;->h:Ljava/lang/String;

    iget-object v3, v7, LQG0;->g:Ljava/lang/Object;

    check-cast v3, Lcom/oblador/keychain/KeychainModule;

    iget-object v4, v7, LQG0;->f:Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/oblador/keychain/exceptions/EmptyParameterException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/oblador/keychain/exceptions/CryptoFailedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v14, v4

    move-object v4, v3

    move-object/from16 v3, p1

    goto/16 :goto_7

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :catch_0
    move-exception v0

    goto/16 :goto_a

    :catch_1
    move-exception v0

    goto/16 :goto_b

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget v0, v7, LQG0;->m:I

    iget-object v4, v7, LQG0;->l:Lcom/facebook/react/bridge/Promise;

    iget-object v5, v7, LQG0;->k:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v6, v7, LQG0;->j:Lcom/oblador/keychain/KeychainModule;

    iget-object v11, v7, LQG0;->i:Ljava/lang/Object;

    check-cast v11, Lcom/facebook/react/bridge/ReadableMap;

    iget-object v12, v7, LQG0;->h:Ljava/lang/String;

    iget-object v13, v7, LQG0;->g:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    iget-object v14, v7, LQG0;->f:Lkotlinx/coroutines/sync/Mutex;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v18, v11

    move-object v11, v4

    move-object/from16 v4, v18

    goto :goto_0

    :cond_2
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v6, v7, LQG0;->o:Lcom/oblador/keychain/KeychainModule;

    invoke-static {v6}, Lcom/oblador/keychain/KeychainModule;->access$getMutex$p(Lcom/oblador/keychain/KeychainModule;)Lkotlinx/coroutines/sync/Mutex;

    move-result-object v0

    iput-object v0, v7, LQG0;->f:Lkotlinx/coroutines/sync/Mutex;

    iget-object v13, v7, LQG0;->p:Ljava/lang/String;

    iput-object v13, v7, LQG0;->g:Ljava/lang/Object;

    iget-object v12, v7, LQG0;->q:Ljava/lang/String;

    iput-object v12, v7, LQG0;->h:Ljava/lang/String;

    iget-object v11, v7, LQG0;->r:Lcom/facebook/react/bridge/ReadableMap;

    iput-object v11, v7, LQG0;->i:Ljava/lang/Object;

    iput-object v6, v7, LQG0;->j:Lcom/oblador/keychain/KeychainModule;

    iget-object v5, v7, LQG0;->s:Ljava/lang/String;

    iput-object v5, v7, LQG0;->k:Ljava/lang/Object;

    iget-object v4, v7, LQG0;->t:Lcom/facebook/react/bridge/Promise;

    iput-object v4, v7, LQG0;->l:Lcom/facebook/react/bridge/Promise;

    iput v2, v7, LQG0;->m:I

    iput v3, v7, LQG0;->n:I

    check-cast v0, Lj41;

    invoke-virtual {v0, v7}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v8, :cond_3

    goto/16 :goto_6

    :cond_3
    move-object v14, v11

    move-object v11, v4

    move-object v4, v14

    move-object v14, v0

    move v0, v2

    :goto_0
    :try_start_1
    sget-object v15, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v13, v12}, LMG0;->g(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v15, v4}, LMG0;->c(LMG0;Lcom/facebook/react/bridge/ReadableMap;)LTO1;

    move-result-object v2

    invoke-static {v6, v4}, Lcom/oblador/keychain/KeychainModule;->access$getSelectedStorage(Lcom/oblador/keychain/KeychainModule;Lcom/facebook/react/bridge/ReadableMap;)LFw;

    move-result-object v3

    invoke-static {v3, v2}, LMG0;->h(LFw;LTO1;)V

    invoke-static {v15, v4}, LMG0;->a(LMG0;Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;

    move-result-object v16

    invoke-static/range {v16 .. v16}, LMG0;->f(Ljava/lang/String;)Z

    move-result v17

    if-eqz v17, :cond_4

    invoke-virtual {v6}, Lcom/oblador/keychain/KeychainModule;->isPasscodeAvailable()Z

    move-result v17

    if-eqz v17, :cond_4

    const/4 v1, 0x1

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object v1, v11

    :goto_1
    move-object v4, v14

    goto/16 :goto_8

    :catch_2
    move-exception v0

    move-object v1, v11

    :goto_2
    move-object v4, v14

    goto/16 :goto_a

    :catch_3
    move-exception v0

    move-object v1, v11

    :goto_3
    move-object v4, v14

    goto/16 :goto_b

    :cond_4
    const/4 v1, 0x0

    :goto_4
    invoke-static/range {v16 .. v16}, LMG0;->e(Ljava/lang/String;)Z

    move-result v16

    if-eqz v16, :cond_6

    invoke-virtual {v6}, Lcom/oblador/keychain/KeychainModule;->isFingerprintAuthAvailable()Z

    move-result v16

    if-nez v16, :cond_5

    invoke-virtual {v6}, Lcom/oblador/keychain/KeychainModule;->isFaceAuthAvailable()Z

    move-result v16

    if-nez v16, :cond_5

    invoke-virtual {v6}, Lcom/oblador/keychain/KeychainModule;->isIrisAuthAvailable()Z

    move-result v16

    if-eqz v16, :cond_6

    :cond_5
    const/4 v10, 0x1

    goto :goto_5

    :cond_6
    const/4 v10, 0x0

    :goto_5
    invoke-static {v15, v4, v1, v10}, LMG0;->b(LMG0;Lcom/facebook/react/bridge/ReadableMap;ZZ)Llo;

    move-result-object v1

    iput-object v14, v7, LQG0;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object v6, v7, LQG0;->g:Ljava/lang/Object;

    iput-object v5, v7, LQG0;->h:Ljava/lang/String;

    iput-object v11, v7, LQG0;->i:Ljava/lang/Object;

    const/4 v4, 0x0

    iput-object v4, v7, LQG0;->j:Lcom/oblador/keychain/KeychainModule;

    iput-object v3, v7, LQG0;->k:Ljava/lang/Object;

    iput-object v4, v7, LQG0;->l:Lcom/facebook/react/bridge/Promise;

    iput v0, v7, LQG0;->m:I

    const/4 v0, 0x2

    iput v0, v7, LQG0;->n:I

    move-object v0, v6

    move-object v4, v12

    move-object v6, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    move-object v3, v13

    invoke-static/range {v0 .. v7}, Lcom/oblador/keychain/KeychainModule;->access$encryptToResult(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;LFw;Ljava/lang/String;Ljava/lang/String;LTO1;Llo;LyF;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Lcom/oblador/keychain/exceptions/EmptyParameterException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Lcom/oblador/keychain/exceptions/CryptoFailedException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v3, v8, :cond_7

    :goto_6
    return-object v8

    :cond_7
    move-object v4, v0

    move-object v0, v2

    move-object v2, v1

    move-object v1, v11

    :goto_7
    :try_start_2
    check-cast v3, LEw;

    invoke-static {v4}, Lcom/oblador/keychain/KeychainModule;->access$getPrefsStorage$p(Lcom/oblador/keychain/KeychainModule;)Lxr1;

    move-result-object v4

    check-cast v4, LHw0;

    invoke-virtual {v4, v2, v3}, LHw0;->Q(Ljava/lang/String;LEw;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "createMap(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "service"

    invoke-interface {v3, v4, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "storage"

    invoke-interface {v0}, LFw;->c()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v3, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_2
    .catch Lcom/oblador/keychain/exceptions/EmptyParameterException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Lcom/oblador/keychain/exceptions/CryptoFailedException; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_c

    :catchall_2
    move-exception v0

    goto :goto_1

    :catch_4
    move-exception v0

    goto :goto_2

    :catch_5
    move-exception v0

    goto :goto_3

    :goto_8
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v9, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v2, "E_UNKNOWN_ERROR"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_9
    move-object v14, v4

    goto :goto_c

    :catchall_3
    move-exception v0

    goto :goto_d

    :goto_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v9, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v2, "E_CRYPTO_FAILED"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_9

    :goto_b
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v9, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v2, "E_EMPTY_PARAMETERS"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_9

    :goto_c
    check-cast v14, Lj41;

    const/4 v4, 0x0

    invoke-virtual {v14, v4}, Lj41;->g(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_d
    check-cast v4, Lj41;

    const/4 v1, 0x0

    invoke-virtual {v4, v1}, Lj41;->g(Ljava/lang/Object;)V

    throw v0
.end method
