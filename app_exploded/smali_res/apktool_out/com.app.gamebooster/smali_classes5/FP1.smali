.class public final LFP1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ld02;

.field public final synthetic i:LMb;


# direct methods
.method public constructor <init>(Ld02;LMb;LyF;)V
    .locals 0

    iput-object p1, p0, LFP1;->h:Ld02;

    iput-object p2, p0, LFP1;->i:LMb;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LFP1;

    iget-object v1, p0, LFP1;->h:Ld02;

    iget-object v2, p0, LFP1;->i:LMb;

    invoke-direct {v0, v1, v2, p2}, LFP1;-><init>(Ld02;LMb;LyF;)V

    iput-object p1, v0, LFP1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LFP1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LFP1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LFP1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LFP1;->f:I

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

    iget-object p1, p0, LFP1;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    new-instance v1, LDP1;

    const/4 v3, 0x1

    iget-object v4, p0, LFP1;->h:Ld02;

    invoke-direct {v1, v4, v3}, LDP1;-><init>(Ld02;I)V

    invoke-static {v1}, Lje0;->T(Lte0;)LfK;

    move-result-object v1

    new-instance v3, LQ90;

    iget-object v4, p0, LFP1;->i:LMb;

    const/16 v5, 0x9

    invoke-direct {v3, v5, v4, p1}, LQ90;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput v2, p0, LFP1;->f:I

    invoke-virtual {v1, v3, p0}, LfK;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
