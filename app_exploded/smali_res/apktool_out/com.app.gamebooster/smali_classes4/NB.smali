.class public final LNB;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Z

.field public g:I

.field public synthetic h:F

.field public final synthetic i:LOB;


# direct methods
.method public constructor <init>(LOB;LyF;)V
    .locals 0

    iput-object p1, p0, LNB;->i:LOB;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LNB;

    iget-object v1, p0, LNB;->i:LOB;

    invoke-direct {v0, v1, p2}, LNB;-><init>(LOB;LyF;)V

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iput p1, v0, LNB;->h:F

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    check-cast p2, LyF;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, LNB;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LNB;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LNB;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LNB;->g:I

    const/4 v2, 0x1

    const-wide v3, 0xffffffffL

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-boolean v0, p0, LNB;->f:Z

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget p1, p0, LNB;->h:F

    iget-object v1, p0, LNB;->i:LOB;

    iget-object v5, v1, LOB;->a:LQP1;

    iget-object v5, v5, LQP1;->d:LKP1;

    sget-object v6, LJP1;->e:LXP1;

    iget-object v5, v5, LKP1;->a:LO31;

    invoke-virtual {v5, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_2

    const/4 v5, 0x0

    :cond_2
    check-cast v5, Lkotlin/jvm/functions/Function2;

    if-eqz v5, :cond_6

    iget-object v1, v1, LOB;->a:LQP1;

    iget-object v1, v1, LQP1;->d:LKP1;

    sget-object v6, LUP1;->v:LXP1;

    invoke-virtual {v1, v6}, LKP1;->d(LXP1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LqN1;

    iget-boolean v1, v1, LqN1;->c:Z

    if-eqz v1, :cond_3

    neg-float p1, p1

    :cond_3
    const/4 v6, 0x0

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    int-to-long v6, v6

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v8, p1

    const/16 p1, 0x20

    shl-long/2addr v6, p1

    and-long/2addr v8, v3

    or-long/2addr v6, v8

    new-instance p1, Lsd1;

    invoke-direct {p1, v6, v7}, Lsd1;-><init>(J)V

    iput-boolean v1, p0, LNB;->f:Z

    iput v2, p0, LNB;->g:I

    invoke-interface {v5, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    move v0, v1

    :goto_0
    check-cast p1, Lsd1;

    iget-wide v1, p1, Lsd1;->a:J

    if-eqz v0, :cond_5

    and-long v0, v1, v3

    long-to-int p1, v0

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    neg-float p1, p1

    goto :goto_1

    :cond_5
    and-long v0, v1, v3

    long-to-int p1, v0

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    :goto_1
    new-instance v0, Ljava/lang/Float;

    invoke-direct {v0, p1}, Ljava/lang/Float;-><init>(F)V

    return-object v0

    :cond_6
    const-string p1, "Required value was null."

    invoke-static {p1}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p1

    throw p1
.end method
