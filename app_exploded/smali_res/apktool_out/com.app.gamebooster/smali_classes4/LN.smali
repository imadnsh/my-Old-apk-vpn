.class public final LLN;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LMN;


# direct methods
.method public constructor <init>(LMN;LyF;)V
    .locals 0

    iput-object p1, p0, LLN;->g:LMN;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LLN;

    iget-object v0, p0, LLN;->g:LMN;

    invoke-direct {p1, v0, p2}, LLN;-><init>(LMN;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LLN;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LLN;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LLN;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LLN;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v4, LWE1;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    new-instance v5, LWE1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    new-instance v6, LWE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    iget-object v7, p0, LLN;->g:LMN;

    iget-object p1, v7, LMN;->a:LSx0;

    check-cast p1, Lt31;

    iget-object p1, p1, Lt31;->a:LpT1;

    new-instance v3, LAv;

    const/4 v8, 0x4

    invoke-direct/range {v3 .. v8}, LAv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, LLN;->f:I

    invoke-virtual {p1, v3, p0}, LpT1;->collect(LA90;LyF;)Ljava/lang/Object;

    return-object v0
.end method
