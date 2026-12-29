.class public final Lsa0;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic f:I

.field public g:I

.field public synthetic h:LA90;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LP32;


# direct methods
.method public constructor <init>(LHe0;LyF;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lsa0;->f:I

    .line 2
    check-cast p1, LP32;

    iput-object p1, p0, Lsa0;->j:LP32;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lsa0;->f:I

    .line 3
    check-cast p1, LP32;

    iput-object p1, p0, Lsa0;->j:LP32;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public constructor <init>(LyF;LIe0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lsa0;->f:I

    .line 1
    check-cast p2, LP32;

    iput-object p2, p0, Lsa0;->j:LP32;

    const/4 p2, 0x3

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lsa0;->f:I

    check-cast p1, LA90;

    packed-switch v0, :pswitch_data_0

    check-cast p3, LyF;

    new-instance v0, Lsa0;

    iget-object v1, p0, Lsa0;->j:LP32;

    invoke-direct {v0, v1, p3}, Lsa0;-><init>(Lkotlin/jvm/functions/Function2;LyF;)V

    iput-object p1, v0, Lsa0;->h:LA90;

    iput-object p2, v0, Lsa0;->i:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, Lsa0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p2, [Ljava/lang/Object;

    check-cast p3, LyF;

    new-instance v0, Lsa0;

    iget-object v1, p0, Lsa0;->j:LP32;

    invoke-direct {v0, v1, p3}, Lsa0;-><init>(LHe0;LyF;)V

    iput-object p1, v0, Lsa0;->h:LA90;

    iput-object p2, v0, Lsa0;->i:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, Lsa0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p2, [Ljava/lang/Object;

    check-cast p3, LyF;

    new-instance v0, Lsa0;

    iget-object v1, p0, Lsa0;->j:LP32;

    invoke-direct {v0, p3, v1}, Lsa0;-><init>(LyF;LIe0;)V

    iput-object p1, v0, Lsa0;->h:LA90;

    iput-object p2, v0, Lsa0;->i:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, Lsa0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lsa0;->f:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lsa0;->g:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lsa0;->h:LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, p0, Lsa0;->h:LA90;

    iget-object p1, p0, Lsa0;->i:Ljava/lang/Object;

    iput-object v1, p0, Lsa0;->h:LA90;

    iput v3, p0, Lsa0;->g:I

    iget-object v3, p0, Lsa0;->j:LP32;

    invoke-interface {v3, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    const/4 v3, 0x0

    iput-object v3, p0, Lsa0;->h:LA90;

    iput v2, p0, Lsa0;->g:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    :goto_2
    return-object v0

    :pswitch_0
    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lsa0;->g:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_7

    if-eq v1, v3, :cond_6

    if-ne v1, v2, :cond_5

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    iget-object v1, p0, Lsa0;->h:LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_7
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, p0, Lsa0;->h:LA90;

    iget-object p1, p0, Lsa0;->i:Ljava/lang/Object;

    check-cast p1, [Ljava/lang/Object;

    const/4 v4, 0x0

    aget-object v4, p1, v4

    aget-object p1, p1, v3

    iput-object v1, p0, Lsa0;->h:LA90;

    iput v3, p0, Lsa0;->g:I

    iget-object v3, p0, Lsa0;->j:LP32;

    invoke-interface {v3, v4, p1, p0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    goto :goto_5

    :cond_8
    :goto_3
    const/4 v3, 0x0

    iput-object v3, p0, Lsa0;->h:LA90;

    iput v2, p0, Lsa0;->g:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    goto :goto_5

    :cond_9
    :goto_4
    sget-object v0, LTi2;->a:LTi2;

    :goto_5
    return-object v0

    :pswitch_1
    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lsa0;->g:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_c

    if-eq v1, v3, :cond_b

    if-ne v1, v2, :cond_a

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_7

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    iget-object v1, p0, Lsa0;->h:LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_6

    :cond_c
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, p0, Lsa0;->h:LA90;

    iget-object p1, p0, Lsa0;->i:Ljava/lang/Object;

    check-cast p1, [Ljava/lang/Object;

    const/4 v4, 0x0

    aget-object v4, p1, v4

    aget-object v5, p1, v3

    aget-object p1, p1, v2

    iput-object v1, p0, Lsa0;->h:LA90;

    iput v3, p0, Lsa0;->g:I

    iget-object v3, p0, Lsa0;->j:LP32;

    invoke-interface {v3, v4, v5, p1, p0}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_d

    goto :goto_8

    :cond_d
    :goto_6
    const/4 v3, 0x0

    iput-object v3, p0, Lsa0;->h:LA90;

    iput v2, p0, Lsa0;->g:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_e

    goto :goto_8

    :cond_e
    :goto_7
    sget-object v0, LTi2;->a:LTi2;

    :goto_8
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
