.class public final Li02;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lsc;

.field public final synthetic h:F

.field public final synthetic i:Lid;


# direct methods
.method public constructor <init>(Lsc;FLid;LyF;)V
    .locals 0

    iput-object p1, p0, Li02;->g:Lsc;

    iput p2, p0, Li02;->h:F

    iput-object p3, p0, Li02;->i:Lid;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, Li02;

    iget v0, p0, Li02;->h:F

    iget-object v1, p0, Li02;->i:Lid;

    iget-object v2, p0, Li02;->g:Lsc;

    invoke-direct {p1, v2, v0, v1, p2}, Li02;-><init>(Lsc;FLid;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Li02;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Li02;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Li02;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Li02;->f:I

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

    iget-object p1, p0, Li02;->g:Lsc;

    iget-object p1, p1, Lsc;->c:Ljava/lang/Object;

    check-cast p1, LMb;

    new-instance v1, Ljava/lang/Float;

    iget v3, p0, Li02;->h:F

    invoke-direct {v1, v3}, Ljava/lang/Float;-><init>(F)V

    iput v2, p0, Li02;->f:I

    iget-object v2, p0, Li02;->i:Lid;

    invoke-static {p1, v1, v2, p0}, LMb;->c(LMb;Ljava/lang/Object;Lid;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
