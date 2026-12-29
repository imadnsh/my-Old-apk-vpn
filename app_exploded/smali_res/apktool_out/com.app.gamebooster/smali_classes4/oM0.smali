.class public final LoM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoX0;


# instance fields
.field public final a:LpM0;

.field public final b:I

.field public final c:Z

.field public final d:F

.field public final e:LoX0;

.field public final f:F

.field public final g:Z

.field public final h:LSG;

.field public final i:LcR;

.field public final j:J

.field public final k:Ljava/lang/Object;

.field public final l:I

.field public final m:I

.field public final n:I

.field public final o:LFg1;

.field public final p:I

.field public final q:I


# direct methods
.method public constructor <init>(LpM0;IZFLoX0;FZLSG;LcR;JLjava/util/List;IIILFg1;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LoM0;->a:LpM0;

    iput p2, p0, LoM0;->b:I

    iput-boolean p3, p0, LoM0;->c:Z

    iput p4, p0, LoM0;->d:F

    iput-object p5, p0, LoM0;->e:LoX0;

    iput p6, p0, LoM0;->f:F

    iput-boolean p7, p0, LoM0;->g:Z

    iput-object p8, p0, LoM0;->h:LSG;

    iput-object p9, p0, LoM0;->i:LcR;

    iput-wide p10, p0, LoM0;->j:J

    iput-object p12, p0, LoM0;->k:Ljava/lang/Object;

    iput p13, p0, LoM0;->l:I

    iput p14, p0, LoM0;->m:I

    iput p15, p0, LoM0;->n:I

    move-object/from16 p1, p16

    iput-object p1, p0, LoM0;->o:LFg1;

    move/from16 p1, p17

    iput p1, p0, LoM0;->p:I

    move/from16 p1, p18

    iput p1, p0, LoM0;->q:I

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LoM0;->e:LoX0;

    invoke-interface {v0}, LoX0;->a()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final b()V
    .locals 1

    iget-object v0, p0, LoM0;->e:LoX0;

    invoke-interface {v0}, LoX0;->b()V

    return-void
.end method

.method public final c()Lkotlin/jvm/functions/Function1;
    .locals 1

    iget-object v0, p0, LoM0;->e:LoX0;

    invoke-interface {v0}, LoX0;->c()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    return-object v0
.end method

.method public final d(IZ)LoM0;
    .locals 22

    move-object/from16 v0, p0

    move/from16 v1, p1

    iget-boolean v2, v0, LoM0;->g:Z

    if-nez v2, :cond_b

    iget-object v15, v0, LoM0;->k:Ljava/lang/Object;

    invoke-interface {v15}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_b

    iget-object v2, v0, LoM0;->a:LpM0;

    if-eqz v2, :cond_b

    iget v2, v2, LpM0;->n:I

    iget v3, v0, LoM0;->b:I

    sub-int v5, v3, v1

    if-ltz v5, :cond_b

    if-ge v5, v2, :cond_b

    invoke-static {v15}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LpM0;

    invoke-static {v15}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LpM0;

    iget-boolean v4, v2, LpM0;->p:Z

    if-nez v4, :cond_b

    iget-boolean v4, v3, LpM0;->p:Z

    if-eqz v4, :cond_0

    goto/16 :goto_8

    :cond_0
    iget v4, v0, LoM0;->m:I

    iget v6, v0, LoM0;->l:I

    if-gez v1, :cond_1

    iget v7, v2, LpM0;->l:I

    iget v2, v2, LpM0;->n:I

    add-int/2addr v7, v2

    sub-int/2addr v7, v6

    iget v2, v3, LpM0;->l:I

    iget v3, v3, LpM0;->n:I

    add-int/2addr v2, v3

    sub-int/2addr v2, v4

    invoke-static {v7, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    neg-int v3, v1

    if-le v2, v3, :cond_b

    goto :goto_0

    :cond_1
    iget v2, v2, LpM0;->l:I

    sub-int/2addr v6, v2

    iget v2, v3, LpM0;->l:I

    sub-int/2addr v4, v2

    invoke-static {v6, v4}, Ljava/lang/Math;->min(II)I

    move-result v2

    if-le v2, v1, :cond_b

    :goto_0
    move-object v2, v15

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_1
    if-ge v4, v2, :cond_8

    invoke-interface {v15, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LpM0;

    iget-boolean v7, v6, LpM0;->c:Z

    iget-object v8, v6, LpM0;->r:[I

    iget-boolean v9, v6, LpM0;->p:Z

    if-eqz v9, :cond_2

    goto :goto_4

    :cond_2
    iget v9, v6, LpM0;->l:I

    add-int/2addr v9, v1

    iput v9, v6, LpM0;->l:I

    array-length v9, v8

    move v10, v3

    :goto_2
    if-ge v10, v9, :cond_6

    and-int/lit8 v11, v10, 0x1

    if-eqz v7, :cond_3

    if-nez v11, :cond_4

    :cond_3
    if-nez v7, :cond_5

    if-nez v11, :cond_5

    :cond_4
    aget v11, v8, v10

    add-int/2addr v11, v1

    aput v11, v8, v10

    :cond_5
    add-int/lit8 v10, v10, 0x1

    goto :goto_2

    :cond_6
    if-eqz p2, :cond_7

    iget-object v7, v6, LpM0;->b:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    move v8, v3

    :goto_3
    if-ge v8, v7, :cond_7

    iget-object v9, v6, LpM0;->k:LBL0;

    iget-object v10, v6, LpM0;->i:Ljava/lang/Object;

    invoke-virtual {v9, v8, v10}, LBL0;->c(ILjava/lang/Object;)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_3

    :cond_7
    :goto_4
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_8
    new-instance v2, LoM0;

    iget-boolean v4, v0, LoM0;->c:Z

    if-nez v4, :cond_a

    if-lez v1, :cond_9

    goto :goto_6

    :cond_9
    :goto_5
    move v6, v3

    goto :goto_7

    :cond_a
    :goto_6
    const/4 v3, 0x1

    goto :goto_5

    :goto_7
    int-to-float v7, v1

    iget v1, v0, LoM0;->p:I

    iget v3, v0, LoM0;->q:I

    iget-object v4, v0, LoM0;->a:LpM0;

    iget-object v8, v0, LoM0;->e:LoX0;

    iget v9, v0, LoM0;->f:F

    iget-boolean v10, v0, LoM0;->g:Z

    iget-object v11, v0, LoM0;->h:LSG;

    iget-object v12, v0, LoM0;->i:LcR;

    iget-wide v13, v0, LoM0;->j:J

    move/from16 v20, v1

    iget v1, v0, LoM0;->l:I

    move/from16 v16, v1

    iget v1, v0, LoM0;->m:I

    move/from16 v17, v1

    iget v1, v0, LoM0;->n:I

    move/from16 v18, v1

    iget-object v1, v0, LoM0;->o:LFg1;

    move-object/from16 v19, v1

    move/from16 v21, v3

    move-object v3, v2

    invoke-direct/range {v3 .. v21}, LoM0;-><init>(LpM0;IZFLoX0;FZLSG;LcR;JLjava/util/List;IIILFg1;II)V

    return-object v3

    :cond_b
    :goto_8
    const/4 v1, 0x0

    return-object v1
.end method

.method public final e()J
    .locals 7

    iget-object v0, p0, LoM0;->e:LoX0;

    invoke-interface {v0}, LoX0;->getWidth()I

    move-result v1

    invoke-interface {v0}, LoX0;->getHeight()I

    move-result v0

    int-to-long v1, v1

    const/16 v3, 0x20

    shl-long/2addr v1, v3

    int-to-long v3, v0

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    or-long v0, v1, v3

    return-wide v0
.end method

.method public final getHeight()I
    .locals 1

    iget-object v0, p0, LoM0;->e:LoX0;

    invoke-interface {v0}, LoX0;->getHeight()I

    move-result v0

    return v0
.end method

.method public final getWidth()I
    .locals 1

    iget-object v0, p0, LoM0;->e:LoX0;

    invoke-interface {v0}, LoX0;->getWidth()I

    move-result v0

    return v0
.end method
