.class public final LJy;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LLy;


# direct methods
.method public constructor <init>(LLy;LyF;)V
    .locals 0

    iput-object p1, p0, LJy;->h:LLy;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LJy;

    iget-object v1, p0, LJy;->h:LLy;

    invoke-direct {v0, v1, p2}, LJy;-><init>(LLy;LyF;)V

    iput-object p1, v0, LJy;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LYp1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LJy;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LJy;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LJy;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LJy;->f:I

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

    iget-object p1, p0, LJy;->g:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LYp1;

    new-instance v5, LHy;

    const/4 p1, 0x0

    const/4 v1, 0x0

    iget-object v4, p0, LJy;->h:LLy;

    invoke-direct {v5, v4, p1, v1}, LHy;-><init>(Ljava/lang/Object;LyF;I)V

    new-instance v6, Lt7;

    const/16 p1, 0xb

    invoke-direct {v6, v4, p1}, Lt7;-><init>(Ljava/lang/Object;I)V

    iput v2, p0, LJy;->f:I

    const/4 v4, 0x0

    const/4 v8, 0x3

    move-object v7, p0

    invoke-static/range {v3 .. v8}, Lc62;->d(LYp1;Lkotlin/jvm/functions/Function1;LHe0;Lkotlin/jvm/functions/Function1;LyF;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
