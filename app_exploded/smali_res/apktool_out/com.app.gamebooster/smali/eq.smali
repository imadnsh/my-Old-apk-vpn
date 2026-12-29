.class public final Leq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# instance fields
.field public final a:Lp7;

.field public final b:Z


# direct methods
.method public constructor <init>(ZLp7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Leq;->a:Lp7;

    iput-boolean p1, p0, Leq;->b:Z

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, Leq;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Leq;

    iget-object v0, p0, Leq;->a:Lp7;

    iget-object v1, p1, Leq;->a:Lp7;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-boolean v0, p0, Leq;->b:Z

    iget-boolean p1, p1, Leq;->b:Z

    if-eq v0, p1, :cond_3

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_3
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Leq;->a:Lp7;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Leq;->b:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 16

    move-object/from16 v3, p1

    move-object/from16 v2, p2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    sget-object v7, Lt00;->a:Lt00;

    if-eqz v0, :cond_0

    invoke-static/range {p3 .. p4}, LqE;->j(J)I

    move-result v0

    invoke-static/range {p3 .. p4}, LqE;->i(J)I

    move-result v1

    new-instance v2, LEb;

    const/16 v4, 0x1d

    invoke-direct {v2, v4}, LEb;-><init>(I)V

    invoke-interface {v3, v0, v1, v7, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v0

    return-object v0

    :cond_0
    move-object/from16 v6, p0

    iget-boolean v0, v6, Leq;->b:Z

    if-eqz v0, :cond_1

    move-wide/from16 v0, p3

    goto :goto_0

    :cond_1
    const-wide v0, -0x1fffffffdL

    and-long v0, p3, v0

    :goto_0
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-ne v4, v8, :cond_8

    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiX0;

    invoke-interface {v2}, LSy0;->t()Ljava/lang/Object;

    move-result-object v4

    instance-of v10, v4, LYp;

    if-eqz v10, :cond_2

    move-object v5, v4

    check-cast v5, LYp;

    :cond_2
    if-eqz v5, :cond_3

    iget-boolean v4, v5, LYp;->b:Z

    goto :goto_1

    :cond_3
    move v4, v9

    :goto_1
    if-nez v4, :cond_4

    invoke-interface {v2, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object v0

    invoke-static/range {p3 .. p4}, LqE;->j(J)I

    move-result v1

    iget v4, v0, Leo1;->a:I

    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static/range {p3 .. p4}, LqE;->i(J)I

    move-result v4

    iget v5, v0, Leo1;->b:I

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    :goto_2
    move v5, v4

    move v4, v1

    move-object v1, v0

    goto :goto_5

    :cond_4
    invoke-static/range {p3 .. p4}, LqE;->j(J)I

    move-result v1

    invoke-static/range {p3 .. p4}, LqE;->i(J)I

    move-result v4

    invoke-static/range {p3 .. p4}, LqE;->j(J)I

    move-result v0

    invoke-static/range {p3 .. p4}, LqE;->i(J)I

    move-result v5

    if-ltz v0, :cond_5

    move v10, v8

    goto :goto_3

    :cond_5
    move v10, v9

    :goto_3
    if-ltz v5, :cond_6

    goto :goto_4

    :cond_6
    move v8, v9

    :goto_4
    and-int/2addr v8, v10

    if-nez v8, :cond_7

    const-string v8, "width and height must be >= 0"

    invoke-static {v8}, Luw0;->a(Ljava/lang/String;)V

    :cond_7
    invoke-static {v0, v0, v5, v5}, LtE;->h(IIII)J

    move-result-wide v8

    invoke-interface {v2, v8, v9}, LiX0;->P(J)Leo1;

    move-result-object v0

    goto :goto_2

    :goto_5
    new-instance v0, Lcq;

    invoke-direct/range {v0 .. v6}, Lcq;-><init>(Leo1;LiX0;LpX0;IILeq;)V

    invoke-interface {v3, v4, v5, v7, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v0

    return-object v0

    :cond_8
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    new-array v4, v4, [Leo1;

    move-object v6, v4

    new-instance v4, LWE1;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    invoke-static/range {p3 .. p4}, LqE;->j(J)I

    move-result v10

    iput v10, v4, LWE1;->a:I

    move-object v10, v5

    new-instance v5, LWE1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    invoke-static/range {p3 .. p4}, LqE;->i(J)I

    move-result v11

    iput v11, v5, LWE1;->a:I

    move-object v11, v2

    check-cast v11, Ljava/util/Collection;

    invoke-interface {v11}, Ljava/util/Collection;->size()I

    move-result v12

    move v13, v9

    move v14, v13

    :goto_6
    if-ge v13, v12, :cond_c

    invoke-interface {v2, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LiX0;

    invoke-interface {v15}, LSy0;->t()Ljava/lang/Object;

    move-result-object v8

    instance-of v9, v8, LYp;

    if-eqz v9, :cond_9

    check-cast v8, LYp;

    goto :goto_7

    :cond_9
    move-object v8, v10

    :goto_7
    if-eqz v8, :cond_a

    iget-boolean v8, v8, LYp;->b:Z

    goto :goto_8

    :cond_a
    const/4 v8, 0x0

    :goto_8
    if-nez v8, :cond_b

    invoke-interface {v15, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object v8

    aput-object v8, v6, v13

    iget v9, v4, LWE1;->a:I

    iget v15, v8, Leo1;->a:I

    invoke-static {v9, v15}, Ljava/lang/Math;->max(II)I

    move-result v9

    iput v9, v4, LWE1;->a:I

    iget v9, v5, LWE1;->a:I

    iget v8, v8, Leo1;->b:I

    invoke-static {v9, v8}, Ljava/lang/Math;->max(II)I

    move-result v8

    iput v8, v5, LWE1;->a:I

    goto :goto_9

    :cond_b
    const/4 v14, 0x1

    :goto_9
    add-int/lit8 v13, v13, 0x1

    const/4 v8, 0x1

    const/4 v9, 0x0

    goto :goto_6

    :cond_c
    if-eqz v14, :cond_12

    iget v0, v4, LWE1;->a:I

    const v1, 0x7fffffff

    if-eq v0, v1, :cond_d

    move v8, v0

    goto :goto_a

    :cond_d
    const/4 v8, 0x0

    :goto_a
    iget v9, v5, LWE1;->a:I

    if-eq v9, v1, :cond_e

    move v1, v9

    goto :goto_b

    :cond_e
    const/4 v1, 0x0

    :goto_b
    invoke-static {v8, v0, v1, v9}, LtE;->a(IIII)J

    move-result-wide v0

    invoke-interface {v11}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v9, 0x0

    :goto_c
    if-ge v9, v8, :cond_12

    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LiX0;

    invoke-interface {v11}, LSy0;->t()Ljava/lang/Object;

    move-result-object v12

    instance-of v13, v12, LYp;

    if-eqz v13, :cond_f

    check-cast v12, LYp;

    goto :goto_d

    :cond_f
    move-object v12, v10

    :goto_d
    if-eqz v12, :cond_10

    iget-boolean v12, v12, LYp;->b:Z

    goto :goto_e

    :cond_10
    const/4 v12, 0x0

    :goto_e
    if-eqz v12, :cond_11

    invoke-interface {v11, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object v11

    aput-object v11, v6, v9

    :cond_11
    add-int/lit8 v9, v9, 0x1

    goto :goto_c

    :cond_12
    iget v8, v4, LWE1;->a:I

    iget v9, v5, LWE1;->a:I

    new-instance v0, Ldq;

    move-object v1, v6

    move-object/from16 v6, p0

    invoke-direct/range {v0 .. v6}, Ldq;-><init>([Leo1;Ljava/util/List;LpX0;LWE1;LWE1;Leq;)V

    invoke-interface {v3, v8, v9, v7, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v0

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "BoxMeasurePolicy(alignment="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Leq;->a:Lp7;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", propagateMinConstraints="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Leq;->b:Z

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, LGD0;->n(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
