.class public final LZV1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LbW1;

.field public final synthetic h:LwW;


# direct methods
.method public constructor <init>(LbW1;LwW;LyF;)V
    .locals 1

    sget-object v0, LZ31;->a:LZ31;

    iput-object p1, p0, LZV1;->g:LbW1;

    iput-object p2, p0, LZV1;->h:LwW;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LZV1;

    sget-object v0, LZ31;->a:LZ31;

    iget-object v0, p0, LZV1;->h:LwW;

    iget-object v1, p0, LZV1;->g:LbW1;

    invoke-direct {p1, v1, v0, p2}, LZV1;-><init>(LbW1;LwW;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LZV1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LZV1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LZV1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LZV1;->f:I

    iget-object v2, p0, LZV1;->g:LbW1;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v2, LbW1;->j:LOl1;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v6, v2, LbW1;->o:Lg41;

    iget-object v8, v2, LbW1;->n:LaW1;

    sget-object v5, LZ31;->b:LZ31;

    iput v3, p0, LZV1;->f:I

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Lf41;

    const/4 v9, 0x0

    iget-object v7, p0, LZV1;->h:LwW;

    invoke-direct/range {v4 .. v9}, Lf41;-><init>(LZ31;Lg41;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;LyF;)V

    invoke-static {v4, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object p1, v2, LbW1;->j:LOl1;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
