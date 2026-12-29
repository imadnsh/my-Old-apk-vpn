.class public final LfL;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LxM0;

.field public final synthetic h:I


# direct methods
.method public constructor <init>(LxM0;ILyF;)V
    .locals 0

    iput-object p1, p0, LfL;->g:LxM0;

    iput p2, p0, LfL;->h:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LfL;

    iget-object v0, p0, LfL;->g:LxM0;

    iget v1, p0, LfL;->h:I

    invoke-direct {p1, v0, v1, p2}, LfL;-><init>(LxM0;ILyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LfL;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LfL;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LfL;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LfL;->f:I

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

    iget-object p1, p0, LfL;->g:LxM0;

    iget-object v1, p1, LxM0;->i:LFP;

    invoke-virtual {v1}, LFP;->a()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p1, LxM0;->e:LzK0;

    iget-object v1, v1, LzK0;->b:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    iget v3, p0, LfL;->h:I

    if-eq v1, v3, :cond_2

    iput v2, p0, LfL;->f:I

    invoke-static {p1, v3, p0}, LxM0;->j(LxM0;ILP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
