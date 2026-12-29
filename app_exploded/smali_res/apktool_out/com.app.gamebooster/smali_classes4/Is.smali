.class public final LIs;
.super Lg11;
.source "SourceFile"

# interfaces
.implements Lnd1;
.implements Lrr;
.implements LHW;


# instance fields
.field public final a:LJs;

.field public b:Z

.field public c:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(LJs;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, LIs;->a:LJs;

    iput-object p2, p0, LIs;->c:Lkotlin/jvm/functions/Function1;

    iput-object p0, p1, LJs;->a:Lrr;

    return-void
.end method


# virtual methods
.method public final E()V
    .locals 0

    invoke-virtual {p0}, LIs;->r0()V

    return-void
.end method

.method public final b()J
    .locals 2

    const/4 v0, 0x4

    invoke-static {p0, v0}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v0

    iget-wide v0, v0, Leo1;->c:J

    invoke-static {v0, v1}, LH02;->c0(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final draw(LKE;)V
    .locals 3

    iget-boolean v0, p0, LIs;->b:Z

    iget-object v1, p0, LIs;->a:LJs;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    iput-object v0, v1, LJs;->b:Lty2;

    new-instance v0, Lf3;

    const/4 v2, 0x5

    invoke-direct {v0, v2, p0, v1}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p0, v0}, Lpe0;->I(Lg11;Lte0;)V

    iget-object v0, v1, LJs;->b:Lty2;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LIs;->b:Z

    goto :goto_0

    :cond_0
    const-string p1, "DrawResult not defined, did you forget to call onDraw?"

    invoke-static {p1}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p1

    throw p1

    :cond_1
    :goto_0
    iget-object v0, v1, LJs;->b:Lty2;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final getDensity()LcR;
    .locals 1

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    return-object v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    return-object v0
.end method

.method public final onDensityChange()V
    .locals 0

    invoke-virtual {p0}, LIs;->r0()V

    return-void
.end method

.method public final onLayoutDirectionChange()V
    .locals 0

    invoke-virtual {p0}, LIs;->r0()V

    return-void
.end method

.method public final onMeasureResultChanged()V
    .locals 0

    invoke-virtual {p0}, LIs;->r0()V

    return-void
.end method

.method public final onReset()V
    .locals 0

    invoke-super {p0}, Lg11;->onReset()V

    invoke-virtual {p0}, LIs;->r0()V

    return-void
.end method

.method public final r0()V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, LIs;->b:Z

    iget-object v0, p0, LIs;->a:LJs;

    const/4 v1, 0x0

    iput-object v1, v0, LJs;->b:Lty2;

    invoke-static {p0}, Laz0;->u(LHW;)V

    return-void
.end method
