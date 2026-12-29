.class public abstract LLQ;
.super Lg11;
.source "SourceFile"


# instance fields
.field public final a:I

.field public b:Lg11;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lg11;-><init>()V

    invoke-static {p0}, Lm91;->f(Lg11;)I

    move-result v0

    iput v0, p0, LLQ;->a:I

    return-void
.end method


# virtual methods
.method public final markAsAttached$ui()V
    .locals 2

    invoke-super {p0}, Lg11;->markAsAttached$ui()V

    iget-object v0, p0, LLQ;->b:Lg11;

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v1

    invoke-virtual {v0, v1}, Lg11;->updateCoordinator$ui(Lk91;)V

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lg11;->markAsAttached$ui()V

    :cond_0
    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final markAsDetached$ui()V
    .locals 1

    iget-object v0, p0, LLQ;->b:Lg11;

    :goto_0
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lg11;->markAsDetached$ui()V

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-super {p0}, Lg11;->markAsDetached$ui()V

    return-void
.end method

.method public final r0(LJQ;)V
    .locals 6

    invoke-interface {p1}, LJQ;->getNode()Lg11;

    move-result-object v0

    const/4 v1, 0x0

    if-eq v0, p1, :cond_3

    instance-of v2, p1, Lg11;

    if-eqz v2, :cond_0

    check-cast p1, Lg11;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    :cond_1
    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object p1

    if-ne v0, p1, :cond_2

    invoke-static {v1, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto/16 :goto_3

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot delegate to an already delegated node"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result p1

    if-eqz p1, :cond_4

    const-string p1, "Cannot delegate to an already attached node"

    invoke-static {p1}, Lsw0;->b(Ljava/lang/String;)V

    :cond_4
    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object p1

    invoke-virtual {v0, p1}, Lg11;->setAsDelegateTo$ui(Lg11;)V

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result p1

    invoke-static {v0}, Lm91;->g(Lg11;)I

    move-result v2

    invoke-virtual {v0, v2}, Lg11;->setKindSet$ui(I)V

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/lit8 v4, v2, 0x2

    if-eqz v4, :cond_5

    and-int/lit8 v3, v3, 0x2

    if-eqz v3, :cond_5

    instance-of v3, p0, LnJ0;

    if-nez v3, :cond_5

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, "\nDelegate Node: "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lsw0;->b(Ljava/lang/String;)V

    :cond_5
    iget-object v3, p0, LLQ;->b:Lg11;

    invoke-virtual {v0, v3}, Lg11;->setChild$ui(Lg11;)V

    iput-object v0, p0, LLQ;->b:Lg11;

    invoke-virtual {v0, p0}, Lg11;->setParent$ui(Lg11;)V

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v3

    or-int/2addr v2, v3

    const/4 v3, 0x0

    invoke-virtual {p0, v2, v3}, LLQ;->t0(IZ)V

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v2

    if-eqz v2, :cond_8

    if-eqz v4, :cond_7

    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_6

    goto :goto_1

    :cond_6
    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2, v1}, Lg11;->updateCoordinator$ui(Lk91;)V

    invoke-virtual {p1}, LqN;->h()V

    goto :goto_2

    :cond_7
    :goto_1
    invoke-virtual {p0}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object p1

    invoke-virtual {p0, p1}, LLQ;->updateCoordinator$ui(Lk91;)V

    :goto_2
    invoke-virtual {v0}, Lg11;->markAsAttached$ui()V

    invoke-virtual {v0}, Lg11;->runAttachLifecycle$ui()V

    invoke-static {v0}, Lm91;->a(Lg11;)V

    :cond_8
    :goto_3
    return-void
.end method

.method public final reset$ui()V
    .locals 1

    invoke-super {p0}, Lg11;->reset$ui()V

    iget-object v0, p0, LLQ;->b:Lg11;

    :goto_0
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lg11;->reset$ui()V

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final runAttachLifecycle$ui()V
    .locals 1

    iget-object v0, p0, LLQ;->b:Lg11;

    :goto_0
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lg11;->runAttachLifecycle$ui()V

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-super {p0}, Lg11;->runAttachLifecycle$ui()V

    return-void
.end method

