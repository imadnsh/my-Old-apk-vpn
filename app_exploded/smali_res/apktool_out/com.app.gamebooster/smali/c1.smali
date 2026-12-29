.class public abstract Lc1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public b:I

.field public final c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 5

    const/4 v0, 0x0

    iput v0, p0, Lc1;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, LH9;

    const/4 v1, 0x7

    .line 7
    invoke-direct {v0, v1}, LH9;-><init>(I)V

    const/16 v1, 0x8

    .line 8
    new-array v2, v1, [Ljava/lang/Object;

    iput-object v2, v0, LH9;->c:Ljava/lang/Object;

    .line 9
    new-array v2, v1, [I

    const/4 v3, 0x0

    :goto_0
    const/4 v4, -0x1

    if-ge v3, v1, :cond_0

    aput v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iput-object v2, v0, LH9;->d:Ljava/lang/Object;

    .line 10
    iput v4, v0, LH9;->b:I

    .line 11
    iput-object v0, p0, Lc1;->c:Ljava/lang/Object;

    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lc1;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LOn;LQn;JJJJJI)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lc1;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lc1;->d:Ljava/lang/Object;

    .line 3
    iput p13, p0, Lc1;->b:I

    move-object p2, p1

    .line 4
    new-instance p1, LMn;

    invoke-direct/range {p1 .. p12}, LMn;-><init>(LOn;JJJJJ)V

    iput-object p1, p0, Lc1;->c:Ljava/lang/Object;

    return-void
.end method

.method public static B(Lp50;JLE80;)I
    .locals 2

    invoke-interface {p0}, Lp50;->getPosition()J

    move-result-wide v0

    cmp-long p0, p1, v0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    iput-wide p1, p3, LE80;->a:J

    const/4 p0, 0x1

    return p0
.end method

.method public static synthetic q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V
    .locals 1

    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_0

    iget p2, p0, Lc1;->b:I

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const-string p3, ""

    :cond_1
    invoke-virtual {p0, p2, p1, p3}, Lc1;->p(ILjava/lang/String;Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static synthetic s(Lc1;B)V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lc1;->r(BZ)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static w(C)Z
    .locals 1

    const/16 v0, 0x2c

    if-eq p0, v0, :cond_0

    const/16 v0, 0x3a

    if-eq p0, v0, :cond_0

    const/16 v0, 0x5d

    if-eq p0, v0, :cond_0

    const/16 v0, 0x7d

    if-eq p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public abstract A(I)I
.end method

.method public C(J)V
    .locals 16

    move-object/from16 v0, p0

    move-wide/from16 v2, p1

    iget-object v1, v0, Lc1;->e:Ljava/lang/Object;

    check-cast v1, LNn;

    if-eqz v1, :cond_0

    iget-wide v4, v1, LNn;->a:J

    cmp-long v1, v4, v2

    if-nez v1, :cond_0

    return-void

    :cond_0
    new-instance v1, LNn;

    iget-object v4, v0, Lc1;->c:Ljava/lang/Object;

    check-cast v4, LMn;

    iget-object v5, v4, LMn;->a:LOn;

    invoke-interface {v5, v2, v3}, LOn;->b(J)J

    move-result-wide v5

    move-wide v8, v5

    iget-wide v6, v4, LMn;->c:J

    move-wide v10, v8

    iget-wide v8, v4, LMn;->d:J

    move-wide v12, v10

    iget-wide v10, v4, LMn;->e:J

    iget-wide v4, v4, LMn;->f:J

    move-wide v14, v12

    move-wide v12, v4

    move-wide v4, v14

    invoke-direct/range {v1 .. v13}, LNn;-><init>(JJJJJJ)V

    iput-object v1, v0, Lc1;->e:Ljava/lang/Object;

    return-void
.end method

.method public abstract D()I
.end method

.method public E(II)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public F()Z
    .locals 3

    invoke-virtual {p0}, Lc1;->D()I

    move-result v0

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-ge v0, v2, :cond_1

    const/4 v2, -0x1

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    const/16 v1, 0x2c

    if-ne v0, v1, :cond_1

    iget v0, p0, Lc1;->b:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Lc1;->b:I

    return v1

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public G(C)V
    .locals 3

    iget v0, p0, Lc1;->b:I

    const/4 v1, 0x0

    if-lez v0, :cond_0

    const/16 v2, 0x22

    if-ne p1, v2, :cond_0

    add-int/lit8 v2, v0, -0x1

    :try_start_0
    iput v2, p0, Lc1;->b:I

    invoke-virtual {p0}, Lc1;->l()Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput v0, p0, Lc1;->b:I

    const-string v0, "null"

    invoke-static {v2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget p1, p0, Lc1;->b:I

    add-int/lit8 p1, p1, -0x1

    const-string v0, "Use \'coerceInputValues = true\' in \'Json {}\' builder to coerce nulls if property has a default value."

    const-string v2, "Expected string literal but \'null\' literal was found"

    invoke-virtual {p0, p1, v2, v0}, Lc1;->p(ILjava/lang/String;Ljava/lang/String;)V

    throw v1

    :catchall_0
    move-exception p1

    iput v0, p0, Lc1;->b:I

    throw p1

    :cond_0
    invoke-static {p1}, LCg2;->r(C)B

    move-result p1

    invoke-static {p0, p1}, Lc1;->s(Lc1;B)V

    throw v1
.end method

.method public a(ILjava/lang/CharSequence;)I
    .locals 4

    add-int/lit8 v0, p1, 0x4

    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lt v0, v1, :cond_1

    iput p1, p0, Lc1;->b:I

    invoke-virtual {p0}, Lc1;->n()V

    iget p1, p0, Lc1;->b:I

    add-int/lit8 p1, p1, 0x4

    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-ge p1, v0, :cond_0

    iget p1, p0, Lc1;->b:I

    invoke-virtual {p0, p1, p2}, Lc1;->a(ILjava/lang/CharSequence;)I

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    const/4 p2, 0x6

    const-string v0, "Unexpected EOF during unicode escape"

    const/4 v1, 0x0

    invoke-static {p0, v0, p1, v1, p2}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v1

    :cond_1
    iget-object v1, p0, Lc1;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1, p2}, Lc1;->t(ILjava/lang/CharSequence;)I

    move-result v2

    shl-int/lit8 v2, v2, 0xc

    add-int/lit8 v3, p1, 0x1

    invoke-virtual {p0, v3, p2}, Lc1;->t(ILjava/lang/CharSequence;)I

    move-result v3

    shl-int/lit8 v3, v3, 0x8

    add-int/2addr v2, v3

    add-int/lit8 v3, p1, 0x2

    invoke-virtual {p0, v3, p2}, Lc1;->t(ILjava/lang/CharSequence;)I

    move-result v3

    shl-int/lit8 v3, v3, 0x4

    add-int/2addr v2, v3

    add-int/lit8 p1, p1, 0x3

    invoke-virtual {p0, p1, p2}, Lc1;->t(ILjava/lang/CharSequence;)I

    move-result p1

    add-int/2addr p1, v2

    int-to-char p1, p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    return v0
.end method

.method public b(II)V
    .locals 2

    iget-object v0, p0, Lc1;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1, p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    return-void
.end method

.method public abstract c()Z
.end method

.method public d(ILjava/lang/String;)V
    .locals 8

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    sub-int/2addr v0, p1

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x6

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-lt v0, v1, :cond_2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    move v1, v3

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-virtual {p2, v1}, Ljava/lang/String;->charAt(I)C

    move-result v5

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v6

    add-int v7, p1, v1

    invoke-interface {v6, v7}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v6

    or-int/lit8 v6, v6, 0x20

    if-ne v5, v6, :cond_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Expected valid boolean literal prefix, but had \'"

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lc1;->l()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p2, 0x27

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v3, v4, v2}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v4

    :cond_1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    add-int/2addr p2, p1

    iput p2, p0, Lc1;->b:I

    return-void

    :cond_2
    const-string p1, "Unexpected end of boolean literal"

    invoke-static {p0, p1, v3, v4, v2}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v4
.end method

.method public abstract e()Ljava/lang/String;
.end method

.method public abstract f()B
.end method

.method public g(B)B
    .locals 1

    invoke-virtual {p0}, Lc1;->f()B

    move-result v0

    if-ne v0, p1, :cond_0

    return v0

    :cond_0
    invoke-static {p0, p1}, Lc1;->s(Lc1;B)V

    const/4 p1, 0x0

    throw p1
.end method

.method public abstract h(C)V
.end method

.method public i()J
    .locals 21

    move-object/from16 v0, p0

    invoke-virtual {v0}, Lc1;->D()I

    move-result v1

    invoke-virtual {v0, v1}, Lc1;->A(I)I

    move-result v1

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v2

    const-string v3, "EOF"

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-ge v1, v2, :cond_1d

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1d

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    const/16 v7, 0x22

    if-ne v2, v7, :cond_1

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-eq v1, v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v0, v3, v6, v5, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5

    :cond_1
    move v2, v6

    :goto_0
    move v11, v1

    move v8, v6

    move v12, v8

    move v13, v12

    const-wide/16 v9, 0x0

    const-wide/16 v14, 0x0

    const-wide/16 v16, 0x0

    :goto_1
    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v18

    invoke-interface/range {v18 .. v18}, Ljava/lang/CharSequence;->length()I

    move-result v7

    const-string v4, "Numeric value overflow"

    if-eq v11, v7, :cond_e

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v7

    invoke-interface {v7, v11}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v7

    const/16 v5, 0x65

    if-eq v7, v5, :cond_3

    const/16 v5, 0x45

    if-ne v7, v5, :cond_2

    goto :goto_2

    :cond_2
    move/from16 v19, v2

    const/4 v5, 0x6

    goto :goto_3

    :cond_3
    :goto_2
    if-nez v12, :cond_2

    if-eq v11, v1, :cond_4

    add-int/lit8 v11, v11, 0x1

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/16 v7, 0x22

    const/4 v8, 0x1

    const/4 v12, 0x1

    goto :goto_1

    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unexpected symbol "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v2, " in numeric literal"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v5, 0x6

    invoke-static {v0, v1, v6, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :goto_3
    const-string v2, "Unexpected symbol \'-\' in numeric literal"

    const/16 v5, 0x2d

    if-ne v7, v5, :cond_6

    if-eqz v12, :cond_6

    if-eq v11, v1, :cond_5

    add-int/lit8 v11, v11, 0x1

    move v8, v6

    move/from16 v2, v19

    :goto_4
    const/4 v4, 0x6

    const/4 v5, 0x0

    :goto_5
    const/16 v7, 0x22

    goto :goto_1

    :cond_5
    const/4 v4, 0x0

    const/4 v5, 0x6

    invoke-static {v0, v2, v6, v4, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v4

    :cond_6
    const/4 v5, 0x0

    const/16 v5, 0x2b

    if-ne v7, v5, :cond_8

    if-eqz v12, :cond_8

    if-eq v11, v1, :cond_7

    add-int/lit8 v11, v11, 0x1

    move/from16 v2, v19

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/16 v7, 0x22

    const/4 v8, 0x1

    goto :goto_1

    :cond_7
    const-string v1, "Unexpected symbol \'+\' in numeric literal"

    const/4 v2, 0x0

    const/4 v5, 0x6

    invoke-static {v0, v1, v6, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :cond_8
    move/from16 v20, v12

    const/4 v12, 0x0

    const/16 v5, 0x2d

    if-ne v7, v5, :cond_a

    if-ne v11, v1, :cond_9

    add-int/lit8 v11, v11, 0x1

    move-object v5, v12

    move/from16 v2, v19

    move/from16 v12, v20

    const/4 v4, 0x6

    const/16 v7, 0x22

    const/4 v13, 0x1

    goto/16 :goto_1

    :cond_9
    const/4 v5, 0x6

    invoke-static {v0, v2, v6, v12, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v12

    :cond_a
    invoke-static {v7}, LCg2;->r(C)B

    move-result v2

    if-nez v2, :cond_f

    add-int/lit8 v11, v11, 0x1

    add-int/lit8 v2, v7, -0x30

    if-ltz v2, :cond_d

    const/16 v5, 0xa

    if-ge v2, v5, :cond_d

    if-eqz v20, :cond_b

    int-to-long v4, v5

    mul-long/2addr v9, v4

    int-to-long v4, v2

    add-long/2addr v9, v4

    move/from16 v2, v19

    move/from16 v12, v20

    goto :goto_4

    :cond_b
    int-to-long v6, v5

    mul-long/2addr v14, v6

    int-to-long v5, v2

    sub-long/2addr v14, v5

    cmp-long v2, v14, v16

    if-gtz v2, :cond_c

    move/from16 v2, v19

    move/from16 v12, v20

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v6, 0x0

    goto :goto_5

    :cond_c
    const/4 v2, 0x0

    const/4 v5, 0x6

    const/4 v12, 0x0

    invoke-static {v0, v4, v12, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :cond_d
    move v12, v6

    const/4 v2, 0x0

    const/4 v5, 0x6

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Unexpected symbol \'"

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v3, "\' in numeric literal"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v12, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :cond_e
    move/from16 v19, v2

    move/from16 v20, v12

    :cond_f
    if-eq v11, v1, :cond_10

    const/4 v2, 0x1

    goto :goto_6

    :cond_10
    const/4 v2, 0x0

    :goto_6
    if-eq v1, v11, :cond_11

    if-eqz v13, :cond_12

    add-int/lit8 v5, v11, -0x1

    if-eq v1, v5, :cond_11

    goto :goto_7

    :cond_11
    const/4 v2, 0x0

    const/4 v5, 0x6

    const/4 v12, 0x0

    goto/16 :goto_b

    :cond_12
    :goto_7
    if-eqz v19, :cond_15

    if-eqz v2, :cond_14

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1, v11}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    const/16 v2, 0x22

    if-ne v1, v2, :cond_13

    add-int/lit8 v11, v11, 0x1

    goto :goto_8

    :cond_13
    const-string v1, "Expected closing quotation mark"

    const/4 v2, 0x0

    const/4 v5, 0x6

    const/4 v12, 0x0

    invoke-static {v0, v1, v12, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :cond_14
    const/4 v2, 0x0

    const/4 v5, 0x6

    const/4 v12, 0x0

    invoke-static {v0, v3, v12, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :cond_15
    :goto_8
    iput v11, v0, Lc1;->b:I

    if-eqz v20, :cond_1a

    long-to-double v1, v14

    const-wide/high16 v5, 0x4024000000000000L    # 10.0

    if-nez v8, :cond_16

    long-to-double v7, v9

    neg-double v7, v7

    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v5

    goto :goto_9

    :cond_16
    const/4 v3, 0x1

    if-ne v8, v3, :cond_19

    long-to-double v7, v9

    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v5

    :goto_9
    mul-double/2addr v1, v5

    const-wide/high16 v5, 0x43e0000000000000L    # 9.223372036854776E18

    cmpl-double v3, v1, v5

    if-gtz v3, :cond_18

    const-wide/high16 v5, -0x3c20000000000000L    # -9.223372036854776E18

    cmpg-double v3, v1, v5

    if-ltz v3, :cond_18

    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    move-result-wide v5

    cmpg-double v3, v5, v1

    if-nez v3, :cond_17

    double-to-long v14, v1

    goto :goto_a

    :cond_17
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Can\'t convert "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, " to Long"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v5, 0x6

    const/4 v12, 0x0

    invoke-static {v0, v1, v12, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :cond_18
    const/4 v2, 0x0

    const/4 v5, 0x6

    const/4 v12, 0x0

    invoke-static {v0, v4, v12, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :cond_19
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_1a
    :goto_a
    if-eqz v13, :cond_1b

    return-wide v14

    :cond_1b
    const-wide/high16 v1, -0x8000000000000000L

    cmp-long v1, v14, v1

    if-eqz v1, :cond_1c

    neg-long v1, v14

    return-wide v1

    :cond_1c
    const/4 v2, 0x0

    const/4 v5, 0x6

    const/4 v12, 0x0

    invoke-static {v0, v4, v12, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :goto_b
    const-string v1, "Expected numeric literal"

    invoke-static {v0, v1, v12, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2

    :cond_1d
    move-object v2, v5

    move v12, v6

    move v5, v4

    invoke-static {v0, v3, v12, v2, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public j()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lc1;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v1, 0x0

    iput-object v1, p0, Lc1;->d:Ljava/lang/Object;

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lc1;->e()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public k(Ljava/lang/CharSequence;II)Ljava/lang/String;
    .locals 9

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, p3}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    const/16 v3, 0x22

    const/4 v4, 0x1

    if-eq v0, v3, :cond_8

    const/16 v3, 0x5c

    const/4 v5, 0x4

    const-string v6, "Unexpected EOF"

    const/4 v7, 0x0

    const/4 v8, -0x1

    if-ne v0, v3, :cond_5

    invoke-virtual {p0, p2, p3}, Lc1;->b(II)V

    add-int/lit8 p3, p3, 0x1

    invoke-virtual {p0, p3}, Lc1;->A(I)I

    move-result p2

    const/4 p3, 0x6

    if-eq p2, v8, :cond_4

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v0

    add-int/lit8 v2, p2, 0x1

    invoke-interface {v0, p2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result p2

    const/16 v0, 0x75

    if-ne p2, v0, :cond_0

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object p2

    invoke-virtual {p0, v2, p2}, Lc1;->a(ILjava/lang/CharSequence;)I

    move-result v2

    goto :goto_2

    :cond_0
    if-ge p2, v0, :cond_1

    sget-object v0, LXv;->a:[C

    aget-char v0, v0, p2

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    if-eqz v0, :cond_3

    iget-object p2, p0, Lc1;->e:Ljava/lang/Object;

    check-cast p2, Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :goto_2
    invoke-virtual {p0, v2}, Lc1;->A(I)I

    move-result p2

    if-eq p2, v8, :cond_2

    :goto_3
    move p3, p2

    move v2, v4

    goto :goto_4

    :cond_2
    invoke-static {p0, v6, p2, v7, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v7

    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Invalid escaped char \'"

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/16 p2, 0x27

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v1, v7, p3}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v7

    :cond_4
    const-string p1, "Expected escape sequence to continue, got EOF"

    invoke-static {p0, p1, v1, v7, p3}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v7

    :cond_5
    add-int/lit8 p3, p3, 0x1

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lt p3, v0, :cond_7

    invoke-virtual {p0, p2, p3}, Lc1;->b(II)V

    invoke-virtual {p0, p3}, Lc1;->A(I)I

    move-result p2

    if-eq p2, v8, :cond_6

    goto :goto_3

    :cond_6
    invoke-static {p0, v6, p2, v7, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v7

    :cond_7
    :goto_4
    invoke-interface {p1, p3}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    goto/16 :goto_0

    :cond_8
    if-nez v2, :cond_9

    invoke-virtual {p0, p2, p3}, Lc1;->E(II)Ljava/lang/String;

    move-result-object p1

    goto :goto_5

    :cond_9
    invoke-virtual {p0, p2, p3}, Lc1;->m(II)Ljava/lang/String;

    move-result-object p1

    :goto_5
    add-int/2addr p3, v4

    iput p3, p0, Lc1;->b:I

    return-object p1
.end method

.method public l()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lc1;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v1, p0, Lc1;->d:Ljava/lang/Object;

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lc1;->D()I

    move-result v0

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-ge v0, v2, :cond_7

    const/4 v2, -0x1

    if-eq v0, v2, :cond_7

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-interface {v3, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    invoke-static {v3}, LCg2;->r(C)B

    move-result v3

    const/4 v4, 0x1

    if-ne v3, v4, :cond_1

    invoke-virtual {p0}, Lc1;->j()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v5, 0x0

    if-nez v3, :cond_6

    move v1, v5

    :cond_2
    :goto_0
    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-interface {v3, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    invoke-static {v3}, LCg2;->r(C)B

    move-result v3

    if-nez v3, :cond_4

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-lt v0, v3, :cond_2

    iget v1, p0, Lc1;->b:I

    invoke-virtual {p0, v1, v0}, Lc1;->b(II)V

    invoke-virtual {p0, v0}, Lc1;->A(I)I

    move-result v1

    if-ne v1, v2, :cond_3

    iput v0, p0, Lc1;->b:I

    invoke-virtual {p0, v5, v5}, Lc1;->m(II)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_3
    move v0, v1

    move v1, v4

    goto :goto_0

    :cond_4
    if-nez v1, :cond_5

    iget v1, p0, Lc1;->b:I

    invoke-virtual {p0, v1, v0}, Lc1;->E(II)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_5
    iget v1, p0, Lc1;->b:I

    invoke-virtual {p0, v1, v0}, Lc1;->m(II)Ljava/lang/String;

    move-result-object v1

    :goto_1
    iput v0, p0, Lc1;->b:I

    return-object v1

    :cond_6
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Expected beginning of the string, but got "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-interface {v3, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x6

    invoke-static {p0, v0, v5, v1, v2}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v1

    :cond_7
    const-string v2, "EOF"

    const/4 v3, 0x4

    invoke-static {p0, v2, v0, v1, v3}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v1
.end method

.method public m(II)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0, p1, p2}, Lc1;->b(II)V

    iget-object p1, p0, Lc1;->e:Ljava/lang/Object;

    check-cast p1, Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "toString(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    return-object p2
.end method

.method public n()V
    .locals 0

    return-void
.end method

.method public o()V
    .locals 4

    invoke-virtual {p0}, Lc1;->f()B

    move-result v0

    const/16 v1, 0xa

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Expected EOF after parsing, but had "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v1

    iget v2, p0, Lc1;->b:I

    add-int/lit8 v2, v2, -0x1

    invoke-interface {v1, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v1, " instead"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x6

    const/4 v3, 0x0

    invoke-static {p0, v0, v1, v3, v2}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v3
.end method

.method public p(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hint"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    const-string p3, ""

    goto :goto_0

    :cond_0
    const-string v0, "\n"

    invoke-virtual {v0, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    :goto_0
    const-string v0, " at path: "

    invoke-static {p2, v0}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    iget-object v0, p0, Lc1;->c:Ljava/lang/Object;

    check-cast v0, LH9;

    invoke-virtual {v0}, LH9;->n()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object p3

    invoke-static {p3, p2, p1}, Lfk0;->f(Ljava/lang/CharSequence;Ljava/lang/String;I)Lkotlinx/serialization/json/internal/JsonDecodingException;

    move-result-object p1

    throw p1
.end method

.method public r(BZ)V
    .locals 4

    invoke-static {p1}, LCg2;->q0(B)Ljava/lang/String;

    move-result-object p1

    if-eqz p2, :cond_0

    iget p2, p0, Lc1;->b:I

    add-int/lit8 p2, p2, -0x1

    goto :goto_0

    :cond_0
    iget p2, p0, Lc1;->b:I

    :goto_0
    iget v0, p0, Lc1;->b:I

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-eq v0, v1, :cond_2

    if-gez p2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0, p2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_2
    :goto_1
    const-string v0, "EOF"

    :goto_2
    const-string v1, ", but had \'"

    const-string v2, "\' instead"

    const-string v3, "Expected "

    invoke-static {v3, p1, v1, v0, v2}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x4

    const/4 v1, 0x0

    invoke-static {p0, p1, p2, v1, v0}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v1
.end method

.method public t(ILjava/lang/CharSequence;)I
    .locals 2

    invoke-interface {p2, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result p1

    const/16 p2, 0x30

    if-gt p2, p1, :cond_0

    const/16 v0, 0x3a

    if-ge p1, v0, :cond_0

    sub-int/2addr p1, p2

    return p1

    :cond_0
    const/16 p2, 0x61

    if-gt p2, p1, :cond_1

    const/16 p2, 0x67

    if-ge p1, p2, :cond_1

    add-int/lit8 p1, p1, -0x57

    return p1

    :cond_1
    const/16 p2, 0x41

    if-gt p2, p1, :cond_2

    const/16 p2, 0x47

    if-ge p1, p2, :cond_2

    add-int/lit8 p1, p1, -0x37

    return p1

    :cond_2
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Invalid toHexChar char \'"

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p1, "\' in unicode escape"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    const/4 v0, 0x6

    const/4 v1, 0x0

    invoke-static {p0, p1, p2, v1, v0}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget v0, p0, Lc1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "JsonReader(source=\'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\', currentPosition="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lc1;->b:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public abstract u()Ljava/lang/CharSequence;
.end method

.method public v(Lp50;LE80;)I
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v3, v0, Lc1;->d:Ljava/lang/Object;

    check-cast v3, LQn;

    :goto_0
    iget-object v4, v0, Lc1;->e:Ljava/lang/Object;

    check-cast v4, LNn;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LNn;

    iget-wide v5, v4, LNn;->f:J

    iget-wide v7, v4, LNn;->g:J

    iget-wide v9, v4, LNn;->h:J

    sub-long/2addr v7, v5

    iget v11, v0, Lc1;->b:I

    int-to-long v11, v11

    cmp-long v7, v7, v11

    const/4 v8, 0x0

    if-gtz v7, :cond_0

    iput-object v8, v0, Lc1;->e:Ljava/lang/Object;

    invoke-interface {v3}, LQn;->d()V

    invoke-static {v1, v5, v6, v2}, Lc1;->B(Lp50;JLE80;)I

    move-result v1

    return v1

    :cond_0
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v5

    sub-long v5, v9, v5

    const-wide/16 v11, 0x0

    cmp-long v7, v5, v11

    if-ltz v7, :cond_6

    const-wide/32 v13, 0x40000

    cmp-long v7, v5, v13

    if-gtz v7, :cond_6

    long-to-int v5, v5

    invoke-interface {v1, v5}, Lp50;->i(I)V

    invoke-interface {v1}, Lp50;->b()V

    iget-wide v5, v4, LNn;->b:J

    invoke-interface {v3, v1, v5, v6}, LQn;->b(Lp50;J)LPn;

    move-result-object v5

    iget v6, v5, LPn;->c:I

    move-wide v15, v11

    iget-wide v11, v5, LPn;->a:J

    move-wide/from16 v17, v13

    iget-wide v13, v5, LPn;->b:J

    const/4 v5, -0x3

    if-eq v6, v5, :cond_5

    const/4 v5, -0x2

    if-eq v6, v5, :cond_4

    const/4 v5, -0x1

    if-eq v6, v5, :cond_3

    if-nez v6, :cond_2

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v4

    sub-long v4, v13, v4

    cmp-long v6, v4, v15

    if-ltz v6, :cond_1

    cmp-long v6, v4, v17

    if-gtz v6, :cond_1

    long-to-int v4, v4

    invoke-interface {v1, v4}, Lp50;->i(I)V

    :cond_1
    iput-object v8, v0, Lc1;->e:Ljava/lang/Object;

    invoke-interface {v3}, LQn;->d()V

    invoke-static {v1, v13, v14, v2}, Lc1;->B(Lp50;JLE80;)I

    move-result v1

    return v1

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Invalid case"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    iput-wide v11, v4, LNn;->e:J

    iput-wide v13, v4, LNn;->g:J

    iget-wide v5, v4, LNn;->b:J

    iget-wide v7, v4, LNn;->d:J

    iget-wide v9, v4, LNn;->f:J

    move-wide v15, v5

    iget-wide v5, v4, LNn;->c:J

    move-wide/from16 v25, v5

    move-wide/from16 v17, v7

    move-wide/from16 v21, v9

    move-wide/from16 v19, v11

    move-wide/from16 v23, v13

    invoke-static/range {v15 .. v26}, LNn;->a(JJJJJJ)J

    move-result-wide v5

    iput-wide v5, v4, LNn;->h:J

    goto/16 :goto_0

    :cond_4
    move-wide v5, v11

    move-wide v7, v13

    iput-wide v5, v4, LNn;->d:J

    iput-wide v7, v4, LNn;->f:J

    iget-wide v9, v4, LNn;->b:J

    iget-wide v11, v4, LNn;->e:J

    iget-wide v13, v4, LNn;->g:J

    move-wide/from16 v19, v5

    iget-wide v5, v4, LNn;->c:J

    move-wide/from16 v25, v5

    move-wide/from16 v21, v7

    move-wide v15, v9

    move-wide/from16 v23, v13

    move-wide/from16 v17, v19

    move-wide/from16 v19, v11

    invoke-static/range {v15 .. v26}, LNn;->a(JJJJJJ)J

    move-result-wide v5

    iput-wide v5, v4, LNn;->h:J

    goto/16 :goto_0

    :cond_5
    iput-object v8, v0, Lc1;->e:Ljava/lang/Object;

    invoke-interface {v3}, LQn;->d()V

    invoke-static {v1, v9, v10, v2}, Lc1;->B(Lp50;JLE80;)I

    move-result v1

    return v1

    :cond_6
    invoke-static {v1, v9, v10, v2}, Lc1;->B(Lp50;JLE80;)I

    move-result v1

    return v1
.end method

.method public abstract x(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public y()B
    .locals 5

    invoke-virtual {p0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v0

    iget v1, p0, Lc1;->b:I

    :goto_0
    invoke-virtual {p0, v1}, Lc1;->A(I)I

    move-result v1

    const/4 v2, -0x1

    const/16 v3, 0xa

    if-eq v1, v2, :cond_1

    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    const/16 v4, 0x9

    if-eq v2, v4, :cond_0

    if-eq v2, v3, :cond_0

    const/16 v3, 0xd

    if-eq v2, v3, :cond_0

    const/16 v3, 0x20

    if-eq v2, v3, :cond_0

    iput v1, p0, Lc1;->b:I

    invoke-static {v2}, LCg2;->r(C)B

    move-result v0

    return v0

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iput v1, p0, Lc1;->b:I

    return v3
.end method

.method public z()Ljava/lang/String;
    .locals 2

    const/4 v0, 0x1

    invoke-virtual {p0}, Lc1;->y()B

    move-result v1

    if-eq v1, v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lc1;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc1;->d:Ljava/lang/Object;

    return-object v0
.end method
