.class public final LxN1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:F

.field public final synthetic i:Lid;

.field public final synthetic j:LVE1;


# direct methods
.method public constructor <init>(FLid;LVE1;LyF;)V
    .locals 0

    iput p1, p0, LxN1;->h:F

    iput-object p2, p0, LxN1;->i:Lid;

    iput-object p3, p0, LxN1;->j:LVE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LxN1;

    iget-object v1, p0, LxN1;->i:Lid;

    iget-object v2, p0, LxN1;->j:LVE1;

    iget v3, p0, LxN1;->h:F

    invoke-direct {v0, v3, v1, v2, p2}, LxN1;-><init>(FLid;LVE1;LyF;)V

    iput-object p1, v0, LxN1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LFN1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LxN1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LxN1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LxN1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LxN1;->f:I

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

    iget-object p1, p0, LxN1;->g:Ljava/lang/Object;

    check-cast p1, LFN1;

    new-instance v1, Lhq;

    const/16 v3, 0xd

    iget-object v4, p0, LxN1;->j:LVE1;

    invoke-direct {v1, v3, v4, p1}, Lhq;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput v2, p0, LxN1;->f:I

    iget p1, p0, LxN1;->h:F

    iget-object v2, p0, LxN1;->i:Lid;

    const/4 v3, 0x4

    invoke-static {p1, v2, v1, p0, v3}, LeM;->g(FLid;Lkotlin/jvm/functions/Function2;LP32;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
