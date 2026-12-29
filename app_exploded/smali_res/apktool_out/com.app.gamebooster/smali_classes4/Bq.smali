.class public final LBq;
.super Lg11;
.source "SourceFile"


# instance fields
.field public a:Lxq;


# virtual methods
.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final onAttach()V
    .locals 2

    iget-object v0, p0, LBq;->a:Lxq;

    instance-of v1, v0, LAq;

    if-eqz v1, :cond_0

    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v0

    check-cast v1, LAq;

    iget-object v1, v1, LAq;->a:LX31;

    invoke-virtual {v1, p0}, LX31;->k(Ljava/lang/Object;)Z

    :cond_0
    instance-of v1, v0, LAq;

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, LAq;

    iget-object v1, v1, LAq;->a:LX31;

    invoke-virtual {v1, p0}, LX31;->b(Ljava/lang/Object;)V

    :cond_1
    iput-object v0, p0, LBq;->a:Lxq;

    return-void
.end method

.method public final onDetach()V
    .locals 2

    iget-object v0, p0, LBq;->a:Lxq;

    instance-of v1, v0, LAq;

    if-eqz v1, :cond_0

    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LAq;

    iget-object v0, v0, LAq;->a:LX31;

    invoke-virtual {v0, p0}, LX31;->k(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method
