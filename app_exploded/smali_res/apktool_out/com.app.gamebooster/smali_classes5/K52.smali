.class public final LK52;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LzZ1;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LSG;

.field public final synthetic j:LP32;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:LDr1;


# direct methods
.method public constructor <init>(LSG;LHe0;Lkotlin/jvm/functions/Function1;LDr1;LyF;)V
    .locals 0

    iput-object p1, p0, LK52;->i:LSG;

    check-cast p2, LP32;

    iput-object p2, p0, LK52;->j:LP32;

    iput-object p3, p0, LK52;->k:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, LK52;->l:LDr1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LK52;

    iget-object v3, p0, LK52;->k:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, LK52;->l:LDr1;

    iget-object v1, p0, LK52;->i:LSG;

    iget-object v2, p0, LK52;->j:LP32;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LK52;-><init>(LSG;LHe0;Lkotlin/jvm/functions/Function1;LDr1;LyF;)V

    iput-object p1, v0, LK52;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LK52;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LK52;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LK52;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LK52;->g:I

    iget-object v2, p0, LK52;->i:LSG;

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, LK52;->l:LDr1;

    const/4 v6, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LK52;->h:Ljava/lang/Object;

    check-cast v0, LZA0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LK52;->f:LzZ1;

    iget-object v4, p0, LK52;->h:Ljava/lang/Object;

    check-cast v4, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LK52;->h:Ljava/lang/Object;

    check-cast p1, Lql;

    sget-object v1, Lc62;->a:LuW;

    sget-object v1, LVG;->d:LVG;

    new-instance v7, LJ52;

    invoke-direct {v7, v5, v6}, LJ52;-><init>(LDr1;LyF;)V

    invoke-static {v2, v6, v1, v7, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v1

    iput-object p1, p0, LK52;->h:Ljava/lang/Object;

    iput-object v1, p0, LK52;->f:LzZ1;

    iput v4, p0, LK52;->g:I

    const/4 v4, 0x3

    invoke-static {p1, p0, v4}, Lc62;->c(Lql;LhI1;I)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object v9, v4

    move-object v4, p1

    move-object p1, v9

    :goto_0
    check-cast p1, LUp1;

    invoke-virtual {p1}, LUp1;->a()V

    sget-object v7, Lc62;->a:LuW;

    iget-object v8, p0, LK52;->j:LP32;

    if-eq v8, v7, :cond_4

    new-instance v7, LG52;

    invoke-direct {v7, v8, v5, p1, v6}, LG52;-><init>(LHe0;LDr1;LUp1;LyF;)V

    invoke-static {v2, v1, v7}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    :cond_4
    iput-object v1, p0, LK52;->h:Ljava/lang/Object;

    iput-object v6, p0, LK52;->f:LzZ1;

    iput v3, p0, LK52;->g:I

    sget-object p1, LNp1;->b:LNp1;

    invoke-static {v4, p1, p0}, Lc62;->h(Lql;LNp1;Lkm;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    :goto_1
    return-object v0

    :cond_5
    move-object v0, v1

    :goto_2
    check-cast p1, LUp1;

    if-nez p1, :cond_6

    new-instance p1, LH52;

    invoke-direct {p1, v5, v6}, LH52;-><init>(LDr1;LyF;)V

    invoke-static {v2, v0, p1}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    goto :goto_3

    :cond_6
    invoke-virtual {p1}, LUp1;->a()V

    new-instance v1, LI52;

    invoke-direct {v1, v5, v6}, LI52;-><init>(LDr1;LyF;)V

    invoke-static {v2, v0, v1}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    iget-wide v0, p1, LUp1;->c:J

    new-instance p1, Lsd1;

    invoke-direct {p1, v0, v1}, Lsd1;-><init>(J)V

    iget-object v0, p0, LK52;->k:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
