.class public final Lf82;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lq82;


# direct methods
.method public constructor <init>(Lq82;LyF;)V
    .locals 0

    iput-object p1, p0, Lf82;->g:Lq82;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lf82;

    iget-object v1, p0, Lf82;->g:Lq82;

    invoke-direct {v0, v1, p2}, Lf82;-><init>(Lq82;LyF;)V

    check-cast p1, Lsd1;

    iget-wide p1, p1, Lsd1;->a:J

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lsd1;

    iget-wide v0, p1, Lsd1;->a:J

    check-cast p2, LyF;

    new-instance p1, Lf82;

    iget-object v0, p0, Lf82;->g:Lq82;

    invoke-direct {p1, v0, p2}, Lf82;-><init>(Lq82;LyF;)V

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lf82;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lf82;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, Lf82;->g:Lq82;

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v4, p0, Lf82;->f:I

    invoke-virtual {v5, p0}, Lq82;->s(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_4

    :cond_3
    :goto_0
    invoke-static {v5}, Lq82;->a(Lq82;)Lkotlin/Pair;

    move-result-object p1

    if-eqz p1, :cond_7

    iget-object v1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    move-object v11, v1

    check-cast v11, Ljava/lang/String;

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Lv92;

    iget-wide v7, p1, Lv92;->a:J

    iget-object v10, v5, Lq82;->j:LNo1;

    if-eqz v10, :cond_7

    iput v3, p0, Lf82;->f:I

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_4

    goto :goto_1

    :cond_4
    invoke-static {v7, v8}, Lv92;->c(J)Z

    move-result p1

    if-eqz p1, :cond_5

    :goto_1
    move-object p1, v2

    goto :goto_2

    :cond_5
    new-instance v6, LHo1;

    const/4 v9, 0x0

    invoke-direct/range {v6 .. v11}, LHo1;-><init>(JLyF;LNo1;Ljava/lang/CharSequence;)V

    iget-object p1, v10, LNo1;->a:LHG;

    new-instance v1, LKo1;

    const/4 v3, 0x0

    invoke-direct {v1, v10, v6, v3}, LKo1;-><init>(LNo1;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-static {p1, v1, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    :goto_2
    if-ne p1, v0, :cond_6

    goto :goto_3

    :cond_6
    move-object p1, v2

    :goto_3
    if-ne p1, v0, :cond_7

    :goto_4
    return-object v0

    :cond_7
    return-object v2
.end method
