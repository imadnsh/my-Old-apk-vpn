.class public abstract LWP;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LAq1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LAq1;

    const/16 v1, 0xe

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    sget-object v3, LKO1;->a:LKO1;

    invoke-direct {v0, v1, v3, v2}, LAq1;-><init>(ZLKO1;Z)V

    sput-object v0, LWP;->a:LAq1;

    return-void
.end method

.method public static final a(Lq72;Lb72;LXB;I)V
    .locals 6

    move-object v3, p2

    check-cast v3, LfC;

    const p2, 0x71816bae

    invoke-virtual {v3, p2}, LfC;->a0(I)LfC;

    invoke-virtual {v3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p2

    const/4 v0, 0x4

    if-eqz p2, :cond_0

    move p2, v0

    goto :goto_0

    :cond_0
    const/4 p2, 0x2

    :goto_0
    or-int/2addr p2, p3

    invoke-virtual {v3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr p2, v1

    and-int/lit8 v1, p2, 0x13

    const/16 v2, 0x12

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eq v1, v2, :cond_2

    move v1, v4

    goto :goto_2

    :cond_2
    move v1, v5

    :goto_2
    and-int/lit8 v2, p2, 0x1

    invoke-virtual {v3, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_7

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v1, v2, :cond_3

    const v1, -0x3c2b7b58

    invoke-virtual {v3, v1}, LfC;->Y(I)V

    sget-object v1, LP8;->b:LD02;

    invoke-virtual {v3, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v3, v5}, LfC;->p(Z)V

    goto :goto_3

    :cond_3
    const v1, -0x3c2abb88

    invoke-virtual {v3, v1}, LfC;->Y(I)V

    invoke-virtual {v3, v5}, LfC;->p(Z)V

    const/4 v1, 0x0

    :goto_3
    invoke-virtual {v3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    and-int/lit8 p2, p2, 0xe

    if-eq p2, v0, :cond_4

    move v4, v5

    :cond_4
    or-int p2, v2, v4

    invoke-virtual {v3, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr p2, v0

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_5

    sget-object p2, LWB;->a:LZ81;

    if-ne v0, p2, :cond_6

    :cond_5
    new-instance v0, LIb;

    const/4 p2, 0x5

    invoke-direct {v0, p1, v1, p0, p2}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v3, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    move-object v2, v0

    check-cast v2, Lkotlin/jvm/functions/Function1;

    const/4 v4, 0x0

    const/4 v5, 0x3

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static/range {v0 .. v5}, LtF;->b(Lh11;LnF;Lkotlin/jvm/functions/Function1;LXB;II)V

    goto :goto_4

    :cond_7
    invoke-virtual {v3}, LfC;->R()V

    :goto_4
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_8

    new-instance v0, Lhq;

    const/4 v1, 0x5

    invoke-direct {v0, p0, p1, p3, v1}, Lhq;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method

.method public static final b(IJLXB;I)V
    .locals 20

    move-wide/from16 v4, p1

    move-object/from16 v0, p3

    check-cast v0, LfC;

    const v1, -0x49eca00d

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, p4, 0x6

    const/4 v2, 0x4

    if-nez v1, :cond_1

    move/from16 v1, p0

    invoke-virtual {v0, v1}, LfC;->d(I)Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int v3, p4, v3

    goto :goto_1

    :cond_1
    move/from16 v1, p0

    move/from16 v3, p4

    :goto_1
    and-int/lit8 v6, p4, 0x30

    const/16 v7, 0x20

    if-nez v6, :cond_3

    invoke-virtual {v0, v4, v5}, LfC;->e(J)Z

    move-result v6

    if-eqz v6, :cond_2

    move v6, v7

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v3, v6

    :cond_3
    and-int/lit8 v6, v3, 0x13

    const/16 v8, 0x12

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eq v6, v8, :cond_4

    move v6, v9

    goto :goto_3

    :cond_4
    move v6, v10

    :goto_3
    and-int/lit8 v8, v3, 0x1

    invoke-virtual {v0, v8, v6}, LfC;->O(IZ)Z

    move-result v6

    if-eqz v6, :cond_d

    sget-object v6, LP8;->b:LD02;

    invoke-virtual {v0, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/content/Context;

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    and-int/lit8 v11, v3, 0xe

    if-ne v11, v2, :cond_5

    move v2, v9

    goto :goto_4

    :cond_5
    move v2, v10

    :goto_4
    or-int/2addr v2, v8

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    const/4 v11, -0x1

    sget-object v12, LWB;->a:LZ81;

    if-nez v2, :cond_6

    if-ne v8, v12, :cond_7

    :cond_6
    filled-new-array {v1}, [I

    move-result-object v2

    invoke-virtual {v6, v2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v2

    invoke-virtual {v2, v10, v11}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v0, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v2

    if-ne v2, v11, :cond_8

    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_e

    new-instance v0, LUP;

    const/4 v3, 0x0

    move/from16 v2, p4

    invoke-direct/range {v0 .. v5}, LUP;-><init>(IIIJ)V

    :goto_5
    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_8
    invoke-static {v2, v0, v10}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v14

    and-int/lit8 v1, v3, 0x70

    if-ne v1, v7, :cond_9

    goto :goto_6

    :cond_9
    move v9, v10

    :goto_6
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v9, :cond_a

    if-ne v1, v12, :cond_c

    :cond_a
    const-wide/16 v1, 0x10

    cmp-long v1, v4, v1

    if-nez v1, :cond_b

    const/4 v1, 0x0

    goto :goto_7

    :cond_b
    new-instance v1, LPo;

    const/4 v2, 0x5

    invoke-direct {v1, v4, v5, v2}, LPo;-><init>(JI)V

    :goto_7
    invoke-virtual {v0, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    move-object/from16 v18, v1

    check-cast v18, LDz;

    sget-object v1, Le11;->a:Le11;

    sget v2, LpF;->j:F

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v13

    const/16 v17, 0x0

    const/16 v19, 0x16

    const/4 v15, 0x0

    sget-object v16, LaF;->b:LwN;

    invoke-static/range {v13 .. v19}, Landroidx/compose/ui/draw/a;->a(Lh11;Lhl1;Lp7;LcF;FLDz;I)Lh11;

    move-result-object v1

    invoke-static {v1, v0, v10}, Lbq;->a(Lh11;LXB;I)V

    goto :goto_8

    :cond_d
    invoke-virtual {v0}, LfC;->R()V

    :goto_8
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_e

    new-instance v0, LUP;

    const/4 v3, 0x1

    move/from16 v1, p0

    move/from16 v2, p4

    invoke-direct/range {v0 .. v5}, LUP;-><init>(IIIJ)V

    goto :goto_5

    :cond_e
    return-void
.end method

.method public static final c(Lq72;Lc72;Lte0;LXB;I)V
    .locals 9

    move-object v4, p3

    check-cast v4, LfC;

    const p3, -0x799dedcc

    invoke-virtual {v4, p3}, LfC;->a0(I)LfC;

    and-int/lit8 p3, p4, 0x6

    const/4 v0, 0x4

    if-nez p3, :cond_2

    and-int/lit8 p3, p4, 0x8

    if-nez p3, :cond_0

    invoke-virtual {v4, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    goto :goto_0

    :cond_0
    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p3

    :goto_0
    if-eqz p3, :cond_1

    move p3, v0

    goto :goto_1

    :cond_1
    const/4 p3, 0x2

    :goto_1
    or-int/2addr p3, p4

    goto :goto_2

    :cond_2
    move p3, p4

    :goto_2
    and-int/lit8 v1, p4, 0x30

    const/16 v2, 0x20

    if-nez v1, :cond_5

    and-int/lit8 v1, p4, 0x40

    if-nez v1, :cond_3

    invoke-virtual {v4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_3

    :cond_3
    invoke-virtual {v4, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    :goto_3
    if-eqz v1, :cond_4

    move v1, v2

    goto :goto_4

    :cond_4
    const/16 v1, 0x10

    :goto_4
    or-int/2addr p3, v1

    :cond_5
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_7

    invoke-virtual {v4, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x100

    goto :goto_5

    :cond_6
    const/16 v1, 0x80

    :goto_5
    or-int/2addr p3, v1

    :cond_7
    and-int/lit16 v1, p3, 0x93

    const/16 v3, 0x92

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eq v1, v3, :cond_8

    move v1, v6

    goto :goto_6

    :cond_8
    move v1, v5

    :goto_6
    and-int/lit8 v3, p3, 0x1

    invoke-virtual {v4, v3, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_11

    and-int/lit8 v1, p3, 0x70

    if-eq v1, v2, :cond_a

    and-int/lit8 v1, p3, 0x40

    if-eqz v1, :cond_9

    invoke-virtual {v4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    goto :goto_7

    :cond_9
    move v1, v5

    goto :goto_8

    :cond_a
    :goto_7
    move v1, v6

    :goto_8
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LWB;->a:LZ81;

    if-nez v1, :cond_b

    if-ne v2, v3, :cond_c

    :cond_b
    new-instance v2, LrV0;

    new-instance v1, LK71;

    new-instance v7, LV9;

    const/16 v8, 0xa

    invoke-direct {v7, v8, p1, p2}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v1, v7, v8}, LK71;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v2, v1}, LrV0;-><init>(LK71;)V

    invoke-virtual {v4, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v2, LrV0;

    and-int/lit8 v1, p3, 0xe

    if-eq v1, v0, :cond_d

    and-int/lit8 p3, p3, 0x8

    if-eqz p3, :cond_e

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_e

    :cond_d
    move v5, v6

    :cond_e
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object p3

    if-nez v5, :cond_f

    if-ne p3, v3, :cond_10

    :cond_f
    new-instance p3, LfG;

    const/4 v0, 0x3

    invoke-direct {p3, p0, v0}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v4, p3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_10
    move-object v1, p3

    check-cast v1, Lte0;

    new-instance p3, Lhq;

    const/4 v0, 0x6

    invoke-direct {p3, v0, p1, p0}, Lhq;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const v0, 0x4e63add6    # 9.5495514E8f

    invoke-static {v0, p3, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0xd80

    const/4 v6, 0x0

    move-object v0, v2

    sget-object v2, LWP;->a:LAq1;

    invoke-static/range {v0 .. v6}, Lya;->a(Lzq1;Lte0;LAq1;LwB;LXB;II)V

    goto :goto_9

    :cond_11
    invoke-virtual {v4}, LfC;->R()V

    :goto_9
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_12

    new-instance v0, LKa;

    const/4 v5, 0x5

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LKa;-><init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_12
    return-void
.end method

.method public static final d(Lh11;LwB;LXB;I)V
    .locals 3

    check-cast p2, LfC;

    const v0, 0x52f9d6eb

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    if-eq v1, v2, :cond_4

    const/4 v1, 0x1

    goto :goto_3

    :cond_4
    const/4 v1, 0x0

    :goto_3
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p2, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_5

    sget-object v1, Lo72;->a:LYC;

    and-int/lit8 v2, v0, 0xe

    or-int/lit16 v2, v2, 0x1b0

    shl-int/lit8 v0, v0, 0x6

    and-int/lit16 v0, v0, 0x1c00

    or-int/2addr v0, v2

    invoke-static {p0, v1, p1, p2, v0}, Lbv2;->b(Lh11;Ldv1;LwB;LXB;I)V

    goto :goto_4

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    :goto_4
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_6

    new-instance v0, LZa;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, p3, v1}, LZa;-><init>(Lh11;LwB;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method
