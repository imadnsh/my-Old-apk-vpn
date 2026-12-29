.class public final LPO1;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic f:I

.field public g:I

.field public synthetic h:[Ljava/lang/Object;

.field public final synthetic i:LSO1;


# direct methods
.method public synthetic constructor <init>(LyF;LSO1;I)V
    .locals 0

    iput p3, p0, LPO1;->f:I

    iput-object p2, p0, LPO1;->i:LSO1;

    const/4 p2, 0x3

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LPO1;->f:I

    check-cast p1, LSG;

    check-cast p2, [Ljava/lang/Object;

    check-cast p3, LyF;

    packed-switch v0, :pswitch_data_0

    new-instance p1, LPO1;

    iget-object v0, p0, LPO1;->i:LSO1;

    const/4 v1, 0x1

    invoke-direct {p1, p3, v0, v1}, LPO1;-><init>(LyF;LSO1;I)V

    iput-object p2, p1, LPO1;->h:[Ljava/lang/Object;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LPO1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    new-instance p1, LPO1;

    iget-object v0, p0, LPO1;->i:LSO1;

    const/4 v1, 0x0

    invoke-direct {p1, p3, v0, v1}, LPO1;-><init>(LyF;LSO1;I)V

    iput-object p2, p1, LPO1;->h:[Ljava/lang/Object;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LPO1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LPO1;->f:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LPO1;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LPO1;->h:[Ljava/lang/Object;

    const/4 v1, 0x0

    aget-object v1, p1, v1

    aget-object p1, p1, v2

    check-cast p1, Lexpo/modules/securestore/SecureStoreOptions;

    check-cast v1, Ljava/lang/String;

    iput v2, p0, LPO1;->g:I

    iget-object v2, p0, LPO1;->i:LSO1;

    invoke-static {v2, v1, p1, p0}, LSO1;->d(LSO1;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;LP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    move-object p1, v0

    :cond_2
    :goto_0
    return-object p1

    :pswitch_0
    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LPO1;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_4

    if-ne v1, v2, :cond_3

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LPO1;->h:[Ljava/lang/Object;

    const/4 v1, 0x0

    aget-object v1, p1, v1

    aget-object v3, p1, v2

    const/4 v4, 0x2

    aget-object p1, p1, v4

    move-object v7, p1

    check-cast v7, Lexpo/modules/securestore/SecureStoreOptions;

    move-object v5, v3

    check-cast v5, Ljava/lang/String;

    move-object v6, v1

    check-cast v6, Ljava/lang/String;

    if-eqz v5, :cond_6

    iput v2, p0, LPO1;->g:I

    iget-object v4, p0, LPO1;->i:LSO1;

    const/4 v8, 0x0

    move-object v9, p0

    invoke-virtual/range {v4 .. v9}, LSO1;->o(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_2

    :cond_5
    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    :goto_2
    return-object v0

    :cond_6
    new-instance p1, Lexpo/modules/securestore/NullKeyException;

    invoke-direct {p1}, Lexpo/modules/securestore/NullKeyException;-><init>()V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
