.class public final Ll82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB72;


# instance fields
.field public final synthetic a:Lq82;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lq82;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ll82;->a:Lq82;

    iput-boolean p2, p0, Ll82;->b:Z

    return-void
.end method


# virtual methods
.method public final a(JLqP1;)V
    .locals 0

    return-void
.end method

.method public final b()V
    .locals 4

    iget-boolean v0, p0, Ll82;->b:Z

    if-eqz v0, :cond_0

    sget-object v1, Lij0;->b:Lij0;

    goto :goto_0

    :cond_0
    sget-object v1, Lij0;->c:Lij0;

    :goto_0
    iget-object v2, p0, Ll82;->a:Lq82;

    iget-object v3, v2, Lq82;->r:LOl1;

    invoke-virtual {v3, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v2, v0}, Lq82;->l(Z)J

    move-result-wide v0

    invoke-static {v0, v1}, LCP1;->a(J)J

    move-result-wide v0

    iget-object v3, v2, Lq82;->d:LeN0;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, LeN0;->d()Lf92;

    move-result-object v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3, v0, v1}, Lf92;->e(J)J

    move-result-wide v0

    iput-wide v0, v2, Lq82;->o:J

    new-instance v3, Lsd1;

    invoke-direct {v3, v0, v1}, Lsd1;-><init>(J)V

    iget-object v0, v2, Lq82;->s:LOl1;

    invoke-virtual {v0, v3}, LOl1;->setValue(Ljava/lang/Object;)V

    const-wide/16 v0, 0x0

    iput-wide v0, v2, Lq82;->q:J

    const/4 v0, -0x1

    iput v0, v2, Lq82;->t:I

    iget-object v0, v2, Lq82;->d:LeN0;

    if-eqz v0, :cond_2

    iget-object v0, v0, LeN0;->q:LOl1;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_2
    const/4 v0, 0x0

    invoke-virtual {v2, v0}, Lq82;->t(Z)V

    :cond_3
    :goto_1
    return-void
.end method

.method public final c()V
    .locals 3

    iget-object v0, p0, Ll82;->a:Lq82;

    iget-object v1, v0, Lq82;->r:LOl1;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v1, v0, Lq82;->s:LOl1;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lq82;->t(Z)V

    return-void
.end method

.method public final d(J)V
    .locals 8

    iget-object v0, p0, Ll82;->a:Lq82;

    iget-wide v1, v0, Lq82;->q:J

    invoke-static {v1, v2, p1, p2}, Lsd1;->g(JJ)J

    move-result-wide p1

    iput-wide p1, v0, Lq82;->q:J

    iget-wide v1, v0, Lq82;->o:J

    invoke-static {v1, v2, p1, p2}, Lsd1;->g(JJ)J

    move-result-wide p1

    new-instance v1, Lsd1;

    invoke-direct {v1, p1, p2}, Lsd1;-><init>(J)V

    iget-object p1, v0, Lq82;->s:LOl1;

    invoke-virtual {p1, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v1

    invoke-virtual {v0}, Lq82;->i()Lsd1;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v2, p1, Lsd1;->a:J

    sget-object v6, LZ81;->n:LqP1;

    const/4 v7, 0x1

    const/4 v4, 0x0

    iget-boolean v5, p0, Ll82;->b:Z

    invoke-static/range {v0 .. v7}, Lq82;->c(Lq82;LB82;JZZLqP1;Z)J

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lq82;->t(Z)V

    return-void
.end method

.method public final onCancel()V
    .locals 0

    return-void
.end method

.method public final onStop()V
    .locals 3

    iget-object v0, p0, Ll82;->a:Lq82;

    iget-object v1, v0, Lq82;->r:LOl1;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v1, v0, Lq82;->s:LOl1;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lq82;->t(Z)V

    return-void
.end method
