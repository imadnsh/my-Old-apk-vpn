.class public final Lza0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdK1;


# instance fields
.field public final a:LIh;

.field public final b:LKh;

.field public final c:F

.field public final d:LxH;

.field public final e:F

.field public final f:Lxa0;


# direct methods
.method public constructor <init>(LIh;LKh;FLxH;FLxa0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lza0;->a:LIh;

    iput-object p2, p0, Lza0;->b:LKh;

    iput p3, p0, Lza0;->c:F

    iput-object p4, p0, Lza0;->d:LxH;

    iput p5, p0, Lza0;->e:F

    iput-object p6, p0, Lza0;->f:Lxa0;

    return-void
.end method

.method public static f(Ljava/util/List;IIILxa0;)I
    .locals 24

    move-object/from16 v0, p0

    move/from16 v1, p1

    const/4 v2, 0x0

    invoke-static {v2, v2}, Ltx0;->a(II)J

    move-result-wide v3

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_0

    goto/16 :goto_d

    :cond_0
    const v5, 0x7fffffff

    invoke-static {v2, v1, v2, v5}, LtE;->a(IIII)J

    move-result-wide v8

    new-instance v10, LQh;

    move/from16 v11, p3

    move-object/from16 v7, p4

    move-object v6, v10

    move/from16 v10, p2

    invoke-direct/range {v6 .. v11}, LQh;-><init>(Lxa0;JII)V

    move-object v10, v6

    invoke-static {v2, v0}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LSy0;

    if-eqz v6, :cond_1

    invoke-interface {v6, v1}, LSy0;->E(I)I

    move-result v7

    goto :goto_0

    :cond_1
    move v7, v2

    :goto_0
    if-eqz v6, :cond_2

    invoke-interface {v6, v7}, LSy0;->L(I)I

    move-result v8

    goto :goto_1

    :cond_2
    move v8, v2

    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v9

    const/4 v11, 0x1

    if-le v9, v11, :cond_3

    move v9, v11

    goto :goto_2

    :cond_3
    move v9, v11

    move v11, v2

    :goto_2
    invoke-static {v1, v5}, Ltx0;->a(II)J

    move-result-wide v13

    const/16 v21, 0x0

    move-wide/from16 v22, v3

    if-nez v6, :cond_4

    move-object/from16 v15, v21

    goto :goto_3

    :cond_4
    invoke-static {v8, v7}, Ltx0;->a(II)J

    move-result-wide v2

    new-instance v4, Ltx0;

    invoke-direct {v4, v2, v3}, Ltx0;-><init>(J)V

    move-object v15, v4

    :goto_3
    const/16 v19, 0x0

    const/16 v20, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-virtual/range {v10 .. v20}, LQh;->b(ZIJLtx0;IIIZZ)LTp;

    move-result-object v2

    iget-boolean v2, v2, LTp;->c:Z

    if-eqz v2, :cond_5

    invoke-virtual/range {p4 .. p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lva0;->a:Lva0;

    move-wide/from16 v3, v22

    goto/16 :goto_d

    :cond_5
    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    move v11, v1

    move/from16 v13, v16

    move/from16 v3, v18

    const/4 v4, 0x0

    const/4 v12, 0x0

    const/16 v22, 0x0

    :goto_4
    if-ge v4, v2, :cond_d

    sub-int v8, v11, v8

    add-int/lit8 v11, v4, 0x1

    invoke-static {v3, v7}, Ljava/lang/Math;->max(II)I

    move-result v18

    invoke-static {v11, v0}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LSy0;

    if-eqz v3, :cond_6

    invoke-interface {v3, v1}, LSy0;->E(I)I

    move-result v7

    goto :goto_5

    :cond_6
    const/4 v7, 0x0

    :goto_5
    if-eqz v3, :cond_7

    invoke-interface {v3, v7}, LSy0;->L(I)I

    move-result v12

    add-int v12, v12, p2

    goto :goto_6

    :cond_7
    const/4 v12, 0x0

    :goto_6
    add-int/lit8 v4, v4, 0x2

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v14

    if-ge v4, v14, :cond_8

    move v4, v11

    move v11, v9

    goto :goto_7

    :cond_8
    move v4, v11

    const/4 v11, 0x0

    :goto_7
    sub-int v16, v4, v22

    move/from16 v15, v16

    move/from16 v16, v13

    invoke-static {v8, v5}, Ltx0;->a(II)J

    move-result-wide v13

    if-nez v3, :cond_9

    move-object/from16 v9, v21

    goto :goto_8

    :cond_9
    invoke-static {v12, v7}, Ltx0;->a(II)J

    move-result-wide v5

    new-instance v9, Ltx0;

    invoke-direct {v9, v5, v6}, Ltx0;-><init>(J)V

    :goto_8
    const/16 v19, 0x0

    const/16 v20, 0x0

    move v6, v12

    move v12, v15

    move-object v15, v9

    invoke-virtual/range {v10 .. v20}, LQh;->b(ZIJLtx0;IIIZZ)LTp;

    move-result-object v11

    iget-boolean v5, v11, LTp;->b:Z

    if-eqz v5, :cond_c

    add-int v18, v18, p3

    add-int v14, v18, v17

    move/from16 v13, v16

    move/from16 v16, v12

    if-eqz v3, :cond_a

    const/4 v12, 0x1

    :goto_9
    move v15, v8

    goto :goto_a

    :cond_a
    const/4 v12, 0x0

    goto :goto_9

    :goto_a
    invoke-virtual/range {v10 .. v16}, LQh;->a(LTp;ZIIII)LC90;

    move/from16 v16, v13

    sub-int v12, v6, p2

    add-int/lit8 v13, v16, 0x1

    iget-boolean v3, v11, LTp;->c:Z

    if-eqz v3, :cond_b

    move v12, v4

    move/from16 v17, v14

    goto :goto_c

    :cond_b
    move v11, v1

    move/from16 v22, v4

    move v8, v12

    move/from16 v17, v14

    const/4 v3, 0x0

    goto :goto_b

    :cond_c
    move v15, v8

    move v8, v6

    move v11, v15

    move/from16 v13, v16

    move/from16 v3, v18

    :goto_b
    move v12, v4

    const v5, 0x7fffffff

    const/4 v9, 0x1

    goto/16 :goto_4

    :cond_d
    :goto_c
    sub-int v0, v17, p3

    invoke-static {v0, v12}, Ltx0;->a(II)J

    move-result-wide v3

    :goto_d
    const/16 v0, 0x20

    shr-long v0, v3, v0

    long-to-int v0, v0

    return v0
.end method


# virtual methods
.method public final a(I[I[ILpX0;)V
    .locals 6

    iget-object v0, p0, Lza0;->a:LIh;

    invoke-interface {p4}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v4

    move v2, p1

    move-object v3, p2

    move-object v5, p3

    move-object v1, p4

    invoke-interface/range {v0 .. v5}, LIh;->e(LcR;I[ILbJ0;[I)V

    return-void
.end method

.method public final b(Leo1;)I
    .locals 0

    invoke-virtual {p1}, Leo1;->i0()I

    move-result p1

    return p1
.end method

.method public final c(Leo1;)I
    .locals 0

    invoke-virtual {p1}, Leo1;->l0()I

    move-result p1

    return p1
.end method

.method public final d(IIIZ)J
    .locals 1

    sget-object v0, LiK1;->a:LjK1;

    const/4 v0, 0x0

    if-nez p4, :cond_0

    invoke-static {p1, p2, v0, p3}, LtE;->a(IIII)J

    move-result-wide p1

    return-wide p1

    :cond_0
    invoke-static {p1, p2, v0, p3}, LY51;->A(IIII)J

    move-result-wide p1

    return-wide p1
.end method

.method public final e([Leo1;LpX0;[III[IIII)LoX0;
    .locals 10

    sget-object v8, LbJ0;->a:LbJ0;

    new-instance v0, Lya0;

    move-object v6, p0

    move-object v5, p1

    move-object v9, p3

    move v7, p5

    move-object/from16 v1, p6

    move/from16 v2, p7

    move/from16 v3, p8

    move/from16 v4, p9

    invoke-direct/range {v0 .. v9}, Lya0;-><init>([IIII[Leo1;Lza0;ILbJ0;[I)V

    sget-object p1, Lt00;->a:Lt00;

    invoke-interface {p2, p4, p5, p1, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, Lza0;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Lza0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lza0;->a:LIh;

    iget-object v1, p1, Lza0;->a:LIh;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lza0;->b:LKh;

    iget-object v1, p1, Lza0;->b:LKh;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget v0, p0, Lza0;->c:F

    iget v1, p1, Lza0;->c:F

    invoke-static {v0, v1}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lza0;->d:LxH;

    iget-object v1, p1, Lza0;->d:LxH;

    invoke-virtual {v0, v1}, LxH;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    iget v0, p0, Lza0;->e:F

    iget v1, p1, Lza0;->e:F

    invoke-static {v0, v1}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_0

    :cond_6
    iget-object v0, p0, Lza0;->f:Lxa0;

    iget-object p1, p1, Lza0;->f:Lxa0;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_7
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 3

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lza0;->a:LIh;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lza0;->b:LKh;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v2, p0, Lza0;->c:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget-object v2, p0, Lza0;->d:LxH;

    invoke-virtual {v2}, LxH;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget v0, p0, Lza0;->e:F

    invoke-static {v0, v2, v1}, LxM;->b(FII)I

    move-result v0

    const v2, 0x7fffffff

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-object v1, p0, Lza0;->f:Lxa0;

    invoke-virtual {v1}, Lxa0;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lza0;->a:LIh;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", verticalArrangement="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lza0;->b:LKh;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", mainAxisSpacing="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lza0;->c:F

    invoke-static {v1}, LGV;->c(F)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", crossAxisAlignment="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lza0;->d:LxH;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", crossAxisArrangementSpacing="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lza0;->e:F

    invoke-static {v1}, LGV;->c(F)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lza0;->f:Lxa0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
