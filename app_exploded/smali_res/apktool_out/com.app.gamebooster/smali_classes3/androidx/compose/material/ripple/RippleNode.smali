.class public abstract Landroidx/compose/material/ripple/RippleNode;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LNC;
.implements LHW;
.implements LTI0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/material/ripple/RippleNode;",
        "Lg11;",
        "LNC;",
        "LHW;",
        "LTI0;",
        "LHz;",
        "color",
        "LHz;",
        "material-ripple"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:LSx0;

.field public final b:Z

.field public final c:F

.field private final color:LHz;

.field public final d:Landroidx/compose/material3/b;

.field public e:Lsc;

.field public f:F

.field public g:J

.field public h:Z

.field public final i:LE31;


# direct methods
.method public constructor <init>(LSx0;ZFLandroidx/compose/material3/a;Landroidx/compose/material3/b;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, Landroidx/compose/material/ripple/RippleNode;->a:LSx0;

    iput-boolean p2, p0, Landroidx/compose/material/ripple/RippleNode;->b:Z

    iput p3, p0, Landroidx/compose/material/ripple/RippleNode;->c:F

    iput-object p4, p0, Landroidx/compose/material/ripple/RippleNode;->color:LHz;

    iput-object p5, p0, Landroidx/compose/material/ripple/RippleNode;->d:Landroidx/compose/material3/b;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Landroidx/compose/material/ripple/RippleNode;->g:J

    new-instance p1, LE31;

    invoke-direct {p1}, LE31;-><init>()V

    iput-object p1, p0, Landroidx/compose/material/ripple/RippleNode;->i:LE31;

    return-void
.end method


# virtual methods
.method public final draw(LKE;)V
    .locals 8

    check-cast p1, LwJ0;

    invoke-virtual {p1}, LwJ0;->a()V

    iget-object v0, p0, Landroidx/compose/material/ripple/RippleNode;->e:Lsc;

    if-eqz v0, :cond_0

    iget v1, p0, Landroidx/compose/material/ripple/RippleNode;->f:F

    iget-object v2, p0, Landroidx/compose/material/ripple/RippleNode;->color:LHz;

    invoke-interface {v2}, LHz;->a()J

    move-result-wide v2

    invoke-virtual {v0, p1, v1, v2, v3}, Lsc;->a(LwJ0;FJ)V

    :cond_0
    move-object v0, p0

    check-cast v0, LEa;

    iget-object p1, p1, LwJ0;->a:Lvu;

    iget-object p1, p1, Lvu;->b:LHS;

    invoke-virtual {p1}, LHS;->B()Ltu;

    move-result-object p1

    iget-object v1, v0, LEa;->k:LiJ1;

    if-eqz v1, :cond_1

    iget-wide v4, v0, Landroidx/compose/material/ripple/RippleNode;->g:J

    iget v2, v0, Landroidx/compose/material/ripple/RippleNode;->f:F

    invoke-static {v2}, Lfk0;->l0(F)I

    move-result v3

    iget-object v2, v0, Landroidx/compose/material/ripple/RippleNode;->color:LHz;

    invoke-interface {v2}, LHz;->a()J

    move-result-wide v6

    iget-object v0, v0, Landroidx/compose/material/ripple/RippleNode;->d:Landroidx/compose/material3/b;

    invoke-virtual {v0}, Landroidx/compose/material3/b;->invoke()Ljava/lang/Object;

    const v2, 0x3dcccccd    # 0.1f

    invoke-virtual/range {v1 .. v7}, LiJ1;->e(FIJJ)V

    invoke-static {p1}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object p1

    invoke-virtual {v1, p1}, LiJ1;->draw(Landroid/graphics/Canvas;)V

    :cond_1
    return-void
.end method

.method public final f(J)V
    .locals 3

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/compose/material/ripple/RippleNode;->h:Z

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-static {p1, p2}, LH02;->c0(J)J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/compose/material/ripple/RippleNode;->g:J

    iget p1, p0, Landroidx/compose/material/ripple/RippleNode;->c:F

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p2

    if-eqz p2, :cond_0

    iget-boolean p1, p0, Landroidx/compose/material/ripple/RippleNode;->b:Z

    iget-wide v1, p0, Landroidx/compose/material/ripple/RippleNode;->g:J

    invoke-static {v0, p1, v1, v2}, LdJ1;->a(LcR;ZJ)F

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {v0, p1}, LcR;->f0(F)F

    move-result p1

    :goto_0
    iput p1, p0, Landroidx/compose/material/ripple/RippleNode;->f:F

    iget-object p1, p0, Landroidx/compose/material/ripple/RippleNode;->i:LE31;

    iget-object p2, p1, LE31;->a:[Ljava/lang/Object;

    iget v0, p1, LE31;->b:I

    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_1

    aget-object v2, p2, v1

    check-cast v2, LHr1;

    invoke-virtual {p0, v2}, Landroidx/compose/material/ripple/RippleNode;->r0(LHr1;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LE31;->d()V

    return-void
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final onAttach()V
    .locals 4

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    new-instance v1, LlJ1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LlJ1;-><init>(Landroidx/compose/material/ripple/RippleNode;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final r0(LHr1;)V
    .locals 11

    instance-of v0, p1, LFr1;

    if-eqz v0, :cond_1

    move-object v2, p1

    check-cast v2, LFr1;

    iget-wide v4, p0, Landroidx/compose/material/ripple/RippleNode;->g:J

    iget p1, p0, Landroidx/compose/material/ripple/RippleNode;->f:F

    move-object v0, p0

    check-cast v0, LEa;

    iget-object v1, v0, LEa;->j:LfJ1;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, LP8;->f:LD02;

    invoke-static {v0, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-static {v1}, LGz0;->t(Landroid/view/View;)Landroid/view/ViewGroup;

    move-result-object v1

    invoke-static {v1}, LGz0;->s(Landroid/view/ViewGroup;)LfJ1;

    move-result-object v1

    iput-object v1, v0, LEa;->j:LfJ1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {v1, v0}, LfJ1;->a(LgJ1;)LiJ1;

    move-result-object v1

    invoke-static {p1}, Lfk0;->l0(F)I

    move-result v6

    iget-object p1, v0, Landroidx/compose/material/ripple/RippleNode;->color:LHz;

    invoke-interface {p1}, LHz;->a()J

    move-result-wide v7

    iget-object p1, v0, Landroidx/compose/material/ripple/RippleNode;->d:Landroidx/compose/material3/b;

    invoke-virtual {p1}, Landroidx/compose/material3/b;->invoke()Ljava/lang/Object;

    new-instance v10, LV7;

    const/16 p1, 0xf

    invoke-direct {v10, v0, p1}, LV7;-><init>(Ljava/lang/Object;I)V

    iget-boolean v3, v0, Landroidx/compose/material/ripple/RippleNode;->b:Z

    const v9, 0x3dcccccd    # 0.1f

    invoke-virtual/range {v1 .. v10}, LiJ1;->b(LFr1;ZJIJFLte0;)V

    iput-object v1, v0, LEa;->k:LiJ1;

    invoke-static {v0}, Laz0;->u(LHW;)V

    return-void

    :cond_1
    instance-of v0, p1, LGr1;

    if-eqz v0, :cond_2

    check-cast p1, LGr1;

    iget-object p1, p1, LGr1;->a:LFr1;

    move-object p1, p0

    check-cast p1, LEa;

    iget-object p1, p1, LEa;->k:LiJ1;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, LiJ1;->d()V

    return-void

    :cond_2
    instance-of v0, p1, LEr1;

    if-eqz v0, :cond_3

    check-cast p1, LEr1;

    iget-object p1, p1, LEr1;->a:LFr1;

    move-object p1, p0

    check-cast p1, LEa;

    iget-object p1, p1, LEa;->k:LiJ1;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, LiJ1;->d()V

    :cond_3
    return-void
.end method
