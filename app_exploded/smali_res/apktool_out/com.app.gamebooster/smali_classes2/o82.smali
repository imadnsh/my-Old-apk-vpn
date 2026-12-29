.class public final Lo82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB72;


# instance fields
.field public a:Z

.field public b:Lv92;

.field public c:LqP1;

.field public final synthetic d:Lq82;


# direct methods
.method public constructor <init>(Lq82;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo82;->d:Lq82;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lo82;->a:Z

    sget-object p1, LZ81;->k:LqP1;

    iput-object p1, p0, Lo82;->c:LqP1;

    return-void
.end method


# virtual methods
.method public final a(JLqP1;)V
    .locals 8

    iget-object v0, p0, Lo82;->d:Lq82;

    iget-object v1, v0, Lq82;->r:LOl1;

    invoke-virtual {v0}, Lq82;->k()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lij0;

    if-eqz v2, :cond_0

    goto/16 :goto_1

    :cond_0
    sget-object v2, Lij0;->c:Lij0;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v1, -0x1

    iput v1, v0, Lq82;->t:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Lo82;->a:Z

    iput-object p3, p0, Lo82;->c:LqP1;

    invoke-virtual {v0}, Lq82;->o()V

    iget-object p3, v0, Lq82;->d:LeN0;

    const/4 v2, 0x0

    if-eqz p3, :cond_2

    invoke-virtual {p3}, LeN0;->d()Lf92;

    move-result-object p3

    if-eqz p3, :cond_2

    invoke-virtual {p3, p1, p2}, Lf92;->c(J)Z

    move-result p3

    if-ne p3, v1, :cond_2

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object p3

    iget-object p3, p3, LB82;->a:Lwd;

    iget-object p3, p3, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p3

    if-nez p3, :cond_1

    goto/16 :goto_1

    :cond_1
    invoke-virtual {v0, v2}, Lq82;->h(Z)V

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object p3

    sget-wide v1, Lv92;->b:J

    const/4 v3, 0x5

    const/4 v4, 0x0

    invoke-static {p3, v4, v1, v2, v3}, LB82;->a(LB82;Lwd;JI)LB82;

    move-result-object v1

    iget-object v6, p0, Lo82;->c:LqP1;

    const/4 v7, 0x1

    const/4 v4, 0x1

    const/4 v5, 0x0

    move-wide v2, p1

    invoke-static/range {v0 .. v7}, Lq82;->c(Lq82;LB82;JZZLqP1;Z)J

    move-result-wide p1

    move-wide v3, v2

    new-instance p3, Lv92;

    invoke-direct {p3, p1, p2}, Lv92;-><init>(J)V

    iput-object p3, v0, Lq82;->p:Lv92;

    new-instance p3, Lv92;

    invoke-direct {p3, p1, p2}, Lv92;-><init>(J)V

    iput-object p3, p0, Lo82;->b:Lv92;

    goto :goto_0

    :cond_2
    move-wide v3, p1

    iget-object p1, v0, Lq82;->d:LeN0;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, LeN0;->d()Lf92;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p1, v3, v4, v1}, Lf92;->b(JZ)I

    move-result p1

    iget-object p2, v0, Lq82;->b:Lvd1;

    invoke-interface {p2, p1}, Lvd1;->A(I)I

    move-result p1

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object p2

    iget-object p2, p2, LB82;->a:Lwd;

    invoke-static {p1, p1}, Lbv2;->g(II)J

    move-result-wide v5

    invoke-static {p2, v5, v6}, Lq82;->e(Lwd;J)LB82;

    move-result-object p1

    invoke-virtual {v0, v2}, Lq82;->h(Z)V

    iget-object p2, v0, Lq82;->k:Luj0;

    if-eqz p2, :cond_3

    const/16 p3, 0x9

    invoke-interface {p2, p3}, Luj0;->a(I)V

    :cond_3
    iget-object p2, v0, Lq82;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide p1, p1, LB82;->b:J

    new-instance p3, Lv92;

    invoke-direct {p3, p1, p2}, Lv92;-><init>(J)V

    iput-object p3, v0, Lq82;->w:Lv92;

    :cond_4
    iput-boolean v2, p0, Lo82;->a:Z

    :goto_0
    sget-object p1, Loj0;->a:Loj0;

    invoke-virtual {v0, p1}, Lq82;->q(Loj0;)V

    iput-wide v3, v0, Lq82;->o:J

    new-instance p1, Lsd1;

    invoke-direct {p1, v3, v4}, Lsd1;-><init>(J)V

    iget-object p2, v0, Lq82;->s:LOl1;

    invoke-virtual {p2, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    const-wide/16 p1, 0x0

    iput-wide p1, v0, Lq82;->q:J

    :cond_5
    :goto_1
    return-void
.end method

.method public final b()V
    .locals 0

    return-void
.end method

.method public final c()V
    .locals 0

    return-void
.end method

.method public final d(J)V
    .locals 8

    iget-object v0, p0, Lo82;->d:Lq82;

    invoke-virtual {v0}, Lq82;->k()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v1

    iget-object v1, v1, LB82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_4

    :cond_0
    iget-wide v1, v0, Lq82;->q:J

    invoke-static {v1, v2, p1, p2}, Lsd1;->g(JJ)J

    move-result-wide p1

    iput-wide p1, v0, Lq82;->q:J

    iget-object p1, v0, Lq82;->d:LeN0;

    const/4 p2, 0x0

    if-eqz p1, :cond_5

    invoke-virtual {p1}, LeN0;->d()Lf92;

    move-result-object p1

    if-eqz p1, :cond_5

    iget-wide v1, v0, Lq82;->o:J

    iget-wide v3, v0, Lq82;->q:J

    invoke-static {v1, v2, v3, v4}, Lsd1;->g(JJ)J

    move-result-wide v1

    new-instance v3, Lsd1;

    invoke-direct {v3, v1, v2}, Lsd1;-><init>(J)V

    iget-object v1, v0, Lq82;->s:LOl1;

    invoke-virtual {v1, v3}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v1, v0, Lq82;->p:Lv92;

    if-nez v1, :cond_2

    invoke-virtual {v0}, Lq82;->i()Lsd1;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v1, v1, Lsd1;->a:J

    invoke-virtual {p1, v1, v2}, Lf92;->c(J)Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, v0, Lq82;->b:Lvd1;

    iget-wide v2, v0, Lq82;->o:J

    const/4 v4, 0x1

    invoke-virtual {p1, v2, v3, v4}, Lf92;->b(JZ)I

    move-result v2

    invoke-interface {v1, v2}, Lvd1;->A(I)I

    move-result v1

    iget-object v2, v0, Lq82;->b:Lvd1;

    invoke-virtual {v0}, Lq82;->i()Lsd1;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v5, v3, Lsd1;->a:J

    invoke-virtual {p1, v5, v6, v4}, Lf92;->b(JZ)I

    move-result p1

    invoke-interface {v2, p1}, Lvd1;->A(I)I

    move-result p1

    if-ne v1, p1, :cond_1

    sget-object p1, LZ81;->k:LqP1;

    :goto_0
    move-object v6, p1

    goto :goto_1

    :cond_1
    sget-object p1, LZ81;->l:LqP1;

    goto :goto_0

    :goto_1
    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v1

    invoke-virtual {v0}, Lq82;->i()Lsd1;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v2, p1, Lsd1;->a:J

    const/4 v5, 0x0

    const/4 v7, 0x1

    const/4 v4, 0x0

    invoke-static/range {v0 .. v7}, Lq82;->c(Lq82;LB82;JZZLqP1;Z)J

    move-result-wide v1

    goto :goto_3

    :cond_2
    iget-object v1, v0, Lq82;->p:Lv92;

    if-eqz v1, :cond_3

    iget-wide v1, v1, Lv92;->a:J

    const/16 v3, 0x20

    shr-long/2addr v1, v3

    long-to-int v1, v1

    goto :goto_2

    :cond_3
    iget-wide v1, v0, Lq82;->o:J

    invoke-virtual {p1, v1, v2, p2}, Lf92;->b(JZ)I

    move-result v1

    :goto_2
    invoke-virtual {v0}, Lq82;->i()Lsd1;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v2, v2, Lsd1;->a:J

    invoke-virtual {p1, v2, v3, p2}, Lf92;->b(JZ)I

    move-result p1

    iget-object v2, v0, Lq82;->p:Lv92;

    if-nez v2, :cond_4

    if-ne v1, p1, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v1

    invoke-virtual {v0}, Lq82;->i()Lsd1;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v2, p1, Lsd1;->a:J

    iget-object v6, p0, Lo82;->c:LqP1;

    const/4 v7, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v0 .. v7}, Lq82;->c(Lq82;LB82;JZZLqP1;Z)J

    move-result-wide v1

    :goto_3
    new-instance p1, Lv92;

    invoke-direct {p1, v1, v2}, Lv92;-><init>(J)V

    iput-object p1, p0, Lo82;->b:Lv92;

    iget-object p1, v0, Lq82;->p:Lv92;

    invoke-static {v1, v2, p1}, Lv92;->a(JLjava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    iput-boolean p2, p0, Lo82;->a:Z

    :cond_5
    invoke-virtual {v0, p2}, Lq82;->t(Z)V

    :cond_6
    :goto_4
    return-void
.end method

.method public final e()V
    .locals 7

    iget-object v0, p0, Lo82;->d:Lq82;

    iget-object v1, v0, Lq82;->r:LOl1;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v1, v0, Lq82;->s:LOl1;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    sget-object v1, LZ81;->k:LqP1;

    iput-object v1, p0, Lo82;->c:LqP1;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lq82;->t(Z)V

    iget-object v3, p0, Lo82;->b:Lv92;

    if-eqz v3, :cond_0

    iget-wide v3, v3, Lv92;->a:J

    :goto_0
    invoke-static {v3, v4}, Lv92;->c(J)Z

    move-result v3

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v3

    iget-wide v3, v3, LB82;->b:J

    goto :goto_0

    :goto_1
    if-eqz v3, :cond_1

    sget-object v4, Loj0;->c:Loj0;

    goto :goto_2

    :cond_1
    sget-object v4, Loj0;->b:Loj0;

    :goto_2
    invoke-virtual {v0, v4}, Lq82;->q(Loj0;)V

    iget-object v4, v0, Lq82;->d:LeN0;

    const/4 v5, 0x0

    if-eqz v4, :cond_3

    if-nez v3, :cond_2

    invoke-static {v0, v1}, La61;->k0(Lq82;Z)Z

    move-result v6

    if-eqz v6, :cond_2

    move v6, v1

    goto :goto_3

    :cond_2
    move v6, v5

    :goto_3
    iget-object v4, v4, LeN0;->m:LOl1;

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v4, v6}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_3
    iget-object v4, v0, Lq82;->d:LeN0;

    if-eqz v4, :cond_5

    if-nez v3, :cond_4

    invoke-static {v0, v5}, La61;->k0(Lq82;Z)Z

    move-result v6

    if-eqz v6, :cond_4

    move v6, v1

    goto :goto_4

    :cond_4
    move v6, v5

    :goto_4
    iget-object v4, v4, LeN0;->n:LOl1;

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v4, v6}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_5
    iget-object v4, v0, Lq82;->d:LeN0;

    if-eqz v4, :cond_7

    if-eqz v3, :cond_6

    invoke-static {v0, v1}, La61;->k0(Lq82;Z)Z

    move-result v3

    if-eqz v3, :cond_6

    goto :goto_5

    :cond_6
    move v1, v5

    :goto_5
    iget-object v3, v4, LeN0;->o:LOl1;

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v3, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_7
    iget-boolean v1, p0, Lo82;->a:Z

    if-eqz v1, :cond_8

    iget-object v1, v0, Lq82;->p:Lv92;

    invoke-static {v0, v1}, Lq82;->b(Lq82;Lv92;)V

    :cond_8
    iput-object v2, v0, Lq82;->p:Lv92;

    return-void
.end method

.method public final onCancel()V
    .locals 0

    invoke-virtual {p0}, Lo82;->e()V

    return-void
.end method

.method public final onStop()V
    .locals 0

    invoke-virtual {p0}, Lo82;->e()V

    return-void
.end method
