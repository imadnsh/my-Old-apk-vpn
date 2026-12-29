.class public final LjL;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LxM0;

.field public final synthetic h:I

.field public final synthetic i:LBx0;

.field public final synthetic j:Ljt;


# direct methods
.method public constructor <init>(LxM0;ILBx0;Ljt;LyF;)V
    .locals 0

    iput-object p1, p0, LjL;->g:LxM0;

    iput p2, p0, LjL;->h:I

    iput-object p3, p0, LjL;->i:LBx0;

    iput-object p4, p0, LjL;->j:Ljt;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LjL;

    iget-object v3, p0, LjL;->i:LBx0;

    iget-object v4, p0, LjL;->j:Ljt;

    iget-object v1, p0, LjL;->g:LxM0;

    iget v2, p0, LjL;->h:I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LjL;-><init>(LxM0;ILBx0;Ljt;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LjL;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LjL;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LjL;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LjL;->f:I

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

    iget-object p1, p0, LjL;->i:LBx0;

    iget p1, p1, Lzx0;->a:I

    iget v1, p0, LjL;->h:I

    sub-int/2addr v1, p1

    mul-int/lit8 v1, v1, 0xc

    iget-object p1, p0, LjL;->j:Ljt;

    iget p1, p1, Ljt;->b:I

    add-int/2addr v1, p1

    sub-int/2addr v1, v2

    iput v2, p0, LjL;->f:I

    iget-object p1, p0, LjL;->g:LxM0;

    invoke-static {p1, v1, p0}, LxM0;->j(LxM0;ILP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
