.class public final LLt1;
.super LIf0;
.source "SourceFile"

# interfaces
.implements La01;


# instance fields
.field public final synthetic b:I

.field public c:I

.field public d:I

.field public e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LLt1;->b:I

    invoke-direct {p0}, LIf0;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()LD1;
    .locals 2

    iget v0, p0, LLt1;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LLt1;->e()LVt1;

    move-result-object v0

    invoke-virtual {v0}, LVt1;->isInitialized()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;

    invoke-direct {v0}, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;-><init>()V

    throw v0

    :pswitch_0
    invoke-virtual {p0}, LLt1;->d()LPt1;

    move-result-object v0

    invoke-virtual {v0}, LPt1;->isInitialized()Z

    move-result v1

    if-eqz v1, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;

    invoke-direct {v0}, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;-><init>()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Lez;LX40;)LIf0;
    .locals 2

    iget v0, p0, LLt1;->b:I

    packed-switch v0, :pswitch_data_0

    const/4 p2, 0x0

    :try_start_0
    sget-object v0, LVt1;->h:LtD0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LVt1;

    invoke-direct {v0, p1}, LVt1;-><init>(Lez;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v0}, LLt1;->g(LVt1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object v0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast v0, LVt1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p1

    move-object p2, v0

    :goto_0
    if-eqz p2, :cond_0

    invoke-virtual {p0, p2}, LLt1;->g(LVt1;)V

    :cond_0
    throw p1

    :pswitch_0
    const/4 v0, 0x0

    :try_start_3
    sget-object v1, LPt1;->h:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LPt1;

    invoke-direct {v1, p1, p2}, LPt1;-><init>(Lez;LX40;)V
    :try_end_3
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    invoke-virtual {p0, v1}, LLt1;->f(LPt1;)V

    return-object p0

    :catchall_2
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    :try_start_4
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, LPt1;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :catchall_3
    move-exception p1

    move-object v0, p2

    :goto_1
    if-eqz v0, :cond_1

    invoke-virtual {p0, v0}, LLt1;->f(LPt1;)V

    :cond_1
    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 1

    iget v0, p0, LLt1;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LVt1;

    invoke-virtual {p0, p1}, LLt1;->g(LVt1;)V

    return-object p0

    :pswitch_0
    check-cast p1, LPt1;

    invoke-virtual {p0, p1}, LLt1;->f(LPt1;)V

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LLt1;->b:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LLt1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LLt1;-><init>(I)V

    sget-object v1, Lvs;->a:LOP0;

    iput-object v1, v0, LLt1;->e:Ljava/lang/Object;

    invoke-virtual {p0}, LLt1;->e()LVt1;

    move-result-object v1

    invoke-virtual {v0, v1}, LLt1;->g(LVt1;)V

    return-object v0

    :pswitch_0
    new-instance v0, LLt1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LLt1;-><init>(I)V

    sget-object v1, LOt1;->p:LOt1;

    iput-object v1, v0, LLt1;->e:Ljava/lang/Object;

    invoke-virtual {p0}, LLt1;->d()LPt1;

    move-result-object v1

    invoke-virtual {v0, v1}, LLt1;->f(LPt1;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public d()LPt1;
    .locals 4

    new-instance v0, LPt1;

    invoke-direct {v0, p0}, LPt1;-><init>(LLt1;)V

    iget v1, p0, LLt1;->c:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, LLt1;->d:I

    iput v2, v0, LPt1;->c:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget-object v1, p0, LLt1;->e:Ljava/lang/Object;

    check-cast v1, LOt1;

    iput-object v1, v0, LPt1;->d:LOt1;

    iput v3, v0, LPt1;->b:I

    return-object v0
.end method

.method public e()LVt1;
    .locals 4

    new-instance v0, LVt1;

    invoke-direct {v0, p0}, LVt1;-><init>(LLt1;)V

    iget v1, p0, LLt1;->c:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, LLt1;->d:I

    iput v2, v0, LVt1;->c:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget-object v1, p0, LLt1;->e:Ljava/lang/Object;

    check-cast v1, LOP0;

    iput-object v1, v0, LVt1;->d:LOP0;

    iput v3, v0, LVt1;->b:I

    return-object v0
.end method

.method public f(LPt1;)V
    .locals 4

    sget-object v0, LPt1;->g:LPt1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LPt1;->b:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, LPt1;->c:I

    iget v3, p0, LLt1;->c:I

    or-int/2addr v2, v3

    iput v2, p0, LLt1;->c:I

    iput v1, p0, LLt1;->d:I

    :cond_1
    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_3

    iget-object v0, p1, LPt1;->d:LOt1;

    iget v2, p0, LLt1;->c:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_2

    iget-object v2, p0, LLt1;->e:Ljava/lang/Object;

    check-cast v2, LOt1;

    sget-object v3, LOt1;->p:LOt1;

    if-eq v2, v3, :cond_2

    invoke-static {v2}, LOt1;->h(LOt1;)LMt1;

    move-result-object v2

    invoke-virtual {v2, v0}, LMt1;->f(LOt1;)V

    invoke-virtual {v2}, LMt1;->d()LOt1;

    move-result-object v0

    iput-object v0, p0, LLt1;->e:Ljava/lang/Object;

    goto :goto_0

    :cond_2
    iput-object v0, p0, LLt1;->e:Ljava/lang/Object;

    :goto_0
    iget v0, p0, LLt1;->c:I

    or-int/2addr v0, v1

    iput v0, p0, LLt1;->c:I

    :cond_3
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LPt1;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method

.method public g(LVt1;)V
    .locals 4

    sget-object v0, LVt1;->g:LVt1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LVt1;->b:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, LVt1;->c:I

    iget v3, p0, LLt1;->c:I

    or-int/2addr v2, v3

    iput v2, p0, LLt1;->c:I

    iput v1, p0, LLt1;->d:I

    :cond_1
    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    iget-object v0, p1, LVt1;->d:LOP0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, p0, LLt1;->c:I

    or-int/2addr v1, v2

    iput v1, p0, LLt1;->c:I

    iput-object v0, p0, LLt1;->e:Ljava/lang/Object;

    :cond_2
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LVt1;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
