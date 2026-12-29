.class public final LFy;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LLy;

.field public final synthetic h:J


# direct methods
.method public constructor <init>(LLy;JLyF;)V
    .locals 0

    iput-object p1, p0, LFy;->g:LLy;

    iput-wide p2, p0, LFy;->h:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LFy;

    iget-object v0, p0, LFy;->g:LLy;

    iget-wide v1, p0, LFy;->h:J

    invoke-direct {p1, v0, v1, v2, p2}, LFy;-><init>(LLy;JLyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LFy;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LFy;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LFy;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LFy;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LFy;->g:LLy;

    iget v1, p1, LLy;->f:F

    iget-wide v4, p0, LFy;->h:J

    invoke-static {v4, v5}, Lsd1;->d(J)F

    move-result v6

    add-float/2addr v6, v1

    iput v6, p1, LLy;->f:F

    iget v1, p1, LLy;->g:F

    invoke-static {v4, v5}, Lsd1;->e(J)F

    move-result v4

    add-float/2addr v4, v1

    iput v4, p1, LLy;->g:F

    iget-object v1, p1, LLy;->c:LF7;

    iget-wide v5, p1, LLy;->h:J

    const-wide v7, 0xffffffffL

    and-long/2addr v7, v5

    long-to-int v7, v7

    int-to-float v7, v7

    sub-float/2addr v4, v7

    iget p1, p1, LLy;->f:F

    const/16 v7, 0x20

    shr-long/2addr v5, v7

    long-to-int v5, v5

    int-to-float v5, v5

    sub-float/2addr p1, v5

    sget v5, Lvb2;->a:F

    float-to-double v4, v4

    float-to-double v6, p1

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v4

    double-to-float p1, v4

    const v4, 0x3fc90fdb

    sub-float/2addr p1, v4

    const/4 v4, 0x0

    cmpg-float v4, p1, v4

    if-gez v4, :cond_2

    const v4, 0x40c90fdb

    add-float/2addr p1, v4

    :cond_2
    iput v3, p0, LFy;->f:I

    iget-object v3, v1, LF7;->e:Lg41;

    sget-object v4, LZ31;->b:LZ31;

    new-instance v5, LE7;

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct {v5, v1, p1, v6, v7}, LE7;-><init>(LF7;FZLyF;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ld41;

    invoke-direct {p1, v4, v3, v5, v7}, Ld41;-><init>(LZ31;Lg41;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {p1, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_0

    :cond_3
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    return-object v2
.end method
