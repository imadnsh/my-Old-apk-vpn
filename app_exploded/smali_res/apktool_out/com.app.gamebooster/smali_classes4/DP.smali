.class public final LDP;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LFP;

.field public final synthetic h:LZ31;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(LFP;LZ31;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, LDP;->g:LFP;

    iput-object p2, p0, LDP;->h:LZ31;

    iput-object p3, p0, LDP;->i:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LDP;

    iget-object v0, p0, LDP;->h:LZ31;

    iget-object v1, p0, LDP;->i:Lkotlin/jvm/functions/Function2;

    iget-object v2, p0, LDP;->g:LFP;

    invoke-direct {p1, v2, v0, v1, p2}, LDP;-><init>(LFP;LZ31;Lkotlin/jvm/functions/Function2;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LDP;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LDP;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LDP;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LDP;->f:I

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

    iget-object p1, p0, LDP;->g:LFP;

    iget-object v5, p1, LFP;->c:Lg41;

    iget-object v7, p1, LFP;->b:LEP;

    new-instance v6, LCP;

    iget-object v1, p0, LDP;->i:Lkotlin/jvm/functions/Function2;

    const/4 v3, 0x0

    invoke-direct {v6, p1, v1, v3}, LCP;-><init>(LFP;Lkotlin/jvm/functions/Function2;LyF;)V

    iput v2, p0, LDP;->f:I

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Lf41;

    const/4 v8, 0x0

    iget-object v4, p0, LDP;->h:LZ31;

    invoke-direct/range {v3 .. v8}, Lf41;-><init>(LZ31;Lg41;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;LyF;)V

    invoke-static {v3, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
