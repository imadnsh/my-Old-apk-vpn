.class final Landroidx/compose/ui/draw/PainterNode;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;
.implements LHW;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/draw/PainterNode;",
        "LnJ0;",
        "Lg11;",
        "LHW;",
        "Lhl1;",
        "painter",
        "Lhl1;",
        "r0",
        "()Lhl1;",
        "w0",
        "(Lhl1;)V",
        "ui"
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
.field public a:Lp7;

.field public b:LcF;

.field public c:F

.field public d:LDz;

.field private painter:Lhl1;


# direct methods
.method public constructor <init>(Lhl1;Lp7;LcF;FLDz;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    iput-object p2, p0, Landroidx/compose/ui/draw/PainterNode;->a:Lp7;

    iput-object p3, p0, Landroidx/compose/ui/draw/PainterNode;->b:LcF;

    iput p4, p0, Landroidx/compose/ui/draw/PainterNode;->c:F

    iput-object p5, p0, Landroidx/compose/ui/draw/PainterNode;->d:LDz;

    return-void
.end method

.method public static t0(J)Z
    .locals 2

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static {p0, p1, v0, v1}, LoV1;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    const-wide v0, 0xffffffffL

    and-long/2addr p0, v0

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    const p1, 0x7fffffff

    and-int/2addr p0, p1

    const/high16 p1, 0x7f800000    # Float.POSITIVE_INFINITY

    if-ge p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static u0(J)Z
    .locals 2

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static {p0, p1, v0, v1}, LoV1;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0x20

    shr-long/2addr p0, v0

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    const p1, 0x7fffffff

    and-int/2addr p0, p1

    const/high16 p1, 0x7f800000    # Float.POSITIVE_INFINITY

    if-ge p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final draw(LKE;)V
    .locals 18

    move-object/from16 v1, p0

    iget-object v0, v1, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    invoke-virtual {v0}, Lhl1;->d()J

    move-result-wide v2

    invoke-static {v2, v3}, Landroidx/compose/ui/draw/PainterNode;->u0(J)Z

    move-result v0

    const/16 v4, 0x20

    if-eqz v0, :cond_0

    shr-long v5, v2, v4

    long-to-int v0, v5

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    goto :goto_0

    :cond_0
    move-object/from16 v0, p1

    check-cast v0, LwJ0;

    iget-object v0, v0, LwJ0;->a:Lvu;

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v5

    shr-long/2addr v5, v4

    long-to-int v0, v5

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    :goto_0
    invoke-static {v2, v3}, Landroidx/compose/ui/draw/PainterNode;->t0(J)Z

    move-result v5

    const-wide v6, 0xffffffffL

    if-eqz v5, :cond_1

    and-long/2addr v2, v6

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    goto :goto_1

    :cond_1
    move-object/from16 v2, p1

    check-cast v2, LwJ0;

    iget-object v2, v2, LwJ0;->a:Lvu;

    invoke-interface {v2}, LIW;->b()J

    move-result-wide v2

    and-long/2addr v2, v6

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    :goto_1
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v8, v0

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v2, v0

    shl-long/2addr v8, v4

    and-long/2addr v2, v6

    or-long/2addr v2, v8

    move-object/from16 v0, p1

    check-cast v0, LwJ0;

    iget-object v5, v0, LwJ0;->a:Lvu;

    invoke-interface {v5}, LIW;->b()J

    move-result-wide v8

    shr-long/2addr v8, v4

    long-to-int v8, v8

    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    const/4 v9, 0x0

    cmpg-float v8, v8, v9

    if-nez v8, :cond_2

    goto :goto_2

    :cond_2
    invoke-interface {v5}, LIW;->b()J

    move-result-wide v10

    and-long/2addr v10, v6

    long-to-int v8, v10

    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    cmpg-float v8, v8, v9

    if-nez v8, :cond_3

    :goto_2
    const-wide/16 v2, 0x0

    :goto_3
    move-wide v10, v2

    goto :goto_4

    :cond_3
    iget-object v8, v1, Landroidx/compose/ui/draw/PainterNode;->b:LcF;

    invoke-interface {v5}, LIW;->b()J

    move-result-wide v9

    invoke-interface {v8, v2, v3, v9, v10}, LcF;->c(JJ)J

    move-result-wide v8

    invoke-static {v2, v3, v8, v9}, Lbv2;->K(JJ)J

    move-result-wide v2

    goto :goto_3

    :goto_4
    iget-object v12, v1, Landroidx/compose/ui/draw/PainterNode;->a:Lp7;

    shr-long v2, v10, v4

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    and-long v8, v10, v6

    long-to-int v3, v8

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    int-to-long v8, v2

    shl-long/2addr v8, v4

    int-to-long v2, v3

    and-long/2addr v2, v6

    or-long v13, v8, v2

    invoke-interface {v5}, LIW;->b()J

    move-result-wide v2

    shr-long/2addr v2, v4

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-interface {v5}, LIW;->b()J

    move-result-wide v8

    and-long/2addr v8, v6

    long-to-int v3, v8

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    int-to-long v8, v2

    shl-long/2addr v8, v4

    int-to-long v2, v3

    and-long/2addr v2, v6

    or-long v15, v8, v2

    invoke-virtual {v0}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v17

    invoke-interface/range {v12 .. v17}, Lp7;->a(JJLbJ0;)J

    move-result-wide v2

    shr-long v8, v2, v4

    long-to-int v4, v8

    int-to-float v4, v4

    and-long/2addr v2, v6

    long-to-int v2, v2

    int-to-float v2, v2

    iget-object v3, v5, Lvu;->b:LHS;

    iget-object v3, v3, LHS;->a:Ljava/lang/Object;

    check-cast v3, LQ71;

    invoke-virtual {v3, v4, v2}, LQ71;->I(FF)V

    :try_start_0
    iget-object v8, v1, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    iget v12, v1, Landroidx/compose/ui/draw/PainterNode;->c:F

    iget-object v13, v1, Landroidx/compose/ui/draw/PainterNode;->d:LDz;

    move-object/from16 v9, p1

    check-cast v9, LwJ0;

    invoke-virtual/range {v8 .. v13}, Lhl1;->c(LwJ0;JFLDz;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v3, v5, Lvu;->b:LHS;

    iget-object v3, v3, LHS;->a:Ljava/lang/Object;

    check-cast v3, LQ71;

    neg-float v4, v4

    neg-float v2, v2

    invoke-virtual {v3, v4, v2}, LQ71;->I(FF)V

    invoke-virtual {v0}, LwJ0;->a()V

    return-void

    :catchall_0
    move-exception v0

    iget-object v3, v5, Lvu;->b:LHS;

    iget-object v3, v3, LHS;->a:Ljava/lang/Object;

    check-cast v3, LQ71;

    neg-float v4, v4

    neg-float v2, v2

    invoke-virtual {v3, v4, v2}, LQ71;->I(FF)V

    throw v0
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 2

    invoke-virtual {p0}, Landroidx/compose/ui/draw/PainterNode;->s0()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    const/16 v0, 0xd

    invoke-static {p3, p1, v0}, LtE;->b(III)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/draw/PainterNode;->v0(J)J

    move-result-wide v0

    invoke-interface {p2, p3}, LSy0;->c(I)I

    move-result p1

    invoke-static {v0, v1}, LqE;->i(J)I

    move-result p2

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->c(I)I

    move-result p1

    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 2

    invoke-virtual {p0}, Landroidx/compose/ui/draw/PainterNode;->s0()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    const/4 v0, 0x7

    invoke-static {p1, p3, v0}, LtE;->b(III)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/draw/PainterNode;->v0(J)J

    move-result-wide v0

    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    invoke-static {v0, v1}, LqE;->j(J)I

    move-result p2

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    return p1
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 2

    invoke-virtual {p0, p3, p4}, Landroidx/compose/ui/draw/PainterNode;->v0(J)J

    move-result-wide p3

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    iget p4, p2, Leo1;->b:I

    new-instance v0, Lk8;

    const/4 v1, 0x5

    invoke-direct {v0, p2, v1}, Lk8;-><init>(Leo1;I)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 2

    invoke-virtual {p0}, Landroidx/compose/ui/draw/PainterNode;->s0()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    const/16 v0, 0xd

    invoke-static {p3, p1, v0}, LtE;->b(III)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/draw/PainterNode;->v0(J)J

    move-result-wide v0

    invoke-interface {p2, p3}, LSy0;->E(I)I

    move-result p1

    invoke-static {v0, v1}, LqE;->i(J)I

    move-result p2

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->E(I)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 2

    invoke-virtual {p0}, Landroidx/compose/ui/draw/PainterNode;->s0()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    const/4 v0, 0x7

    invoke-static {p1, p3, v0}, LtE;->b(III)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/draw/PainterNode;->v0(J)J

    move-result-wide v0

    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    invoke-static {v0, v1}, LqE;->j(J)I

    move-result p2

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    return p1
.end method

.method public final r0()Lhl1;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    return-object v0
.end method

.method public final s0()Z
    .locals 4

    iget-object v0, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    invoke-virtual {v0}, Lhl1;->d()J

    move-result-wide v0

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PainterModifier(painter="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", sizeToIntrinsics=true, alignment="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Landroidx/compose/ui/draw/PainterNode;->a:Lp7;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", alpha="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/compose/ui/draw/PainterNode;->c:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", colorFilter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Landroidx/compose/ui/draw/PainterNode;->d:LDz;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final v0(J)J
    .locals 11

    invoke-static {p1, p2}, LqE;->d(J)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    invoke-static {p1, p2}, LqE;->c(J)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    invoke-static {p1, p2}, LqE;->f(J)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-static {p1, p2}, LqE;->e(J)Z

    move-result v3

    if-eqz v3, :cond_1

    move v1, v2

    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/draw/PainterNode;->s0()Z

    move-result v2

    if-nez v2, :cond_2

    if-nez v0, :cond_3

    :cond_2
    if-eqz v1, :cond_4

    :cond_3
    invoke-static {p1, p2}, LqE;->h(J)I

    move-result v5

    invoke-static {p1, p2}, LqE;->g(J)I

    move-result v7

    const/4 v8, 0x0

    const/16 v9, 0xa

    const/4 v6, 0x0

    move-wide v3, p1

    invoke-static/range {v3 .. v9}, LqE;->a(JIIIII)J

    move-result-wide p1

    return-wide p1

    :cond_4
    move-wide v0, p1

    iget-object p1, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    invoke-virtual {p1}, Lhl1;->d()J

    move-result-wide p1

    invoke-static {p1, p2}, Landroidx/compose/ui/draw/PainterNode;->u0(J)Z

    move-result v2

    const/16 v3, 0x20

    if-eqz v2, :cond_5

    shr-long v4, p1, v3

    long-to-int v2, v4

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    goto :goto_1

    :cond_5
    invoke-static {v0, v1}, LqE;->j(J)I

    move-result v2

    :goto_1
    invoke-static {p1, p2}, Landroidx/compose/ui/draw/PainterNode;->t0(J)Z

    move-result v4

    const-wide v5, 0xffffffffL

    if-eqz v4, :cond_6

    and-long/2addr p1, v5

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    goto :goto_2

    :cond_6
    invoke-static {v0, v1}, LqE;->i(J)I

    move-result p1

    :goto_2
    invoke-static {v2, v0, v1}, LtE;->g(IJ)I

    move-result p2

    invoke-static {p1, v0, v1}, LtE;->f(IJ)I

    move-result p1

    int-to-float p2, p2

    int-to-float p1, p1

    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long v7, p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    shl-long/2addr v7, v3

    and-long/2addr p1, v5

    or-long/2addr p1, v7

    invoke-virtual {p0}, Landroidx/compose/ui/draw/PainterNode;->s0()Z

    move-result v2

    if-nez v2, :cond_7

    goto/16 :goto_6

    :cond_7
    iget-object v2, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    invoke-virtual {v2}, Lhl1;->d()J

    move-result-wide v7

    invoke-static {v7, v8}, Landroidx/compose/ui/draw/PainterNode;->u0(J)Z

    move-result v2

    if-nez v2, :cond_8

    shr-long v7, p1, v3

    long-to-int v2, v7

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    goto :goto_3

    :cond_8
    iget-object v2, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    invoke-virtual {v2}, Lhl1;->d()J

    move-result-wide v7

    shr-long/2addr v7, v3

    long-to-int v2, v7

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    :goto_3
    iget-object v4, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    invoke-virtual {v4}, Lhl1;->d()J

    move-result-wide v7

    invoke-static {v7, v8}, Landroidx/compose/ui/draw/PainterNode;->t0(J)Z

    move-result v4

    if-nez v4, :cond_9

    and-long v7, p1, v5

    long-to-int v4, v7

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    goto :goto_4

    :cond_9
    iget-object v4, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    invoke-virtual {v4}, Lhl1;->d()J

    move-result-wide v7

    and-long/2addr v7, v5

    long-to-int v4, v7

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    :goto_4
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v7, v2

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v9, v2

    shl-long/2addr v7, v3

    and-long/2addr v9, v5

    or-long/2addr v7, v9

    shr-long v9, p1, v3

    long-to-int v2, v9

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v4, 0x0

    cmpg-float v2, v2, v4

    if-nez v2, :cond_a

    goto :goto_5

    :cond_a
    and-long v9, p1, v5

    long-to-int v2, v9

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    cmpg-float v2, v2, v4

    if-nez v2, :cond_b

    :goto_5
    const-wide/16 p1, 0x0

    goto :goto_6

    :cond_b
    iget-object v2, p0, Landroidx/compose/ui/draw/PainterNode;->b:LcF;

    invoke-interface {v2, v7, v8, p1, p2}, LcF;->c(JJ)J

    move-result-wide p1

    invoke-static {v7, v8, p1, p2}, Lbv2;->K(JJ)J

    move-result-wide p1

    :goto_6
    shr-long v2, p1, v3

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {v2, v0, v1}, LtE;->g(IJ)I

    move-result v2

    and-long/2addr p1, v5

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-static {p1, v0, v1}, LtE;->f(IJ)I

    move-result v4

    const/4 v5, 0x0

    const/16 v6, 0xa

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, LqE;->a(JIIIII)J

    move-result-wide p1

    return-wide p1
.end method

.method public final w0(Lhl1;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/draw/PainterNode;->painter:Lhl1;

    return-void
.end method
