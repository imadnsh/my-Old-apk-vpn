.class public final LLc;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lde2;

.field public final synthetic i:LV31;


# direct methods
.method public constructor <init>(Lde2;LV31;LyF;)V
    .locals 0

    iput-object p1, p0, LLc;->h:Lde2;

    iput-object p2, p0, LLc;->i:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LLc;

    iget-object v1, p0, LLc;->h:Lde2;

    iget-object v2, p0, LLc;->i:LV31;

    invoke-direct {v0, v1, v2, p2}, LLc;-><init>(Lde2;LV31;LyF;)V

    iput-object p1, v0, LLc;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lts1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LLc;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LLc;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LLc;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LLc;->f:I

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

    iget-object p1, p0, LLc;->g:Ljava/lang/Object;

    check-cast p1, Lts1;

    new-instance v1, Lma;

    const/4 v3, 0x2

    iget-object v4, p0, LLc;->h:Lde2;

    invoke-direct {v1, v4, v3}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-static {v1}, Lje0;->T(Lte0;)LfK;

    move-result-object v1

    new-instance v3, LKc;

    iget-object v5, p0, LLc;->i:LV31;

    const/4 v6, 0x0

    invoke-direct {v3, p1, v4, v5, v6}, LKc;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, LLc;->f:I

    invoke-virtual {v1, v3, p0}, LfK;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
