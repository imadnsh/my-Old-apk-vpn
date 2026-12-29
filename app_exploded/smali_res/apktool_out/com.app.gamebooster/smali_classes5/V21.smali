.class public final LV21;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lwd;

.field public b:LHb0;

.field public c:I

.field public d:Z

.field public e:I

.field public f:I

.field public g:Ljava/util/List;

.field public h:LW62;

.field public i:Lu01;

.field public j:J

.field public k:LcR;

.field public l:LF92;

.field public m:LsN;

.field public n:LbJ0;

.field public o:Le92;

.field public p:I

.field public q:I

.field public r:LU21;

.field public s:J


# direct methods
.method public constructor <init>(Lwd;LF92;LHb0;IZIILjava/util/List;LW62;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV21;->a:Lwd;

    iput-object p3, p0, LV21;->b:LHb0;

    iput p4, p0, LV21;->c:I

    iput-boolean p5, p0, LV21;->d:Z

    iput p6, p0, LV21;->e:I

    iput p7, p0, LV21;->f:I

    iput-object p8, p0, LV21;->g:Ljava/util/List;

    iput-object p9, p0, LV21;->h:LW62;

    sget-wide p3, Lyw0;->a:J

    iput-wide p3, p0, LV21;->j:J

    iput-object p2, p0, LV21;->l:LF92;

    const/4 p1, -0x1

    iput p1, p0, LV21;->p:I

    iput p1, p0, LV21;->q:I

    return-void
.end method


# virtual methods
.method public final a(ILbJ0;)I
    .locals 4

    iget v0, p0, LV21;->p:I

    iget v1, p0, LV21;->q:I

    if-ne p1, v0, :cond_0

    const/4 v2, -0x1

    if-eq v0, v2, :cond_0

    return v1

    :cond_0
    const v0, 0x7fffffff

    const/4 v1, 0x0

    invoke-static {v1, p1, v1, v0}, LtE;->a(IIII)J

    move-result-wide v0

    iget v2, p0, LV21;->f:I

    const/4 v3, 0x1

    if-le v2, v3, :cond_1

    invoke-virtual {p0, v0, v1, p2}, LV21;->h(JLbJ0;)J

    move-result-wide v0

    :cond_1
    invoke-virtual {p0, v0, v1, p2}, LV21;->b(JLbJ0;)LS21;

    move-result-object p2

    iget p2, p2, LS21;->e:F

    invoke-static {p2}, LGz0;->F(F)I

    move-result p2

    invoke-static {v0, v1}, LqE;->i(J)I

    move-result v0

    if-ge p2, v0, :cond_2

    move p2, v0

    :cond_2
    iput p1, p0, LV21;->p:I

    iput p2, p0, LV21;->q:I

    return p2
.end method

.method public final b(JLbJ0;)LS21;
    .locals 6

    invoke-virtual {p0, p3}, LV21;->e(LbJ0;)LsN;

    move-result-object v1

    new-instance v0, LS21;

    iget-boolean p3, p0, LV21;->d:Z

    iget v2, p0, LV21;->c:I

    invoke-virtual {v1}, LsN;->b()F

    move-result v3

    invoke-static {p1, p2, p3, v2, v3}, Lbz0;->E(JZIF)J

    move-result-wide v2

    iget-boolean p1, p0, LV21;->d:Z

    iget v5, p0, LV21;->c:I

    iget p2, p0, LV21;->e:I

    const/4 p3, 0x1

    if-nez p1, :cond_2

    const/4 p1, 0x2

    if-ne v5, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x4

    if-ne v5, p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x5

    if-ne v5, p1, :cond_2

    :goto_0
    move v4, p3

    goto :goto_1

    :cond_2
    if-ge p2, p3, :cond_3

    goto :goto_0

    :cond_3
    move v4, p2

    :goto_1
    invoke-direct/range {v0 .. v5}, LS21;-><init>(LsN;JII)V

    return-object v0
.end method

.method public final c(JLbJ0;)Z
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    iget-wide v2, v0, LV21;->s:J

    const/4 v4, 0x2

    shl-long/2addr v2, v4

    const-wide/16 v4, 0x3

    or-long/2addr v2, v4

    iput-wide v2, v0, LV21;->s:J

    iget v2, v0, LV21;->f:I

    const/4 v3, 0x1

    if-le v2, v3, :cond_0

    invoke-virtual/range {p0 .. p3}, LV21;->h(JLbJ0;)J

    move-result-wide v4

    goto :goto_0

    :cond_0
    move-wide/from16 v4, p1

    :goto_0
    iget-object v2, v0, LV21;->o:Le92;

    if-nez v2, :cond_1

    goto :goto_2

    :cond_1
    iget-object v6, v2, Le92;->b:LS21;

    iget-object v2, v2, Le92;->a:LZ82;

    iget-object v7, v6, LS21;->a:LsN;

    invoke-virtual {v7}, LsN;->a()Z

    move-result v7

    if-eqz v7, :cond_2

    goto :goto_2

    :cond_2
    iget-object v7, v2, LZ82;->h:LbJ0;

    iget-wide v8, v2, LZ82;->j:J

    if-eq v1, v7, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {v4, v5, v8, v9}, LqE;->b(JJ)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_1

    :cond_4
    invoke-static {v4, v5}, LqE;->h(J)I

    move-result v2

    invoke-static {v8, v9}, LqE;->h(J)I

    move-result v7

    if-eq v2, v7, :cond_5

    goto :goto_2

    :cond_5
    invoke-static {v4, v5}, LqE;->j(J)I

    move-result v2

    invoke-static {v8, v9}, LqE;->j(J)I

    move-result v7

    if-eq v2, v7, :cond_6

    goto :goto_2

    :cond_6
    invoke-static {v4, v5}, LqE;->g(J)I

    move-result v2

    int-to-float v2, v2

    iget v7, v6, LS21;->e:F

    cmpg-float v2, v2, v7

    if-ltz v2, :cond_9

    iget-boolean v2, v6, LS21;->c:Z

    if-eqz v2, :cond_7

    goto :goto_2

    :cond_7
    :goto_1
    iget-object v2, v0, LV21;->o:Le92;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v2, Le92;->a:LZ82;

    iget-wide v6, v2, LZ82;->j:J

    invoke-static {v4, v5, v6, v7}, LqE;->b(JJ)Z

    move-result v2

    if-eqz v2, :cond_8

    const/4 v1, 0x0

    return v1

    :cond_8
    iget-object v2, v0, LV21;->o:Le92;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v2, Le92;->b:LS21;

    invoke-virtual {v0, v1, v4, v5, v2}, LV21;->g(LbJ0;JLS21;)Le92;

    move-result-object v1

    iput-object v1, v0, LV21;->o:Le92;

    return v3

    :cond_9
    :goto_2
    iget-object v2, v0, LV21;->h:LW62;

    if-eqz v2, :cond_e

    iput-object v1, v0, LV21;->n:LbJ0;

    iget-object v6, v0, LV21;->l:LF92;

    iget-object v6, v6, LF92;->a:LPX1;

    iget-wide v6, v6, LPX1;->b:J

    iget-object v8, v0, LV21;->r:LU21;

    if-nez v8, :cond_a

    new-instance v8, LU21;

    invoke-direct {v8, v0}, LU21;-><init>(LV21;)V

    iput-object v8, v0, LV21;->r:LU21;

    :cond_a
    iget-object v8, v0, LV21;->r:LU21;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v9, v0, LV21;->a:Lwd;

    move-wide/from16 v10, p1

    invoke-interface {v2, v8, v10, v11, v9}, LW62;->getFontSize-Ci0_558(LX62;JLwd;)J

    move-result-wide v8

    invoke-static {v8, v9}, LM92;->d(J)Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-static {v6, v7, v8, v9}, LW21;->a(JJ)J

    move-result-wide v8

    :cond_b
    move-wide v13, v8

    iget-object v2, v0, LV21;->r:LU21;

    if-nez v2, :cond_c

    new-instance v2, LU21;

    invoke-direct {v2, v0}, LU21;-><init>(LV21;)V

    iput-object v2, v0, LV21;->r:LU21;

    :cond_c
    iget-object v2, v0, LV21;->r:LU21;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v2, LU21;->a:Le92;

    if-eqz v2, :cond_d

    iget-object v6, v2, Le92;->a:LZ82;

    iget-object v7, v6, LZ82;->b:LF92;

    iget-object v7, v7, LF92;->a:LPX1;

    iget-wide v7, v7, LPX1;->b:J

    invoke-static {v13, v14, v7, v8}, LM92;->a(JJ)Z

    move-result v7

    if-eqz v7, :cond_d

    iget v6, v6, LZ82;->f:I

    iget v7, v0, LV21;->c:I

    if-ne v6, v7, :cond_d

    iput-object v2, v0, LV21;->o:Le92;

    return v3

    :cond_d
    iget-object v10, v0, LV21;->l:LF92;

    const/16 v23, 0x0

    const v24, 0xfffffd

    const-wide/16 v11, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    invoke-static/range {v10 .. v24}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v2

    invoke-virtual {v0, v2}, LV21;->f(LF92;)V

    :cond_e
    invoke-virtual {v0, v4, v5, v1}, LV21;->b(JLbJ0;)LS21;

    move-result-object v2

    invoke-virtual {v0, v1, v4, v5, v2}, LV21;->g(LbJ0;JLS21;)Le92;

    move-result-object v1

    iput-object v1, v0, LV21;->o:Le92;

    return v3
.end method

.method public final d(LcR;)V
    .locals 5

    iget-object v0, p0, LV21;->k:LcR;

    if-eqz p1, :cond_0

    sget v1, Lyw0;->b:I

    invoke-interface {p1}, LcR;->getDensity()F

    move-result v1

    invoke-interface {p1}, LcR;->d0()F

    move-result v2

    invoke-static {v1, v2}, Lyw0;->a(FF)J

    move-result-wide v1

    goto :goto_0

    :cond_0
    sget-wide v1, Lyw0;->a:J

    :goto_0
    if-nez v0, :cond_1

    iput-object p1, p0, LV21;->k:LcR;

    iput-wide v1, p0, LV21;->j:J

    return-void

    :cond_1
    if-eqz p1, :cond_2

    iget-wide v3, p0, LV21;->j:J

    cmp-long v0, v3, v1

    if-nez v0, :cond_2

    return-void

    :cond_2
    iput-object p1, p0, LV21;->k:LcR;

    iput-wide v1, p0, LV21;->j:J

    iget-wide v0, p0, LV21;->s:J

    const/4 p1, 0x2

    shl-long/2addr v0, p1

    const-wide/16 v2, 0x1

    or-long/2addr v0, v2

    iput-wide v0, p0, LV21;->s:J

    const/4 p1, 0x0

    iput-object p1, p0, LV21;->m:LsN;

    iput-object p1, p0, LV21;->o:Le92;

    const/4 v0, -0x1

    iput v0, p0, LV21;->q:I

    iput v0, p0, LV21;->p:I

    iput-object p1, p0, LV21;->r:LU21;

    return-void
.end method

.method public final e(LbJ0;)LsN;
    .locals 8

    iget-object v0, p0, LV21;->m:LsN;

    if-eqz v0, :cond_0

    iget-object v1, p0, LV21;->n:LbJ0;

    if-ne p1, v1, :cond_0

    invoke-virtual {v0}, LsN;->a()Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_0
    iput-object p1, p0, LV21;->n:LbJ0;

    iget-object v3, p0, LV21;->a:Lwd;

    iget-object v0, p0, LV21;->l:LF92;

    invoke-static {v0, p1}, Lgw2;->S(LF92;LbJ0;)LF92;

    move-result-object v4

    iget-object v6, p0, LV21;->k:LcR;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v7, p0, LV21;->b:LHb0;

    iget-object p1, p0, LV21;->g:Ljava/util/List;

    if-nez p1, :cond_1

    sget-object p1, Ls00;->a:Ls00;

    :cond_1
    move-object v5, p1

    new-instance v2, LsN;

    invoke-direct/range {v2 .. v7}, LsN;-><init>(Lwd;LF92;Ljava/util/List;LcR;LHb0;)V

    move-object v0, v2

    :cond_2
    iput-object v0, p0, LV21;->m:LsN;

    return-object v0
.end method

.method public final f(LF92;)V
    .locals 2

    iget-object v0, p0, LV21;->l:LF92;

    invoke-virtual {p1, v0}, LF92;->c(LF92;)Z

    move-result v0

    iput-object p1, p0, LV21;->l:LF92;

    if-nez v0, :cond_0

    iget-wide v0, p0, LV21;->s:J

    const/4 p1, 0x2

    shl-long/2addr v0, p1

    iput-wide v0, p0, LV21;->s:J

    const/4 p1, 0x0

    iput-object p1, p0, LV21;->m:LsN;

    iput-object p1, p0, LV21;->o:Le92;

    const/4 p1, -0x1

    iput p1, p0, LV21;->q:I

    iput p1, p0, LV21;->p:I

    :cond_0
    return-void
.end method

.method public final g(LbJ0;JLS21;)Le92;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p4

    iget-object v2, v1, LS21;->a:LsN;

    invoke-virtual {v2}, LsN;->b()F

    move-result v2

    iget v3, v1, LS21;->d:F

    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    move-result v2

    new-instance v3, Le92;

    new-instance v4, LZ82;

    iget-object v5, v0, LV21;->a:Lwd;

    iget-object v6, v0, LV21;->l:LF92;

    iget-object v7, v0, LV21;->g:Ljava/util/List;

    if-nez v7, :cond_0

    sget-object v7, Ls00;->a:Ls00;

    :cond_0
    iget v8, v0, LV21;->e:I

    iget-boolean v9, v0, LV21;->d:Z

    iget v10, v0, LV21;->c:I

    iget-object v11, v0, LV21;->k:LcR;

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v13, v0, LV21;->b:LHb0;

    move-object/from16 v12, p1

    move-wide/from16 v14, p2

    invoke-direct/range {v4 .. v15}, LZ82;-><init>(Lwd;LF92;Ljava/util/List;IZILcR;LbJ0;LHb0;J)V

    invoke-static {v2}, LGz0;->F(F)I

    move-result v2

    iget v5, v1, LS21;->e:F

    invoke-static {v5}, LGz0;->F(F)I

    move-result v5

    int-to-long v6, v2

    const/16 v2, 0x20

    shl-long/2addr v6, v2

    int-to-long v8, v5

    const-wide v10, 0xffffffffL

    and-long/2addr v8, v10

    or-long v5, v6, v8

    invoke-static {v14, v15, v5, v6}, LtE;->d(JJ)J

    move-result-wide v5

    invoke-direct {v3, v4, v1, v5, v6}, Le92;-><init>(LZ82;LS21;J)V

    return-object v3
.end method

.method public final h(JLbJ0;)J
    .locals 4

    iget-object v0, p0, LV21;->i:Lu01;

    iget-object v1, p0, LV21;->l:LF92;

    iget-object v2, p0, LV21;->k:LcR;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, p0, LV21;->b:LHb0;

    invoke-static {v0, p3, v1, v2, v3}, LR81;->A(Lu01;LbJ0;LF92;LcR;LHb0;)Lu01;

    move-result-object p3

    iput-object p3, p0, LV21;->i:Lu01;

    iget v0, p0, LV21;->f:I

    invoke-virtual {p3, v0, p1, p2}, Lu01;->a(IJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "MultiParagraphLayoutCache(textLayoutResult="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LV21;->o:Le92;

    const-string v2, "null"

    if-eqz v1, :cond_0

    const-string v1, "<TextLayoutResult>"

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", lastDensity="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p0, LV21;->j:J

    invoke-static {v3, v4}, Lyw0;->b(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", history="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p0, LV21;->s:J

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", constraints="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LV21;->o:Le92;

    if-eqz v1, :cond_1

    iget-object v1, v1, Le92;->a:LZ82;

    if-eqz v1, :cond_1

    iget-wide v1, v1, LZ82;->j:J

    new-instance v3, LqE;

    invoke-direct {v3, v1, v2}, LqE;-><init>(J)V

    move-object v2, v3

    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
