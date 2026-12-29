.class public final LOO1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LSO1;


# direct methods
.method public synthetic constructor <init>(LSO1;I)V
    .locals 0

    iput p2, p0, LOO1;->a:I

    iput-object p1, p0, LOO1;->b:LSO1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LOO1;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, [Ljava/lang/Object;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object p1, p0, LOO1;->b:LSO1;

    iget-object p1, p1, LSO1;->f:LiV1;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LiV1;->c()V

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const-string p1, "authenticationHelper"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
    :try_end_0
    .catch Lexpo/modules/securestore/AuthenticationException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object v0, p1, v0

    const/4 v1, 0x1

    aget-object p1, p1, v1

    check-cast p1, Lexpo/modules/securestore/SecureStoreOptions;

    check-cast v0, Ljava/lang/String;

    new-instance v1, LNO1;

    iget-object v2, p0, LOO1;->b:LSO1;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v0, p1, v3}, LNO1;-><init>(LSO1;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;LyF;)V

    sget-object p1, Lp00;->a:Lp00;

    invoke-static {p1, v1}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1

    :pswitch_1
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object v0, p1, v0

    const/4 v1, 0x1

    aget-object v1, p1, v1

    const/4 v2, 0x2

    aget-object p1, p1, v2

    move-object v6, p1

    check-cast v6, Lexpo/modules/securestore/SecureStoreOptions;

    move-object v4, v1

    check-cast v4, Ljava/lang/String;

    move-object v5, v0

    check-cast v5, Ljava/lang/String;

    if-eqz v4, :cond_1

    new-instance v2, LMO1;

    iget-object v3, p0, LOO1;->b:LSO1;

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v7}, LMO1;-><init>(LSO1;Ljava/lang/String;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;LyF;)V

    invoke-static {v2}, Lth0;->U(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_1
    new-instance p1, Lexpo/modules/securestore/NullKeyException;

    invoke-direct {p1}, Lexpo/modules/securestore/NullKeyException;-><init>()V

    throw p1

    :pswitch_2
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object v0, p1, v0

    const/4 v1, 0x1

    aget-object p1, p1, v1

    check-cast p1, Lexpo/modules/securestore/SecureStoreOptions;

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    :try_start_1
    iget-object v0, p0, LOO1;->b:LSO1;

    invoke-virtual {v0, v1, p1}, LSO1;->f(Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;)V
    :try_end_1
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :goto_1
    new-instance v2, Lexpo/modules/securestore/DeleteException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, v3, v1, p1, v0}, Lexpo/modules/securestore/DeleteException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw v2

    :goto_2
    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
