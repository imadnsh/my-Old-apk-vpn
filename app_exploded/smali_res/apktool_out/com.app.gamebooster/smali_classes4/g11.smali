.class public abstract Lg11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJQ;


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private aggregateChildKindSet:I

.field private child:Lg11;

.field private coordinator:Lk91;

.field private detachedListener:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private insertedNodeAwaitingAttachForInvalidation:Z

.field private isAttached:Z

.field private kindSet:I

.field private node:Lg11;

.field private onAttachRunExpected:Z

.field private onDetachRunExpected:Z

.field private ownerScope:Lod1;

.field private parent:Lg11;

.field private scope:LSG;

.field private updatedNodeAwaitingAttachForInvalidation:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p0, p0, Lg11;->node:Lg11;

    const/4 v0, -0x1

    iput v0, p0, Lg11;->aggregateChildKindSet:I

    return-void
.end method

.method public static synthetic getNode$annotations()V
    .locals 0

    return-void
.end method

.method public static synthetic getShouldAutoInvalidate$annotations()V
    .locals 0

    return-void
.end method


# virtual methods
.method public Q()Z
    .locals 1

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    return v0
.end method

.method public final getAggregateChildKindSet$ui()I
    .locals 1

    iget v0, p0, Lg11;->aggregateChildKindSet:I

    return v0
.end method

.method public final getChild$ui()Lg11;
    .locals 1

    iget-object v0, p0, Lg11;->child:Lg11;

    return-object v0
.end method

.method public final getCoordinator$ui()Lk91;
    .locals 1

    iget-object v0, p0, Lg11;->coordinator:Lk91;

    return-object v0
.end method

.method public final getCoroutineScope()LSG;
    .locals 3

    iget-object v0, p0, Lg11;->scope:LSG;

    if-nez v0, :cond_0

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getCoroutineContext()LHG;

    move-result-object v0

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getCoroutineContext()LHG;

    move-result-object v1

    sget-object v2, LV81;->h:LV81;

    invoke-interface {v1, v2}, LHG;->get(LGG;)LFG;

    move-result-object v1

    check-cast v1, LZA0;

    new-instance v2, LaB0;

    invoke-direct {v2, v1}, LaB0;-><init>(LZA0;)V

    invoke-interface {v0, v2}, LHG;->plus(LHG;)LHG;

    move-result-object v0

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    iput-object v0, p0, Lg11;->scope:LSG;

    :cond_0
    return-object v0
.end method

.method public final getDetachedListener$ui()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    iget-object v0, p0, Lg11;->detachedListener:Lte0;

    return-object v0
.end method

.method public final getInsertedNodeAwaitingAttachForInvalidation$ui()Z
    .locals 1

    iget-boolean v0, p0, Lg11;->insertedNodeAwaitingAttachForInvalidation:Z

    return v0
.end method

.method public final getKindSet$ui()I
    .locals 1

    iget v0, p0, Lg11;->kindSet:I

    return v0
.end method

.method public final getNode()Lg11;
    .locals 1

    iget-object v0, p0, Lg11;->node:Lg11;

    return-object v0
.end method

.method public final getOwnerScope$ui()Lod1;
    .locals 1

    iget-object v0, p0, Lg11;->ownerScope:Lod1;

    return-object v0
.end method

.method public final getParent$ui()Lg11;
    .locals 1

    iget-object v0, p0, Lg11;->parent:Lg11;

    return-object v0
.end method

.method public getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final getUpdatedNodeAwaitingAttachForInvalidation$ui()Z
    .locals 1

    iget-boolean v0, p0, Lg11;->updatedNodeAwaitingAttachForInvalidation:Z

    return v0
.end method

.method public final isAttached()Z
    .locals 1

    iget-boolean v0, p0, Lg11;->isAttached:Z

    return v0
.end method

.method public final isKind-H91voCI$ui(I)Z
    .locals 1

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v0

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public markAsAttached$ui()V
    .locals 2

    iget-boolean v0, p0, Lg11;->isAttached:Z

    if-eqz v0, :cond_0

    const-string v0, "node attached multiple times"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lg11;->coordinator:Lk91;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    const-string v0, "attach invoked on a node without a coordinator"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_2
    iput-boolean v1, p0, Lg11;->isAttached:Z

    iput-boolean v1, p0, Lg11;->onAttachRunExpected:Z

    return-void
.end method

