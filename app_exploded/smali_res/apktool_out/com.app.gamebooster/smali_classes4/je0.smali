.class public abstract Lje0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Lco1;

.field public static volatile b:Z

.field public static final c:LY81;

.field public static final d:LXm;

.field public static final e:[Ljava/lang/String;

.field public static f:LG9;

.field public static g:Ld8;

.field public static h:Lvu;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 16

    new-instance v0, LY81;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, Lje0;->c:LY81;

    new-instance v0, LXm;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lje0;->d:LXm;

    const-string v14, "ONEPLUS A6000"

    const-string v15, "ONEPLUS A6003"

    const-string v1, "A0001"

    const-string v2, "ONE A2001"

    const-string v3, "ONE A2003"

    const-string v4, "ONE A2005"

    const-string v5, "ONE E1001"

    const-string v6, "ONE E1003"

    const-string v7, "ONE E1005"

    const-string v8, "ONEPLUS A3000"

    const-string v9, "ONEPLUS SM-A3000"

    const-string v10, "ONEPLUS A3003"

    const-string v11, "ONEPLUS A3010"

    const-string v12, "ONEPLUS A5000"

    const-string v13, "ONEPLUS A5010"

    filled-new-array/range {v1 .. v15}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lje0;->e:[Ljava/lang/String;

    return-void
.end method

.method public static A(ILZD;LmE;Z)V
    .locals 19

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move/from16 v2, p3

    iget-boolean v3, v1, LmE;->m:Z

    if-eqz v3, :cond_0

    return-void

    :cond_0
    instance-of v3, v1, LnE;

    if-nez v3, :cond_1

    invoke-virtual {v1}, LmE;->z()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-static {v1}, Lje0;->j(LmE;)Z

    move-result v3

    if-eqz v3, :cond_1

    new-instance v3, LXm;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-static {v1, v0, v3}, LnE;->V(LmE;LZD;LXm;)V

    :cond_1
    const/4 v3, 0x2

    invoke-virtual {v1, v3}, LmE;->i(I)LRD;

    move-result-object v3

    const/4 v4, 0x4

    invoke-virtual {v1, v4}, LmE;->i(I)LRD;

    move-result-object v4

    invoke-virtual {v3}, LRD;->d()I

    move-result v5

    invoke-virtual {v4}, LRD;->d()I

    move-result v6

    iget-object v7, v3, LRD;->a:Ljava/util/HashSet;

    const/4 v10, 0x3

    if-eqz v7, :cond_d

    iget-boolean v3, v3, LRD;->c:Z

    if-eqz v3, :cond_d

    invoke-virtual {v7}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LRD;

    iget-object v13, v7, LRD;->d:LmE;

    add-int/lit8 v14, p0, 0x1

    invoke-static {v13}, Lje0;->j(LmE;)Z

    move-result v15

    const/16 v16, 0x0

    iget-object v8, v13, LmE;->I:LRD;

    const/16 v17, 0x0

    iget-object v11, v13, LmE;->K:LRD;

    invoke-virtual {v13}, LmE;->z()Z

    move-result v18

    if-eqz v18, :cond_3

    if-eqz v15, :cond_3

    const/16 v18, 0x1

    new-instance v12, LXm;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    invoke-static {v13, v0, v12}, LnE;->V(LmE;LZD;LXm;)V

    goto :goto_1

    :cond_3
    const/16 v18, 0x1

    :goto_1
    if-ne v7, v8, :cond_4

    iget-object v12, v11, LRD;->f:LRD;

    if-eqz v12, :cond_4

    iget-boolean v12, v12, LRD;->c:Z

    if-nez v12, :cond_5

    :cond_4
    if-ne v7, v11, :cond_6

    iget-object v12, v8, LRD;->f:LRD;

    if-eqz v12, :cond_6

    iget-boolean v12, v12, LRD;->c:Z

    if-eqz v12, :cond_6

    :cond_5
    move/from16 v12, v18

    goto :goto_2

    :cond_6
    move/from16 v12, v17

    :goto_2
    iget-object v9, v13, LmE;->p0:[I

    aget v9, v9, v17

    if-ne v9, v10, :cond_9

    if-eqz v15, :cond_7

    goto :goto_3

    :cond_7
    if-ne v9, v10, :cond_2

    iget v7, v13, LmE;->v:I

    if-ltz v7, :cond_2

    iget v7, v13, LmE;->u:I

    if-ltz v7, :cond_2

    iget v7, v13, LmE;->g0:I

    const/16 v8, 0x8

    if-eq v7, v8, :cond_8

    iget v7, v13, LmE;->r:I

    if-nez v7, :cond_2

    iget v7, v13, LmE;->W:F

    cmpl-float v7, v7, v16

    if-nez v7, :cond_2

    :cond_8
    invoke-virtual {v13}, LmE;->x()Z

    move-result v7

    if-nez v7, :cond_2

    iget-boolean v7, v13, LmE;->F:Z

    if-nez v7, :cond_2

    if-eqz v12, :cond_2

    invoke-virtual {v13}, LmE;->x()Z

    move-result v7

    if-nez v7, :cond_2

    invoke-static {v14, v1, v0, v13, v2}, Lje0;->V(ILmE;LZD;LmE;Z)V

    goto/16 :goto_0

    :cond_9
    :goto_3
    invoke-virtual {v13}, LmE;->z()Z

    move-result v9

    if-eqz v9, :cond_a

    goto/16 :goto_0

    :cond_a
    if-ne v7, v8, :cond_b

    iget-object v9, v11, LRD;->f:LRD;

    if-nez v9, :cond_b

    invoke-virtual {v8}, LRD;->e()I

    move-result v7

    add-int/2addr v7, v5

    invoke-virtual {v13}, LmE;->q()I

    move-result v8

    add-int/2addr v8, v7

    invoke-virtual {v13, v7, v8}, LmE;->J(II)V

    invoke-static {v14, v0, v13, v2}, Lje0;->A(ILZD;LmE;Z)V

    goto/16 :goto_0

    :cond_b
    if-ne v7, v11, :cond_c

    iget-object v7, v8, LRD;->f:LRD;

    if-nez v7, :cond_c

    invoke-virtual {v11}, LRD;->e()I

    move-result v7

    sub-int v7, v5, v7

    invoke-virtual {v13}, LmE;->q()I

    move-result v8

    sub-int v8, v7, v8

    invoke-virtual {v13, v8, v7}, LmE;->J(II)V

    invoke-static {v14, v0, v13, v2}, Lje0;->A(ILZD;LmE;Z)V

    goto/16 :goto_0

    :cond_c
    if-eqz v12, :cond_2

    invoke-virtual {v13}, LmE;->x()Z

    move-result v7

    if-nez v7, :cond_2

    invoke-static {v14, v0, v13, v2}, Lje0;->U(ILZD;LmE;Z)V

    goto/16 :goto_0

    :cond_d
    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x1

    instance-of v3, v1, LWi0;

    if-eqz v3, :cond_e

    return-void

    :cond_e
    iget-object v3, v4, LRD;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_1b

    iget-boolean v4, v4, LRD;->c:Z

    if-eqz v4, :cond_1b

    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_f
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1b

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LRD;

    iget-object v5, v4, LRD;->d:LmE;

    add-int/lit8 v12, p0, 0x1

    invoke-static {v5}, Lje0;->j(LmE;)Z

    move-result v7

    iget-object v8, v5, LmE;->I:LRD;

    iget-object v9, v5, LmE;->K:LRD;

    invoke-virtual {v5}, LmE;->z()Z

    move-result v11

    if-eqz v11, :cond_10

    if-eqz v7, :cond_10

    new-instance v11, LXm;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    invoke-static {v5, v0, v11}, LnE;->V(LmE;LZD;LXm;)V

    :cond_10
    if-ne v4, v8, :cond_11

    iget-object v11, v9, LRD;->f:LRD;

    if-eqz v11, :cond_11

    iget-boolean v11, v11, LRD;->c:Z

    if-nez v11, :cond_12

    :cond_11
    if-ne v4, v9, :cond_13

    iget-object v11, v8, LRD;->f:LRD;

    if-eqz v11, :cond_13

    iget-boolean v11, v11, LRD;->c:Z

    if-eqz v11, :cond_13

    :cond_12
    move/from16 v11, v18

    goto :goto_5

    :cond_13
    move/from16 v11, v17

    :goto_5
    iget-object v13, v5, LmE;->p0:[I

    aget v13, v13, v17

    if-ne v13, v10, :cond_14

    if-eqz v7, :cond_15

    :cond_14
    const/16 v7, 0x8

    goto :goto_6

    :cond_15
    if-ne v13, v10, :cond_17

    iget v4, v5, LmE;->v:I

    if-ltz v4, :cond_17

    iget v4, v5, LmE;->u:I

    if-ltz v4, :cond_17

    iget v4, v5, LmE;->g0:I

    const/16 v7, 0x8

    if-eq v4, v7, :cond_16

    iget v4, v5, LmE;->r:I

    if-nez v4, :cond_f

    iget v4, v5, LmE;->W:F

    cmpl-float v4, v4, v16

    if-nez v4, :cond_f

    :cond_16
    invoke-virtual {v5}, LmE;->x()Z

    move-result v4

    if-nez v4, :cond_f

    iget-boolean v4, v5, LmE;->F:Z

    if-nez v4, :cond_f

    if-eqz v11, :cond_f

    invoke-virtual {v5}, LmE;->x()Z

    move-result v4

    if-nez v4, :cond_f

    invoke-static {v12, v1, v0, v5, v2}, Lje0;->V(ILmE;LZD;LmE;Z)V

    goto :goto_4

    :cond_17
    const/16 v7, 0x8

    goto :goto_4

    :goto_6
    invoke-virtual {v5}, LmE;->z()Z

    move-result v13

    if-eqz v13, :cond_18

    goto/16 :goto_4

    :cond_18
    if-ne v4, v8, :cond_19

    iget-object v13, v9, LRD;->f:LRD;

    if-nez v13, :cond_19

    invoke-virtual {v8}, LRD;->e()I

    move-result v4

    add-int/2addr v4, v6

    invoke-virtual {v5}, LmE;->q()I

    move-result v8

    add-int/2addr v8, v4

    invoke-virtual {v5, v4, v8}, LmE;->J(II)V

    invoke-static {v12, v0, v5, v2}, Lje0;->A(ILZD;LmE;Z)V

    goto/16 :goto_4

    :cond_19
    if-ne v4, v9, :cond_1a

    iget-object v4, v8, LRD;->f:LRD;

    if-nez v4, :cond_1a

    invoke-virtual {v9}, LRD;->e()I

    move-result v4

    sub-int v4, v6, v4

    invoke-virtual {v5}, LmE;->q()I

    move-result v8

    sub-int v8, v4, v8

    invoke-virtual {v5, v8, v4}, LmE;->J(II)V

    invoke-static {v12, v0, v5, v2}, Lje0;->A(ILZD;LmE;Z)V

    goto/16 :goto_4

    :cond_1a
    if-eqz v11, :cond_f

    invoke-virtual {v5}, LmE;->x()Z

    move-result v4

    if-nez v4, :cond_f

    invoke-static {v12, v0, v5, v2}, Lje0;->U(ILZD;LmE;Z)V

    goto/16 :goto_4

    :cond_1b
    move/from16 v0, v18

    iput-boolean v0, v1, LmE;->m:Z

    return-void
.end method

.method public static final B([F)Z
    .locals 5

    array-length v0, p0

    const/16 v1, 0x10

    const/4 v2, 0x0

    if-ge v0, v1, :cond_0

    return v2

    :cond_0
    aget v0, p0, v2

    const/high16 v1, 0x3f800000    # 1.0f

    cmpg-float v0, v0, v1

    if-nez v0, :cond_1

    const/4 v0, 0x1

    aget v3, p0, v0

    const/4 v4, 0x0

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/4 v3, 0x2

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/4 v3, 0x3

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/4 v3, 0x4

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/4 v3, 0x5

    aget v3, p0, v3

    cmpg-float v3, v3, v1

    if-nez v3, :cond_1

    const/4 v3, 0x6

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/4 v3, 0x7

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/16 v3, 0x8

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/16 v3, 0x9

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/16 v3, 0xa

    aget v3, p0, v3

    cmpg-float v3, v3, v1

    if-nez v3, :cond_1

    const/16 v3, 0xb

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/16 v3, 0xc

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/16 v3, 0xd

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/16 v3, 0xe

    aget v3, p0, v3

    cmpg-float v3, v3, v4

    if-nez v3, :cond_1

    const/16 v3, 0xf

    aget p0, p0, v3

    cmpg-float p0, p0, v1

    if-nez p0, :cond_1

    return v0

    :cond_1
    return v2
.end method

.method public static C(Landroid/content/Context;)Z
    .locals 1

    const-class v0, Landroid/os/UserManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/os/UserManager;

    invoke-virtual {p0}, Landroid/os/UserManager;->isUserUnlocked()Z

    move-result p0

    return p0
.end method

.method public static final D(LwL0;LxZ1;LFg1;)Lh11;
    .locals 1

    new-instance v0, LsL0;

    invoke-direct {v0, p0, p1, p2}, LsL0;-><init>(LwL0;LxZ1;LFg1;)V

    return-object v0
.end method

.method public static E(LWe0;LMl2;)LKD0;
    .locals 8

    sget-object v0, Llf0;->b:Llf0;

    const-string v1, "f"

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, p0

    check-cast v1, LmM;

    invoke-virtual {v1}, LmM;->getName()Lo41;

    move-result-object v1

    invoke-virtual {v1}, Lo41;->b()Ljava/lang/String;

    move-result-object v1

    const-string v2, "remove"

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    const-string v3, "getType(...)"

    const-string v4, "getValueParameters(...)"

    const/4 v5, 0x1

    if-eqz v1, :cond_5

    invoke-interface {p0}, Lkt;->z()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ne v1, v5, :cond_5

    invoke-static {p0}, LIR;->k(Lmt;)Lmt;

    move-result-object v1

    invoke-interface {v1}, LlM;->f()LlM;

    move-result-object v1

    instance-of v1, v1, LfA0;

    if-nez v1, :cond_5

    invoke-static {p0}, LhI0;->A(LlM;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-interface {p0}, LWe0;->a()LWe0;

    move-result-object v1

    invoke-interface {v1}, Lkt;->z()Ljava/util/List;

    move-result-object v1

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LMl2;

    check-cast v1, LQl2;

    invoke-virtual {v1}, LQl2;->getType()LtI0;

    move-result-object v1

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v6, LDg2;->k:LDg2;

    invoke-static {v1, v6, v0}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKD0;

    instance-of v7, v1, LJD0;

    if-eqz v7, :cond_1

    check-cast v1, LJD0;

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    if-eqz v1, :cond_2

    iget-object v1, v1, LJD0;->i:LnD0;

    goto :goto_1

    :cond_2
    move-object v1, v2

    :goto_1
    sget-object v7, LnD0;->i:LnD0;

    if-eq v1, v7, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {p0}, LDr;->a(LWe0;)LWe0;

    move-result-object v1

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    invoke-interface {v1}, LWe0;->a()LWe0;

    move-result-object v7

    invoke-interface {v7}, Lkt;->z()Ljava/util/List;

    move-result-object v7

    invoke-static {v7, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LMl2;

    check-cast v7, LQl2;

    invoke-virtual {v7}, LQl2;->getType()LtI0;

    move-result-object v7

    invoke-static {v7, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7, v6, v0}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LKD0;

    invoke-interface {v1}, LlM;->f()LlM;

    move-result-object v1

    const-string v7, "getContainingDeclaration(...)"

    invoke-static {v1, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LIR;->h(LlM;)LSc0;

    move-result-object v1

    sget-object v7, LFZ1;->K:LRc0;

    iget-object v7, v7, LRc0;->a:LSc0;

    invoke-virtual {v1, v7}, LSc0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    instance-of v1, v6, LID0;

    if-eqz v1, :cond_5

    check-cast v6, LID0;

    iget-object v1, v6, LID0;->i:Ljava/lang/String;

    const-string v6, "java/lang/Object"

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_4

    :cond_5
    :goto_2
    invoke-interface {p0}, Lkt;->z()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-eq v1, v5, :cond_6

    goto :goto_5

    :cond_6
    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v1

    instance-of v5, v1, Ldx;

    if-eqz v5, :cond_7

    check-cast v1, Ldx;

    goto :goto_3

    :cond_7
    move-object v1, v2

    :goto_3
    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-interface {p0}, Lkt;->z()Ljava/util/List;

    move-result-object p0

    invoke-static {p0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LMl2;

    check-cast p0, LQl2;

    invoke-virtual {p0}, LQl2;->getType()LtI0;

    move-result-object p0

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    instance-of v4, p0, Ldx;

    if-eqz v4, :cond_9

    move-object v2, p0

    check-cast v2, Ldx;

    :cond_9
    if-nez v2, :cond_a

    goto :goto_5

    :cond_a
    invoke-static {v1}, LhI0;->u(Ldx;)LXr1;

    move-result-object p0

    if-eqz p0, :cond_b

    invoke-static {v1}, LIR;->g(LlM;)LRc0;

    move-result-object p0

    invoke-static {v2}, LIR;->g(LlM;)LRc0;

    move-result-object v1

    invoke-virtual {p0, v1}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_b

    :goto_4
    check-cast p1, LQl2;

    invoke-virtual {p1}, LQl2;->getType()LtI0;

    move-result-object p0

    invoke-static {p0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LUv2;->U(LtI0;)Llk2;

    move-result-object p0

    sget-object p1, LDg2;->k:LDg2;

    invoke-static {p0, p1, v0}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LKD0;

    return-object p0

    :cond_b
    :goto_5
    check-cast p1, LQl2;

    invoke-virtual {p1}, LQl2;->getType()LtI0;

    move-result-object p0

    invoke-static {p0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LDg2;->k:LDg2;

    invoke-static {p0, p1, v0}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LKD0;

    return-object p0
.end method

.method public static final F(LiX0;Lza0;JLkotlin/jvm/functions/Function1;)V
    .locals 2

    invoke-static {p0}, LY51;->D(LSy0;)LeK1;

    move-result-object v0

    invoke-static {v0}, LY51;->E(LeK1;)F

    move-result v0

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    invoke-static {p0}, LY51;->D(LSy0;)LeK1;

    invoke-interface {p0, p2, p3}, LiX0;->P(J)Leo1;

    move-result-object p0

    invoke-interface {p4, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Leo1;->l0()I

    invoke-virtual {p0}, Leo1;->i0()I

    return-void

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const p1, 0x7fffffff

    invoke-interface {p0, p1}, LSy0;->L(I)I

    move-result p1

    invoke-interface {p0, p1}, LSy0;->E(I)I

    return-void
.end method

.method public static final G(Llu1;)I
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, -0x1

    goto :goto_0

    :cond_0
    sget-object v0, LVu1;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    :goto_0
    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v1, 0x2

    if-eq p0, v1, :cond_1

    const/4 v1, 0x3

    if-eq p0, v1, :cond_1

    const/4 v1, 0x4

    if-eq p0, v1, :cond_1

    goto :goto_1

    :cond_1
    return v1

    :cond_2
    :goto_1
    return v0
.end method

.method public static final H(Lql;LiV1;LH9;LLp1;Lkm;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    sget-object v7, LZ81;->k:LqP1;

    instance-of v4, v3, LvP1;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, LvP1;

    iget v5, v4, LvP1;->j:I

    const/high16 v6, -0x80000000

    and-int v8, v5, v6

    if-eqz v8, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, LvP1;->j:I

    :goto_0
    move-object v8, v4

    goto :goto_1

    :cond_0
    new-instance v4, LvP1;

    invoke-direct {v4, v3}, LAF;-><init>(LyF;)V

    goto :goto_0

    :goto_1
    iget-object v3, v8, LvP1;->i:Ljava/lang/Object;

    sget-object v9, LTG;->a:LTG;

    iget v4, v8, LvP1;->j:I

    const/4 v10, 0x0

    const/4 v11, 0x2

    const/4 v12, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v12, :cond_2

    if-ne v4, v11, :cond_1

    iget-object v0, v8, LvP1;->h:LTE1;

    iget-object v1, v8, LvP1;->g:LiV1;

    iget-object v2, v8, LvP1;->f:Lql;

    :try_start_0
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v16, v2

    move-object v2, v0

    move-object/from16 v0, v16

    goto/16 :goto_c

    :catchall_0
    move-exception v0

    goto/16 :goto_e

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v1, v8, LvP1;->g:LiV1;

    iget-object v0, v8, LvP1;->f:Lql;

    :try_start_1
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v0

    goto/16 :goto_6

    :cond_3
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v3, v2, LLp1;->a:Ljava/lang/Object;

    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v13, v3

    check-cast v13, LUp1;

    iget v2, v2, LLp1;->e:I

    and-int/2addr v2, v12

    if-eqz v2, :cond_b

    iget-wide v3, v13, LUp1;->c:J

    iget-object v2, v1, LiV1;->d:Ljava/lang/Object;

    check-cast v2, Lq82;

    iget-object v5, v2, Lq82;->d:LeN0;

    if-eqz v5, :cond_7

    invoke-virtual {v5}, LeN0;->d()Lf92;

    move-result-object v5

    if-nez v5, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, Lq82;->k()Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_2

    :cond_5
    const/4 v5, -0x1

    iput v5, v2, Lq82;->t:I

    iget-object v5, v2, Lq82;->l:LZa0;

    if-eqz v5, :cond_6

    invoke-static {v5}, LZa0;->a(LZa0;)Z

    :cond_6
    invoke-virtual {v2}, Lq82;->n()LB82;

    move-result-object v2

    const/4 v5, 0x0

    sget-object v6, LZ81;->k:LqP1;

    invoke-virtual/range {v1 .. v6}, LiV1;->q(LB82;JZLqP1;)J

    const/4 v2, 0x1

    goto :goto_3

    :cond_7
    :goto_2
    const/4 v2, 0x0

    :goto_3
    if-eqz v2, :cond_16

    :try_start_2
    invoke-virtual {v13}, LUp1;->a()V

    iget-wide v2, v13, LUp1;->a:J

    new-instance v4, LjV0;

    const/16 v5, 0x1b

    invoke-direct {v4, v1, v5}, LjV0;-><init>(Ljava/lang/Object;I)V

    iput-object v0, v8, LvP1;->f:Lql;

    iput-object v1, v8, LvP1;->g:LiV1;

    iput v12, v8, LvP1;->j:I

    invoke-static {v0, v2, v3, v4, v8}, LgW;->e(Lql;JLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_8

    goto/16 :goto_b

    :cond_8
    :goto_4
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_a

    check-cast v0, LX32;

    iget-object v0, v0, LX32;->f:LZ32;

    iget-object v0, v0, LZ32;->f:LLp1;

    iget-object v0, v0, LLp1;->a:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    :goto_5
    if-ge v10, v2, :cond_a

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LUp1;

    invoke-static {v3}, LpY0;->h(LUp1;)Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-virtual {v3}, LUp1;->a()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_9
    add-int/lit8 v10, v10, 0x1

    goto :goto_5

    :cond_a
    invoke-virtual {v1}, LiV1;->m()V

    goto/16 :goto_f

    :goto_6
    invoke-virtual {v1}, LiV1;->m()V

    throw v0

    :cond_b
    move-object/from16 v2, p2

    iget v14, v2, LH9;->b:I

    if-eq v14, v12, :cond_d

    if-eq v14, v11, :cond_c

    sget-object v2, LZ81;->m:LqP1;

    :goto_7
    move-object v6, v2

    goto :goto_8

    :cond_c
    sget-object v2, LZ81;->l:LqP1;

    goto :goto_7

    :cond_d
    move-object v6, v7

    :goto_8
    iget-wide v2, v13, LUp1;->c:J

    iget-object v4, v1, LiV1;->d:Ljava/lang/Object;

    check-cast v4, Lq82;

    invoke-virtual {v4}, Lq82;->k()Z

    move-result v5

    if-eqz v5, :cond_11

    invoke-virtual {v4}, Lq82;->n()LB82;

    move-result-object v5

    iget-object v5, v5, LB82;->a:Lwd;

    iget-object v5, v5, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_e

    goto :goto_9

    :cond_e
    iget-object v5, v4, Lq82;->d:LeN0;

    if-eqz v5, :cond_11

    invoke-virtual {v5}, LeN0;->d()Lf92;

    move-result-object v5

    if-nez v5, :cond_f

    goto :goto_9

    :cond_f
    iget-object v5, v4, Lq82;->l:LZa0;

    if-eqz v5, :cond_10

    invoke-static {v5}, LZa0;->a(LZa0;)Z

    :cond_10
    iput-wide v2, v4, Lq82;->o:J

    const/4 v2, -0x1

    iput v2, v4, Lq82;->t:I

    const/4 v15, 0x1

    invoke-virtual {v4, v15}, Lq82;->h(Z)V

    invoke-virtual {v4}, Lq82;->n()LB82;

    move-result-object v2

    iget-wide v3, v4, Lq82;->o:J

    const/4 v5, 0x1

    invoke-virtual/range {v1 .. v6}, LiV1;->q(LB82;JZLqP1;)J

    move-result-wide v2

    const/4 v4, 0x2

    if-lt v14, v4, :cond_12

    iput-boolean v15, v1, LiV1;->b:Z

    new-instance v4, Lv92;

    invoke-direct {v4, v2, v3}, Lv92;-><init>(J)V

    iput-object v4, v1, LiV1;->c:Ljava/lang/Object;

    goto :goto_a

    :cond_11
    :goto_9
    const/4 v15, 0x0

    :cond_12
    :goto_a
    if-eqz v15, :cond_16

    :try_start_3
    new-instance v2, LTE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    xor-int/2addr v3, v12

    iput-boolean v3, v2, LTE1;->a:Z

    iget-wide v3, v13, LUp1;->a:J

    new-instance v5, LIb;

    const/16 v7, 0xa

    invoke-direct {v5, v1, v6, v2, v7}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v0, v8, LvP1;->f:Lql;

    iput-object v1, v8, LvP1;->g:LiV1;

    iput-object v2, v8, LvP1;->h:LTE1;

    iput v11, v8, LvP1;->j:I

    invoke-static {v0, v3, v4, v5, v8}, LgW;->e(Lql;JLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_13

    :goto_b
    return-object v9

    :cond_13
    :goto_c
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_15

    iget-boolean v2, v2, LTE1;->a:Z

    if-eqz v2, :cond_15

    check-cast v0, LX32;

    iget-object v0, v0, LX32;->f:LZ32;

    iget-object v0, v0, LZ32;->f:LLp1;

    iget-object v0, v0, LLp1;->a:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    :goto_d
    if-ge v10, v2, :cond_15

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LUp1;

    invoke-static {v3}, LpY0;->h(LUp1;)Z

    move-result v4

    if-eqz v4, :cond_14

    invoke-virtual {v3}, LUp1;->a()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_14
    add-int/lit8 v10, v10, 0x1

    goto :goto_d

    :cond_15
    invoke-virtual {v1}, LiV1;->m()V

    goto :goto_f

    :goto_e
    invoke-virtual {v1}, LiV1;->m()V

    throw v0

    :cond_16
    :goto_f
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public static I(Ljava/lang/Object;)LOl1;
    .locals 2

    sget-object v0, LU81;->l:LU81;

    new-instance v1, LOl1;

    invoke-direct {v1, p0, v0}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    return-object v1
.end method

.method public static J(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;Landroid/widget/TextView;)V
    .locals 0

    if-eqz p0, :cond_0

    iget-object p0, p1, Landroid/view/inputmethod/EditorInfo;->hintText:Ljava/lang/CharSequence;

    if-nez p0, :cond_0

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    :goto_0
    instance-of p1, p0, Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-interface {p0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final K(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)LV31;
    .locals 3

    check-cast p0, LfC;

    invoke-virtual {p0}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-ne v0, v1, :cond_0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    invoke-virtual {p0, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, LV31;

    invoke-virtual {p0, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p0}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p1, :cond_1

    if-ne v2, v1, :cond_2

    :cond_1
    new-instance v2, LdX1;

    const/4 p1, 0x0

    invoke-direct {v2, p2, v0, p1}, LdX1;-><init>(Lkotlin/jvm/functions/Function2;LV31;LyF;)V

    invoke-virtual {p0, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2
    check-cast v2, Lkotlin/jvm/functions/Function2;

    sget-object p1, LTi2;->a:LTi2;

    invoke-static {p0, p1, v2}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    return-object v0
.end method

.method public static L(Ljava/lang/Throwable;)V
    .locals 3

    if-nez p0, :cond_0

    return-void

    :cond_0
    instance-of v0, p0, Lcom/oblador/keychain/exceptions/CryptoFailedException;

    if-eqz v0, :cond_1

    check-cast p0, Lcom/oblador/keychain/exceptions/CryptoFailedException;

    throw p0

    :cond_1
    new-instance v0, Lcom/oblador/keychain/exceptions/CryptoFailedException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Wrapped error: "

    invoke-static {v2, v1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static final M(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p0, LUA;

    if-eqz v0, :cond_0

    check-cast p0, LUA;

    iget-object p0, p0, LUA;->a:Ljava/lang/Throwable;

    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p0

    :cond_0
    return-object p0
.end method

.method public static final N(Ljava/lang/Object;LXB;)LV31;
    .locals 2

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-ne v0, v1, :cond_0

    invoke-static {p0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    invoke-virtual {p1, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, LV31;

    invoke-interface {v0, p0}, LV31;->setValue(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final O(Landroid/widget/RemoteViews;Lpe2;LOw0;Ljava/util/List;)V
    .locals 3

    check-cast p3, Ljava/lang/Iterable;

    const/16 v0, 0xa

    invoke-static {p3, v0}, Ltz;->p1(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p3

    check-cast p3, Ljava/lang/Iterable;

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    const/4 v0, 0x0

    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v2, v0, 0x1

    if-ltz v0, :cond_0

    check-cast v1, LzZ;

    invoke-virtual {p1, p2, v0}, Lpe2;->b(LOw0;I)Lpe2;

    move-result-object v0

    invoke-static {p0, v0, v1}, Lje0;->c0(Landroid/widget/RemoteViews;Lpe2;LzZ;)V

    move v0, v2

    goto :goto_0

    :cond_0
    invoke-static {}, LUv2;->p0()V

    const/4 p0, 0x0

    throw p0

    :cond_1
    return-void
.end method

.method public static final P(Ldg2;Ldx;Ljava/util/List;)LKU1;
    .locals 1

    const-string v0, "attributes"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lzx;->o()Lig2;

    move-result-object p1

    const-string v0, "getTypeConstructor(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-static {p0, p1, p2, v0}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object p0

    return-object p0
.end method

.method public static Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;
    .locals 7

    const-string v0, "attributes"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constructor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lej;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    if-nez p3, :cond_0

    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {p0}, Lzx;->h()LKU1;

    move-result-object p0

    const-string p1, "getDefaultType(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_0
    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v1, v0, LEg2;

    if-eqz v1, :cond_1

    check-cast v0, LEg2;

    invoke-interface {v0}, Lzx;->h()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->y()LaZ0;

    move-result-object v0

    :goto_0
    move-object v5, v0

    goto/16 :goto_3

    :cond_1
    instance-of v1, v0, Ldx;

    if-eqz v1, :cond_9

    invoke-static {v0}, LIR;->j(LlM;)Ls11;

    move-result-object v1

    invoke-static {v1}, LIR;->i(Ls11;)V

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    const-string v3, "<this>"

    sget-object v4, LzI0;->a:LzI0;

    if-eqz v1, :cond_5

    check-cast v0, Ldx;

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, v0, Lo11;

    if-eqz v1, :cond_2

    move-object v2, v0

    check-cast v2, Lo11;

    :cond_2
    if-eqz v2, :cond_4

    invoke-virtual {v2, v4}, Lo11;->G(LzI0;)LaZ0;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_1

    :cond_3
    move-object v5, v1

    goto :goto_3

    :cond_4
    :goto_1
    invoke-interface {v0}, Ldx;->O()LaZ0;

    move-result-object v0

    const-string v1, "getUnsubstitutedMemberScope(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    check-cast v0, Ldx;

    sget-object v1, Lkg2;->b:Lyj1;

    invoke-virtual {v1, p1, p2}, Lyj1;->f(Lig2;Ljava/util/List;)LOg2;

    move-result-object v1

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v3, v0, Lo11;

    if-eqz v3, :cond_6

    move-object v2, v0

    check-cast v2, Lo11;

    :cond_6
    if-eqz v2, :cond_8

    invoke-virtual {v2, v1, v4}, Lo11;->D(LOg2;LzI0;)LaZ0;

    move-result-object v2

    if-nez v2, :cond_7

    goto :goto_2

    :cond_7
    move-object v5, v2

    goto :goto_3

    :cond_8
    :goto_2
    invoke-interface {v0, v1}, Ldx;->x(LOg2;)LaZ0;

    move-result-object v0

    const-string v1, "getMemberScope(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_9
    instance-of v1, v0, Lag2;

    if-eqz v1, :cond_a

    sget-object v1, LR10;->d:LR10;

    check-cast v0, Lag2;

    check-cast v0, LmM;

    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v0

    iget-object v0, v0, Lo41;->a:Ljava/lang/String;

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x1

    invoke-static {v1, v2, v0}, LX10;->a(LR10;Z[Ljava/lang/String;)LQ10;

    move-result-object v0

    goto :goto_0

    :cond_a
    instance-of v1, p1, LHy0;

    if-eqz v1, :cond_b

    move-object v0, p1

    check-cast v0, LHy0;

    const-string v1, "member scope for intersection type"

    iget-object v0, v0, LHy0;->b:Ljava/util/LinkedHashSet;

    invoke-static {v1, v0}, LH02;->r(Ljava/lang/String;Ljava/util/Collection;)LaZ0;

    move-result-object v0

    goto/16 :goto_0

    :goto_3
    new-instance v6, LwI0;

    invoke-direct {v6, p0, p1, p2, p3}, LwI0;-><init>(Ldg2;Lig2;Ljava/util/List;Z)V

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    invoke-static/range {v1 .. v6}, Lje0;->S(Ldg2;Lig2;Ljava/util/List;ZLaZ0;Lkotlin/jvm/functions/Function1;)LKU1;

    move-result-object p0

    return-object p0

    :cond_b
    move-object v2, p1

    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Unsupported classifier: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " for constructor: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final R(LaZ0;Ldg2;Lig2;Ljava/util/List;Z)LKU1;
    .locals 8

    const-string v0, "attributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constructor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "memberScope"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LLU1;

    new-instance v2, LwI0;

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    move v7, p4

    invoke-direct/range {v2 .. v7}, LwI0;-><init>(LaZ0;Ldg2;Lig2;Ljava/util/List;Z)V

    move-object p0, v6

    move-object v6, v2

    move-object v2, v5

    move-object v5, v3

    move-object v3, p0

    move-object p0, v4

    move v4, v7

    invoke-direct/range {v1 .. v6}, LLU1;-><init>(Lig2;Ljava/util/List;ZLaZ0;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p0}, Lej;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    return-object v1

    :cond_0
    new-instance p1, LNU1;

    invoke-direct {p1, v1, p0}, LNU1;-><init>(LKU1;Ldg2;)V

    return-object p1
.end method

.method public static final S(Ldg2;Lig2;Ljava/util/List;ZLaZ0;Lkotlin/jvm/functions/Function1;)LKU1;
    .locals 7

    const-string v0, "attributes"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constructor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "memberScope"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LLU1;

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, LLU1;-><init>(Lig2;Ljava/util/List;ZLaZ0;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p0}, Lej;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    return-object v1

    :cond_0
    new-instance p1, LNU1;

    invoke-direct {p1, v1, p0}, LNU1;-><init>(LKU1;Ldg2;)V

    return-object p1
.end method

.method public static final T(Lte0;)LfK;
    .locals 2

    new-instance v0, LjX1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LjX1;-><init>(Lte0;LyF;)V

    new-instance p0, LfK;

    invoke-direct {p0, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p0
.end method

.method public static U(ILZD;LmE;Z)V
    .locals 6

    iget v0, p2, LmE;->d0:F

    iget-object v1, p2, LmE;->I:LRD;

    iget-object v2, v1, LRD;->f:LRD;

    invoke-virtual {v2}, LRD;->d()I

    move-result v2

    iget-object v3, p2, LmE;->K:LRD;

    iget-object v4, v3, LRD;->f:LRD;

    invoke-virtual {v4}, LRD;->d()I

    move-result v4

    invoke-virtual {v1}, LRD;->e()I

    move-result v1

    add-int/2addr v1, v2

    invoke-virtual {v3}, LRD;->e()I

    move-result v3

    sub-int v3, v4, v3

    const/high16 v5, 0x3f000000    # 0.5f

    if-ne v2, v4, :cond_0

    move v0, v5

    goto :goto_0

    :cond_0
    move v2, v1

    move v4, v3

    :goto_0
    invoke-virtual {p2}, LmE;->q()I

    move-result v1

    sub-int v3, v4, v2

    sub-int/2addr v3, v1

    if-le v2, v4, :cond_1

    sub-int v3, v2, v4

    sub-int/2addr v3, v1

    :cond_1
    if-lez v3, :cond_2

    int-to-float v3, v3

    mul-float/2addr v0, v3

    add-float/2addr v0, v5

    :goto_1
    float-to-int v0, v0

    goto :goto_2

    :cond_2
    int-to-float v3, v3

    mul-float/2addr v0, v3

    goto :goto_1

    :goto_2
    add-int/2addr v0, v2

    add-int v3, v0, v1

    if-le v2, v4, :cond_3

    sub-int v3, v0, v1

    :cond_3
    invoke-virtual {p2, v0, v3}, LmE;->J(II)V

    add-int/lit8 p0, p0, 0x1

    invoke-static {p0, p1, p2, p3}, Lje0;->A(ILZD;LmE;Z)V

    return-void
.end method

.method public static V(ILmE;LZD;LmE;Z)V
    .locals 7

    iget v0, p3, LmE;->d0:F

    iget-object v1, p3, LmE;->I:LRD;

    iget-object v2, v1, LRD;->f:LRD;

    invoke-virtual {v2}, LRD;->d()I

    move-result v2

    invoke-virtual {v1}, LRD;->e()I

    move-result v1

    add-int/2addr v1, v2

    iget-object v2, p3, LmE;->K:LRD;

    iget-object v3, v2, LRD;->f:LRD;

    invoke-virtual {v3}, LRD;->d()I

    move-result v3

    invoke-virtual {v2}, LRD;->e()I

    move-result v2

    sub-int/2addr v3, v2

    if-lt v3, v1, :cond_4

    invoke-virtual {p3}, LmE;->q()I

    move-result v2

    iget v4, p3, LmE;->g0:I

    const/16 v5, 0x8

    const/high16 v6, 0x3f000000    # 0.5f

    if-eq v4, v5, :cond_3

    iget v4, p3, LmE;->r:I

    const/4 v5, 0x2

    if-ne v4, v5, :cond_1

    instance-of v2, p1, LnE;

    if-eqz v2, :cond_0

    invoke-virtual {p1}, LmE;->q()I

    move-result p1

    goto :goto_0

    :cond_0
    iget-object p1, p1, LmE;->T:LmE;

    invoke-virtual {p1}, LmE;->q()I

    move-result p1

    :goto_0
    iget v2, p3, LmE;->d0:F

    mul-float/2addr v2, v6

    int-to-float p1, p1

    mul-float/2addr v2, p1

    float-to-int v2, v2

    goto :goto_1

    :cond_1
    if-nez v4, :cond_2

    sub-int v2, v3, v1

    :cond_2
    :goto_1
    iget p1, p3, LmE;->u:I

    invoke-static {p1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget p1, p3, LmE;->v:I

    if-lez p1, :cond_3

    invoke-static {p1, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    :cond_3
    sub-int/2addr v3, v1

    sub-int/2addr v3, v2

    int-to-float p1, v3

    mul-float/2addr v0, p1

    add-float/2addr v0, v6

    float-to-int p1, v0

    add-int/2addr v1, p1

    add-int/2addr v2, v1

    invoke-virtual {p3, v1, v2}, LmE;->J(II)V

    add-int/lit8 p0, p0, 0x1

    invoke-static {p0, p2, p3, p4}, Lje0;->A(ILZD;LmE;Z)V

    :cond_4
    return-void
.end method

.method public static W(ILZD;LmE;)V
    .locals 6

    iget v0, p2, LmE;->e0:F

    iget-object v1, p2, LmE;->J:LRD;

    iget-object v2, v1, LRD;->f:LRD;

    invoke-virtual {v2}, LRD;->d()I

    move-result v2

    iget-object v3, p2, LmE;->L:LRD;

    iget-object v4, v3, LRD;->f:LRD;

    invoke-virtual {v4}, LRD;->d()I

    move-result v4

    invoke-virtual {v1}, LRD;->e()I

    move-result v1

    add-int/2addr v1, v2

    invoke-virtual {v3}, LRD;->e()I

    move-result v3

    sub-int v3, v4, v3

    const/high16 v5, 0x3f000000    # 0.5f

    if-ne v2, v4, :cond_0

    move v0, v5

    goto :goto_0

    :cond_0
    move v2, v1

    move v4, v3

    :goto_0
    invoke-virtual {p2}, LmE;->k()I

    move-result v1

    sub-int v3, v4, v2

    sub-int/2addr v3, v1

    if-le v2, v4, :cond_1

    sub-int v3, v2, v4

    sub-int/2addr v3, v1

    :cond_1
    if-lez v3, :cond_2

    int-to-float v3, v3

    mul-float/2addr v0, v3

    add-float/2addr v0, v5

    :goto_1
    float-to-int v0, v0

    goto :goto_2

    :cond_2
    int-to-float v3, v3

    mul-float/2addr v0, v3

    goto :goto_1

    :goto_2
    add-int v3, v2, v0

    add-int v5, v3, v1

    if-le v2, v4, :cond_3

    sub-int v3, v2, v0

    sub-int v5, v3, v1

    :cond_3
    invoke-virtual {p2, v3, v5}, LmE;->K(II)V

    add-int/lit8 p0, p0, 0x1

    invoke-static {p0, p1, p2}, Lje0;->f0(ILZD;LmE;)V

    return-void
.end method

.method public static X(ILmE;LZD;LmE;)V
    .locals 7

    iget v0, p3, LmE;->e0:F

    iget-object v1, p3, LmE;->J:LRD;

    iget-object v2, v1, LRD;->f:LRD;

    invoke-virtual {v2}, LRD;->d()I

    move-result v2

    invoke-virtual {v1}, LRD;->e()I

    move-result v1

    add-int/2addr v1, v2

    iget-object v2, p3, LmE;->L:LRD;

    iget-object v3, v2, LRD;->f:LRD;

    invoke-virtual {v3}, LRD;->d()I

    move-result v3

    invoke-virtual {v2}, LRD;->e()I

    move-result v2

    sub-int/2addr v3, v2

    if-lt v3, v1, :cond_4

    invoke-virtual {p3}, LmE;->k()I

    move-result v2

    iget v4, p3, LmE;->g0:I

    const/16 v5, 0x8

    const/high16 v6, 0x3f000000    # 0.5f

    if-eq v4, v5, :cond_3

    iget v4, p3, LmE;->s:I

    const/4 v5, 0x2

    if-ne v4, v5, :cond_1

    instance-of v2, p1, LnE;

    if-eqz v2, :cond_0

    invoke-virtual {p1}, LmE;->k()I

    move-result p1

    goto :goto_0

    :cond_0
    iget-object p1, p1, LmE;->T:LmE;

    invoke-virtual {p1}, LmE;->k()I

    move-result p1

    :goto_0
    mul-float v2, v0, v6

    int-to-float p1, p1

    mul-float/2addr v2, p1

    float-to-int v2, v2

    goto :goto_1

    :cond_1
    if-nez v4, :cond_2

    sub-int v2, v3, v1

    :cond_2
    :goto_1
    iget p1, p3, LmE;->x:I

    invoke-static {p1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget p1, p3, LmE;->y:I

    if-lez p1, :cond_3

    invoke-static {p1, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    :cond_3
    sub-int/2addr v3, v1

    sub-int/2addr v3, v2

    int-to-float p1, v3

    mul-float/2addr v0, p1

    add-float/2addr v0, v6

    float-to-int p1, v0

    add-int/2addr v1, p1

    add-int/2addr v2, v1

    invoke-virtual {p3, v1, v2}, LmE;->K(II)V

    add-int/lit8 p0, p0, 0x1

    invoke-static {p0, p2, p3}, Lje0;->f0(ILZD;LmE;)V

    :cond_4
    return-void
.end method

.method public static final Y(Lo7;)I
    .locals 7

    iget v0, p0, Lo7;->a:I

    const-string v1, "GlanceAppWidget"

    const/4 v2, 0x2

    const/4 v3, 0x1

    const v4, 0x800003

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    if-ne v0, v2, :cond_1

    const v4, 0x800005

    goto :goto_0

    :cond_1
    if-ne v0, v3, :cond_2

    move v4, v3

    goto :goto_0

    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Unknown horizontal alignment: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lk7;->b(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    iget p0, p0, Lo7;->b:I

    const/16 v0, 0x30

    if-nez p0, :cond_3

    goto :goto_1

    :cond_3
    if-ne p0, v2, :cond_4

    const/16 v0, 0x50

    goto :goto_1

    :cond_4
    if-ne p0, v3, :cond_5

    const/16 v0, 0x10

    goto :goto_1

    :cond_5
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unknown vertical alignment: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lm7;->b(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    or-int p0, v4, v0

    return p0
.end method

.method public static final Z(Lh11;ZLs31;ZLqJ1;Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 6

    new-instance v0, Lic2;

    move v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, Lic2;-><init>(ZLs31;ZLqJ1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final a(Lh11;LIh;LKh;Ln7;IILwB;LXB;I)V
    .locals 15

    move-object/from16 v5, p7

    check-cast v5, LfC;

    const v0, -0x4dacdb7f

    invoke-virtual {v5, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p8, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v5, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p8, v0

    goto :goto_1

    :cond_1
    move/from16 v0, p8

    :goto_1
    const v1, 0x36c00

    or-int/2addr v0, v1

    const v1, 0x92493

    and-int/2addr v1, v0

    const v2, 0x92492

    if-eq v1, v2, :cond_2

    const/4 v1, 0x1

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {v5, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_3

    sget-object v8, LyV0;->k:LCn;

    sget-object v3, LAa0;->h:LAa0;

    and-int/lit8 v0, v0, 0xe

    const v1, 0xdb6db0

    or-int v6, v0, v1

    move-object v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v4, p6

    invoke-static/range {v0 .. v6}, Lje0;->b(Lh11;LIh;LKh;LAa0;LwB;LXB;I)V

    const v0, 0x7fffffff

    move v11, v0

    move v12, v11

    move-object v10, v8

    goto :goto_3

    :cond_3
    invoke-virtual {v5}, LfC;->R()V

    move-object/from16 v10, p3

    move/from16 v11, p4

    move/from16 v12, p5

    :goto_3
    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v6, Lta0;

    move-object v7, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    move-object/from16 v13, p6

    move/from16 v14, p8

    invoke-direct/range {v6 .. v14}, Lta0;-><init>(Lh11;LIh;LKh;Ln7;IILwB;I)V

    iput-object v6, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_4
    return-void
.end method

.method public static final a0(Lql;LB72;LLp1;Lkm;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p3, LwP1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LwP1;

    iget v1, v0, LwP1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LwP1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LwP1;

    invoke-direct {v0, p3}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p3, v0, LwP1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LwP1;->j:I

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, LwP1;->g:LB72;

    iget-object p0, v0, LwP1;->f:Lql;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception p0

    goto/16 :goto_7

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, LwP1;->h:LUp1;

    iget-object p1, v0, LwP1;->g:LB72;

    iget-object p2, v0, LwP1;->f:Lql;

    :try_start_1
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    move-object v10, p2

    move-object p2, p0

    move-object p0, v10

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    iget-object p2, p2, LLp1;->a:Ljava/lang/Object;

    invoke-static {p2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LUp1;

    iget-wide v6, p2, LUp1;->a:J

    iput-object p0, v0, LwP1;->f:Lql;

    iput-object p1, v0, LwP1;->g:LB72;

    iput-object p2, v0, LwP1;->h:LUp1;

    iput v5, v0, LwP1;->j:I

    invoke-static {p0, v6, v7, v0}, LgW;->b(Lql;JLAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    goto :goto_3

    :cond_4
    :goto_1
    check-cast p3, LUp1;

    if-eqz p3, :cond_a

    iget-wide v6, p3, LUp1;->c:J

    check-cast p0, LX32;

    invoke-virtual {p0}, LX32;->m()LBn2;

    move-result-object v2

    iget v8, p2, LUp1;->i:I

    invoke-static {v2, v8}, LgW;->g(LBn2;I)F

    move-result v2

    iget-wide v8, p2, LUp1;->c:J

    invoke-static {v8, v9, v6, v7}, Lsd1;->f(JJ)J

    move-result-wide v8

    invoke-static {v8, v9}, Lsd1;->c(J)F

    move-result p2

    cmpg-float p2, p2, v2

    if-gez p2, :cond_5

    goto :goto_2

    :cond_5
    move v5, v3

    :goto_2
    if-eqz v5, :cond_a

    sget-object p2, LZ81;->l:LqP1;

    invoke-interface {p1, v6, v7, p2}, LB72;->a(JLqP1;)V

    iget-wide p2, p3, LUp1;->a:J

    new-instance v2, LHT0;

    const/4 v5, 0x1

    invoke-direct {v2, p1, v5}, LHT0;-><init>(LB72;I)V

    iput-object p0, v0, LwP1;->f:Lql;

    iput-object p1, v0, LwP1;->g:LB72;

    const/4 v5, 0x0

    iput-object v5, v0, LwP1;->h:LUp1;

    iput v4, v0, LwP1;->j:I

    invoke-static {p0, p2, p3, v2, v0}, LgW;->e(Lql;JLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_6

    :goto_3
    return-object v1

    :cond_6
    :goto_4
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_9

    check-cast p0, LX32;

    iget-object p0, p0, LX32;->f:LZ32;

    iget-object p0, p0, LZ32;->f:LLp1;

    iget-object p0, p0, LLp1;->a:Ljava/lang/Object;

    move-object p2, p0

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p2

    :goto_5
    if-ge v3, p2, :cond_8

    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LUp1;

    invoke-static {p3}, LpY0;->h(LUp1;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p3}, LUp1;->a()V

    :cond_7
    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :cond_8
    invoke-interface {p1}, LB72;->onStop()V

    goto :goto_6

    :cond_9
    invoke-interface {p1}, LB72;->onCancel()V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    :cond_a
    :goto_6
    sget-object p0, LTi2;->a:LTi2;

    return-object p0

    :goto_7
    invoke-interface {p1}, LB72;->onCancel()V

    throw p0
.end method

.method public static final b(Lh11;LIh;LKh;LAa0;LwB;LXB;I)V
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p4

    move/from16 v9, p6

    sget-object v4, LyV0;->k:LCn;

    move-object/from16 v10, p5

    check-cast v10, LfC;

    const v5, -0x749f38e1

    invoke-virtual {v10, v5}, LfC;->a0(I)LfC;

    and-int/lit8 v5, v9, 0x6

    const/4 v6, 0x4

    if-nez v5, :cond_1

    invoke-virtual {v10, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    move v5, v6

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v9

    goto :goto_1

    :cond_1
    move v5, v9

    :goto_1
    and-int/lit8 v7, v9, 0x30

    const/16 v8, 0x20

    if-nez v7, :cond_3

    invoke-virtual {v10, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    move v7, v8

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v5, v7

    :cond_3
    and-int/lit16 v7, v9, 0x180

    const/16 v11, 0x100

    if-nez v7, :cond_5

    invoke-virtual {v10, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    move v7, v11

    goto :goto_3

    :cond_4
    const/16 v7, 0x80

    :goto_3
    or-int/2addr v5, v7

    :cond_5
    and-int/lit16 v7, v9, 0xc00

    const/16 v12, 0x800

    if-nez v7, :cond_7

    invoke-virtual {v10, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    move v7, v12

    goto :goto_4

    :cond_6
    const/16 v7, 0x400

    :goto_4
    or-int/2addr v5, v7

    :cond_7
    and-int/lit16 v7, v9, 0x6000

    const v13, 0x7fffffff

    if-nez v7, :cond_9

    invoke-virtual {v10, v13}, LfC;->d(I)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v7, 0x4000

    goto :goto_5

    :cond_8
    const/16 v7, 0x2000

    :goto_5
    or-int/2addr v5, v7

    :cond_9
    const/high16 v7, 0x30000

    and-int/2addr v7, v9

    if-nez v7, :cond_b

    invoke-virtual {v10, v13}, LfC;->d(I)Z

    move-result v7

    if-eqz v7, :cond_a

    const/high16 v7, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v7, 0x10000

    :goto_6
    or-int/2addr v5, v7

    :cond_b
    const/high16 v7, 0xc00000

    and-int/2addr v7, v9

    if-nez v7, :cond_d

    invoke-virtual {v10, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_c

    const/high16 v7, 0x800000

    goto :goto_7

    :cond_c
    const/high16 v7, 0x400000

    :goto_7
    or-int/2addr v5, v7

    :cond_d
    move/from16 v16, v5

    const v5, 0x492493

    and-int v5, v16, v5

    const v7, 0x492492

    const/16 v17, 0x0

    if-eq v5, v7, :cond_e

    const/4 v5, 0x1

    goto :goto_8

    :cond_e
    move/from16 v5, v17

    :goto_8
    and-int/lit8 v7, v16, 0x1

    invoke-virtual {v10, v7, v5}, LfC;->O(IZ)Z

    move-result v5

    if-eqz v5, :cond_28

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v7, LWB;->a:LZ81;

    if-ne v5, v7, :cond_f

    new-instance v5, Lxa0;

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v18, Lva0;->a:Lva0;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v10, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    check-cast v5, Lxa0;

    shr-int/lit8 v15, v16, 0x3

    and-int/lit8 v19, v15, 0xe

    xor-int/lit8 v14, v19, 0x6

    if-le v14, v6, :cond_10

    invoke-virtual {v10, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_11

    :cond_10
    and-int/lit8 v14, v15, 0x6

    if-ne v14, v6, :cond_12

    :cond_11
    const/4 v6, 0x1

    goto :goto_9

    :cond_12
    move/from16 v6, v17

    :goto_9
    and-int/lit8 v14, v15, 0x70

    xor-int/lit8 v14, v14, 0x30

    if-le v14, v8, :cond_13

    invoke-virtual {v10, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_14

    :cond_13
    and-int/lit8 v14, v15, 0x30

    if-ne v14, v8, :cond_15

    :cond_14
    const/4 v8, 0x1

    goto :goto_a

    :cond_15
    move/from16 v8, v17

    :goto_a
    or-int/2addr v6, v8

    and-int/lit16 v8, v15, 0x380

    xor-int/lit16 v8, v8, 0x180

    if-le v8, v11, :cond_16

    invoke-virtual {v10, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_17

    :cond_16
    and-int/lit16 v8, v15, 0x180

    if-ne v8, v11, :cond_18

    :cond_17
    const/4 v8, 0x1

    goto :goto_b

    :cond_18
    move/from16 v8, v17

    :goto_b
    or-int/2addr v6, v8

    and-int/lit16 v8, v15, 0x1c00

    xor-int/lit16 v8, v8, 0xc00

    if-le v8, v12, :cond_19

    invoke-virtual {v10, v13}, LfC;->d(I)Z

    move-result v8

    if-nez v8, :cond_1a

    :cond_19
    and-int/lit16 v8, v15, 0xc00

    if-ne v8, v12, :cond_1b

    :cond_1a
    const/4 v8, 0x1

    goto :goto_c

    :cond_1b
    move/from16 v8, v17

    :goto_c
    or-int/2addr v6, v8

    const v8, 0xe000

    and-int/2addr v8, v15

    xor-int/lit16 v8, v8, 0x6000

    const/16 v11, 0x4000

    if-le v8, v11, :cond_1c

    invoke-virtual {v10, v13}, LfC;->d(I)Z

    move-result v8

    if-nez v8, :cond_1d

    :cond_1c
    and-int/lit16 v8, v15, 0x6000

    if-ne v8, v11, :cond_1e

    :cond_1d
    const/4 v8, 0x1

    goto :goto_d

    :cond_1e
    move/from16 v8, v17

    :goto_d
    or-int/2addr v6, v8

    invoke-virtual {v10, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v6, v8

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v6, :cond_1f

    if-ne v8, v7, :cond_20

    :cond_1f
    move-object v8, v5

    goto :goto_e

    :cond_20
    move-object v11, v7

    goto :goto_f

    :goto_e
    invoke-interface {v2}, LIh;->d()F

    move-result v5

    new-instance v6, LxH;

    invoke-direct {v6, v4}, LxH;-><init>(Ln7;)V

    move-object v4, v7

    invoke-interface {v3}, LKh;->d()F

    move-result v7

    new-instance v2, Lza0;

    move-object v11, v4

    move-object v4, v3

    move-object/from16 v3, p1

    invoke-direct/range {v2 .. v8}, Lza0;-><init>(LIh;LKh;FLxH;FLxa0;)V

    invoke-virtual {v10, v2}, LfC;->j0(Ljava/lang/Object;)V

    move-object v8, v2

    :goto_f
    check-cast v8, Lza0;

    const/high16 v2, 0x1c00000

    and-int v2, v16, v2

    const/high16 v3, 0x800000

    if-ne v2, v3, :cond_21

    const/4 v2, 0x1

    goto :goto_10

    :cond_21
    move/from16 v2, v17

    :goto_10
    const/high16 v3, 0x70000

    and-int v3, v16, v3

    const/high16 v4, 0x20000

    if-ne v3, v4, :cond_22

    const/4 v3, 0x1

    goto :goto_11

    :cond_22
    move/from16 v3, v17

    :goto_11
    or-int/2addr v2, v3

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_23

    if-ne v3, v11, :cond_24

    :cond_23
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Lua0;

    invoke-direct {v2, v0}, Lua0;-><init>(LwB;)V

    new-instance v4, LwB;

    const v5, -0x471afb91

    const/4 v6, 0x1

    invoke-direct {v4, v2, v6, v5}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lva0;->a:Lva0;

    invoke-virtual {v10, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_24
    check-cast v3, Ljava/util/List;

    new-instance v2, Ln0;

    const/4 v4, 0x7

    invoke-direct {v2, v3, v4}, Ln0;-><init>(Ljava/lang/Object;I)V

    new-instance v3, LwB;

    const v4, 0x4bcece3c    # 2.7106424E7f

    const/4 v6, 0x1

    invoke-direct {v3, v2, v6, v4}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {v10, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_25

    if-ne v4, v11, :cond_26

    :cond_25
    new-instance v4, LH21;

    invoke-direct {v4, v8}, LH21;-><init>(Lza0;)V

    invoke-virtual {v10, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_26
    check-cast v4, LnX0;

    iget-wide v5, v10, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {v10}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v10, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {v10}, LfC;->c0()V

    iget-boolean v8, v10, LfC;->S:Z

    if-eqz v8, :cond_27

    invoke-virtual {v10, v7}, LfC;->k(Lte0;)V

    goto :goto_12

    :cond_27
    invoke-virtual {v10}, LfC;->m0()V

    :goto_12
    sget-object v7, LTB;->f:LAb;

    invoke-static {v10, v4, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {v10, v5, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v4, LTB;->g:LAb;

    invoke-static {v10, v2, v4}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->h:Li3;

    invoke-static {v10, v2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v2, LTB;->d:LAb;

    invoke-static {v10, v6, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v10, v2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v6, 0x1

    invoke-virtual {v10, v6}, LfC;->p(Z)V

    goto :goto_13

    :cond_28
    invoke-virtual {v10}, LfC;->R()V

    :goto_13
    invoke-virtual {v10}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_29

    new-instance v0, LsB;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move v6, v9

    invoke-direct/range {v0 .. v6}, LsB;-><init>(Lh11;LIh;LKh;LAa0;LwB;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_29
    return-void
.end method

.method public static final b0(ILjava/lang/String;)V
    .locals 5

    const-string v0, "counterName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    invoke-static {p1}, Lth0;->Z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, LIg;->A(ILjava/lang/String;)V

    return-void

    :cond_0
    invoke-static {p1}, Lth0;->Z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "traceCounter"

    :try_start_0
    sget-object v1, Lth0;->o:Ljava/lang/reflect/Method;

    if-nez v1, :cond_1

    const-class v1, Landroid/os/Trace;

    sget-object v2, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    const-class v3, Ljava/lang/String;

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    filled-new-array {v2, v3, v4}, [Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    sput-object v1, Lth0;->o:Ljava/lang/reflect/Method;

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v1, Lth0;->o:Ljava/lang/reflect/Method;

    if-eqz v1, :cond_2

    sget-wide v2, Lth0;->k:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {v2, p1, p0}, [Ljava/lang/Object;

    move-result-object p0

    const/4 p1, 0x0

    invoke-virtual {v1, p1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_2
    const-string p0, "Required value was null."

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_1
    invoke-static {v0, p0}, Lth0;->C(Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public static final c(Lql;Lkm;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, LtP1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LtP1;

    iget v1, v0, LtP1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LtP1;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LtP1;

    invoke-direct {v0, p1}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p1, v0, LtP1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LtP1;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LtP1;->f:Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :goto_1
    sget-object p1, LNp1;->b:LNp1;

    iput-object p0, v0, LtP1;->f:Lql;

    iput v3, v0, LtP1;->h:I

    check-cast p0, LX32;

    invoke-virtual {p0, p1, v0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_2
    check-cast p1, LLp1;

    iget-object v2, p1, LLp1;->a:Ljava/lang/Object;

    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_3
    if-ge v5, v4, :cond_5

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUp1;

    invoke-static {v6}, LpY0;->f(LUp1;)Z

    move-result v6

    if-nez v6, :cond_4

    goto :goto_1

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_5
    return-object p1
.end method

.method public static final c0(Landroid/widget/RemoteViews;Lpe2;LzZ;)V
    .locals 20

    move-object/from16 v1, p1

    move-object/from16 v0, p2

    iget-object v2, v1, Lpe2;->a:Landroid/content/Context;

    sget-object v9, LLj1;->u:LLj1;

    instance-of v3, v0, LAZ;

    if-eqz v3, :cond_1

    move-object v7, v0

    check-cast v7, LAZ;

    iget-object v0, v7, LIZ;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    iget-object v4, v7, LAZ;->c:Lfh0;

    iget-object v0, v7, LAZ;->d:Lo7;

    iget v2, v0, Lo7;->a:I

    new-instance v5, Lk7;

    invoke-direct {v5, v2}, Lk7;-><init>(I)V

    iget v0, v0, Lo7;->b:I

    new-instance v6, Lm7;

    invoke-direct {v6, v0}, Lm7;-><init>(I)V

    sget-object v2, LcK0;->c:LcK0;

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v6}, LWJ0;->b(Landroid/widget/RemoteViews;Lpe2;LcK0;ILfh0;Lk7;Lm7;)LOw0;

    move-result-object v2

    move-object v3, v1

    move-object v1, v0

    iget-object v0, v7, LAZ;->c:Lfh0;

    invoke-static {v3, v1, v0, v2}, LQF0;->k(Lpe2;Landroid/widget/RemoteViews;Lfh0;LOw0;)V

    iget-object v0, v7, LIZ;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LzZ;

    invoke-interface {v5}, LzZ;->b()Lfh0;

    move-result-object v6

    new-instance v8, Lv7;

    iget-object v9, v7, LAZ;->d:Lo7;

    invoke-direct {v8, v9}, Lv7;-><init>(Lo7;)V

    invoke-interface {v6, v8}, Lfh0;->b(Lfh0;)Lfh0;

    move-result-object v6

    invoke-interface {v5, v6}, LzZ;->a(Lfh0;)V

    goto :goto_0

    :cond_0
    invoke-static {v1, v3, v2, v0}, Lje0;->O(Landroid/widget/RemoteViews;Lpe2;LOw0;Ljava/util/List;)V

    return-void

    :cond_1
    move-object v3, v1

    move-object/from16 v1, p0

    instance-of v4, v0, LEZ;

    const-string v7, "setGravity"

    const/16 v5, 0x1f

    if-eqz v4, :cond_3

    move-object v10, v0

    check-cast v10, LEZ;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v5, :cond_2

    iget-object v0, v10, LEZ;->c:Lfh0;

    invoke-interface {v0, v9}, Lfh0;->any(Lkotlin/jvm/functions/Function1;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, LcK0;->B:LcK0;

    :goto_1
    move-object v2, v0

    goto :goto_2

    :cond_2
    sget-object v0, LcK0;->a:LcK0;

    goto :goto_1

    :goto_2
    iget-object v11, v10, LIZ;->b:Ljava/util/ArrayList;

    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v3

    iget-object v4, v10, LEZ;->c:Lfh0;

    iget v0, v10, LEZ;->e:I

    new-instance v6, Lm7;

    invoke-direct {v6, v0}, Lm7;-><init>(I)V

    const/4 v5, 0x0

    move-object v0, v1

    move-object/from16 v1, p1

    invoke-static/range {v0 .. v6}, LWJ0;->b(Landroid/widget/RemoteViews;Lpe2;LcK0;ILfh0;Lk7;Lm7;)LOw0;

    move-result-object v12

    move-object v13, v0

    iget v0, v12, LOw0;->a:I

    new-instance v1, Lo7;

    iget v2, v10, LEZ;->d:I

    iget v3, v10, LEZ;->e:I

    invoke-direct {v1, v2, v3}, Lo7;-><init>(II)V

    invoke-static {v1}, Lje0;->Y(Lo7;)I

    move-result v1

    invoke-virtual {v13, v0, v7, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const/4 v7, 0x0

    const/16 v8, 0x6fff

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    move-object/from16 v0, p1

    invoke-static/range {v0 .. v8}, Lpe2;->a(Lpe2;ILjava/util/concurrent/atomic/AtomicInteger;LOw0;Ljava/util/concurrent/atomic/AtomicBoolean;JLjava/lang/Integer;I)Lpe2;

    move-result-object v1

    move-object v3, v0

    iget-object v0, v10, LEZ;->c:Lfh0;

    invoke-static {v1, v13, v0, v12}, LQF0;->k(Lpe2;Landroid/widget/RemoteViews;Lfh0;LOw0;)V

    invoke-static {v13, v3, v12, v11}, Lje0;->O(Landroid/widget/RemoteViews;Lpe2;LOw0;Ljava/util/List;)V

    iget-object v0, v10, LEZ;->c:Lfh0;

    invoke-interface {v0, v9}, Lfh0;->any(Lkotlin/jvm/functions/Function1;)Z

    move-result v0

    if-eqz v0, :cond_31

    invoke-static {v11}, Lje0;->l(Ljava/util/List;)V

    return-void

    :cond_3
    move-object v13, v1

    instance-of v1, v0, LBZ;

    if-eqz v1, :cond_5

    move-object v10, v0

    check-cast v10, LBZ;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v5, :cond_4

    iget-object v0, v10, LBZ;->c:Lfh0;

    invoke-interface {v0, v9}, Lfh0;->any(Lkotlin/jvm/functions/Function1;)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, LcK0;->C:LcK0;

    :goto_3
    move-object v2, v0

    goto :goto_4

    :cond_4
    sget-object v0, LcK0;->b:LcK0;

    goto :goto_3

    :goto_4
    iget-object v11, v10, LIZ;->b:Ljava/util/ArrayList;

    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v3

    iget-object v4, v10, LBZ;->c:Lfh0;

    iget v0, v10, LBZ;->e:I

    new-instance v5, Lk7;

    invoke-direct {v5, v0}, Lk7;-><init>(I)V

    const/4 v6, 0x0

    move-object/from16 v1, p1

    move-object v0, v13

    invoke-static/range {v0 .. v6}, LWJ0;->b(Landroid/widget/RemoteViews;Lpe2;LcK0;ILfh0;Lk7;Lm7;)LOw0;

    move-result-object v12

    iget v0, v12, LOw0;->a:I

    new-instance v1, Lo7;

    iget v2, v10, LBZ;->e:I

    iget v3, v10, LBZ;->d:I

    invoke-direct {v1, v2, v3}, Lo7;-><init>(II)V

    invoke-static {v1}, Lje0;->Y(Lo7;)I

    move-result v1

    invoke-virtual {v13, v0, v7, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    const/4 v7, 0x0

    const/16 v8, 0x6fff

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    move-object/from16 v0, p1

    invoke-static/range {v0 .. v8}, Lpe2;->a(Lpe2;ILjava/util/concurrent/atomic/AtomicInteger;LOw0;Ljava/util/concurrent/atomic/AtomicBoolean;JLjava/lang/Integer;I)Lpe2;

    move-result-object v1

    move-object v3, v0

    iget-object v0, v10, LBZ;->c:Lfh0;

    invoke-static {v1, v13, v0, v12}, LQF0;->k(Lpe2;Landroid/widget/RemoteViews;Lfh0;LOw0;)V

    invoke-static {v13, v3, v12, v11}, Lje0;->O(Landroid/widget/RemoteViews;Lpe2;LOw0;Ljava/util/List;)V

    iget-object v0, v10, LBZ;->c:Lfh0;

    invoke-interface {v0, v9}, Lfh0;->any(Lkotlin/jvm/functions/Function1;)Z

    move-result v0

    if-eqz v0, :cond_31

    invoke-static {v11}, Lje0;->l(Ljava/util/List;)V

    return-void

    :cond_5
    instance-of v1, v0, LHZ;

    const/4 v6, 0x2

    const-string v7, "GlanceAppWidget"

    if-eqz v1, :cond_1f

    check-cast v0, LHZ;

    sget-object v1, LcK0;->d:LcK0;

    iget-object v9, v0, LHZ;->d:Lfh0;

    invoke-static {v13, v3, v1, v9}, LWJ0;->c(Landroid/widget/RemoteViews;Lpe2;LcK0;Lfh0;)LOw0;

    move-result-object v1

    iget v9, v1, LOw0;->a:I

    iget-object v10, v0, LHZ;->a:Ljava/lang/String;

    iget-object v11, v0, LHZ;->b:LE92;

    iget v12, v0, LHZ;->c:I

    const v14, 0x7fffffff

    if-eq v12, v14, :cond_6

    const-string v14, "setMaxLines"

    invoke-virtual {v13, v9, v14, v12}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    :cond_6
    if-nez v11, :cond_7

    invoke-virtual {v13, v9, v10}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    move-object/from16 v19, v1

    goto/16 :goto_b

    :cond_7
    new-instance v12, Landroid/text/SpannableString;

    invoke-direct {v12, v10}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    invoke-virtual {v12}, Landroid/text/SpannableString;->length()I

    move-result v10

    iget-object v14, v11, LE92;->b:LM92;

    if-eqz v14, :cond_9

    iget-wide v14, v14, LM92;->a:J

    const-wide v16, 0xff00000000L

    and-long v16, v14, v16

    const-wide v18, 0x100000000L

    cmp-long v16, v16, v18

    if-nez v16, :cond_8

    invoke-static {v14, v15}, LM92;->c(J)F

    move-result v14

    invoke-virtual {v13, v9, v6, v14}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    goto :goto_5

    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Only Sp is currently supported for font sizes"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_9
    :goto_5
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    iget-object v15, v11, LE92;->c:Lnc0;

    if-eqz v15, :cond_c

    iget v15, v15, Lnc0;->a:I

    const/16 v4, 0x2bc

    if-ne v15, v4, :cond_a

    const v4, 0x7f14017b

    goto :goto_6

    :cond_a
    const/16 v4, 0x1f4

    if-ne v15, v4, :cond_b

    const v4, 0x7f14017d

    goto :goto_6

    :cond_b
    const v4, 0x7f14017e

    :goto_6
    new-instance v15, Landroid/text/style/TextAppearanceSpan;

    invoke-direct {v15, v2, v4}, Landroid/text/style/TextAppearanceSpan;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_c
    iget-object v4, v11, LE92;->d:LI62;

    if-eqz v4, :cond_1a

    iget v4, v4, LI62;->a:I

    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    const-string v6, "Unknown TextAlign: "

    const/4 v8, 0x3

    move-object/from16 v19, v1

    const/4 v1, 0x5

    if-lt v15, v5, :cond_12

    if-ne v4, v8, :cond_d

    const/4 v8, 0x1

    goto :goto_7

    :cond_d
    const/4 v15, 0x1

    if-ne v4, v15, :cond_e

    goto :goto_7

    :cond_e
    const/4 v8, 0x2

    if-ne v4, v8, :cond_f

    move v8, v1

    goto :goto_7

    :cond_f
    const v8, 0x800003

    const/4 v15, 0x4

    if-ne v4, v15, :cond_10

    goto :goto_7

    :cond_10
    if-ne v4, v1, :cond_11

    const v8, 0x800005

    goto :goto_7

    :cond_11
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v4}, LI62;->a(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :goto_7
    or-int/lit8 v1, v8, 0x30

    sget-object v4, LL92;->a:LL92;

    invoke-virtual {v4, v13, v9, v1}, LL92;->a(Landroid/widget/RemoteViews;II)V

    goto :goto_9

    :cond_12
    new-instance v15, Landroid/text/style/AlignmentSpan$Standard;

    iget-boolean v5, v3, Lpe2;->c:Z

    if-ne v4, v8, :cond_13

    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    goto :goto_8

    :cond_13
    const/4 v8, 0x1

    if-ne v4, v8, :cond_15

    if-eqz v5, :cond_14

    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    goto :goto_8

    :cond_14
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    goto :goto_8

    :cond_15
    const/4 v8, 0x2

    if-ne v4, v8, :cond_17

    if-eqz v5, :cond_16

    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    goto :goto_8

    :cond_16
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    goto :goto_8

    :cond_17
    const/4 v5, 0x4

    if-ne v4, v5, :cond_18

    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    goto :goto_8

    :cond_18
    if-ne v4, v1, :cond_19

    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    goto :goto_8

    :cond_19
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v4}, LI62;->a(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    :goto_8
    invoke-direct {v15, v1}, Landroid/text/style/AlignmentSpan$Standard;-><init>(Landroid/text/Layout$Alignment;)V

    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_1a
    move-object/from16 v19, v1

    :goto_9
    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/text/ParcelableSpan;

    const/16 v5, 0x11

    const/4 v6, 0x0

    invoke-virtual {v12, v4, v6, v10, v5}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    goto :goto_a

    :cond_1b
    invoke-virtual {v13, v9, v12}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    iget-object v1, v11, LE92;->a:LIz;

    instance-of v4, v1, Lu80;

    if-eqz v4, :cond_1c

    check-cast v1, Lu80;

    iget-wide v1, v1, Lu80;->a:J

    invoke-static {v1, v2}, LyB2;->a0(J)I

    move-result v1

    invoke-virtual {v13, v9, v1}, Landroid/widget/RemoteViews;->setTextColor(II)V

    goto :goto_b

    :cond_1c
    instance-of v4, v1, LMH1;

    if-eqz v4, :cond_1e

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1f

    if-lt v4, v5, :cond_1d

    check-cast v1, LMH1;

    iget v1, v1, LMH1;->a:I

    const-string v2, "setTextColor"

    invoke-static {v13, v9, v2, v1}, LHG1;->g(Landroid/widget/RemoteViews;ILjava/lang/String;I)V

    goto :goto_b

    :cond_1d
    check-cast v1, LMH1;

    invoke-virtual {v1, v2}, LMH1;->a(Landroid/content/Context;)J

    move-result-wide v1

    invoke-static {v1, v2}, LyB2;->a0(J)I

    move-result v1

    invoke-virtual {v13, v9, v1}, Landroid/widget/RemoteViews;->setTextColor(II)V

    goto :goto_b

    :cond_1e
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Unexpected text color: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :goto_b
    iget-object v0, v0, LHZ;->d:Lfh0;

    move-object/from16 v1, v19

    invoke-static {v3, v13, v0, v1}, LQF0;->k(Lpe2;Landroid/widget/RemoteViews;Lfh0;LOw0;)V

    return-void

    :cond_1f
    const/4 v6, 0x0

    instance-of v1, v0, LGZ;

    if-eqz v1, :cond_20

    check-cast v0, LGZ;

    sget-object v1, LcK0;->i:LcK0;

    iget-object v2, v0, LGZ;->a:Lfh0;

    invoke-static {v13, v3, v1, v2}, LWJ0;->c(Landroid/widget/RemoteViews;Lpe2;LcK0;Lfh0;)LOw0;

    move-result-object v1

    iget-object v0, v0, LGZ;->a:Lfh0;

    invoke-static {v3, v13, v0, v1}, LQF0;->k(Lpe2;Landroid/widget/RemoteViews;Lfh0;LOw0;)V

    return-void

    :cond_20
    instance-of v1, v0, LDZ;

    if-eqz v1, :cond_30

    check-cast v0, LDZ;

    invoke-static {v0}, LHP;->C(LDZ;)Z

    move-result v1

    iget v4, v0, LDZ;->d:I

    if-nez v4, :cond_22

    if-eqz v1, :cond_21

    sget-object v1, LcK0;->w:LcK0;

    goto :goto_d

    :cond_21
    sget-object v1, LcK0;->t:LcK0;

    goto :goto_d

    :cond_22
    sget-object v5, LcK0;->u:LcK0;

    const/4 v15, 0x1

    if-ne v4, v15, :cond_24

    if-eqz v1, :cond_23

    sget-object v1, LcK0;->x:LcK0;

    goto :goto_d

    :cond_23
    :goto_c
    move-object v1, v5

    goto :goto_d

    :cond_24
    const/4 v8, 0x2

    if-ne v4, v8, :cond_26

    if-eqz v1, :cond_25

    sget-object v1, LcK0;->y:LcK0;

    goto :goto_d

    :cond_25
    sget-object v1, LcK0;->v:LcK0;

    goto :goto_d

    :cond_26
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported ContentScale user: "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v4, v0, LDZ;->d:I

    invoke-static {v4}, LbF;->a(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_c

    :goto_d
    iget-object v4, v0, LDZ;->a:Lfh0;

    invoke-static {v13, v3, v1, v4}, LWJ0;->c(Landroid/widget/RemoteViews;Lpe2;LcK0;Lfh0;)LOw0;

    move-result-object v1

    iget v4, v1, LOw0;->a:I

    iget-object v5, v0, LDZ;->b:LCr0;

    instance-of v7, v5, LCa;

    if-eqz v7, :cond_27

    check-cast v5, LCa;

    iget v5, v5, LCa;->a:I

    invoke-virtual {v13, v4, v5}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    goto :goto_e

    :cond_27
    instance-of v7, v5, LBo;

    if-eqz v7, :cond_2f

    check-cast v5, LBo;

    iget-object v5, v5, LBo;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v13, v4, v5}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    :goto_e
    iget-object v5, v0, LDZ;->c:LWb2;

    if-eqz v5, :cond_2a

    instance-of v7, v5, LWb2;

    if-eqz v7, :cond_29

    iget-object v5, v5, LWb2;->a:LIz;

    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x1f

    if-lt v7, v8, :cond_28

    sget-object v2, LQr0;->a:LQr0;

    invoke-virtual {v2, v3, v13, v5, v4}, LQr0;->a(Lpe2;Landroid/widget/RemoteViews;LIz;I)V

    goto :goto_f

    :cond_28
    invoke-interface {v5, v2}, LIz;->a(Landroid/content/Context;)J

    move-result-wide v7

    invoke-static {v7, v8}, LyB2;->a0(J)I

    move-result v2

    const-string v5, "setColorFilter"

    invoke-virtual {v13, v4, v5, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto :goto_f

    :cond_29
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "An unsupported ColorFilter was used."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2a
    :goto_f
    iget-object v2, v0, LDZ;->a:Lfh0;

    invoke-static {v3, v13, v2, v1}, LQF0;->k(Lpe2;Landroid/widget/RemoteViews;Lfh0;LOw0;)V

    iget v1, v0, LDZ;->d:I

    const/4 v15, 0x1

    if-ne v1, v15, :cond_2e

    iget-object v1, v0, LDZ;->a:Lfh0;

    sget-object v2, Lnr0;->o:Lnr0;

    const/4 v3, 0x0

    invoke-interface {v1, v3, v2}, Lfh0;->foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXs2;

    if-eqz v1, :cond_2b

    iget-object v1, v1, LXs2;->a:LNT;

    goto :goto_10

    :cond_2b
    move-object v1, v3

    :goto_10
    sget-object v2, LMT;->a:LMT;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2d

    iget-object v0, v0, LDZ;->a:Lfh0;

    sget-object v1, Lnr0;->p:Lnr0;

    invoke-interface {v0, v3, v1}, Lfh0;->foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUj0;

    if-eqz v0, :cond_2c

    iget-object v3, v0, LUj0;->a:LNT;

    :cond_2c
    invoke-static {v3, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2e

    :cond_2d
    const/4 v6, 0x1

    :cond_2e
    const-string v0, "setAdjustViewBounds"

    invoke-virtual {v13, v4, v0, v6}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    return-void

    :cond_2f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "An unsupported ImageProvider type was used."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_30
    instance-of v1, v0, LFZ;

    if-eqz v1, :cond_33

    check-cast v0, LFZ;

    iget-object v0, v0, LIZ;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v15, 0x1

    if-gt v1, v15, :cond_32

    invoke-static {v0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LzZ;

    if-eqz v0, :cond_31

    invoke-static {v13, v3, v0}, Lje0;->c0(Landroid/widget/RemoteViews;Lpe2;LzZ;)V

    :cond_31
    return-void

    :cond_32
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Size boxes can only have at most one child "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ". The normalization of the composition tree failed."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_33
    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unknown element type "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public static final d(LEn2;Landroidx/compose/ui/node/LayoutNode;)V
    .locals 4

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object p1, p1, LqN;->d:Ljava/lang/Object;

    check-cast p1, LCw0;

    const-wide/16 v0, 0x0

    invoke-virtual {p1, v0, v1}, Lk91;->W(J)J

    move-result-wide v0

    const/16 p1, 0x20

    shr-long v2, v0, p1

    long-to-int p1, v2

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v1

    add-int/2addr v1, p1

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v2

    add-int/2addr v2, v0

    invoke-virtual {p0, p1, v0, v1, v2}, Landroid/view/View;->layout(IIII)V

    return-void
.end method

.method public static final d0(Landroid/content/Context;ILKG1;LXI0;ILandroid/content/ComponentName;)Landroid/widget/RemoteViews;
    .locals 20

    move/from16 v0, p4

    new-instance v1, Lpe2;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Configuration;->getLayoutDirection()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v2, v4, :cond_0

    move v2, v4

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    new-instance v8, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v8, v4}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    new-instance v9, LOw0;

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct {v9, v3, v3, v5, v6}, LOw0;-><init>(IILjava/util/Map;I)V

    new-instance v10, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v10, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    const/4 v13, -0x1

    const/4 v14, 0x0

    const/4 v6, -0x1

    const/4 v7, 0x0

    const-wide v11, 0x7fc000007fc00000L    # 2.247117487993712E307

    const/4 v15, 0x0

    move/from16 v3, p1

    move-object/from16 v5, p3

    move-object/from16 v16, p5

    move v4, v2

    move-object/from16 v2, p0

    invoke-direct/range {v1 .. v16}, Lpe2;-><init>(Landroid/content/Context;IZLXI0;IZLjava/util/concurrent/atomic/AtomicInteger;LOw0;Ljava/util/concurrent/atomic/AtomicBoolean;JIZLjava/lang/Integer;Landroid/content/ComponentName;)V

    move-object v2, v1

    move-object/from16 v1, p2

    iget-object v1, v1, LIZ;->b:Ljava/util/ArrayList;

    if-eqz v1, :cond_2

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_2

    :cond_1
    const/4 v4, 0x0

    const/4 v6, 0x1

    goto :goto_1

    :cond_2
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LzZ;

    instance-of v4, v4, LFZ;

    if-nez v4, :cond_3

    invoke-static {v1}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LzZ;

    invoke-interface {v1}, LzZ;->b()Lfh0;

    move-result-object v3

    invoke-static {v2, v3, v0}, LWJ0;->a(Lpe2;Lfh0;I)LJG1;

    move-result-object v0

    iget-object v3, v0, LJG1;->a:Landroid/widget/RemoteViews;

    iget-object v0, v0, LJG1;->b:LOw0;

    const/4 v4, 0x0

    invoke-virtual {v2, v0, v4}, Lpe2;->b(LOw0;I)Lpe2;

    move-result-object v5

    new-instance v9, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v9, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    new-instance v7, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v6, 0x1

    invoke-direct {v7, v6}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    const/4 v12, 0x0

    const/16 v13, 0x7ebf

    const/4 v6, 0x0

    const/4 v8, 0x0

    const-wide/16 v10, 0x0

    invoke-static/range {v5 .. v13}, Lpe2;->a(Lpe2;ILjava/util/concurrent/atomic/AtomicInteger;LOw0;Ljava/util/concurrent/atomic/AtomicBoolean;JLjava/lang/Integer;I)Lpe2;

    move-result-object v0

    invoke-static {v3, v0, v1}, Lje0;->c0(Landroid/widget/RemoteViews;Lpe2;LzZ;)V

    return-object v3

    :goto_1
    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    const-string v5, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox"

    invoke-static {v3, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, LFZ;

    iget-object v3, v3, LFZ;->d:LxV1;

    new-instance v7, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-static {v1, v8}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LzZ;

    invoke-static {v9, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v10, v9

    check-cast v10, LFZ;

    iget-wide v10, v10, LFZ;->c:J

    invoke-interface {v9}, LzZ;->b()Lfh0;

    move-result-object v12

    invoke-static {v2, v12, v0}, LWJ0;->a(Lpe2;Lfh0;I)LJG1;

    move-result-object v12

    iget-object v13, v12, LJG1;->a:Landroid/widget/RemoteViews;

    iget-object v12, v12, LJG1;->b:LOw0;

    invoke-virtual {v2, v12, v4}, Lpe2;->b(LOw0;I)Lpe2;

    move-result-object v12

    new-instance v15, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v15, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    move-object v14, v13

    new-instance v13, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v13, v6}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    const/16 v18, 0x0

    const/16 v19, 0x7cbf

    move-wide/from16 v16, v10

    move-object v11, v12

    const/4 v12, 0x0

    move-object v10, v14

    const/4 v14, 0x0

    invoke-static/range {v11 .. v19}, Lpe2;->a(Lpe2;ILjava/util/concurrent/atomic/AtomicInteger;LOw0;Ljava/util/concurrent/atomic/AtomicBoolean;JLjava/lang/Integer;I)Lpe2;

    move-result-object v11

    invoke-static {v10, v11, v9}, Lje0;->c0(Landroid/widget/RemoteViews;Lpe2;LzZ;)V

    new-instance v9, Landroid/util/SizeF;

    invoke-static/range {v16 .. v17}, LJV;->b(J)F

    move-result v11

    invoke-static/range {v16 .. v17}, LJV;->a(J)F

    move-result v12

    invoke-direct {v9, v11, v12}, Landroid/util/SizeF;-><init>(FF)V

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    instance-of v0, v3, LwV1;

    if-eqz v0, :cond_5

    invoke-static {v7}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, Landroid/widget/RemoteViews;

    return-object v0

    :cond_5
    sget-object v0, LvV1;->a:LvV1;

    invoke-static {v3, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_6

    sget-object v0, Lve;->a:Lve;

    invoke-static {v7}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, Lve;->a(Ljava/util/Map;)Landroid/widget/RemoteViews;

    move-result-object v0

    return-object v0

    :cond_6
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v6, :cond_8

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ne v0, v1, :cond_7

    goto :goto_3

    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "unsupported views size"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    :goto_3
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {v7, v8}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/Pair;

    iget-object v3, v3, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v3, Landroid/widget/RemoteViews;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-eq v2, v6, :cond_b

    if-ne v2, v1, :cond_a

    new-instance v1, Landroid/widget/RemoteViews;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/widget/RemoteViews;

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/widget/RemoteViews;

    invoke-direct {v1, v2, v0}, Landroid/widget/RemoteViews;-><init>(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V

    return-object v1

    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "There must be between 1 and 2 views."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_b
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/widget/RemoteViews;

    return-object v0

    :cond_c
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method public static final e(Lql;LB72;LLp1;ILkm;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p4, LxP1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LxP1;

    iget v1, v0, LxP1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LxP1;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LxP1;

    invoke-direct {v0, p4}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p4, v0, LxP1;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LxP1;->k:I

    const/4 v3, 0x0

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v6, :cond_2

    if-ne v2, v5, :cond_1

    iget-object p1, v0, LxP1;->g:LB72;

    iget-object p0, v0, LxP1;->f:Lql;

    :try_start_0
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception p0

    goto/16 :goto_6

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-wide p0, v0, LxP1;->i:J

    iget-object p2, v0, LxP1;->h:LXE1;

    iget-object p3, v0, LxP1;->g:LB72;

    iget-object v2, v0, LxP1;->f:Lql;

    :try_start_1
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1

    move-wide v7, p0

    move-object p1, p3

    move-object p0, v2

    goto :goto_2

    :catch_1
    move-exception p0

    move-object p1, p3

    goto/16 :goto_6

    :cond_3
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    iget-object p2, p2, LLp1;->a:Ljava/lang/Object;

    invoke-static {p2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LUp1;

    iget-wide v7, p2, LUp1;->a:J

    iget-wide v9, p2, LUp1;->c:J

    if-le p3, v5, :cond_4

    sget-object p2, LZ81;->m:LqP1;

    goto :goto_1

    :cond_4
    sget-object p2, LZ81;->l:LqP1;

    :goto_1
    invoke-interface {p1, v9, v10, p2}, LB72;->a(JLqP1;)V

    new-instance p2, LXE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    const-wide p3, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide p3, p2, LXE1;->a:J

    check-cast p0, LX32;

    invoke-virtual {p0}, LX32;->m()LBn2;

    move-result-object p3

    invoke-interface {p3}, LBn2;->b()J

    move-result-wide p3

    new-instance v2, LyP1;

    invoke-direct {v2, v7, v8, p2, v3}, LyP1;-><init>(JLXE1;LyF;)V

    iput-object p0, v0, LxP1;->f:Lql;

    iput-object p1, v0, LxP1;->g:LB72;

    iput-object p2, v0, LxP1;->h:LXE1;

    iput-wide v7, v0, LxP1;->i:J

    iput v6, v0, LxP1;->k:I

    invoke-virtual {p0, p3, p4, v2, v0}, LX32;->v(JLkotlin/jvm/functions/Function2;Lkm;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_5

    goto :goto_3

    :cond_5
    :goto_2
    check-cast p4, LAV;

    if-nez p4, :cond_6

    sget-object p4, LAV;->c:LAV;

    :cond_6
    sget-object p3, LAV;->d:LAV;

    if-ne p4, p3, :cond_7

    invoke-interface {p1}, LB72;->onCancel()V

    return-object v4

    :cond_7
    sget-object p3, LAV;->a:LAV;

    if-ne p4, p3, :cond_8

    invoke-interface {p1}, LB72;->onStop()V

    return-object v4

    :cond_8
    sget-object p3, LAV;->b:LAV;

    if-ne p4, p3, :cond_9

    iget-wide p2, p2, LXE1;->a:J

    invoke-interface {p1, p2, p3}, LB72;->d(J)V

    :cond_9
    new-instance p2, LHT0;

    const/4 p3, 0x2

    invoke-direct {p2, p1, p3}, LHT0;-><init>(LB72;I)V

    iput-object p0, v0, LxP1;->f:Lql;

    iput-object p1, v0, LxP1;->g:LB72;

    iput-object v3, v0, LxP1;->h:LXE1;

    iput v5, v0, LxP1;->k:I

    invoke-static {p0, v7, v8, p2, v0}, LgW;->e(Lql;JLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_a

    :goto_3
    return-object v1

    :cond_a
    :goto_4
    check-cast p4, Ljava/lang/Boolean;

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_d

    check-cast p0, LX32;

    iget-object p0, p0, LX32;->f:LZ32;

    iget-object p0, p0, LZ32;->f:LLp1;

    iget-object p0, p0, LLp1;->a:Ljava/lang/Object;

    move-object p2, p0

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p2

    const/4 p3, 0x0

    :goto_5
    if-ge p3, p2, :cond_c

    invoke-interface {p0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, LUp1;

    invoke-static {p4}, LpY0;->h(LUp1;)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p4}, LUp1;->a()V

    :cond_b
    add-int/lit8 p3, p3, 0x1

    goto :goto_5

    :cond_c
    invoke-interface {p1}, LB72;->onStop()V

    return-object v4

    :cond_d
    invoke-interface {p1}, LB72;->onCancel()V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    return-object v4

    :goto_6
    invoke-interface {p1}, LB72;->onCancel()V

    throw p0
.end method

.method public static e0(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/List;
    .locals 15

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_7

    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v4

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    const-string v6, "Every DNS server must be a unicast literal IP address."

    const-string v7, "DNS_OPTIMIZER_INVALID_SERVER_ADDRESS"

    if-ne v4, v5, :cond_6

    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LdV;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-static {v4}, LdV;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_5

    :try_start_0
    invoke-static {v5}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/InetAddress;->getAddress()[B

    move-result-object v5

    array-length v8, v5

    const/4 v9, 0x4

    const/4 v10, 0x1

    const/16 v11, 0xff

    if-ne v8, v9, :cond_2

    aget-byte v8, v5, v2

    and-int/2addr v8, v11

    const/4 v9, 0x3

    const/4 v12, 0x2

    if-nez v8, :cond_0

    aget-byte v13, v5, v10

    if-nez v13, :cond_0

    aget-byte v13, v5, v12

    if-nez v13, :cond_0

    aget-byte v13, v5, v9

    if-nez v13, :cond_0

    move v13, v10

    goto :goto_1

    :cond_0
    move v13, v2

    :goto_1
    if-ne v8, v11, :cond_1

    aget-byte v14, v5, v10

    and-int/2addr v14, v11

    if-ne v14, v11, :cond_1

    aget-byte v12, v5, v12

    and-int/2addr v12, v11

    if-ne v12, v11, :cond_1

    aget-byte v5, v5, v9

    and-int/2addr v5, v11

    if-ne v5, v11, :cond_1

    goto :goto_2

    :cond_1
    move v10, v2

    :goto_2
    if-nez v13, :cond_5

    if-nez v10, :cond_5

    const/16 v5, 0xe0

    if-ge v8, v5, :cond_5

    goto :goto_5

    :cond_2
    array-length v8, v5

    move v9, v2

    move v12, v10

    :goto_3
    if-ge v9, v8, :cond_4

    aget-byte v13, v5, v9

    if-nez v13, :cond_3

    move v13, v10

    goto :goto_4

    :cond_3
    move v13, v2

    :goto_4
    and-int/2addr v12, v13

    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_4
    if-nez v12, :cond_5

    aget-byte v5, v5, v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    and-int/2addr v5, v11

    if-eq v5, v11, :cond_5

    :goto_5
    invoke-interface {v0, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :catch_0
    :cond_5
    new-instance p0, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;

    invoke-direct {p0, v7, v6}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p0

    :cond_6
    new-instance p0, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;

    invoke-direct {p0, v7, v6}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p0

    :cond_7
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result p0

    if-nez p0, :cond_9

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    move-result p0

    const/16 v1, 0x20

    if-gt p0, v1, :cond_8

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_8
    new-instance p0, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;

    const-string v0, "DNS_OPTIMIZER_TOO_MANY_SERVERS"

    const-string v1, "A benchmark round accepts at most 32 unique DNS servers."

    invoke-direct {p0, v0, v1}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p0

    :cond_9
    new-instance p0, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;

    const-string v0, "DNS_OPTIMIZER_EMPTY_SERVER_LIST"

    const-string v1, "At least one DNS server is required."

    invoke-direct {p0, v0, v1}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p0
.end method

.method public static final f(FF)F
    .locals 5

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v0

    cmpg-float v0, p0, v0

    if-gez v0, :cond_0

    const/4 v0, 0x1

    int-to-float v0, v0

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    div-float v1, p0, v1

    sub-float/2addr v1, v0

    float-to-double v1, v1

    const/4 v3, 0x3

    int-to-double v3, v3

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v1

    double-to-float v1, v1

    add-float/2addr v0, v1

    goto :goto_0

    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    :goto_0
    mul-float/2addr p1, v0

    add-float/2addr p1, p0

    const/4 p0, 0x0

    cmpg-float v0, p1, p0

    if-gez v0, :cond_1

    return p0

    :cond_1
    return p1
.end method

.method public static f0(ILZD;LmE;)V
    .locals 19

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    iget-boolean v2, v1, LmE;->n:Z

    if-eqz v2, :cond_0

    return-void

    :cond_0
    instance-of v2, v1, LnE;

    if-nez v2, :cond_1

    invoke-virtual {v1}, LmE;->z()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1}, Lje0;->j(LmE;)Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v2, LXm;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-static {v1, v0, v2}, LnE;->V(LmE;LZD;LXm;)V

    :cond_1
    const/4 v2, 0x3

    invoke-virtual {v1, v2}, LmE;->i(I)LRD;

    move-result-object v3

    const/4 v4, 0x5

    invoke-virtual {v1, v4}, LmE;->i(I)LRD;

    move-result-object v4

    invoke-virtual {v3}, LRD;->d()I

    move-result v5

    invoke-virtual {v4}, LRD;->d()I

    move-result v6

    iget-object v7, v3, LRD;->a:Ljava/util/HashSet;

    const/16 v9, 0x8

    if-eqz v7, :cond_d

    iget-boolean v3, v3, LRD;->c:Z

    if-eqz v3, :cond_d

    invoke-virtual {v7}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LRD;

    iget-object v12, v7, LRD;->d:LmE;

    add-int/lit8 v13, p0, 0x1

    invoke-static {v12}, Lje0;->j(LmE;)Z

    move-result v14

    iget-object v15, v12, LmE;->J:LRD;

    const/16 v16, 0x0

    iget-object v8, v12, LmE;->L:LRD;

    invoke-virtual {v12}, LmE;->z()Z

    move-result v17

    if-eqz v17, :cond_3

    if-eqz v14, :cond_3

    new-instance v10, LXm;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    invoke-static {v12, v0, v10}, LnE;->V(LmE;LZD;LXm;)V

    :cond_3
    if-ne v7, v15, :cond_4

    iget-object v10, v8, LRD;->f:LRD;

    if-eqz v10, :cond_4

    iget-boolean v10, v10, LRD;->c:Z

    if-nez v10, :cond_5

    :cond_4
    if-ne v7, v8, :cond_6

    iget-object v10, v15, LRD;->f:LRD;

    if-eqz v10, :cond_6

    iget-boolean v10, v10, LRD;->c:Z

    if-eqz v10, :cond_6

    :cond_5
    const/4 v10, 0x1

    :goto_1
    const/16 v18, 0x1

    goto :goto_2

    :cond_6
    const/4 v10, 0x0

    goto :goto_1

    :goto_2
    iget-object v11, v12, LmE;->p0:[I

    aget v11, v11, v18

    if-ne v11, v2, :cond_9

    if-eqz v14, :cond_7

    goto :goto_3

    :cond_7
    if-ne v11, v2, :cond_2

    iget v7, v12, LmE;->y:I

    if-ltz v7, :cond_2

    iget v7, v12, LmE;->x:I

    if-ltz v7, :cond_2

    iget v7, v12, LmE;->g0:I

    if-eq v7, v9, :cond_8

    iget v7, v12, LmE;->s:I

    if-nez v7, :cond_2

    iget v7, v12, LmE;->W:F

    cmpl-float v7, v7, v16

    if-nez v7, :cond_2

    :cond_8
    invoke-virtual {v12}, LmE;->y()Z

    move-result v7

    if-nez v7, :cond_2

    iget-boolean v7, v12, LmE;->F:Z

    if-nez v7, :cond_2

    if-eqz v10, :cond_2

    invoke-virtual {v12}, LmE;->y()Z

    move-result v7

    if-nez v7, :cond_2

    invoke-static {v13, v1, v0, v12}, Lje0;->X(ILmE;LZD;LmE;)V

    goto :goto_0

    :cond_9
    :goto_3
    invoke-virtual {v12}, LmE;->z()Z

    move-result v11

    if-eqz v11, :cond_a

    goto/16 :goto_0

    :cond_a
    if-ne v7, v15, :cond_b

    iget-object v11, v8, LRD;->f:LRD;

    if-nez v11, :cond_b

    invoke-virtual {v15}, LRD;->e()I

    move-result v7

    add-int/2addr v7, v5

    invoke-virtual {v12}, LmE;->k()I

    move-result v8

    add-int/2addr v8, v7

    invoke-virtual {v12, v7, v8}, LmE;->K(II)V

    invoke-static {v13, v0, v12}, Lje0;->f0(ILZD;LmE;)V

    goto/16 :goto_0

    :cond_b
    if-ne v7, v8, :cond_c

    iget-object v7, v15, LRD;->f:LRD;

    if-nez v7, :cond_c

    invoke-virtual {v8}, LRD;->e()I

    move-result v7

    sub-int v7, v5, v7

    invoke-virtual {v12}, LmE;->k()I

    move-result v8

    sub-int v8, v7, v8

    invoke-virtual {v12, v8, v7}, LmE;->K(II)V

    invoke-static {v13, v0, v12}, Lje0;->f0(ILZD;LmE;)V

    goto/16 :goto_0

    :cond_c
    if-eqz v10, :cond_2

    invoke-virtual {v12}, LmE;->y()Z

    move-result v7

    if-nez v7, :cond_2

    invoke-static {v13, v0, v12}, Lje0;->W(ILZD;LmE;)V

    goto/16 :goto_0

    :cond_d
    const/16 v16, 0x0

    const/16 v18, 0x1

    instance-of v3, v1, LWi0;

    if-eqz v3, :cond_e

    return-void

    :cond_e
    iget-object v3, v4, LRD;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_1a

    iget-boolean v4, v4, LRD;->c:Z

    if-eqz v4, :cond_1a

    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_f
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LRD;

    iget-object v5, v4, LRD;->d:LmE;

    add-int/lit8 v7, p0, 0x1

    invoke-static {v5}, Lje0;->j(LmE;)Z

    move-result v8

    iget-object v10, v5, LmE;->J:LRD;

    iget-object v11, v5, LmE;->L:LRD;

    invoke-virtual {v5}, LmE;->z()Z

    move-result v12

    if-eqz v12, :cond_10

    if-eqz v8, :cond_10

    new-instance v12, LXm;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    invoke-static {v5, v0, v12}, LnE;->V(LmE;LZD;LXm;)V

    :cond_10
    if-ne v4, v10, :cond_11

    iget-object v12, v11, LRD;->f:LRD;

    if-eqz v12, :cond_11

    iget-boolean v12, v12, LRD;->c:Z

    if-nez v12, :cond_12

    :cond_11
    if-ne v4, v11, :cond_13

    iget-object v12, v10, LRD;->f:LRD;

    if-eqz v12, :cond_13

    iget-boolean v12, v12, LRD;->c:Z

    if-eqz v12, :cond_13

    :cond_12
    move/from16 v12, v18

    goto :goto_5

    :cond_13
    const/4 v12, 0x0

    :goto_5
    iget-object v13, v5, LmE;->p0:[I

    aget v13, v13, v18

    if-ne v13, v2, :cond_16

    if-eqz v8, :cond_14

    goto :goto_6

    :cond_14
    if-ne v13, v2, :cond_f

    iget v4, v5, LmE;->y:I

    if-ltz v4, :cond_f

    iget v4, v5, LmE;->x:I

    if-ltz v4, :cond_f

    iget v4, v5, LmE;->g0:I

    if-eq v4, v9, :cond_15

    iget v4, v5, LmE;->s:I

    if-nez v4, :cond_f

    iget v4, v5, LmE;->W:F

    cmpl-float v4, v4, v16

    if-nez v4, :cond_f

    :cond_15
    invoke-virtual {v5}, LmE;->y()Z

    move-result v4

    if-nez v4, :cond_f

    iget-boolean v4, v5, LmE;->F:Z

    if-nez v4, :cond_f

    if-eqz v12, :cond_f

    invoke-virtual {v5}, LmE;->y()Z

    move-result v4

    if-nez v4, :cond_f

    invoke-static {v7, v1, v0, v5}, Lje0;->X(ILmE;LZD;LmE;)V

    goto :goto_4

    :cond_16
    :goto_6
    invoke-virtual {v5}, LmE;->z()Z

    move-result v8

    if-eqz v8, :cond_17

    goto :goto_4

    :cond_17
    if-ne v4, v10, :cond_18

    iget-object v8, v11, LRD;->f:LRD;

    if-nez v8, :cond_18

    invoke-virtual {v10}, LRD;->e()I

    move-result v4

    add-int/2addr v4, v6

    invoke-virtual {v5}, LmE;->k()I

    move-result v8

    add-int/2addr v8, v4

    invoke-virtual {v5, v4, v8}, LmE;->K(II)V

    invoke-static {v7, v0, v5}, Lje0;->f0(ILZD;LmE;)V

    goto/16 :goto_4

    :cond_18
    if-ne v4, v11, :cond_19

    iget-object v4, v10, LRD;->f:LRD;

    if-nez v4, :cond_19

    invoke-virtual {v11}, LRD;->e()I

    move-result v4

    sub-int v4, v6, v4

    invoke-virtual {v5}, LmE;->k()I

    move-result v8

    sub-int v8, v4, v8

    invoke-virtual {v5, v8, v4}, LmE;->K(II)V

    invoke-static {v7, v0, v5}, Lje0;->f0(ILZD;LmE;)V

    goto/16 :goto_4

    :cond_19
    if-eqz v12, :cond_f

    invoke-virtual {v5}, LmE;->y()Z

    move-result v4

    if-nez v4, :cond_f

    invoke-static {v7, v0, v5}, Lje0;->W(ILZD;LmE;)V

    goto/16 :goto_4

    :cond_1a
    const/4 v3, 0x6

    invoke-virtual {v1, v3}, LmE;->i(I)LRD;

    move-result-object v3

    iget-object v4, v3, LRD;->a:Ljava/util/HashSet;

    if-eqz v4, :cond_20

    iget-boolean v4, v3, LRD;->c:Z

    if-eqz v4, :cond_20

    invoke-virtual {v3}, LRD;->d()I

    move-result v4

    iget-object v3, v3, LRD;->a:Ljava/util/HashSet;

    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_20

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LRD;

    iget-object v6, v5, LRD;->d:LmE;

    add-int/lit8 v11, p0, 0x1

    invoke-static {v6}, Lje0;->j(LmE;)Z

    move-result v7

    iget-object v8, v6, LmE;->M:LRD;

    invoke-virtual {v6}, LmE;->z()Z

    move-result v9

    if-eqz v9, :cond_1b

    if-eqz v7, :cond_1b

    new-instance v9, LXm;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    invoke-static {v6, v0, v9}, LnE;->V(LmE;LZD;LXm;)V

    :cond_1b
    iget-object v9, v6, LmE;->p0:[I

    aget v9, v9, v18

    if-ne v9, v2, :cond_1d

    if-eqz v7, :cond_1c

    goto :goto_8

    :cond_1c
    move/from16 v5, v18

    goto :goto_a

    :cond_1d
    :goto_8
    invoke-virtual {v6}, LmE;->z()Z

    move-result v7

    if-eqz v7, :cond_1e

    goto :goto_7

    :cond_1e
    if-ne v5, v8, :cond_1c

    invoke-virtual {v5}, LRD;->e()I

    move-result v5

    add-int/2addr v5, v4

    iget-boolean v7, v6, LmE;->E:Z

    if-nez v7, :cond_1f

    move/from16 v5, v18

    goto :goto_9

    :cond_1f
    iget v7, v6, LmE;->a0:I

    sub-int v7, v5, v7

    iget v9, v6, LmE;->V:I

    add-int/2addr v9, v7

    iput v7, v6, LmE;->Z:I

    iget-object v10, v6, LmE;->J:LRD;

    invoke-virtual {v10, v7}, LRD;->l(I)V

    iget-object v7, v6, LmE;->L:LRD;

    invoke-virtual {v7, v9}, LRD;->l(I)V

    invoke-virtual {v8, v5}, LRD;->l(I)V

    move/from16 v5, v18

    iput-boolean v5, v6, LmE;->l:Z

    :goto_9
    invoke-static {v11, v0, v6}, Lje0;->f0(ILZD;LmE;)V

    :goto_a
    move/from16 v18, v5

    goto :goto_7

    :cond_20
    move/from16 v5, v18

    iput-boolean v5, v1, LmE;->n:Z

    return-void
.end method

.method public static final g(LKG;)Ljava/util/concurrent/Executor;
    .locals 1

    instance-of v0, p0, LT20;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LT20;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, LT20;->k0()Ljava/util/concurrent/Executor;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    return-object v0

    :cond_2
    :goto_1
    new-instance v0, LGU;

    invoke-direct {v0, p0}, LGU;-><init>(LKG;)V

    return-object v0
.end method

.method public static final g0(LqP1;LPR1;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, LRb2;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LRb2;

    iget v1, v0, LRb2;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LRb2;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LRb2;

    invoke-direct {v0, p2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p2, v0, LRb2;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LRb2;->h:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, LRb2;->f:LPR1;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroidx/glance/session/TimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p2

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iput-object p1, v0, LRb2;->f:LPR1;

    iput v4, v0, LRb2;->h:I

    new-instance p2, LQb2;

    invoke-direct {p2, p1, p0, v3}, LQb2;-><init>(Lkotlin/jvm/functions/Function2;LqP1;LyF;)V

    invoke-static {p2, v0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Landroidx/glance/session/TimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p0, v1, :cond_3

    return-object v1

    :cond_3
    return-object p0

    :goto_1
    iget p2, p0, Landroidx/glance/session/TimeoutCancellationException;->b:I

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    if-ne p2, p1, :cond_4

    return-object v3

    :cond_4
    throw p0
.end method

.method public static final h(LYp1;LiV1;LB72;LyF;)Ljava/lang/Object;
    .locals 3

    new-instance v0, LH9;

    move-object v1, p0

    check-cast v1, LZ32;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->B:LBn2;

    invoke-direct {v0, v1}, LH9;-><init>(LBn2;)V

    new-instance v1, LuP1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, p2, v2}, LuP1;-><init>(LH9;LiV1;LB72;LyF;)V

    invoke-static {p0, v1, p3}, LU51;->n(LYp1;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static h0(LOg2;)LOg2;
    .locals 8

    instance-of v0, p0, LFu0;

    if-eqz v0, :cond_2

    check-cast p0, LFu0;

    iget-object v0, p0, LFu0;->b:[LEg2;

    iget-object p0, p0, LFu0;->c:[LIg2;

    const-string v1, "<this>"

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "other"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v1, p0

    array-length v2, v0

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v1, :cond_0

    aget-object v5, p0, v4

    aget-object v6, v0, v4

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v2, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/Pair;

    iget-object v4, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v4, LIg2;

    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v2, LEg2;

    invoke-static {v4, v2}, Lje0;->q(LIg2;LEg2;)LIg2;

    move-result-object v2

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    new-array v1, v3, [LIg2;

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [LIg2;

    new-instance v1, LFu0;

    const/4 v2, 0x1

    invoke-direct {v1, v0, p0, v2}, LFu0;-><init>([LEg2;[LIg2;Z)V

    return-object v1

    :cond_2
    new-instance v0, LEu;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LEu;-><init>(LOg2;I)V

    return-object v0
.end method

.method public static final i(Ljava/lang/String;)V
    .locals 1

    const-string v0, "sectionName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lth0;->h(Ljava/lang/String;)V

    return-void
.end method

.method public static j(LmE;)Z
    .locals 8

    iget-object v0, p0, LmE;->p0:[I

    const/4 v1, 0x0

    aget v2, v0, v1

    const/4 v3, 0x1

    aget v0, v0, v3

    iget-object v4, p0, LmE;->T:LmE;

    if-eqz v4, :cond_0

    check-cast v4, LnE;

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_1

    iget-object v5, v4, LmE;->p0:[I

    aget v5, v5, v1

    :cond_1
    if-eqz v4, :cond_2

    iget-object v4, v4, LmE;->p0:[I

    aget v4, v4, v3

    :cond_2
    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x0

    if-eq v2, v3, :cond_5

    invoke-virtual {p0}, LmE;->A()Z

    move-result v7

    if-nez v7, :cond_5

    if-eq v2, v5, :cond_5

    if-ne v2, v4, :cond_3

    iget v7, p0, LmE;->r:I

    if-nez v7, :cond_3

    iget v7, p0, LmE;->W:F

    cmpl-float v7, v7, v6

    if-nez v7, :cond_3

    invoke-virtual {p0, v1}, LmE;->t(I)Z

    move-result v7

    if-nez v7, :cond_5

    :cond_3
    if-ne v2, v4, :cond_4

    iget v2, p0, LmE;->r:I

    if-ne v2, v3, :cond_4

    invoke-virtual {p0}, LmE;->q()I

    move-result v2

    invoke-virtual {p0, v1, v2}, LmE;->u(II)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_1

    :cond_4
    move v2, v1

    goto :goto_2

    :cond_5
    :goto_1
    move v2, v3

    :goto_2
    if-eq v0, v3, :cond_8

    invoke-virtual {p0}, LmE;->B()Z

    move-result v7

    if-nez v7, :cond_8

    if-eq v0, v5, :cond_8

    if-ne v0, v4, :cond_6

    iget v5, p0, LmE;->s:I

    if-nez v5, :cond_6

    iget v5, p0, LmE;->W:F

    cmpl-float v5, v5, v6

    if-nez v5, :cond_6

    invoke-virtual {p0, v3}, LmE;->t(I)Z

    move-result v5

    if-nez v5, :cond_8

    :cond_6
    if-ne v0, v4, :cond_7

    iget v0, p0, LmE;->s:I

    if-ne v0, v3, :cond_7

    invoke-virtual {p0}, LmE;->k()I

    move-result v0

    invoke-virtual {p0, v3, v0}, LmE;->u(II)Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_3

    :cond_7
    move v0, v1

    goto :goto_4

    :cond_8
    :goto_3
    move v0, v3

    :goto_4
    iget p0, p0, LmE;->W:F

    cmpl-float p0, p0, v6

    if-lez p0, :cond_9

    if-nez v2, :cond_a

    if-eqz v0, :cond_9

    goto :goto_5

    :cond_9
    if-eqz v2, :cond_b

    if-eqz v0, :cond_b

    :cond_a
    :goto_5
    return v3

    :cond_b
    return v1
.end method

.method public static final k(I)V
    .locals 1

    const/4 v0, 0x1

    if-lt p0, v0, :cond_0

    return-void

    :cond_0
    const-string v0, "Expected positive parallelism level, but got "

    invoke-static {p0, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final l(Ljava/util/List;)V
    .locals 1

    check-cast p0, Ljava/lang/Iterable;

    instance-of v0, p0, Ljava/util/Collection;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LzZ;

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public static final m(Ly90;Ljava/lang/Object;LHG;LXB;II)LV31;
    .locals 3

    and-int/lit8 p4, p5, 0x2

    if-eqz p4, :cond_0

    sget-object p2, Lp00;->a:Lp00;

    :cond_0
    check-cast p3, LfC;

    invoke-virtual {p3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result p4

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p5

    or-int/2addr p4, p5

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p5

    const/4 v0, 0x0

    sget-object v1, LWB;->a:LZ81;

    if-nez p4, :cond_1

    if-ne p5, v1, :cond_2

    :cond_1
    new-instance p5, LhX1;

    invoke-direct {p5, p2, p0, v0}, LhX1;-><init>(LHG;Ly90;LyF;)V

    invoke-virtual {p3, p5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2
    check-cast p5, Lkotlin/jvm/functions/Function2;

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_3

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p4

    invoke-virtual {p3, p4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast p4, LV31;

    invoke-virtual {p3, p5}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p1, :cond_4

    if-ne v2, v1, :cond_5

    :cond_4
    new-instance v2, LeX1;

    invoke-direct {v2, p5, p4, v0}, LeX1;-><init>(Lkotlin/jvm/functions/Function2;LV31;LyF;)V

    invoke-virtual {p3, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v2, Lkotlin/jvm/functions/Function2;

    invoke-static {p0, p2, v2, p3}, LGz0;->i(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V

    return-object p4
.end method

.method public static final n(Le02;LXB;)LV31;
    .locals 6

    invoke-interface {p0}, Le02;->getValue()Ljava/lang/Object;

    move-result-object v1

    const/4 v4, 0x0

    const/4 v5, 0x0

    sget-object v2, Lp00;->a:Lp00;

    move-object v0, p0

    move-object v3, p1

    invoke-static/range {v0 .. v5}, Lje0;->m(Ly90;Ljava/lang/Object;LHG;LXB;II)LV31;

    move-result-object p0

    return-object p0
.end method

.method public static p()LV31;
    .locals 3

    sget-object v0, LY81;->g:LY81;

    new-instance v1, LOl1;

    sget-object v2, LTi2;->a:LTi2;

    invoke-direct {v1, v2, v0}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    return-object v1
.end method

.method public static final q(LIg2;LEg2;)LIg2;
    .locals 4

    if-eqz p1, :cond_3

    invoke-virtual {p0}, LIg2;->a()LRl2;

    move-result-object v0

    sget-object v1, LRl2;->c:LRl2;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, LEg2;->s()LRl2;

    move-result-object p1

    invoke-virtual {p0}, LIg2;->a()LRl2;

    move-result-object v0

    if-ne p1, v0, :cond_2

    invoke-virtual {p0}, LIg2;->c()Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, LIZ1;

    new-instance v0, LRM0;

    sget-object v1, LyR0;->e:LpR0;

    const-string v2, "NO_LOCKS"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Li2;

    const/4 v3, 0x5

    invoke-direct {v2, p0, v3}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v1, v2}, LRM0;-><init>(LV02;Lte0;)V

    invoke-direct {p1, v0}, LIZ1;-><init>(LtI0;)V

    return-object p1

    :cond_1
    new-instance p1, LIZ1;

    invoke-virtual {p0}, LIg2;->b()LtI0;

    move-result-object p0

    invoke-direct {p1, p0}, LIZ1;-><init>(LtI0;)V

    return-object p1

    :cond_2
    new-instance p1, LIZ1;

    new-instance v0, LAu;

    new-instance v1, LDu;

    invoke-direct {v1, p0}, LDu;-><init>(LIg2;)V

    sget-object v2, Ldg2;->b:LhJ1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Ldg2;->c:Ldg2;

    const/4 v3, 0x0

    invoke-direct {v0, p0, v1, v3, v2}, LAu;-><init>(LIg2;LDu;ZLdg2;)V

    invoke-direct {p1, v0}, LIZ1;-><init>(LtI0;)V

    return-object p1

    :cond_3
    :goto_0
    return-object p0
.end method

.method public static final s()LX31;
    .locals 3

    sget-object v0, LcX1;->b:LpI1;

    invoke-virtual {v0}, LpI1;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LX31;

    if-nez v1, :cond_0

    new-instance v1, LX31;

    const/4 v2, 0x0

    new-array v2, v2, [LeC;

    invoke-direct {v1, v2}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, LpI1;->q(Ljava/lang/Object;)V

    :cond_0
    return-object v1
.end method

.method public static final t(Lte0;)LrR;
    .locals 2

    sget-object v0, LcX1;->a:LpI1;

    new-instance v0, LrR;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LrR;-><init>(Lte0;LbX1;)V

    return-object v0
.end method

.method public static final u(Lte0;LbX1;)LrR;
    .locals 1

    sget-object v0, LcX1;->a:LpI1;

    new-instance v0, LrR;

    invoke-direct {v0, p0, p1}, LrR;-><init>(Lte0;LbX1;)V

    return-object v0
.end method

.method public static final v(LQu1;)LJR;
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, -0x1

    goto :goto_0

    :cond_0
    sget-object v0, LVu1;->b:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    :goto_0
    const-string v0, "PRIVATE"

    packed-switch p0, :pswitch_data_0

    sget-object p0, LKR;->a:LJR;

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :pswitch_0
    sget-object p0, LKR;->f:LJR;

    const-string v0, "LOCAL"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :pswitch_1
    sget-object p0, LKR;->e:LJR;

    const-string v0, "PUBLIC"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :pswitch_2
    sget-object p0, LKR;->c:LJR;

    const-string v0, "PROTECTED"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :pswitch_3
    sget-object p0, LKR;->b:LJR;

    const-string v0, "PRIVATE_TO_THIS"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :pswitch_4
    sget-object p0, LKR;->a:LJR;

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :pswitch_5
    sget-object p0, LKR;->d:LJR;

    const-string v0, "INTERNAL"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static w(Lkt;Lkt;)Z
    .locals 4

    const-string v0, "superDescriptor"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "subDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LoA0;

    if-eqz v0, :cond_2

    instance-of v0, p0, LWe0;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, p1

    check-cast v0, LoA0;

    invoke-virtual {v0}, LYe0;->z()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    check-cast p0, LWe0;

    invoke-interface {p0}, Lkt;->z()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    invoke-virtual {v0}, LAU1;->T0()LAU1;

    move-result-object v0

    invoke-virtual {v0}, LYe0;->z()Ljava/util/List;

    move-result-object v0

    const-string v1, "getValueParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {p0}, LWe0;->a()LWe0;

    move-result-object v2

    invoke-interface {v2}, Lkt;->z()Ljava/util/List;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v0, v2}, Ltz;->A1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/Pair;

    iget-object v2, v1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, LMl2;

    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v1, LMl2;

    move-object v3, p1

    check-cast v3, LWe0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v3, v2}, Lje0;->E(LWe0;LMl2;)LKD0;

    move-result-object v2

    instance-of v2, v2, LJD0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p0, v1}, Lje0;->E(LWe0;LMl2;)LKD0;

    move-result-object v1

    instance-of v1, v1, LJD0;

    if-eq v2, v1, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_0
    const/4 p0, 0x0

    return p0
.end method

.method public static x(I)Ljava/lang/String;
    .locals 3

    const/4 v0, 0x1

    if-eq p0, v0, :cond_4

    const/4 v0, 0x2

    if-eq p0, v0, :cond_3

    const/4 v0, 0x3

    if-eq p0, v0, :cond_2

    const/4 v0, 0x4

    if-eq p0, v0, :cond_1

    const/4 v0, 0x5

    if-ne p0, v0, :cond_0

    const-string p0, "topProgress"

    return-object p0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Invalid image event: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const-string p0, "topLoadStart"

    return-object p0

    :cond_2
    const-string p0, "topLoadEnd"

    return-object p0

    :cond_3
    const-string p0, "topLoad"

    return-object p0

    :cond_4
    const-string p0, "topError"

    return-object p0
.end method

.method public static final y(LKU1;LKU1;)Llk2;
    .locals 1

    const-string v0, "lowerBound"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "upperBound"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LtI0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LY80;

    invoke-direct {v0, p0, p1}, LY80;-><init>(LKU1;LKU1;)V

    return-object v0
.end method

.method public static final z(Ljava/util/concurrent/Executor;)LKG;
    .locals 1

    instance-of v0, p0, LGU;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LGU;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    iget-object v0, v0, LGU;->a:LKG;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    return-object v0

    :cond_2
    :goto_1
    new-instance v0, LU20;

    invoke-direct {v0, p0}, LU20;-><init>(Ljava/util/concurrent/Executor;)V

    return-object v0
.end method


# virtual methods
.method public abstract o(LwA;Ljava/util/Set;)V
.end method

.method public abstract r(LwA;)I
.end method
