.class public final LwK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoX0;


# instance fields
.field public final a:LyK0;

.field public final b:I

.field public final c:Z

.field public final d:F

.field public final e:LoX0;

.field public final f:F

.field public final g:Z

.field public final h:LSG;

.field public final i:LcR;

.field public final j:I

.field public final k:Lkotlin/jvm/functions/Function1;

.field public final l:Lkotlin/jvm/functions/Function1;

.field public final m:Ljava/lang/Object;

.field public final n:I

.field public final o:I

.field public final p:I

.field public final q:LFg1;

.field public final r:I

.field public final s:I


# direct methods
.method public constructor <init>(LyK0;IZFLoX0;FZLSG;LcR;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIILFg1;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LwK0;->a:LyK0;

    iput p2, p0, LwK0;->b:I

    iput-boolean p3, p0, LwK0;->c:Z

    iput p4, p0, LwK0;->d:F

    iput-object p5, p0, LwK0;->e:LoX0;

    iput p6, p0, LwK0;->f:F

    iput-boolean p7, p0, LwK0;->g:Z

    iput-object p8, p0, LwK0;->h:LSG;

    iput-object p9, p0, LwK0;->i:LcR;

    iput p10, p0, LwK0;->j:I

    iput-object p11, p0, LwK0;->k:Lkotlin/jvm/functions/Function1;

    iput-object p12, p0, LwK0;->l:Lkotlin/jvm/functions/Function1;

    iput-object p13, p0, LwK0;->m:Ljava/lang/Object;

    iput p14, p0, LwK0;->n:I

    iput p15, p0, LwK0;->o:I

    move/from16 p1, p16

    iput p1, p0, LwK0;->p:I

    move-object/from16 p1, p17

    iput-object p1, p0, LwK0;->q:LFg1;

    move/from16 p1, p18

    iput p1, p0, LwK0;->r:I

    move/from16 p1, p19

    iput p1, p0, LwK0;->s:I

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LwK0;->e:LoX0;

    invoke-interface {v0}, LoX0;->a()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final b()V
    .locals 1

    iget-object v0, p0, LwK0;->e:LoX0;

    invoke-interface {v0}, LoX0;->b()V

    return-void
.end method

.method public final c()Lkotlin/jvm/functions/Function1;
    .locals 1

    iget-object v0, p0, LwK0;->e:LoX0;

    invoke-interface {v0}, LoX0;->c()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    return-object v0
.end method

.method public final d(IZ)LwK0;
    .locals 23

    move-object/from16 v0, p0

    move/from16 v1, p1

    iget-boolean v2, v0, LwK0;->g:Z

    if-nez v2, :cond_7

    iget-object v2, v0, LwK0;->m:Ljava/lang/Object;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_7

    iget-object v3, v0, LwK0;->a:LyK0;

    if-eqz v3, :cond_7

    iget v3, v3, LyK0;->g:I

    iget v4, v0, LwK0;->b:I

    sub-int v5, v4, v1

    if-ltz v5, :cond_7

    if-ge v5, v3, :cond_7

    invoke-static {v2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LxK0;

    invoke-static {v2}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LxK0;

    iget-boolean v6, v3, LxK0;->r:Z

    if-nez v6, :cond_7

    iget-boolean v6, v4, LxK0;->r:Z

    if-eqz v6, :cond_0

    goto/16 :goto_6

    :cond_0
    iget v6, v0, LwK0;->o:I

    iget v7, v0, LwK0;->n:I

    iget-object v8, v0, LwK0;->q:LFg1;

    if-gez v1, :cond_1

    invoke-static {v3, v8}, LU51;->B(LxK0;LFg1;)I

    move-result v9

    iget v3, v3, LxK0;->l:I

    add-int/2addr v9, v3

    sub-int/2addr v9, v7

    invoke-static {v4, v8}, LU51;->B(LxK0;LFg1;)I

    move-result v3

    iget v4, v4, LxK0;->l:I

    add-int/2addr v3, v4

    sub-int/2addr v3, v6

    invoke-static {v9, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    neg-int v4, v1

    if-le v3, v4, :cond_7

    goto :goto_0

    :cond_1
    invoke-static {v3, v8}, LU51;->B(LxK0;LFg1;)I

    move-result v3

    sub-int/2addr v7, v3

    invoke-static {v4, v8}, LU51;->B(LxK0;LFg1;)I

    move-result v3

    sub-int/2addr v6, v3

    invoke-static {v7, v6}, Ljava/lang/Math;->min(II)I

    move-result v3

    if-le v3, v1, :cond_7

    :goto_0
    move-object v3, v2

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v3, :cond_4

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LxK0;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-boolean v9, v7, LxK0;->r:Z

    if-eqz v9, :cond_2

    move v10, v5

    goto :goto_3

    :cond_2
    iget-wide v9, v7, LxK0;->o:J

    const/16 v11, 0x20

    shr-long v12, v9, v11

    long-to-int v12, v12

    const-wide v13, 0xffffffffL

    and-long/2addr v9, v13

    long-to-int v9, v9

    add-int/2addr v9, v1

    move v10, v5

    int-to-long v4, v12

    shl-long/2addr v4, v11

    int-to-long v11, v9

    and-long/2addr v11, v13

    or-long/2addr v4, v11

    iput-wide v4, v7, LxK0;->o:J

    if-eqz p2, :cond_3

    iget-object v4, v7, LxK0;->e:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_2
    if-ge v5, v4, :cond_3

    iget-object v9, v7, LxK0;->h:LBL0;

    iget-object v11, v7, LxK0;->b:Ljava/lang/Object;

    invoke-virtual {v9, v5, v11}, LBL0;->c(ILjava/lang/Object;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_3
    :goto_3
    add-int/lit8 v6, v6, 0x1

    move v5, v10

    goto :goto_1

    :cond_4
    move v10, v5

    iget-boolean v3, v0, LwK0;->c:Z

    if-nez v3, :cond_6

    if-lez v1, :cond_5

    goto :goto_4

    :cond_5
    const/4 v6, 0x0

    goto :goto_5

    :cond_6
    :goto_4
    const/4 v4, 0x1

    move v6, v4

    :goto_5
    int-to-float v7, v1

    new-instance v3, LwK0;

    iget-object v4, v0, LwK0;->a:LyK0;

    move-object/from16 v20, v8

    iget-object v8, v0, LwK0;->e:LoX0;

    iget v9, v0, LwK0;->f:F

    move v5, v10

    iget-boolean v10, v0, LwK0;->g:Z

    iget-object v11, v0, LwK0;->h:LSG;

    iget-object v12, v0, LwK0;->i:LcR;

    iget v13, v0, LwK0;->j:I

    iget-object v14, v0, LwK0;->k:Lkotlin/jvm/functions/Function1;

    iget-object v15, v0, LwK0;->l:Lkotlin/jvm/functions/Function1;

    iget v1, v0, LwK0;->n:I

    move/from16 v17, v1

    iget v1, v0, LwK0;->o:I

    move/from16 v18, v1

    iget v1, v0, LwK0;->p:I

    move/from16 v19, v1

    iget v1, v0, LwK0;->r:I

    move/from16 v21, v1

    iget v1, v0, LwK0;->s:I

    move/from16 v22, v1

    move-object/from16 v16, v2

    invoke-direct/range {v3 .. v22}, LwK0;-><init>(LyK0;IZFLoX0;FZLSG;LcR;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIILFg1;II)V

    return-object v3

    :cond_7
    :goto_6
    const/4 v1, 0x0

    return-object v1
.end method

.method public final e()J
    .locals 7

    iget-object v0, p0, LwK0;->e:LoX0;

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

    iget-object v0, p0, LwK0;->e:LoX0;

    invoke-interface {v0}, LoX0;->getHeight()I

    move-result v0

    return v0
.end method

.method public final getWidth()I
    .locals 1

    iget-object v0, p0, LwK0;->e:LoX0;

    invoke-interface {v0}, LoX0;->getWidth()I

    move-result v0

    return v0
.end method
