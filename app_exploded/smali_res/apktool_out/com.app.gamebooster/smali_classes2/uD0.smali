.class public final LuD0;
.super LIf0;
.source "SourceFile"

# interfaces
.implements La01;


# instance fields
.field public final synthetic b:I

.field public c:I

.field public d:I

.field public e:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LuD0;->b:I

    invoke-direct {p0}, LIf0;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()LD1;
    .locals 1

    iget v0, p0, LuD0;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LuD0;->e()LwD0;

    move-result-object v0

    invoke-virtual {v0}, LwD0;->isInitialized()Z

    return-object v0

    :pswitch_0
    invoke-virtual {p0}, LuD0;->d()LvD0;

    move-result-object v0

    invoke-virtual {v0}, LvD0;->isInitialized()Z

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Lez;LX40;)LIf0;
    .locals 1

    iget p2, p0, LuD0;->b:I

    packed-switch p2, :pswitch_data_0

    const/4 p2, 0x0

    :try_start_0
    sget-object v0, LwD0;->h:LtD0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LwD0;

    invoke-direct {v0, p1}, LwD0;-><init>(Lez;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v0}, LuD0;->g(LwD0;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object v0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast v0, LwD0;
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

    invoke-virtual {p0, p2}, LuD0;->g(LwD0;)V

    :cond_0
    throw p1

    :pswitch_0
    const/4 p2, 0x0

    :try_start_3
    sget-object v0, LvD0;->h:LtD0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LvD0;

    invoke-direct {v0, p1}, LvD0;-><init>(Lez;)V
    :try_end_3
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    invoke-virtual {p0, v0}, LuD0;->f(LvD0;)V

    return-object p0

    :catchall_2
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    :try_start_4
    iget-object v0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast v0, LvD0;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :catchall_3
    move-exception p1

    move-object p2, v0

    :goto_1
    if-eqz p2, :cond_1

    invoke-virtual {p0, p2}, LuD0;->f(LvD0;)V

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

    iget v0, p0, LuD0;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LwD0;

    invoke-virtual {p0, p1}, LuD0;->g(LwD0;)V

    return-object p0

    :pswitch_0
    check-cast p1, LvD0;

    invoke-virtual {p0, p1}, LuD0;->f(LvD0;)V

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LuD0;->b:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LuD0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LuD0;-><init>(I)V

    invoke-virtual {p0}, LuD0;->e()LwD0;

    move-result-object v1

    invoke-virtual {v0, v1}, LuD0;->g(LwD0;)V

    return-object v0

    :pswitch_0
    new-instance v0, LuD0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LuD0;-><init>(I)V

    invoke-virtual {p0}, LuD0;->d()LvD0;

    move-result-object v1

    invoke-virtual {v0, v1}, LuD0;->f(LvD0;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public d()LvD0;
    .locals 4

    new-instance v0, LvD0;

    invoke-direct {v0, p0}, LvD0;-><init>(LuD0;)V

    iget v1, p0, LuD0;->c:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, LuD0;->d:I

    iput v2, v0, LvD0;->c:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget v1, p0, LuD0;->e:I

    iput v1, v0, LvD0;->d:I

    iput v3, v0, LvD0;->b:I

    return-object v0
.end method

.method public e()LwD0;
    .locals 4

    new-instance v0, LwD0;

    invoke-direct {v0, p0}, LwD0;-><init>(LuD0;)V

    iget v1, p0, LuD0;->c:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, LuD0;->d:I

    iput v2, v0, LwD0;->c:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget v1, p0, LuD0;->e:I

    iput v1, v0, LwD0;->d:I

    iput v3, v0, LwD0;->b:I

    return-object v0
.end method

.method public f(LvD0;)V
    .locals 4

    sget-object v0, LvD0;->g:LvD0;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LvD0;->b:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, LvD0;->c:I

    iget v3, p0, LuD0;->c:I

    or-int/2addr v2, v3

    iput v2, p0, LuD0;->c:I

    iput v1, p0, LuD0;->d:I

    :cond_1
    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    iget v0, p1, LvD0;->d:I

    iget v2, p0, LuD0;->c:I

    or-int/2addr v1, v2

    iput v1, p0, LuD0;->c:I

    iput v0, p0, LuD0;->e:I

    :cond_2
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LvD0;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method

.method public g(LwD0;)V
    .locals 4

    sget-object v0, LwD0;->g:LwD0;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LwD0;->b:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, LwD0;->c:I

    iget v3, p0, LuD0;->c:I

    or-int/2addr v2, v3

    iput v2, p0, LuD0;->c:I

    iput v1, p0, LuD0;->d:I

    :cond_1
    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    iget v0, p1, LwD0;->d:I

    iget v2, p0, LuD0;->c:I

    or-int/2addr v1, v2

    iput v1, p0, LuD0;->c:I

    iput v0, p0, LuD0;->e:I

    :cond_2
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LwD0;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
