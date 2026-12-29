.class public final LC7;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LF7;

.field public final synthetic h:F


# direct methods
.method public constructor <init>(LF7;FLyF;)V
    .locals 0

    iput-object p1, p0, LC7;->g:LF7;

    iput p2, p0, LC7;->h:F

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LC7;

    iget-object v1, p0, LC7;->g:LF7;

    iget v2, p0, LC7;->h:F

    invoke-direct {v0, v1, v2, p1}, LC7;-><init>(LF7;FLyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LC7;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LC7;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LC7;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LC7;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LC7;->g:LF7;

    iget-object p1, p1, LF7;->d:LMb;

    new-instance v1, Ljava/lang/Float;

    iget v3, p0, LC7;->h:F

    invoke-direct {v1, v3}, Ljava/lang/Float;-><init>(F)V

    const/high16 v3, 0x442f0000    # 700.0f

    const/4 v4, 0x4

    const/4 v5, 0x0

    invoke-static {v3, v4, v5}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v3

    iput v2, p0, LC7;->f:I

    invoke-static {p1, v1, v3, p0}, LMb;->c(LMb;Ljava/lang/Object;Lid;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method