.method public markAsDetached$ui()V
    .locals 2

    iget-boolean v0, p0, Lg11;->isAttached:Z

    if-nez v0, :cond_0

    const-string v0, "Cannot detach a node that is not attached"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    iget-boolean v0, p0, Lg11;->onAttachRunExpected:Z

    if-eqz v0, :cond_1

    const-string v0, "Must run runAttachLifecycle() before markAsDetached()"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    iget-boolean v0, p0, Lg11;->onDetachRunExpected:Z

    if-eqz v0, :cond_2

    const-string v0, "Must run runDetachLifecycle() before markAsDetached()"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_2
    const/4 v0, 0x0

    iput-boolean v0, p0, Lg11;->isAttached:Z

    iget-object v0, p0, Lg11;->scope:LSG;

    if-eqz v0, :cond_3

    new-instance v1, Landroidx/compose/ui/ModifierNodeDetachedCancellationException;

    invoke-direct {v1}, Landroidx/compose/ui/ModifierNodeDetachedCancellationException;-><init>()V

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lg11;->scope:LSG;

    :cond_3
    return-void
.end method

.method public onAttach()V
    .locals 0

    return-void
.end method

.method public onDetach()V
    .locals 0

    return-void
.end method

.method public onReset()V
    .locals 0

    return-void
.end method

.method public reset$ui()V
    .locals 1

    iget-boolean v0, p0, Lg11;->isAttached:Z

    if-nez v0, :cond_0

    const-string v0, "reset() called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p0}, Lg11;->onReset()V

    return-void
.end method

.method public runAttachLifecycle$ui()V
    .locals 1

    iget-boolean v0, p0, Lg11;->isAttached:Z

    if-nez v0, :cond_0

    const-string v0, "Must run markAsAttached() prior to runAttachLifecycle"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    iget-boolean v0, p0, Lg11;->onAttachRunExpected:Z

    if-nez v0, :cond_1

    const-string v0, "Must run runAttachLifecycle() only once after markAsAttached()"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, Lg11;->onAttachRunExpected:Z

    invoke-virtual {p0}, Lg11;->onAttach()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lg11;->onDetachRunExpected:Z

    return-void
.end method

.method public runDetachLifecycle$ui()V
    .locals 1

    iget-boolean v0, p0, Lg11;->isAttached:Z

    if-nez v0, :cond_0

    const-string v0, "node detached multiple times"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lg11;->coordinator:Lk91;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const-string v0, "detach invoked on a node without a coordinator"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    iget-boolean v0, p0, Lg11;->onDetachRunExpected:Z

    if-nez v0, :cond_2

    const-string v0, "Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_2
    const/4 v0, 0x0

    iput-boolean v0, p0, Lg11;->onDetachRunExpected:Z

    iget-object v0, p0, Lg11;->detachedListener:Lte0;

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    :cond_3
    invoke-virtual {p0}, Lg11;->onDetach()V

    return-void
.end method

.method public final setAggregateChildKindSet$ui(I)V
    .locals 0

    iput p1, p0, Lg11;->aggregateChildKindSet:I

    return-void
.end method

.method public setAsDelegateTo$ui(Lg11;)V
    .locals 0

    iput-object p1, p0, Lg11;->node:Lg11;

    return-void
.end method

.method public final setChild$ui(Lg11;)V
    .locals 0

    iput-object p1, p0, Lg11;->child:Lg11;

    return-void
.end method

.method public final setDetachedListener$ui(Lte0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lg11;->detachedListener:Lte0;

    return-void
.end method

.method public final setInsertedNodeAwaitingAttachForInvalidation$ui(Z)V
    .locals 0

    iput-boolean p1, p0, Lg11;->insertedNodeAwaitingAttachForInvalidation:Z

    return-void
.end method

.method public final setKindSet$ui(I)V
    .locals 0

    iput p1, p0, Lg11;->kindSet:I

    return-void
.end method

.method public final setOwnerScope$ui(Lod1;)V
    .locals 0

    iput-object p1, p0, Lg11;->ownerScope:Lod1;

    return-void
.end method

.method public final setParent$ui(Lg11;)V
    .locals 0

    iput-object p1, p0, Lg11;->parent:Lg11;

    return-void
.end method

.method public final setUpdatedNodeAwaitingAttachForInvalidation$ui(Z)V
    .locals 0

    iput-boolean p1, p0, Lg11;->updatedNodeAwaitingAttachForInvalidation:Z

    return-void
.end method

.method public final sideEffect(Lte0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v0, v0, Landroidx/compose/ui/platform/AndroidComposeView;->x0:LE31;

    invoke-virtual {v0, p1}, LE31;->g(Ljava/lang/Object;)I

    move-result v1

    if-ltz v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0, p1}, LE31;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public updateCoordinator$ui(Lk91;)V
    .locals 0

    iput-object p1, p0, Lg11;->coordinator:Lk91;

    return-void
.end method
