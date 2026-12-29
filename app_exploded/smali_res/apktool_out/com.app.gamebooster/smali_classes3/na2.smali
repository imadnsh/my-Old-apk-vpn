.class public final Lna2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Lol;

.field public final c:LS;

.field public d:Lna2;

.field public e:J

.field public f:J

.field public g:J

.field public final synthetic h:Loa2;


# direct methods
.method public constructor <init>(Loa2;ILol;LS;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lna2;->h:Loa2;

    iput p2, p0, Lna2;->a:I

    iput-object p3, p0, Lna2;->b:Lol;

    iput-object p4, p0, Lna2;->c:LS;

    const-wide/high16 p1, -0x8000000000000000L

    iput-wide p1, p0, Lna2;->g:J

    return-void
.end method


# virtual methods
.method public final a(JJJJ[F)V
    .locals 14

    iget-object v0, p0, Lna2;->h:Loa2;

    iget-wide v10, v0, Loa2;->f:J

    const/4 v0, 0x2

    iget-object v13, p0, Lna2;->b:Lol;

    invoke-static {v13, v0}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v0

    invoke-static {v13}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v2

    if-nez v2, :cond_0

    const/4 v0, 0x0

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    if-eq v2, v0, :cond_1

    const/16 v2, 0x20

    shr-long v3, p1, v2

    long-to-int v3, v3

    int-to-float v3, v3

    const-wide v4, 0xffffffffL

    and-long v6, p1, v4

    long-to-int v6, v6

    int-to-float v6, v6

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v7, v3

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    move/from16 p3, v2

    int-to-long v2, v3

    shl-long v6, v7, p3

    and-long/2addr v2, v4

    or-long/2addr v2, v6

    iget-wide v6, v0, Leo1;->c:J

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v0, v2, v3}, Lk91;->A(LYI0;J)J

    move-result-wide v0

    invoke-static {v0, v1}, LFB1;->A0(J)J

    move-result-wide v2

    new-instance v1, LqG1;

    shr-long v8, v2, p3

    long-to-int v0, v8

    shr-long v8, v6, p3

    long-to-int v8, v8

    add-int/2addr v0, v8

    and-long v8, v2, v4

    long-to-int v8, v8

    and-long/2addr v6, v4

    long-to-int v6, v6

    add-int/2addr v8, v6

    int-to-long v6, v0

    shl-long v6, v6, p3

    int-to-long v8, v8

    and-long/2addr v4, v8

    or-long/2addr v4, v6

    move-wide/from16 v6, p5

    move-wide/from16 v8, p7

    move-object/from16 v12, p9

    invoke-direct/range {v1 .. v13}, LqG1;-><init>(JJJJJ[FLol;)V

    :goto_0
    move-object v0, v1

    goto :goto_1

    :cond_1
    new-instance v1, LqG1;

    move-wide v2, p1

    move-wide/from16 v4, p3

    move-wide/from16 v6, p5

    move-wide/from16 v8, p7

    move-object/from16 v12, p9

    invoke-direct/range {v1 .. v13}, LqG1;-><init>(JJJJJ[FLol;)V

    goto :goto_0

    :goto_1
    if-nez v0, :cond_2

    return-void

    :cond_2
    iget-object v1, p0, Lna2;->c:LS;

    invoke-virtual {v1, v0}, LS;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final b()V
    .locals 9

    iget-object v0, p0, Lna2;->h:Loa2;

    iget-object v1, v0, Loa2;->a:Lp31;

    iget v2, p0, Lna2;->a:I

    invoke-virtual {v1, v2}, Lp31;->g(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lna2;

    const/4 v4, 0x0

    if-nez v3, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    iget-object v0, p0, Lna2;->d:Lna2;

    iput-object v4, p0, Lna2;->d:Lna2;

    if-eqz v0, :cond_1

    invoke-virtual {v1, v2}, Lp31;->d(I)I

    move-result v3

    iget-object v4, v1, Lwx0;->c:[Ljava/lang/Object;

    aget-object v5, v4, v3

    iget-object v1, v1, Lwx0;->b:[I

    aput v2, v1, v3

    aput-object v0, v4, v3

    return-void

    :cond_1
    iget-object v0, p0, Lna2;->b:Lol;

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-boolean v1, v0, Landroidx/compose/ui/node/LayoutNode;->h:Z

    if-eqz v1, :cond_7

    invoke-static {v0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getRectManager()LkE1;

    move-result-object v1

    iget-object v1, v1, LkE1;->a:LH9;

    iget v0, v0, Landroidx/compose/ui/node/LayoutNode;->b:I

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, LH9;->w(IZ)V

    return-void

    :cond_2
    invoke-virtual {v1, v2}, Lp31;->d(I)I

    move-result v5

    iget-object v6, v1, Lwx0;->c:[Ljava/lang/Object;

    aget-object v7, v6, v5

    iget-object v1, v1, Lwx0;->b:[I

    aput v2, v1, v5

    aput-object v3, v6, v5

    :goto_0
    iget-object v1, v3, Lna2;->d:Lna2;

    if-nez v1, :cond_8

    :goto_1
    iget-object v1, v0, Loa2;->b:Lna2;

    if-ne v1, p0, :cond_3

    iget-object v1, v1, Lna2;->d:Lna2;

    iput-object v1, v0, Loa2;->b:Lna2;

    iput-object v4, p0, Lna2;->d:Lna2;

    return-void

    :cond_3
    if-eqz v1, :cond_4

    iget-object v0, v1, Lna2;->d:Lna2;

    goto :goto_2

    :cond_4
    move-object v0, v4

    :goto_2
    move-object v8, v1

    move-object v1, v0

    move-object v0, v8

    if-eqz v1, :cond_7

    if-ne v1, p0, :cond_6

    if-eqz v0, :cond_5

    iget-object v1, v1, Lna2;->d:Lna2;

    iput-object v1, v0, Lna2;->d:Lna2;

    :cond_5
    iput-object v4, p0, Lna2;->d:Lna2;

    return-void

    :cond_6
    iget-object v0, v1, Lna2;->d:Lna2;

    goto :goto_2

    :cond_7
    return-void

    :cond_8
    if-ne v1, p0, :cond_9

    iget-object v0, p0, Lna2;->d:Lna2;

    iput-object v0, v3, Lna2;->d:Lna2;

    iput-object v4, p0, Lna2;->d:Lna2;

    return-void

    :cond_9
    move-object v3, v1

    goto :goto_0
.end method
