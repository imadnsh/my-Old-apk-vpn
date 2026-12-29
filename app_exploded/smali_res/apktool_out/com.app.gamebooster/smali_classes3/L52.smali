.class public final LL52;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LYp1;

.field public final synthetic i:LP32;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:LDr1;


# direct methods
.method public constructor <init>(LYp1;LHe0;Lkotlin/jvm/functions/Function1;LDr1;LyF;)V
    .locals 0

    iput-object p1, p0, LL52;->h:LYp1;

    check-cast p2, LP32;

    iput-object p2, p0, LL52;->i:LP32;

    iput-object p3, p0, LL52;->j:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, LL52;->k:LDr1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LL52;

    iget-object v3, p0, LL52;->j:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, LL52;->k:LDr1;

    iget-object v1, p0, LL52;->h:LYp1;

    iget-object v2, p0, LL52;->i:LP32;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LL52;-><init>(LYp1;LHe0;Lkotlin/jvm/functions/Function1;LDr1;LyF;)V

    iput-object p1, v0, LL52;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LL52;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LL52;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LL52;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LL52;->f:I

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

    iget-object p1, p0, LL52;->g:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LSG;

    new-instance v3, LK52;

    iget-object v7, p0, LL52;->k:LDr1;

    const/4 v8, 0x0

    iget-object v5, p0, LL52;->i:LP32;

    iget-object v6, p0, LL52;->j:Lkotlin/jvm/functions/Function1;

    invoke-direct/range {v3 .. v8}, LK52;-><init>(LSG;LHe0;Lkotlin/jvm/functions/Function1;LDr1;LyF;)V

    iput v2, p0, LL52;->f:I

    iget-object p1, p0, LL52;->h:LYp1;

    invoke-static {p1, v3, p0}, LU51;->n(LYp1;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
