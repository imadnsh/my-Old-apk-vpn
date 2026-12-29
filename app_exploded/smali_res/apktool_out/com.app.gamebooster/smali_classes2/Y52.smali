.class public final LY52;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LZA0;

.field public final synthetic i:LP32;


# direct methods
.method public constructor <init>(LZA0;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, LY52;->h:LZA0;

    check-cast p2, LP32;

    iput-object p2, p0, LY52;->i:LP32;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LY52;

    iget-object v1, p0, LY52;->h:LZA0;

    iget-object v2, p0, LY52;->i:LP32;

    invoke-direct {v0, v1, v2, p2}, LY52;-><init>(LZA0;Lkotlin/jvm/functions/Function2;LyF;)V

    iput-object p1, v0, LY52;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LY52;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LY52;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LY52;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LY52;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LY52;->g:Ljava/lang/Object;

    check-cast v1, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LY52;->g:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LSG;

    iput-object v1, p0, LY52;->g:Ljava/lang/Object;

    iput v3, p0, LY52;->f:I

    iget-object p1, p0, LY52;->h:LZA0;

    invoke-interface {p1, p0}, LZA0;->C(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    const/4 p1, 0x0

    iput-object p1, p0, LY52;->g:Ljava/lang/Object;

    iput v2, p0, LY52;->f:I

    iget-object p1, p0, LY52;->i:LP32;

    invoke-interface {p1, v1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
