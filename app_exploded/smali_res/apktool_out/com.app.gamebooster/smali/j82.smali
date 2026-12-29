.class public final Lj82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB72;


# instance fields
.field public final synthetic a:Lq82;


# direct methods
.method public constructor <init>(Lq82;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj82;->a:Lq82;

    return-void
.end method


# virtual methods
.method public final a(JLqP1;)V
    .locals 2

    const/4 p1, 0x1

    iget-object p2, p0, Lj82;->a:Lq82;

    invoke-virtual {p2, p1}, Lq82;->l(Z)J

    move-result-wide v0

    invoke-static {v0, v1}, LCP1;->a(J)J

    move-result-wide v0

    iget-object p1, p2, Lq82;->d:LeN0;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LeN0;->d()Lf92;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v0, v1}, Lf92;->e(J)J

    move-result-wide v0

    iput-wide v0, p2, Lq82;->o:J

    new-instance p1, Lsd1;

    invoke-direct {p1, v0, v1}, Lsd1;-><init>(J)V

    iget-object p3, p2, Lq82;->s:LOl1;

    invoke-virtual {p3, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    const-wide/16 v0, 0x0

    iput-wide v0, p2, Lq82;->q:J

    sget-object p1, Lij0;->a:Lij0;

    iget-object p3, p2, Lq82;->r:LOl1;

    invoke-virtual {p3, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 p1, 0x0

    invoke-virtual {p2, p1}, Lq82;->t(Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final b()V
    .locals 0

    return-void
.end method

.method public final c()V
    .locals 3

    iget-object v0, p0, Lj82;->a:Lq82;

    iget-object v1, v0, Lq82;->r:LOl1;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, v0, Lq82;->s:LOl1;

    invoke-virtual {v0, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final d(J)V
    .locals 5

    iget-object v0, p0, Lj82;->a:Lq82;

    iget-wide v1, v0, Lq82;->q:J

    invoke-static {v1, v2, p1, p2}, Lsd1;->g(JJ)J

    move-result-wide p1

    iput-wide p1, v0, Lq82;->q:J

    iget-object p1, v0, Lq82;->d:LeN0;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, LeN0;->d()Lf92;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-wide v1, v0, Lq82;->o:J

    iget-wide v3, v0, Lq82;->q:J

    invoke-static {v1, v2, v3, v4}, Lsd1;->g(JJ)J

    move-result-wide v1

    new-instance p2, Lsd1;

    invoke-direct {p2, v1, v2}, Lsd1;-><init>(J)V

    iget-object v1, v0, Lq82;->s:LOl1;

    invoke-virtual {v1, p2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object p2, v0, Lq82;->b:Lvd1;

    invoke-virtual {v0}, Lq82;->i()Lsd1;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v1, v1, Lsd1;->a:J

    const/4 v3, 0x1

    invoke-virtual {p1, v1, v2, v3}, Lf92;->b(JZ)I

    move-result p1

    invoke-interface {p2, p1}, Lvd1;->A(I)I

    move-result p1

    invoke-static {p1, p1}, Lbv2;->g(II)J

    move-result-wide p1

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v1

    iget-wide v1, v1, LB82;->b:J

    invoke-static {p1, p2, v1, v2}, Lv92;->b(JJ)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, v0, Lq82;->d:LeN0;

    if-eqz v1, :cond_1

    iget-object v1, v1, LeN0;->q:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, v0, Lq82;->k:Luj0;

    if-eqz v1, :cond_2

    const/16 v2, 0x9

    invoke-interface {v1, v2}, Luj0;->a(I)V

    :cond_2
    :goto_0
    iget-object v1, v0, Lq82;->c:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v2

    iget-object v2, v2, LB82;->a:Lwd;

    invoke-static {v2, p1, p2}, Lq82;->e(Lwd;J)LB82;

    move-result-object v2

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lv92;

    invoke-direct {v1, p1, p2}, Lv92;-><init>(J)V

    iput-object v1, v0, Lq82;->w:Lv92;

    :cond_3
    :goto_1
    return-void
.end method

.method public final onCancel()V
    .locals 0

    return-void
.end method

.method public final onStop()V
    .locals 3

    iget-object v0, p0, Lj82;->a:Lq82;

    iget-object v1, v0, Lq82;->r:LOl1;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, v0, Lq82;->s:LOl1;

    invoke-virtual {v0, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method
