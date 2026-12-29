.class public final LlW;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LYE1;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LYE1;

.field public final synthetic j:LnW;


# direct methods
.method public constructor <init>(LYE1;LnW;LyF;)V
    .locals 0

    iput-object p1, p0, LlW;->i:LYE1;

    iput-object p2, p0, LlW;->j:LnW;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LlW;

    iget-object v1, p0, LlW;->i:LYE1;

    iget-object v2, p0, LlW;->j:LnW;

    invoke-direct {v0, v1, v2, p2}, LlW;-><init>(LYE1;LnW;LyF;)V

    iput-object p1, v0, LlW;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlin/jvm/functions/Function1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LlW;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LlW;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LlW;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LlW;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LlW;->f:LYE1;

    iget-object v3, p0, LlW;->h:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LlW;->h:Ljava/lang/Object;

    check-cast p1, Lkotlin/jvm/functions/Function1;

    move-object v3, p1

    :goto_0
    iget-object v1, p0, LlW;->i:LYE1;

    iget-object p1, v1, LYE1;->a:Ljava/lang/Object;

    instance-of v4, p1, LXV;

    if-nez v4, :cond_6

    instance-of v4, p1, LUV;

    if-nez v4, :cond_6

    instance-of v4, p1, LVV;

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    check-cast p1, LVV;

    goto :goto_1

    :cond_2
    move-object p1, v5

    :goto_1
    if-eqz p1, :cond_3

    invoke-interface {v3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    iget-object p1, p0, LlW;->j:LnW;

    iget-object p1, p1, LnW;->g:Ljr;

    if-eqz p1, :cond_5

    iput-object v3, p0, LlW;->h:Ljava/lang/Object;

    iput-object v1, p0, LlW;->f:LYE1;

    iput v2, p0, LlW;->g:I

    invoke-virtual {p1, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    move-object v5, p1

    check-cast v5, LYV;

    :cond_5
    iput-object v5, v1, LYE1;->a:Ljava/lang/Object;

    goto :goto_0

    :cond_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
