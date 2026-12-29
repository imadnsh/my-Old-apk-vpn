.class public abstract LZo2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LAQ1;Lyj1;)LAQ1;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LAQ1;->b()LQF0;

    move-result-object v0

    sget-object v1, LFQ1;->f:LFQ1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LR81;->C(LAQ1;)LXD0;

    move-result-object v0

    if-eqz v0, :cond_1

    sget-object v1, Ls00;->a:Ls00;

    invoke-virtual {p1, v0, v1}, Lyj1;->j(LXD0;Ljava/util/List;)V

    return-object p0

    :cond_0
    invoke-interface {p0}, LAQ1;->isInline()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    invoke-interface {p0, v0}, LAQ1;->h(I)LAQ1;

    move-result-object p0

    invoke-static {p0, p1}, LZo2;->a(LAQ1;Lyj1;)LAQ1;

    move-result-object p0

    :cond_1
    return-object p0
.end method

.method public static final b(Landroid/view/View;)LHL1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    const/4 v0, 0x0

    if-eqz p0, :cond_3

    const v1, 0x7f0a035e

    invoke-virtual {p0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, LHL1;

    if-eqz v2, :cond_0

    check-cast v1, LHL1;

    goto :goto_1

    :cond_0
    move-object v1, v0

    :goto_1
    if-eqz v1, :cond_1

    return-object v1

    :cond_1
    invoke-static {p0}, LXo2;->b(Landroid/view/View;)Landroid/view/ViewParent;

    move-result-object p0

    instance-of v1, p0, Landroid/view/View;

    if-eqz v1, :cond_2

    check-cast p0, Landroid/view/View;

    goto :goto_0

    :cond_2
    move-object p0, v0

    goto :goto_0

    :cond_3
    return-object v0
.end method

.method public static final c(Landroid/view/View;LHL1;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, 0x7f0a035e

    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    return-void
.end method

.method public static final d(LtB0;LAQ1;)LQv2;
    .locals 2

    const-string v0, "desc"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LAQ1;->b()LQF0;

    move-result-object v0

    instance-of v1, v0, Lgq1;

    if-eqz v1, :cond_0

    sget-object p0, LQv2;->f:LQv2;

    return-object p0

    :cond_0
    sget-object v1, LH12;->g:LH12;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object p0, LQv2;->d:LQv2;

    return-object p0

    :cond_1
    sget-object v1, LH12;->h:LH12;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 v0, 0x0

    invoke-interface {p1, v0}, LAQ1;->h(I)LAQ1;

    move-result-object p1

    iget-object v0, p0, LtB0;->b:Lyj1;

    invoke-static {p1, v0}, LZo2;->a(LAQ1;Lyj1;)LAQ1;

    move-result-object p1

    invoke-interface {p1}, LAQ1;->b()LQF0;

    move-result-object v0

    instance-of v1, v0, LRr1;

    if-nez v1, :cond_4

    sget-object v1, LFQ1;->g:LFQ1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object p0, p0, LtB0;->a:LEB0;

    iget-boolean p0, p0, LEB0;->c:Z

    if-eqz p0, :cond_3

    sget-object p0, LQv2;->d:LQv2;

    return-object p0

    :cond_3
    invoke-static {p1}, Lfk0;->d(LAQ1;)Lkotlinx/serialization/json/internal/JsonEncodingException;

    move-result-object p0

    throw p0

    :cond_4
    :goto_0
    sget-object p0, LQv2;->e:LQv2;

    return-object p0

    :cond_5
    sget-object p0, LQv2;->c:LQv2;

    return-object p0
.end method
