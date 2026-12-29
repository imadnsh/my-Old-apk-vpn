.class public final LBL0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/lang/Object;

.field public final i:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, LXL1;->a:[J

    .line 3
    new-instance v0, LO31;

    invoke-direct {v0}, LO31;-><init>()V

    .line 4
    iput-object v0, p0, LBL0;->a:Ljava/lang/Object;

    .line 5
    sget-object v0, LYL1;->a:LP31;

    .line 6
    new-instance v0, LP31;

    invoke-direct {v0}, LP31;-><init>()V

    .line 7
    iput-object v0, p0, LBL0;->c:Ljava/lang/Object;

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LBL0;->d:Ljava/lang/Object;

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LBL0;->e:Ljava/lang/Object;

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LBL0;->f:Ljava/lang/Object;

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LBL0;->g:Ljava/lang/Object;

    .line 12
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LBL0;->h:Ljava/lang/Object;

    .line 13
    new-instance v0, LyL0;

    invoke-direct {v0, p0}, LyL0;-><init>(LBL0;)V

    iput-object v0, p0, LBL0;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LMR;Lq41;LlM;LQU1;LBm2;LRn;LZR;Lrg2;Ljava/util/List;)V
    .locals 1

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containingDeclaration"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "versionRequirementTable"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "metadataVersion"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeParameters"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    iput-object p1, p0, LBL0;->a:Ljava/lang/Object;

    .line 16
    iput-object p2, p0, LBL0;->b:Ljava/lang/Object;

    .line 17
    iput-object p3, p0, LBL0;->c:Ljava/lang/Object;

    .line 18
    iput-object p4, p0, LBL0;->d:Ljava/lang/Object;

    .line 19
    iput-object p5, p0, LBL0;->e:Ljava/lang/Object;

    .line 20
    iput-object p6, p0, LBL0;->f:Ljava/lang/Object;

    .line 21
    iput-object p7, p0, LBL0;->g:Ljava/lang/Object;

    .line 22
    new-instance p1, Lrg2;

    .line 23
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p4, "Deserializer for \""

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {p3}, LlM;->getName()Lo41;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p3, 0x22

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p5

    if-eqz p7, :cond_1

    .line 24
    invoke-interface {p7}, LZR;->f()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_0

    goto :goto_1

    :cond_0
    :goto_0
    move-object p6, p2

    move-object p3, p8

    move-object p4, p9

    move-object p2, p0

    goto :goto_2

    :cond_1
    :goto_1
    const-string p2, "[container not found]"

    goto :goto_0

    .line 25
    :goto_2
    invoke-direct/range {p1 .. p6}, Lrg2;-><init>(LBL0;Lrg2;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    iput-object p1, p2, LBL0;->h:Ljava/lang/Object;

    .line 26
    new-instance p1, LVY0;

    invoke-direct {p1, p0}, LVY0;-><init>(LBL0;)V

    iput-object p1, p2, LBL0;->i:Ljava/lang/Object;

    return-void
.end method

.method public static synthetic b(LBL0;LoM;Ljava/util/List;)LBL0;
    .locals 8

    iget-object v0, p0, LBL0;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lq41;

    iget-object v0, p0, LBL0;->d:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LQU1;

    iget-object v0, p0, LBL0;->e:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, LBm2;

    iget-object v0, p0, LBL0;->f:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, LRn;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-virtual/range {v1 .. v7}, LBL0;->a(LlM;Ljava/util/List;Lq41;LQU1;LBm2;LRn;)LBL0;

    move-result-object p0

    return-object p0
.end method

.method public static g([ILIL0;)I
    .locals 5

    invoke-interface {p1}, LIL0;->l()I

    move-result v0

    invoke-interface {p1}, LIL0;->c()I

    move-result v1

    add-int/2addr v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v0, v1, :cond_0

    aget v3, p0, v0

    invoke-interface {p1}, LIL0;->g()I

    move-result v4

    add-int/2addr v4, v3

    aput v4, p0, v0

    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return v2
.end method


# virtual methods
.method public a(LlM;Ljava/util/List;Lq41;LQU1;LBm2;LRn;)LBL0;
    .locals 10

    move-object/from16 v6, p6

    const-string v0, "typeParameterProtos"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "versionRequirementTable"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "metadataVersion"

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LBL0;

    iget-object v1, p0, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget v2, v6, LRn;->b:I

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    iget v4, v6, LRn;->c:I

    const/4 v5, 0x4

    if-ge v4, v5, :cond_1

    :cond_0
    if-le v2, v3, :cond_2

    :cond_1
    :goto_0
    move-object v5, p5

    goto :goto_1

    :cond_2
    iget-object p5, p0, LBL0;->e:Ljava/lang/Object;

    check-cast p5, LBm2;

    goto :goto_0

    :goto_1
    iget-object p5, p0, LBL0;->g:Ljava/lang/Object;

    move-object v7, p5

    check-cast v7, LZR;

    iget-object p5, p0, LBL0;->h:Ljava/lang/Object;

    move-object v8, p5

    check-cast v8, Lrg2;

    move-object v3, p1

    move-object v9, p2

    move-object v2, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v9}, LBL0;-><init>(LMR;Lq41;LlM;LQU1;LBm2;LRn;LZR;Lrg2;Ljava/util/List;)V

    return-object v0
.end method

.method public c(ILjava/lang/Object;)V
    .locals 0

    iget-object p1, p0, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LO31;

    invoke-virtual {p1, p2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, LGD0;->s(Ljava/lang/Object;)V

    return-void
.end method

.method public d()J
    .locals 2

    iget-object v0, p0, LBL0;->h:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-gtz v1, :cond_0

    const-wide/16 v0, 0x0

    return-wide v0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LGD0;->s(Ljava/lang/Object;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public e(IILjava/util/ArrayList;LH9;LA;ZIZII)V
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    iget-object v3, v0, LBL0;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    iget-object v4, v0, LBL0;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    iget-object v5, v0, LBL0;->c:Ljava/lang/Object;

    check-cast v5, LP31;

    iget-object v6, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v6, LO31;

    iget-object v7, v0, LBL0;->g:Ljava/lang/Object;

    check-cast v7, Ljava/util/ArrayList;

    iget-object v8, v0, LBL0;->f:Ljava/lang/Object;

    check-cast v8, Ljava/util/ArrayList;

    iget-object v9, v0, LBL0;->b:Ljava/lang/Object;

    check-cast v9, LH9;

    iput-object v2, v0, LBL0;->b:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v10

    const/4 v12, 0x0

    :goto_0
    if-ge v12, v10, :cond_1

    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LIL0;

    invoke-interface {v13}, LIL0;->d()I

    move-result v14

    const/4 v15, 0x0

    :goto_1
    if-ge v15, v14, :cond_0

    invoke-interface {v13, v15}, LIL0;->h(I)Ljava/lang/Object;

    add-int/lit8 v15, v15, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v12, v12, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v6}, LO31;->i()Z

    move-result v10

    if-eqz v10, :cond_2

    invoke-virtual {v0}, LBL0;->f()V

    return-void

    :cond_2
    invoke-static {v1}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LIL0;

    if-nez p6, :cond_4

    if-nez p8, :cond_3

    goto :goto_2

    :cond_3
    const/4 v12, 0x0

    goto :goto_3

    :cond_4
    :goto_2
    const/4 v12, 0x1

    :goto_3
    iget-object v13, v6, LO31;->b:[Ljava/lang/Object;

    iget-object v14, v6, LO31;->a:[J

    array-length v15, v14

    add-int/lit8 v15, v15, -0x2

    const-wide/16 v16, 0x80

    const-wide/16 v18, 0xff

    const/16 v20, 0x7

    const-wide v21, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    move/from16 p5, v12

    if-ltz v15, :cond_8

    const/4 v10, 0x0

    :goto_4
    const/16 p8, 0x8

    aget-wide v11, v14, v10

    move-object/from16 p9, v13

    move-object/from16 p10, v14

    not-long v13, v11

    shl-long v13, v13, v20

    and-long/2addr v13, v11

    and-long v13, v13, v21

    cmp-long v13, v13, v21

    if-eqz v13, :cond_7

    sub-int v13, v10, v15

    not-int v13, v13

    ushr-int/lit8 v13, v13, 0x1f

    rsub-int/lit8 v13, v13, 0x8

    move-wide/from16 v23, v11

    const/4 v11, 0x0

    :goto_5
    if-ge v11, v13, :cond_6

    and-long v25, v23, v18

    cmp-long v12, v25, v16

    if-gez v12, :cond_5

    shl-int/lit8 v12, v10, 0x3

    add-int/2addr v12, v11

    aget-object v12, p9, v12

    invoke-virtual {v5, v12}, LP31;->a(Ljava/lang/Object;)Z

    :cond_5
    shr-long v23, v23, p8

    add-int/lit8 v11, v11, 0x1

    goto :goto_5

    :cond_6
    move/from16 v11, p8

    if-ne v13, v11, :cond_8

    :cond_7
    if-eq v10, v15, :cond_8

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v13, p9

    move-object/from16 v14, p10

    goto :goto_4

    :cond_8
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v10

    const/4 v11, 0x0

    :goto_6
    if-ge v11, v10, :cond_a

    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LIL0;

    invoke-interface {v12}, LIL0;->getKey()Ljava/lang/Object;

    move-result-object v13

    invoke-virtual {v5, v13}, LP31;->l(Ljava/lang/Object;)Z

    invoke-interface {v12}, LIL0;->d()I

    move-result v13

    const/4 v14, 0x0

    :goto_7
    if-ge v14, v13, :cond_9

    invoke-interface {v12, v14}, LIL0;->h(I)Ljava/lang/Object;

    add-int/lit8 v14, v14, 0x1

    goto :goto_7

    :cond_9
    invoke-interface {v12}, LIL0;->getKey()Ljava/lang/Object;

    move-result-object v12

    iget-object v13, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v13, LO31;

    invoke-virtual {v13, v12}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    invoke-static {v12}, LGD0;->s(Ljava/lang/Object;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_6

    :cond_a
    move/from16 v11, p7

    new-array v10, v11, [I

    const/4 v11, 0x0

    if-eqz p5, :cond_10

    if-eqz v9, :cond_10

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v12

    if-nez v12, :cond_d

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v12

    const/4 v13, 0x1

    if-le v12, v13, :cond_b

    new-instance v12, LAL0;

    const/4 v13, 0x2

    invoke-direct {v12, v9, v13}, LAL0;-><init>(LH9;I)V

    invoke-static {v4, v12}, Lxz;->w0(Ljava/util/List;Ljava/util/Comparator;)V

    :cond_b
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v12

    if-gtz v12, :cond_c

    const/4 v12, 0x0

    invoke-static {v12, v10}, Lli;->r0(I[I)V

    goto :goto_8

    :cond_c
    const/4 v12, 0x0

    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIL0;

    invoke-static {v10, v1}, LBL0;->g([ILIL0;)I

    invoke-interface {v1}, LIL0;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v6, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, LGD0;->s(Ljava/lang/Object;)V

    invoke-interface {v1, v12}, LIL0;->k(I)J

    throw v11

    :cond_d
    :goto_8
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v12

    if-nez v12, :cond_10

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v12

    const/4 v13, 0x1

    if-le v12, v13, :cond_e

    new-instance v12, LAL0;

    const/4 v13, 0x0

    invoke-direct {v12, v9, v13}, LAL0;-><init>(LH9;I)V

    invoke-static {v3, v12}, Lxz;->w0(Ljava/util/List;Ljava/util/Comparator;)V

    :cond_e
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v9

    if-gtz v9, :cond_f

    const/4 v12, 0x0

    invoke-static {v12, v10}, Lli;->r0(I[I)V

    goto :goto_9

    :cond_f
    const/4 v12, 0x0

    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIL0;

    invoke-static {v10, v1}, LBL0;->g([ILIL0;)I

    invoke-interface {v1}, LIL0;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v6, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, LGD0;->s(Ljava/lang/Object;)V

    invoke-interface {v1, v12}, LIL0;->k(I)J

    throw v11

    :cond_10
    :goto_9
    iget-object v9, v5, LP31;->b:[Ljava/lang/Object;

    iget-object v12, v5, LP31;->a:[J

    array-length v13, v12

    add-int/lit8 v13, v13, -0x2

    if-ltz v13, :cond_14

    move-object/from16 p5, v11

    move-object v15, v12

    const/4 v14, 0x0

    :goto_a
    aget-wide v11, v15, v14

    move-object/from16 p9, v3

    move-object/from16 p10, v4

    not-long v3, v11

    shl-long v3, v3, v20

    and-long/2addr v3, v11

    and-long v3, v3, v21

    cmp-long v3, v3, v21

    if-eqz v3, :cond_13

    sub-int v3, v14, v13

    not-int v3, v3

    ushr-int/lit8 v3, v3, 0x1f

    const/16 v4, 0x8

    rsub-int/lit8 v3, v3, 0x8

    const/4 v4, 0x0

    :goto_b
    if-ge v4, v3, :cond_12

    and-long v23, v11, v18

    cmp-long v23, v23, v16

    if-gez v23, :cond_11

    shl-int/lit8 v23, v14, 0x3

    add-int v23, v23, v4

    aget-object v0, v9, v23

    invoke-virtual {v6, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LGD0;->s(Ljava/lang/Object;)V

    :cond_11
    const/16 v0, 0x8

    shr-long/2addr v11, v0

    add-int/lit8 v4, v4, 0x1

    move-object/from16 v0, p0

    goto :goto_b

    :cond_12
    const/16 v0, 0x8

    if-ne v3, v0, :cond_15

    goto :goto_c

    :cond_13
    const/16 v0, 0x8

    :goto_c
    if-eq v14, v13, :cond_15

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v0, p0

    move-object/from16 v3, p9

    move-object/from16 v4, p10

    goto :goto_a

    :cond_14
    move-object/from16 p9, v3

    move-object/from16 p10, v4

    move-object/from16 p5, v11

    :cond_15
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_19

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v13, 0x1

    if-le v0, v13, :cond_16

    new-instance v0, LAL0;

    const/4 v3, 0x3

    invoke-direct {v0, v2, v3}, LAL0;-><init>(LH9;I)V

    invoke-static {v8, v0}, Lxz;->w0(Ljava/util/List;Ljava/util/Comparator;)V

    :cond_16
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_18

    const/4 v12, 0x0

    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIL0;

    invoke-interface {v0}, LIL0;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v6, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, LGD0;->s(Ljava/lang/Object;)V

    invoke-static {v10, v0}, LBL0;->g([ILIL0;)I

    if-eqz p6, :cond_17

    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIL0;

    invoke-interface {v0, v12}, LIL0;->k(I)J

    :cond_17
    throw p5

    :cond_18
    const/4 v12, 0x0

    invoke-static {v12, v10}, Lli;->r0(I[I)V

    :cond_19
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1b

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v13, 0x1

    if-le v0, v13, :cond_1a

    new-instance v0, LAL0;

    const/4 v3, 0x1

    invoke-direct {v0, v2, v3}, LAL0;-><init>(LH9;I)V

    invoke-static {v7, v0}, Lxz;->w0(Ljava/util/List;Ljava/util/Comparator;)V

    :cond_1a
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-gtz v0, :cond_1c

    :cond_1b
    const/4 v12, 0x0

    goto :goto_d

    :cond_1c
    const/4 v12, 0x0

    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIL0;

    invoke-interface {v0}, LIL0;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v6, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1}, LGD0;->s(Ljava/lang/Object;)V

    invoke-static {v10, v0}, LBL0;->g([ILIL0;)I

    throw p5

    :goto_d
    invoke-static {v8}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    invoke-virtual {v1, v12, v8}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual/range {p10 .. p10}, Ljava/util/ArrayList;->clear()V

    invoke-virtual/range {p9 .. p9}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v5}, LP31;->b()V

    return-void
.end method

.method public f()V
    .locals 15

    iget-object v0, p0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LO31;

    invoke-virtual {v0}, LO31;->j()Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, v0, LO31;->c:[Ljava/lang/Object;

    iget-object v2, v0, LO31;->a:[J

    array-length v3, v2

    add-int/lit8 v3, v3, -0x2

    if-ltz v3, :cond_3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    aget-wide v6, v2, v5

    not-long v8, v6

    const/4 v10, 0x7

    shl-long/2addr v8, v10

    and-long/2addr v8, v6

    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v8, v10

    cmp-long v8, v8, v10

    if-eqz v8, :cond_2

    sub-int v8, v5, v3

    not-int v8, v8

    ushr-int/lit8 v8, v8, 0x1f

    const/16 v9, 0x8

    rsub-int/lit8 v8, v8, 0x8

    move v10, v4

    :goto_1
    if-ge v10, v8, :cond_1

    const-wide/16 v11, 0xff

    and-long/2addr v11, v6

    const-wide/16 v13, 0x80

    cmp-long v11, v11, v13

    if-ltz v11, :cond_0

    shr-long/2addr v6, v9

    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_0
    shl-int/lit8 v0, v5, 0x3

    add-int/2addr v0, v10

    aget-object v0, v1, v0

    invoke-static {v0}, LGD0;->s(Ljava/lang/Object;)V

    const/4 v0, 0x0

    throw v0

    :cond_1
    if-ne v8, v9, :cond_3

    :cond_2
    if-eq v5, v3, :cond_3

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {v0}, LO31;->a()V

    :cond_4
    return-void
.end method
