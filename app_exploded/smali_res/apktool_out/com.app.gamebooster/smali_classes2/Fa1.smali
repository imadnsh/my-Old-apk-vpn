.class public final LFa1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lva1;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Llm0;


# direct methods
.method public constructor <init>(Lva1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lva1;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Llm0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LFa1;->g:Lva1;

    iput-object p2, p0, LFa1;->h:Ljava/lang/String;

    iput-object p3, p0, LFa1;->i:Ljava/lang/String;

    iput-object p4, p0, LFa1;->j:Ljava/lang/String;

    iput-object p5, p0, LFa1;->k:Llm0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 7

    new-instance v0, LFa1;

    iget-object v4, p0, LFa1;->j:Ljava/lang/String;

    iget-object v5, p0, LFa1;->k:Llm0;

    iget-object v1, p0, LFa1;->g:Lva1;

    iget-object v2, p0, LFa1;->h:Ljava/lang/String;

    iget-object v3, p0, LFa1;->i:Ljava/lang/String;

    move-object v6, p1

    invoke-direct/range {v0 .. v6}, LFa1;-><init>(Lva1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LFa1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LFa1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LFa1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LFa1;->f:I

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

    iput v2, p0, LFa1;->f:I

    iget-object v1, p0, LFa1;->g:Lva1;

    iget-object v2, p0, LFa1;->h:Ljava/lang/String;

    iget-object v3, p0, LFa1;->i:Ljava/lang/String;

    iget-object v4, p0, LFa1;->j:Ljava/lang/String;

    iget-object v5, p0, LFa1;->k:Llm0;

    move-object v6, p0

    invoke-static/range {v1 .. v6}, Lva1;->a(Lva1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
