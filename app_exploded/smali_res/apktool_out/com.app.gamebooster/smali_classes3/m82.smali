.class public final Lm82;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LNo1;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:J

.field public final synthetic j:Lv92;

.field public final synthetic k:Lq82;

.field public final synthetic l:Lvd1;


# direct methods
.method public constructor <init>(LNo1;Ljava/lang/String;JLv92;Lq82;Lvd1;LyF;)V
    .locals 0

    iput-object p1, p0, Lm82;->g:LNo1;

    iput-object p2, p0, Lm82;->h:Ljava/lang/String;

    iput-wide p3, p0, Lm82;->i:J

    iput-object p5, p0, Lm82;->j:Lv92;

    iput-object p6, p0, Lm82;->k:Lq82;

    iput-object p7, p0, Lm82;->l:Lvd1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 9

    new-instance v0, Lm82;

    iget-object v6, p0, Lm82;->k:Lq82;

    iget-object v7, p0, Lm82;->l:Lvd1;

    iget-object v1, p0, Lm82;->g:LNo1;

    iget-object v2, p0, Lm82;->h:Ljava/lang/String;

    iget-wide v3, p0, Lm82;->i:J

    iget-object v5, p0, Lm82;->j:Lv92;

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, Lm82;-><init>(LNo1;Ljava/lang/String;JLv92;Lq82;Lvd1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lm82;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lm82;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lm82;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lm82;->f:I

    iget-object v7, p0, Lm82;->h:Ljava/lang/String;

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v2, p0, Lm82;->f:I

    iget-object v6, p0, Lm82;->g:LNo1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v1, 0x0

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    iget-wide v3, p0, Lm82;->i:J

    invoke-static {v3, v4}, Lv92;->c(J)Z

    move-result p1

    if-eqz p1, :cond_3

    :goto_0
    move-object p1, v1

    goto :goto_1

    :cond_3
    new-instance v2, LMo1;

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, LMo1;-><init>(JLyF;LNo1;Ljava/lang/CharSequence;)V

    iget-object p1, v6, LNo1;->a:LHG;

    new-instance v3, LKo1;

    invoke-direct {v3, v6, v2, v1}, LKo1;-><init>(LNo1;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-static {p1, v3, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    :goto_1
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    check-cast p1, Lv92;

    sget-object v0, LTi2;->a:LTi2;

    if-eqz p1, :cond_5

    iget-wide v1, p1, Lv92;->a:J

    const/16 p1, 0x20

    shr-long v3, v1, p1

    long-to-int p1, v3

    iget-object v3, p0, Lm82;->l:Lvd1;

    invoke-interface {v3, p1}, Lvd1;->A(I)I

    move-result p1

    const-wide v4, 0xffffffffL

    and-long/2addr v1, v4

    long-to-int v1, v1

    invoke-interface {v3, v1}, Lvd1;->A(I)I

    move-result v1

    invoke-static {p1, v1}, Lbv2;->g(II)J

    move-result-wide v1

    iget-object p1, p0, Lm82;->j:Lv92;

    invoke-static {v1, v2, p1}, Lv92;->a(JLjava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    iget-object p1, p0, Lm82;->k:Lq82;

    invoke-virtual {p1}, Lq82;->n()LB82;

    move-result-object v4

    iget-object v4, v4, LB82;->a:Lwd;

    iget-object v4, v4, Lwd;->b:Ljava/lang/String;

    invoke-static {v4, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    iget-object v4, p1, Lq82;->b:Lvd1;

    if-ne v3, v4, :cond_5

    iget-object v3, p1, Lq82;->c:Lkotlin/jvm/functions/Function1;

    invoke-virtual {p1}, Lq82;->n()LB82;

    move-result-object v4

    iget-object v4, v4, LB82;->a:Lwd;

    invoke-static {v4, v1, v2}, Lq82;->e(Lwd;J)LB82;

    move-result-object v4

    invoke-interface {v3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Lv92;

    invoke-direct {v3, v1, v2}, Lv92;-><init>(J)V

    iput-object v3, p1, Lq82;->w:Lv92;

    :cond_5
    return-object v0
.end method
