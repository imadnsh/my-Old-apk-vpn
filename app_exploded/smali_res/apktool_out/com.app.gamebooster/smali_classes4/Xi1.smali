.class public final LXi1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LYi1;

.field public final b:LUq0;

.field public final c:Z

.field public final d:Z

.field public final e:I

.field public final f:I

.field public final g:F

.field public final h:I

.field public final i:I

.field public final j:Ljava/util/List;

.field public final k:Ljava/util/List;

.field public final l:Ljava/lang/String;

.field public final m:Z

.field public final n:Z

.field public final o:LJg1;

.field public final p:Z


# direct methods
.method public constructor <init>(LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/List;Ljava/lang/String;ZZLJg1;Z)V
    .locals 2

    move-object/from16 v0, p15

    const-string v1, "menuPanel"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "overlayState"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "monitorTypes"

    invoke-static {p10, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "availableMonitorTypes"

    invoke-static {p11, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "orientationState"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXi1;->a:LYi1;

    iput-object p2, p0, LXi1;->b:LUq0;

    iput-boolean p3, p0, LXi1;->c:Z

    iput-boolean p4, p0, LXi1;->d:Z

    iput p5, p0, LXi1;->e:I

    iput p6, p0, LXi1;->f:I

    iput p7, p0, LXi1;->g:F

    iput p8, p0, LXi1;->h:I

    iput p9, p0, LXi1;->i:I

    iput-object p10, p0, LXi1;->j:Ljava/util/List;

    iput-object p11, p0, LXi1;->k:Ljava/util/List;

    iput-object p12, p0, LXi1;->l:Ljava/lang/String;

    move p1, p13

    iput-boolean p1, p0, LXi1;->m:Z

    move/from16 p1, p14

    iput-boolean p1, p0, LXi1;->n:Z

    iput-object v0, p0, LXi1;->o:LJg1;

    move/from16 p1, p16

    iput-boolean p1, p0, LXi1;->p:Z

    return-void
.end method

.method public static a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p16

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, LXi1;->a:LYi1;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, LXi1;->b:LUq0;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-boolean v4, v0, LXi1;->c:Z

    goto :goto_2

    :cond_2
    move/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-boolean v5, v0, LXi1;->d:Z

    goto :goto_3

    :cond_3
    move/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget v6, v0, LXi1;->e:I

    goto :goto_4

    :cond_4
    move/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget v7, v0, LXi1;->f:I

    goto :goto_5

    :cond_5
    move/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget v8, v0, LXi1;->g:F

    goto :goto_6

    :cond_6
    move/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget v9, v0, LXi1;->h:I

    goto :goto_7

    :cond_7
    move/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget v10, v0, LXi1;->i:I

    goto :goto_8

    :cond_8
    move/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-object v11, v0, LXi1;->j:Ljava/util/List;

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    iget-object v12, v0, LXi1;->k:Ljava/util/List;

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_b

    iget-object v13, v0, LXi1;->l:Ljava/lang/String;

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_c

    iget-boolean v14, v0, LXi1;->m:Z

    goto :goto_c

    :cond_c
    const/4 v14, 0x0

    :goto_c
    and-int/lit16 v15, v1, 0x2000

    if-eqz v15, :cond_d

    iget-boolean v15, v0, LXi1;->n:Z

    goto :goto_d

    :cond_d
    move/from16 v15, p13

    :goto_d
    move/from16 p3, v4

    and-int/lit16 v4, v1, 0x4000

    if-eqz v4, :cond_e

    iget-object v4, v0, LXi1;->o:LJg1;

    goto :goto_e

    :cond_e
    move-object/from16 v4, p14

    :goto_e
    const v16, 0x8000

    and-int v1, v1, v16

    if-eqz v1, :cond_f

    iget-boolean v1, v0, LXi1;->p:Z

    goto :goto_f

    :cond_f
    move/from16 v1, p15

    :goto_f
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "menuPanel"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "overlayState"

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "monitorTypes"

    invoke-static {v11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "availableMonitorTypes"

    invoke-static {v12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "orientationState"

    invoke-static {v4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LXi1;

    move-object/from16 p0, v0

    move/from16 p16, v1

    move-object/from16 p1, v2

    move-object/from16 p2, v3

    move-object/from16 p15, v4

    move/from16 p4, v5

    move/from16 p5, v6

    move/from16 p6, v7

    move/from16 p7, v8

    move/from16 p8, v9

    move/from16 p9, v10

    move-object/from16 p10, v11

    move-object/from16 p11, v12

    move-object/from16 p12, v13

    move/from16 p13, v14

    move/from16 p14, v15

    invoke-direct/range {p0 .. p16}, LXi1;-><init>(LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/List;Ljava/lang/String;ZZLJg1;Z)V

    return-object v0
.end method


# virtual methods
.method public final b()Ljava/util/ArrayList;
    .locals 5

    iget-object v0, p0, LXi1;->k:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lnj1;

    iget-object v4, p0, LXi1;->j:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LXi1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LXi1;

    iget-object v1, p0, LXi1;->a:LYi1;

    iget-object v3, p1, LXi1;->a:LYi1;

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LXi1;->b:LUq0;

    iget-object v3, p1, LXi1;->b:LUq0;

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-boolean v1, p0, LXi1;->c:Z

    iget-boolean v3, p1, LXi1;->c:Z

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget-boolean v1, p0, LXi1;->d:Z

    iget-boolean v3, p1, LXi1;->d:Z

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget v1, p0, LXi1;->e:I

    iget v3, p1, LXi1;->e:I

    if-eq v1, v3, :cond_6

    return v2

    :cond_6
    iget v1, p0, LXi1;->f:I

    iget v3, p1, LXi1;->f:I

    if-eq v1, v3, :cond_7

    return v2

    :cond_7
    iget v1, p0, LXi1;->g:F

    iget v3, p1, LXi1;->g:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_8

    return v2

    :cond_8
    iget v1, p0, LXi1;->h:I

    iget v3, p1, LXi1;->h:I

    if-eq v1, v3, :cond_9

    return v2

    :cond_9
    iget v1, p0, LXi1;->i:I

    iget v3, p1, LXi1;->i:I

    if-eq v1, v3, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, LXi1;->j:Ljava/util/List;

    iget-object v3, p1, LXi1;->j:Ljava/util/List;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, LXi1;->k:Ljava/util/List;

    iget-object v3, p1, LXi1;->k:Ljava/util/List;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, LXi1;->l:Ljava/lang/String;

    iget-object v3, p1, LXi1;->l:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    return v2

    :cond_d
    iget-boolean v1, p0, LXi1;->m:Z

    iget-boolean v3, p1, LXi1;->m:Z

    if-eq v1, v3, :cond_e

    return v2

    :cond_e
    iget-boolean v1, p0, LXi1;->n:Z

    iget-boolean v3, p1, LXi1;->n:Z

    if-eq v1, v3, :cond_f

    return v2

    :cond_f
    iget-object v1, p0, LXi1;->o:LJg1;

    iget-object v3, p1, LXi1;->o:LJg1;

    if-eq v1, v3, :cond_10

    return v2

    :cond_10
    iget-boolean v1, p0, LXi1;->p:Z

    iget-boolean p1, p1, LXi1;->p:Z

    if-eq v1, p1, :cond_11

    return v2

    :cond_11
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LXi1;->a:LYi1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LXi1;->b:LUq0;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-boolean v0, p0, LXi1;->c:Z

    invoke-static {v2, v1, v0}, Lt92;->e(IIZ)I

    move-result v0

    iget-boolean v2, p0, LXi1;->d:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget v2, p0, LXi1;->e:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, LXi1;->f:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, LXi1;->g:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, LXi1;->h:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, LXi1;->i:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-object v2, p0, LXi1;->j:Ljava/util/List;

    invoke-static {v0, v1, v2}, Lt92;->d(IILjava/util/List;)I

    move-result v0

    iget-object v2, p0, LXi1;->k:Ljava/util/List;

    invoke-static {v0, v1, v2}, Lt92;->d(IILjava/util/List;)I

    move-result v0

    iget-object v2, p0, LXi1;->l:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-boolean v2, p0, LXi1;->m:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-boolean v2, p0, LXi1;->n:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v2, p0, LXi1;->o:LJg1;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-boolean v0, p0, LXi1;->p:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    add-int/2addr v0, v2

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OverlayIdleUiState(menuPanel="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LXi1;->a:LYi1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", overlayState="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LXi1;->b:LUq0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isMenuOpen="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LXi1;->c:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", isLocked="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LXi1;->d:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", opacityPercent="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", sizePercent="

    const-string v2, ", contentAlpha="

    iget v3, p0, LXi1;->e:I

    iget v4, p0, LXi1;->f:I

    invoke-static {v3, v4, v1, v2, v0}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    iget v1, p0, LXi1;->g:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", posX="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LXi1;->h:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", posY="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LXi1;->i:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", monitorTypes="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LXi1;->j:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", availableMonitorTypes="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LXi1;->k:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", gameImage="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LXi1;->l:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", notifyMe="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LXi1;->m:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", autoHideEnabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LXi1;->n:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", orientationState="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LXi1;->o:LJg1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", floatingOverlayVisible="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LXi1;->p:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
