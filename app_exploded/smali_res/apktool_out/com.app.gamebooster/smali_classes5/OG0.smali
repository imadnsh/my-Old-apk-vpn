.class public final LOG0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lkotlinx/coroutines/sync/Mutex;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Lcom/facebook/react/bridge/Promise;

.field public j:Lcom/facebook/react/bridge/ReadableMap;

.field public k:LFw;

.field public l:I

.field public m:I

.field public final synthetic n:Lcom/oblador/keychain/KeychainModule;

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:Lcom/facebook/react/bridge/Promise;

.field public final synthetic q:Lcom/facebook/react/bridge/ReadableMap;


# direct methods
.method public constructor <init>(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/ReadableMap;LyF;)V
    .locals 0

    iput-object p1, p0, LOG0;->n:Lcom/oblador/keychain/KeychainModule;

    iput-object p2, p0, LOG0;->o:Ljava/lang/String;

    iput-object p3, p0, LOG0;->p:Lcom/facebook/react/bridge/Promise;

    iput-object p4, p0, LOG0;->q:Lcom/facebook/react/bridge/ReadableMap;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LOG0;

    iget-object v3, p0, LOG0;->p:Lcom/facebook/react/bridge/Promise;

    iget-object v4, p0, LOG0;->q:Lcom/facebook/react/bridge/ReadableMap;

    iget-object v1, p0, LOG0;->n:Lcom/oblador/keychain/KeychainModule;

    iget-object v2, p0, LOG0;->o:Ljava/lang/String;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LOG0;-><init>(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/ReadableMap;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LOG0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LOG0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LOG0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v5, p0

    const-string v0, "No entry found for service: "

    sget-object v6, LTG;->a:LTG;

    iget v1, v5, LOG0;->m:I

    sget-object v7, LTi2;->a:LTi2;

    const/4 v2, 0x2

    const-string v8, "RNKeychainManager"

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v9, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, v5, LOG0;->k:LFw;

    iget-object v1, v5, LOG0;->j:Lcom/facebook/react/bridge/ReadableMap;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v5, LOG0;->i:Lcom/facebook/react/bridge/Promise;

    check-cast v1, Lwr1;

    iget-object v1, v5, LOG0;->h:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    iget-object v2, v5, LOG0;->g:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v5, LOG0;->f:Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/oblador/keychain/exceptions/KeyStoreAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/oblador/keychain/exceptions/CryptoFailedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v14, v3

    move-object v3, v2

    move-object v2, v0

    move-object/from16 v0, p1

    goto/16 :goto_8

    :catchall_0
    move-exception v0

    goto/16 :goto_a

    :catch_0
    move-exception v0

    goto/16 :goto_c

    :catch_1
    move-exception v0

    goto/16 :goto_d

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget v1, v5, LOG0;->l:I

    iget-object v10, v5, LOG0;->j:Lcom/facebook/react/bridge/ReadableMap;

    iget-object v11, v5, LOG0;->i:Lcom/facebook/react/bridge/Promise;

    iget-object v12, v5, LOG0;->h:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v13, v5, LOG0;->g:Ljava/lang/Object;

    check-cast v13, Lcom/oblador/keychain/KeychainModule;

    iget-object v14, v5, LOG0;->f:Lkotlinx/coroutines/sync/Mutex;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v18, v11

    move-object v11, v10

    move-object/from16 v10, v18

    goto :goto_0

    :cond_2
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v13, v5, LOG0;->n:Lcom/oblador/keychain/KeychainModule;

    invoke-static {v13}, Lcom/oblador/keychain/KeychainModule;->access$getMutex$p(Lcom/oblador/keychain/KeychainModule;)Lkotlinx/coroutines/sync/Mutex;

    move-result-object v1

    iput-object v1, v5, LOG0;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object v13, v5, LOG0;->g:Ljava/lang/Object;

    iget-object v12, v5, LOG0;->o:Ljava/lang/String;

    iput-object v12, v5, LOG0;->h:Ljava/lang/Object;

    iget-object v10, v5, LOG0;->p:Lcom/facebook/react/bridge/Promise;

    iput-object v10, v5, LOG0;->i:Lcom/facebook/react/bridge/Promise;

    iget-object v11, v5, LOG0;->q:Lcom/facebook/react/bridge/ReadableMap;

    iput-object v11, v5, LOG0;->j:Lcom/facebook/react/bridge/ReadableMap;

    iput v3, v5, LOG0;->l:I

    iput v4, v5, LOG0;->m:I

    check-cast v1, Lj41;

    invoke-virtual {v1, v5}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v6, :cond_3

    goto/16 :goto_7

    :cond_3
    move-object v14, v1

    move v1, v3

    :goto_0
    :try_start_1
    invoke-static {v13}, Lcom/oblador/keychain/KeychainModule;->access$getPrefsStorage$p(Lcom/oblador/keychain/KeychainModule;)Lxr1;

    move-result-object v15

    check-cast v15, LHw0;

    invoke-virtual {v15, v12}, LHw0;->B(Ljava/lang/String;)Lwr1;

    move-result-object v15

    if-nez v15, :cond_4

    invoke-virtual {v0, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v8, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v10, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/oblador/keychain/exceptions/KeyStoreAccessException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Lcom/oblador/keychain/exceptions/CryptoFailedException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_1
    check-cast v14, Lj41;

    invoke-virtual {v14, v9}, Lj41;->g(Ljava/lang/Object;)V

    return-object v7

    :catchall_1
    move-exception v0

    move-object v1, v10

    :goto_2
    move-object v3, v14

    goto/16 :goto_a

    :catch_2
    move-exception v0

    move-object v1, v10

    :goto_3
    move-object v3, v14

    goto/16 :goto_c

    :catch_3
    move-exception v0

    move-object v1, v10

    :goto_4
    move-object v3, v14

    goto/16 :goto_d

    :cond_4
    :try_start_2
    iget-object v0, v15, Lwr1;->c:Ljava/lang/String;

    sget-object v3, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-static {v3, v11}, LMG0;->a(LMG0;Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;

    move-result-object v16

    invoke-static/range {v16 .. v16}, LMG0;->f(Ljava/lang/String;)Z

    move-result v17

    if-eqz v17, :cond_5

    invoke-virtual {v13}, Lcom/oblador/keychain/KeychainModule;->isPasscodeAvailable()Z

    move-result v17

    if-eqz v17, :cond_5

    goto :goto_5

    :cond_5
    const/4 v4, 0x0

    :goto_5
    invoke-static/range {v16 .. v16}, LMG0;->e(Ljava/lang/String;)Z

    move-result v16

    if-eqz v16, :cond_7

    invoke-virtual {v13}, Lcom/oblador/keychain/KeychainModule;->isFingerprintAuthAvailable()Z

    move-result v16

    if-nez v16, :cond_6

    invoke-virtual {v13}, Lcom/oblador/keychain/KeychainModule;->isFaceAuthAvailable()Z

    move-result v16

    if-nez v16, :cond_6

    invoke-virtual {v13}, Lcom/oblador/keychain/KeychainModule;->isIrisAuthAvailable()Z

    move-result v16

    if-eqz v16, :cond_7

    :cond_6
    const/4 v2, 0x1

    goto :goto_6

    :cond_7
    const/4 v2, 0x0

    :goto_6
    invoke-static {v3, v11, v4, v2}, LMG0;->b(LMG0;Lcom/facebook/react/bridge/ReadableMap;ZZ)Llo;

    move-result-object v4

    invoke-virtual {v13, v0}, Lcom/oblador/keychain/KeychainModule;->getCipherStorageByName(Ljava/lang/String;)LFw;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v14, v5, LOG0;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object v12, v5, LOG0;->g:Ljava/lang/Object;

    iput-object v10, v5, LOG0;->h:Ljava/lang/Object;

    iput-object v9, v5, LOG0;->i:Lcom/facebook/react/bridge/Promise;

    iput-object v9, v5, LOG0;->j:Lcom/facebook/react/bridge/ReadableMap;

    iput-object v2, v5, LOG0;->k:LFw;

    iput v1, v5, LOG0;->l:I

    const/4 v0, 0x2

    iput v0, v5, LOG0;->m:I

    move-object v1, v12

    move-object v0, v13

    move-object v3, v15

    invoke-static/range {v0 .. v5}, Lcom/oblador/keychain/KeychainModule;->access$decryptCredentials(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Lcom/oblador/keychain/exceptions/KeyStoreAccessException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Lcom/oblador/keychain/exceptions/CryptoFailedException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v0, v6, :cond_8

    :goto_7
    return-object v6

    :cond_8
    move-object v3, v1

    move-object v1, v10

    :goto_8
    :try_start_3
    check-cast v0, LDw;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    const-string v5, "createMap(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "service"

    invoke-interface {v4, v5, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "username"

    iget-object v5, v0, LJ2;->a:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    invoke-interface {v4, v3, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "password"

    iget-object v0, v0, LJ2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-interface {v4, v3, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "storage"

    if-eqz v2, :cond_9

    invoke-interface {v2}, LFw;->c()Ljava/lang/String;

    move-result-object v2

    goto :goto_9

    :catchall_2
    move-exception v0

    goto/16 :goto_2

    :catch_4
    move-exception v0

    goto/16 :goto_3

    :catch_5
    move-exception v0

    goto/16 :goto_4

    :cond_9
    move-object v2, v9

    :goto_9
    invoke-interface {v4, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_3
    .catch Lcom/oblador/keychain/exceptions/KeyStoreAccessException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Lcom/oblador/keychain/exceptions/CryptoFailedException; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto/16 :goto_1

    :goto_a
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v8, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v2, "E_UNKNOWN_ERROR"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_b
    move-object v14, v3

    goto/16 :goto_1

    :catchall_3
    move-exception v0

    goto :goto_e

    :goto_c
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v8, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    const-string v2, "E_CRYPTO_FAILED"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_b

    :goto_d
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v8, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    const-string v2, "E_KEYSTORE_ACCESS_ERROR"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_b

    :goto_e
    check-cast v3, Lj41;

    invoke-virtual {v3, v9}, Lj41;->g(Ljava/lang/Object;)V

    throw v0
.end method
