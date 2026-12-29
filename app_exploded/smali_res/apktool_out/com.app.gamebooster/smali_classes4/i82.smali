.class public final Li82;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lq82;

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(Lq82;ZLyF;)V
    .locals 0

    iput-object p1, p0, Li82;->g:Lq82;

    iput-boolean p2, p0, Li82;->h:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Li82;

    iget-object v0, p0, Li82;->g:Lq82;

    iget-boolean v1, p0, Li82;->h:Z

    invoke-direct {p1, v0, v1, p2}, Li82;-><init>(Lq82;ZLyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Li82;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Li82;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Li82;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Li82;->f:I

    const/4 v2, 0x1

    sget-object v3, LTi2;->a:LTi2;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Li82;->g:Lq82;

    invoke-virtual {p1}, Lq82;->n()LB82;

    move-result-object v1

    iget-wide v4, v1, LB82;->b:J

    invoke-static {v4, v5}, Lv92;->c(J)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p1, Lq82;->f:LPp2;

    instance-of v1, v1, Lim1;

    if-nez v1, :cond_3

    invoke-virtual {p1}, Lq82;->n()LB82;

    move-result-object v1

    invoke-static {v1}, Ls81;->N(LB82;)Lwd;

    move-result-object v1

    iget-boolean v4, p0, Li82;->h:Z

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Lq82;->n()LB82;

    move-result-object v4

    iget-wide v4, v4, LB82;->b:J

    invoke-static {v4, v5}, Lv92;->e(J)I

    move-result v4

    invoke-virtual {p1}, Lq82;->n()LB82;

    move-result-object v5

    iget-object v5, v5, LB82;->a:Lwd;

    invoke-static {v4, v4}, Lbv2;->g(II)J

    move-result-wide v6

    invoke-static {v5, v6, v7}, Lq82;->e(Lwd;J)LB82;

    move-result-object v4

    iget-object v5, p1, Lq82;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v5, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v4, Loj0;->a:Loj0;

    invoke-virtual {p1, v4}, Lq82;->q(Loj0;)V

    goto :goto_0

    :cond_3
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_4

    goto :goto_1

    :cond_4
    iget-object p1, p1, Lq82;->h:Lay;

    if-eqz p1, :cond_5

    invoke-static {v1}, LH02;->W(Lwd;)LYx;

    move-result-object v1

    iput v2, p0, Li82;->f:I

    check-cast p1, Lg8;

    invoke-virtual {p1, v1}, Lg8;->a(LYx;)V

    if-ne v3, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    return-object v3
.end method
