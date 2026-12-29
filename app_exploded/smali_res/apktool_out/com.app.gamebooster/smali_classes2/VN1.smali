.class public final LVN1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LlW;

.field public final synthetic i:LlO1;


# direct methods
.method public constructor <init>(LlW;LlO1;LyF;)V
    .locals 0

    iput-object p1, p0, LVN1;->h:LlW;

    iput-object p2, p0, LVN1;->i:LlO1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LVN1;

    iget-object v1, p0, LVN1;->h:LlW;

    iget-object v2, p0, LVN1;->i:LlO1;

    invoke-direct {v0, v1, v2, p2}, LVN1;-><init>(LlW;LlO1;LyF;)V

    iput-object p1, v0, LVN1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LiO1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LVN1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LVN1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LVN1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LVN1;->f:I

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

    iget-object p1, p0, LVN1;->g:Ljava/lang/Object;

    check-cast p1, LiO1;

    new-instance v1, LUN1;

    const/4 v3, 0x0

    iget-object v4, p0, LVN1;->i:LlO1;

    invoke-direct {v1, v3, p1, v4}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput v2, p0, LVN1;->f:I

    iget-object p1, p0, LVN1;->h:LlW;

    invoke-virtual {p1, v1, p0}, LlW;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
