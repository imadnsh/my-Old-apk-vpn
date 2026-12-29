.class public final LbV0;
.super LXU0;
.source "SourceFile"


# instance fields
.field public d:LS00;


# virtual methods
.method public final d(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, LJH1;

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-interface {p1}, LJH1;->getSize()I

    move-result p1

    return p1
.end method

.method public final e(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    check-cast p1, LKF0;

    check-cast p2, LJH1;

    iget-object p1, p0, LbV0;->d:LS00;

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    iget-object p1, p1, LS00;->e:LOp;

    const/4 v0, 0x1

    invoke-virtual {p1, p2, v0}, LOp;->u(LJH1;Z)V

    :cond_0
    return-void
.end method