.method public final runDetachLifecycle$ui()V
    .locals 1

    invoke-super {p0}, Lg11;->runDetachLifecycle$ui()V

    iget-object v0, p0, LLQ;->b:Lg11;

    :goto_0
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lg11;->runDetachLifecycle$ui()V

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final s0(LJQ;)V
    .locals 5

    iget-object v0, p0, LLQ;->b:Lg11;

    const/4 v1, 0x0

    move-object v2, v1

    :goto_0
    if-eqz v0, :cond_6

    if-ne v0, p1, :cond_5

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result p1

    const/4 v3, 0x2

    if-eqz p1, :cond_1

    sget-object p1, Lm91;->a:LA31;

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "autoInvalidateRemovedNode called on unattached node"

    invoke-static {p1}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    const/4 p1, -0x1

    invoke-static {v0, p1, v3}, Lm91;->b(Lg11;II)V

    invoke-virtual {v0}, Lg11;->runDetachLifecycle$ui()V

    invoke-virtual {v0}, Lg11;->markAsDetached$ui()V

    :cond_1
    invoke-virtual {v0, v0}, Lg11;->setAsDelegateTo$ui(Lg11;)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lg11;->setAggregateChildKindSet$ui(I)V

    if-nez v2, :cond_2

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object p1

    iput-object p1, p0, LLQ;->b:Lg11;

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object p1

    invoke-virtual {v2, p1}, Lg11;->setChild$ui(Lg11;)V

    :goto_1
    invoke-virtual {v0, v1}, Lg11;->setChild$ui(Lg11;)V

    invoke-virtual {v0, v1}, Lg11;->setParent$ui(Lg11;)V

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result p1

    invoke-static {p0}, Lm91;->g(Lg11;)I

    move-result v0

    const/4 v2, 0x1

    invoke-virtual {p0, v0, v2}, LLQ;->t0(IZ)V

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v2

    if-eqz v2, :cond_4

    and-int/2addr p1, v3

    if-eqz p1, :cond_4

    and-int/lit8 p1, v0, 0x2

    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0, v1}, Lg11;->updateCoordinator$ui(Lk91;)V

    invoke-virtual {p1}, LqN;->h()V

    :cond_4
    :goto_2
    return-void

    :cond_5
    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    move-object v4, v2

    move-object v2, v0

    move-object v0, v4

    goto :goto_0

    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Could not find delegate: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final setAsDelegateTo$ui(Lg11;)V
    .locals 1

    invoke-super {p0, p1}, Lg11;->setAsDelegateTo$ui(Lg11;)V

    iget-object v0, p0, LLQ;->b:Lg11;

    :goto_0
    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lg11;->setAsDelegateTo$ui(Lg11;)V

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final t0(IZ)V
    .locals 3

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v0

    invoke-virtual {p0, p1}, Lg11;->setKindSet$ui(I)V

    if-eq v0, p1, :cond_4

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    if-ne v0, p0, :cond_0

    invoke-virtual {p0, p1}, Lg11;->setAggregateChildKindSet$ui(I)V

    :cond_0
    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object v0

    move-object v1, p0

    :goto_0
    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v2

    or-int/2addr p1, v2

    invoke-virtual {v1, p1}, Lg11;->setKindSet$ui(I)V

    if-eq v1, v0, :cond_1

    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_0

    :cond_1
    if-eqz p2, :cond_2

    if-ne v1, v0, :cond_2

    invoke-static {v0}, Lm91;->g(Lg11;)I

    move-result p1

    invoke-virtual {v0, p1}, Lg11;->setKindSet$ui(I)V

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object p2

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result p2

    goto :goto_1

    :cond_3
    const/4 p2, 0x0

    :goto_1
    or-int/2addr p1, p2

    :goto_2
    if-eqz v1, :cond_4

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result p2

    or-int/2addr p1, p2

    invoke-virtual {v1, p1}, Lg11;->setAggregateChildKindSet$ui(I)V

    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_2

    :cond_4
    return-void
.end method

.method public final updateCoordinator$ui(Lk91;)V
    .locals 1

    invoke-super {p0, p1}, Lg11;->updateCoordinator$ui(Lk91;)V

    iget-object v0, p0, LLQ;->b:Lg11;

    :goto_0
    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lg11;->updateCoordinator$ui(Lk91;)V

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_0
    return-void
.end method
