.class public final LpM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LIL0;


# instance fields
.field public final a:I

.field public final b:Ljava/util/List;

.field public final c:Z

.field public final d:Ll7;

.field public final e:Ln7;

.field public final f:LbJ0;

.field public final g:I

.field public final h:J

.field public final i:Ljava/lang/Object;

.field public final j:Ljava/lang/Object;

.field public final k:LBL0;

.field public l:I

.field public final m:I

.field public final n:I

.field public final o:I

.field public p:Z

.field public q:I

.field public final r:[I


# direct methods
.method public constructor <init>(ILjava/util/List;ZLl7;Ln7;LbJ0;IIIJLjava/lang/Object;Ljava/lang/Object;LBL0;J)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LpM0;->a:I

    iput-object p2, p0, LpM0;->b:Ljava/util/List;

    iput-boolean p3, p0, LpM0;->c:Z

    iput-object p4, p0, LpM0;->d:Ll7;

    iput-object p5, p0, LpM0;->e:Ln7;

    iput-object p6, p0, LpM0;->f:LbJ0;

    iput p9, p0, LpM0;->g:I

    iput-wide p10, p0, LpM0;->h:J

    iput-object p12, p0, LpM0;->i:Ljava/lang/Object;

    move-object/from16 p1, p13

    iput-object p1, p0, LpM0;->j:Ljava/lang/Object;

    move-object/from16 p1, p14

    iput-object p1, p0, LpM0;->k:LBL0;

    const/high16 p1, -0x80000000

    iput p1, p0, LpM0;->q:I

    move-object p1, p2

    check-cast p1, Ljava/util/Collection;

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    const/4 p3, 0x0

    move p4, p3

    move p5, p4

    move p6, p5

    :goto_0
    if-ge p4, p1, :cond_2

    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Leo1;

    iget-boolean v1, p0, LpM0;->c:Z

    if-eqz v1, :cond_0

    iget v2, v0, Leo1;->b:I

    goto :goto_1

    :cond_0
    iget v2, v0, Leo1;->a:I

    :goto_1
    add-int/2addr p5, v2

    if-nez v1, :cond_1

    iget v0, v0, Leo1;->b:I

    goto :goto_2

    :cond_1
    iget v0, v0, Leo1;->a:I

    :goto_2
    invoke-static {p6, v0}, Ljava/lang/Math;->max(II)I

    move-result p6

    add-int/lit8 p4, p4, 0x1

    goto :goto_0

    :cond_2
    iput p5, p0, LpM0;->m:I

    iget p1, p0, LpM0;->g:I

    add-int/2addr p5, p1

    if-gez p5, :cond_3

    goto :goto_3

    :cond_3
    move p3, p5

    :goto_3
    iput p3, p0, LpM0;->n:I

    iput p6, p0, LpM0;->o:I

    iget-object p1, p0, LpM0;->b:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    mul-int/lit8 p1, p1, 0x2

    new-array p1, p1, [I

    iput-object p1, p0, LpM0;->r:[I

    return-void
.end method


# virtual methods
.method public final a(Ldo1;)V
    .locals 9

    iget v0, p0, LpM0;->q:I

    const/high16 v1, -0x80000000

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "position() should be called first"

    invoke-static {v0}, Lvw0;->a(Ljava/lang/String;)V

    :goto_0
    iget-object v0, p0, LpM0;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_3

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Leo1;

    iget-boolean v4, p0, LpM0;->c:Z

    if-eqz v4, :cond_1

    iget v5, v3, Leo1;->b:I

    goto :goto_2

    :cond_1
    iget v5, v3, Leo1;->a:I

    :goto_2
    invoke-virtual {p0, v2}, LpM0;->k(I)J

    move-result-wide v5

    iget-object v7, p0, LpM0;->k:LBL0;

    iget-object v8, p0, LpM0;->i:Ljava/lang/Object;

    invoke-virtual {v7, v2, v8}, LBL0;->c(ILjava/lang/Object;)V

    iget-wide v7, p0, LpM0;->h:J

    invoke-static {v5, v6, v7, v8}, Lyx0;->c(JJ)J

    move-result-wide v5

    if-eqz v4, :cond_2

    invoke-static {p1, v3, v5, v6}, Ldo1;->x(Ldo1;Leo1;J)V

    goto :goto_3

    :cond_2
    invoke-static {p1, v3, v5, v6}, Ldo1;->v(Ldo1;Leo1;J)V

    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    return-void
.end method

.method public final b(III)V
    .locals 10

    iput p1, p0, LpM0;->l:I

    iget-boolean v0, p0, LpM0;->c:Z

    if-eqz v0, :cond_0

    move v1, p3

    goto :goto_0

    :cond_0
    move v1, p2

    :goto_0
    iput v1, p0, LpM0;->q:I

    iget-object v1, p0, LpM0;->b:Ljava/util/List;

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_4

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Leo1;

    mul-int/lit8 v5, v3, 0x2

    iget-object v6, p0, LpM0;->r:[I

    if-eqz v0, :cond_2

    iget-object v7, p0, LpM0;->d:Ll7;

    if-eqz v7, :cond_1

    iget v8, v4, Leo1;->a:I

    iget-object v9, p0, LpM0;->f:LbJ0;

    invoke-interface {v7, v8, p2, v9}, Ll7;->a(IILbJ0;)I

    move-result v7

    aput v7, v6, v5

    add-int/lit8 v5, v5, 0x1

    aput p1, v6, v5

    iget v4, v4, Leo1;->b:I

    :goto_2
    add-int/2addr p1, v4

    goto :goto_3

    :cond_1
    const-string p1, "null horizontalAlignment when isVertical == true"

    invoke-static {p1}, Lvw0;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1

    :cond_2
    aput p1, v6, v5

    add-int/lit8 v5, v5, 0x1

    iget-object v7, p0, LpM0;->e:Ln7;

    if-eqz v7, :cond_3

    iget v8, v4, Leo1;->b:I

    check-cast v7, LCn;

    invoke-virtual {v7, v8, p3}, LCn;->a(II)I

    move-result v7

    aput v7, v6, v5

    iget v4, v4, Leo1;->a:I

    goto :goto_2

    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    const-string p1, "null verticalAlignment when isVertical == false"

    invoke-static {p1}, Lvw0;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1

    :cond_4
    return-void
.end method

.method public final c()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final d()I
    .locals 1

    iget-object v0, p0, LpM0;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public final e()Z
    .locals 1

    iget-boolean v0, p0, LpM0;->p:Z

    return v0
.end method

.method public final f()Z
    .locals 1

    iget-boolean v0, p0, LpM0;->c:Z

    return v0
.end method

.method public final g()I
    .locals 1

    iget v0, p0, LpM0;->n:I

    return v0
.end method

.method public final getIndex()I
    .locals 1

    iget v0, p0, LpM0;->a:I

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LpM0;->i:Ljava/lang/Object;

    return-object v0
.end method

.method public final h(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LpM0;->b:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Leo1;

    invoke-virtual {p1}, Leo1;->t()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final i()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LpM0;->p:Z

    return-void
.end method

.method public final j(III)V
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, LpM0;->b(III)V

    return-void
.end method

.method public final k(I)J
    .locals 6

    const-wide v0, 0xffffffffL

    const/16 v2, 0x20

    if-nez p1, :cond_1

    iget-object v3, p0, LpM0;->b:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-nez v3, :cond_1

    iget-boolean p1, p0, LpM0;->c:Z

    const/4 v3, 0x0

    if-eqz p1, :cond_0

    iget p1, p0, LpM0;->l:I

    int-to-long v3, v3

    shl-long v2, v3, v2

    int-to-long v4, p1

    and-long/2addr v0, v4

    or-long/2addr v0, v2

    return-wide v0

    :cond_0
    iget p1, p0, LpM0;->l:I

    int-to-long v4, p1

    shl-long/2addr v4, v2

    int-to-long v2, v3

    and-long/2addr v0, v2

    or-long/2addr v0, v4

    return-wide v0

    :cond_1
    mul-int/lit8 p1, p1, 0x2

    iget-object v3, p0, LpM0;->r:[I

    aget v4, v3, p1

    add-int/lit8 p1, p1, 0x1

    aget p1, v3, p1

    int-to-long v3, v4

    shl-long v2, v3, v2

    int-to-long v4, p1

    and-long/2addr v0, v4

    or-long/2addr v0, v2

    return-wide v0
.end method

.method public final l()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
