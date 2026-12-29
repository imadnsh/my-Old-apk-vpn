.class public final Lj12;
.super LFB1;
.source "SourceFile"

# interfaces
.implements LJB0;


# instance fields
.field public final f:LtB0;

.field public final g:LQv2;

.field public final h:Lc1;

.field public final i:Lyj1;

.field public j:I

.field public final k:LEB0;

.field public final l:LRB0;


# direct methods
.method public constructor <init>(LtB0;LQv2;Lc1;LAQ1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x5

    invoke-direct {p0, v0}, LFB1;-><init>(I)V

    iput-object p1, p0, Lj12;->f:LtB0;

    iput-object p2, p0, Lj12;->g:LQv2;

    iput-object p3, p0, Lj12;->h:Lc1;

    iget-object p2, p1, LtB0;->b:Lyj1;

    iput-object p2, p0, Lj12;->i:Lyj1;

    const/4 p2, -0x1

    iput p2, p0, Lj12;->j:I

    iget-object p1, p1, LtB0;->a:LEB0;

    iput-object p1, p0, Lj12;->k:LEB0;

    iget-boolean p1, p1, LEB0;->e:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance p1, LRB0;

    invoke-direct {p1, p4}, LRB0;-><init>(LAQ1;)V

    :goto_0
    iput-object p1, p0, Lj12;->l:LRB0;

    return-void
.end method


# virtual methods
.method public final A()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->j()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final B(LAQ1;)I
    .locals 3

    const-string v0, "enumDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->j()Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, Lc1;->c:Ljava/lang/Object;

    check-cast v0, LH9;

    invoke-virtual {v0}, LH9;->n()Ljava/lang/String;

    move-result-object v0

    const-string v2, " at path "

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, Lj12;->f:LtB0;

    invoke-static {p1, v2, v1, v0}, LLV1;->B(LAQ1;LtB0;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public final C()Z
    .locals 11

    const/4 v0, 0x0

    iget-object v1, p0, Lj12;->l:LRB0;

    if-eqz v1, :cond_0

    iget-boolean v1, v1, LRB0;->b:Z

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    if-nez v1, :cond_6

    iget-object v1, p0, Lj12;->h:Lc1;

    invoke-virtual {v1}, Lc1;->D()I

    move-result v2

    invoke-virtual {v1, v2}, Lc1;->A(I)I

    move-result v2

    invoke-virtual {v1}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    sub-int/2addr v3, v2

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x4

    if-lt v3, v6, :cond_5

    const/4 v7, -0x1

    if-ne v2, v7, :cond_1

    goto :goto_2

    :cond_1
    move v7, v5

    :goto_1
    if-ge v7, v6, :cond_3

    const-string v8, "null"

    invoke-virtual {v8, v7}, Ljava/lang/String;->charAt(I)C

    move-result v8

    invoke-virtual {v1}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v9

    add-int v10, v2, v7

    invoke-interface {v9, v10}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v9

    if-eq v8, v9, :cond_2

    goto :goto_2

    :cond_2
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_3
    if-le v3, v6, :cond_4

    invoke-virtual {v1}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v3

    add-int/lit8 v7, v2, 0x4

    invoke-interface {v3, v7}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    invoke-static {v3}, LCg2;->r(C)B

    move-result v3

    if-nez v3, :cond_4

    goto :goto_2

    :cond_4
    const/4 v5, 0x1

    add-int/2addr v2, v6

    iput v2, v1, Lc1;->b:I

    :cond_5
    :goto_2
    if-nez v5, :cond_6

    return v4

    :cond_6
    return v0
.end method

.method public final E()B
    .locals 6

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->i()J

    move-result-wide v1

    long-to-int v3, v1

    int-to-byte v3, v3

    int-to-long v4, v3

    cmp-long v4, v1, v4

    if-nez v4, :cond_0

    return v3

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse byte for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x6

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v4, v3}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v4
.end method

.method public final a()Lyj1;
    .locals 1

    iget-object v0, p0, Lj12;->i:Lyj1;

    return-object v0
.end method

.method public final b(LAQ1;)V
    .locals 5

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lj12;->f:LtB0;

    iget-object v0, v0, LtB0;->a:LEB0;

    iget-boolean v0, v0, LEB0;->b:Z

    const/4 v1, -0x1

    if-eqz v0, :cond_1

    invoke-interface {p1}, LAQ1;->e()I

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p0, p1}, Lj12;->x(LAQ1;)I

    move-result v0

    if-ne v0, v1, :cond_0

    :cond_1
    iget-object p1, p0, Lj12;->h:Lc1;

    invoke-virtual {p1}, Lc1;->F()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Lj12;->g:LQv2;

    iget-char v0, v0, LQv2;->b:C

    invoke-virtual {p1, v0}, Lc1;->h(C)V

    iget-object p1, p1, Lc1;->c:Ljava/lang/Object;

    check-cast p1, LH9;

    iget v0, p1, LH9;->b:I

    iget-object v2, p1, LH9;->d:Ljava/lang/Object;

    check-cast v2, [I

    aget v3, v2, v0

    const/4 v4, -0x2

    if-ne v3, v4, :cond_2

    aput v1, v2, v0

    add-int/2addr v0, v1

    iput v0, p1, LH9;->b:I

    :cond_2
    iget v0, p1, LH9;->b:I

    if-eq v0, v1, :cond_3

    add-int/2addr v0, v1

    iput v0, p1, LH9;->b:I

    :cond_3
    return-void

    :cond_4
    const-string v0, ""

    invoke-static {p1, v0}, Lfk0;->S(Lc1;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final c(LAQ1;)LkC;
    .locals 9

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lj12;->f:LtB0;

    invoke-static {v0, p1}, LZo2;->d(LtB0;LAQ1;)LQv2;

    move-result-object v1

    iget-object v2, p0, Lj12;->h:Lc1;

    iget-object v3, v2, Lc1;->c:Ljava/lang/Object;

    check-cast v3, LH9;

    iget v4, v3, LH9;->b:I

    const/4 v5, 0x1

    add-int/2addr v4, v5

    iput v4, v3, LH9;->b:I

    iget-object v6, v3, LH9;->c:Ljava/lang/Object;

    check-cast v6, [Ljava/lang/Object;

    array-length v7, v6

    if-ne v4, v7, :cond_0

    mul-int/lit8 v7, v4, 0x2

    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v6

    const-string v8, "copyOf(...)"

    invoke-static {v6, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v6, v3, LH9;->c:Ljava/lang/Object;

    iget-object v6, v3, LH9;->d:Ljava/lang/Object;

    check-cast v6, [I

    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v6

    invoke-static {v6, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v6, v3, LH9;->d:Ljava/lang/Object;

    :cond_0
    iget-object v3, v3, LH9;->c:Ljava/lang/Object;

    check-cast v3, [Ljava/lang/Object;

    aput-object p1, v3, v4

    iget-char v3, v1, LQv2;->a:C

    invoke-virtual {v2, v3}, Lc1;->h(C)V

    invoke-virtual {v2}, Lc1;->y()B

    move-result v3

    const/4 v4, 0x4

    if-eq v3, v4, :cond_3

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eq v3, v5, :cond_2

    const/4 v4, 0x2

    if-eq v3, v4, :cond_2

    const/4 v4, 0x3

    if-eq v3, v4, :cond_2

    iget-object v3, p0, Lj12;->g:LQv2;

    if-ne v3, v1, :cond_1

    iget-object v3, v0, LtB0;->a:LEB0;

    iget-boolean v3, v3, LEB0;->e:Z

    if-eqz v3, :cond_1

    return-object p0

    :cond_1
    new-instance v3, Lj12;

    invoke-direct {v3, v0, v1, v2, p1}, Lj12;-><init>(LtB0;LQv2;Lc1;LAQ1;)V

    return-object v3

    :cond_2
    new-instance v3, Lj12;

    invoke-direct {v3, v0, v1, v2, p1}, Lj12;-><init>(LtB0;LQv2;Lc1;LAQ1;)V

    return-object v3

    :cond_3
    const/4 p1, 0x0

    const/4 v0, 0x6

    const-string v1, "Unexpected leading comma"

    const/4 v3, 0x0

    invoke-static {v2, v1, p1, v3, v0}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v3
.end method

.method public final d()LtB0;
    .locals 1

    iget-object v0, p0, Lj12;->f:LtB0;

    return-object v0
.end method

.method public final g()LOB0;
    .locals 3

    new-instance v0, Ldm;

    iget-object v1, p0, Lj12;->f:LtB0;

    iget-object v1, v1, LtB0;->a:LEB0;

    iget-object v2, p0, Lj12;->h:Lc1;

    invoke-direct {v0, v1, v2}, Ldm;-><init>(LEB0;Lc1;)V

    invoke-virtual {v0}, Ldm;->y()LOB0;

    move-result-object v0

    return-object v0
.end method

.method public final j()I
    .locals 6

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->i()J

    move-result-wide v1

    long-to-int v3, v1

    int-to-long v4, v3

    cmp-long v4, v1, v4

    if-nez v4, :cond_0

    return v3

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse int for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x6

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v4, v3}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v4
.end method

.method public final k(LAQ1;)LGM;
    .locals 2

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Ll12;->a(LAQ1;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, LKB0;

    iget-object v0, p0, Lj12;->h:Lc1;

    iget-object v1, p0, Lj12;->f:LtB0;

    invoke-direct {p1, v0, v1}, LKB0;-><init>(Lc1;LtB0;)V

    return-object p1

    :cond_0
    return-object p0
.end method

.method public final m()J
    .locals 2

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->i()J

    move-result-wide v0

    return-wide v0
.end method

.method public final p()S
    .locals 6

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->i()J

    move-result-wide v1

    long-to-int v3, v1

    int-to-short v3, v3

    int-to-long v4, v3

    cmp-long v4, v1, v4

    if-nez v4, :cond_0

    return v3

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse short for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x6

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v4, v3}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v4
.end method

.method public final q()F
    .locals 5

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->l()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-static {v1}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_0

    return v1

    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v0, v1}, Lfk0;->s0(Lc1;Ljava/lang/Number;)V

    throw v2

    :catch_0
    const-string v3, "Failed to parse type \'float\' for input \'"

    const/16 v4, 0x27

    invoke-static {v4, v3, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v0, v1, v3, v2, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final s()D
    .locals 5

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->l()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-static {v3, v4}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    move-result v1

    if-nez v1, :cond_0

    return-wide v3

    :cond_0
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    invoke-static {v0, v1}, Lfk0;->s0(Lc1;Ljava/lang/Number;)V

    throw v2

    :catch_0
    const-string v3, "Failed to parse type \'double\' for input \'"

    const/16 v4, 0x27

    invoke-static {v4, v3, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v0, v1, v3, v2, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final t(LyF0;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, Lj12;->f:LtB0;

    iget-object v1, p0, Lj12;->h:Lc1;

    iget-object v2, v1, Lc1;->c:Ljava/lang/Object;

    check-cast v2, LH9;

    const-string v3, "Expected "

    const-string v4, "deserializer"

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x0

    :try_start_0
    instance-of v5, p1, Lhq1;

    if-eqz v5, :cond_5

    move-object v5, p1

    check-cast v5, Lhq1;

    invoke-virtual {v5}, Lhq1;->getDescriptor()LAQ1;

    move-result-object v5

    invoke-static {v0, v5}, Ls81;->n(LtB0;LAQ1;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lc1;->x(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    if-nez v5, :cond_4

    instance-of v1, p1, Lhq1;

    if-eqz v1, :cond_3

    move-object v1, p1

    check-cast v1, Lhq1;

    invoke-virtual {v1}, Lhq1;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-static {v0, v1}, Ls81;->n(LtB0;LAQ1;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lj12;->g()LOB0;

    move-result-object v1

    move-object v5, p1

    check-cast v5, Lhq1;

    invoke-virtual {v5}, Lhq1;->getDescriptor()LAQ1;

    move-result-object v5

    invoke-interface {v5}, LAQ1;->i()Ljava/lang/String;

    move-result-object v5

    instance-of v7, v1, LfC0;

    const/4 v8, -0x1

    if-eqz v7, :cond_2

    check-cast v1, LfC0;

    invoke-virtual {v1, v0}, LfC0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LOB0;

    if-eqz v0, :cond_1

    invoke-static {v0}, LQB0;->e(LOB0;)LkC0;

    move-result-object v0

    instance-of v3, v0, LbC0;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LkC0;->a()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Lkotlinx/serialization/MissingFieldException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto/16 :goto_2

    :cond_1
    :goto_0
    move-object v0, v6

    :goto_1
    :try_start_1
    check-cast p1, Lhq1;

    invoke-static {p1, p0, v0}, LR81;->y(Lhq1;LkC;Ljava/lang/String;)V

    throw v6
    :try_end_1
    .catch Lkotlinx/serialization/SerializationException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    move-exception p1

    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, LfC0;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1, v8}, Lfk0;->f(Ljava/lang/CharSequence;Ljava/lang/String;I)Lkotlinx/serialization/json/internal/JsonDecodingException;

    move-result-object p1

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-class v0, LfC0;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", but had "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v3, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " as the serialized body of "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " at element: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, LH9;->n()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1, v8}, Lfk0;->f(Ljava/lang/CharSequence;Ljava/lang/String;I)Lkotlinx/serialization/json/internal/JsonDecodingException;

    move-result-object p1

    throw p1

    :cond_3
    invoke-interface {p1, p0}, LyF0;->deserialize(LGM;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catch Lkotlinx/serialization/MissingFieldException; {:try_start_2 .. :try_end_2} :catch_0

    return-object p1

    :cond_4
    :try_start_3
    check-cast p1, Lhq1;

    invoke-static {p1, p0, v5}, LR81;->y(Lhq1;LkC;Ljava/lang/String;)V

    throw v6
    :try_end_3
    .catch Lkotlinx/serialization/SerializationException; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    move-exception p1

    :try_start_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const/16 v3, 0xa

    invoke-static {v0, v3}, Lx12;->f1(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    const-string v5, "."

    invoke-static {v0, v5}, Lx12;->S0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v5, ""

    invoke-static {v3, p1, v5}, Lx12;->b1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v3, 0x2

    invoke-static {v1, v0, v4, p1, v3}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v6

    :cond_5
    invoke-interface {p1, p0}, LyF0;->deserialize(LGM;)Ljava/lang/Object;

    move-result-object p1
    :try_end_4
    .catch Lkotlinx/serialization/MissingFieldException; {:try_start_4 .. :try_end_4} :catch_0

    return-object p1

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v1, "at path"

    invoke-static {v0, v1, v4}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    throw p1

    :cond_6
    new-instance v0, Lkotlinx/serialization/MissingFieldException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " at path: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, LH9;->n()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p1, Lkotlinx/serialization/MissingFieldException;->a:Ljava/util/List;

    invoke-direct {v0, v2, v1, p1}, Lkotlinx/serialization/MissingFieldException;-><init>(Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/MissingFieldException;)V

    throw v0
.end method

.method public final u()Z
    .locals 11

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->D()I

    move-result v1

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v2

    const-string v3, "EOF"

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-eq v1, v2, :cond_7

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    const/16 v7, 0x22

    const/4 v8, 0x1

    if-ne v2, v7, :cond_0

    add-int/lit8 v1, v1, 0x1

    move v2, v8

    goto :goto_0

    :cond_0
    move v2, v6

    :goto_0
    invoke-virtual {v0, v1}, Lc1;->A(I)I

    move-result v1

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v9

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v9

    if-ge v1, v9, :cond_6

    const/4 v9, -0x1

    if-eq v1, v9, :cond_6

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v9

    add-int/lit8 v10, v1, 0x1

    invoke-interface {v9, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    or-int/lit8 v1, v1, 0x20

    const/16 v9, 0x66

    if-eq v1, v9, :cond_2

    const/16 v9, 0x74

    if-ne v1, v9, :cond_1

    const-string v1, "rue"

    invoke-virtual {v0, v10, v1}, Lc1;->d(ILjava/lang/String;)V

    move v1, v8

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Expected valid boolean literal prefix, but had \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lc1;->l()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x27

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v6, v5, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5

    :cond_2
    const-string v1, "alse"

    invoke-virtual {v0, v10, v1}, Lc1;->d(ILjava/lang/String;)V

    move v1, v6

    :goto_1
    if-eqz v2, :cond_5

    iget v2, v0, Lc1;->b:I

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v9

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v9

    if-eq v2, v9, :cond_4

    invoke-virtual {v0}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v2

    iget v3, v0, Lc1;->b:I

    invoke-interface {v2, v3}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    if-ne v2, v7, :cond_3

    iget v2, v0, Lc1;->b:I

    add-int/2addr v2, v8

    iput v2, v0, Lc1;->b:I

    return v1

    :cond_3
    const-string v1, "Expected closing quotation mark"

    invoke-static {v0, v1, v6, v5, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5

    :cond_4
    invoke-static {v0, v3, v6, v5, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5

    :cond_5
    return v1

    :cond_6
    invoke-static {v0, v3, v6, v5, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5

    :cond_7
    invoke-static {v0, v3, v6, v5, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5
.end method

.method public final v()C
    .locals 5

    iget-object v0, p0, Lj12;->h:Lc1;

    invoke-virtual {v0}, Lc1;->l()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-ne v2, v3, :cond_0

    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v0

    return v0

    :cond_0
    const-string v2, "Expected single char, but got \'"

    const/16 v3, 0x27

    invoke-static {v3, v2, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x6

    const/4 v3, 0x0

    invoke-static {v0, v1, v4, v3, v2}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v3
.end method

.method public final x(LAQ1;)I
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lj12;->h:Lc1;

    iget-object v3, v2, Lc1;->c:Ljava/lang/Object;

    check-cast v3, LH9;

    const-string v4, "descriptor"

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v0, Lj12;->g:LQv2;

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    const-string v6, "object"

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/16 v9, 0x3a

    const/4 v10, 0x0

    const/4 v11, 0x1

    const/4 v12, -0x1

    if-eqz v5, :cond_e

    const/4 v1, 0x2

    if-eq v5, v1, :cond_4

    invoke-virtual {v2}, Lc1;->F()Z

    move-result v1

    invoke-virtual {v2}, Lc1;->c()Z

    move-result v5

    if-eqz v5, :cond_2

    iget v5, v0, Lj12;->j:I

    if-eq v5, v12, :cond_1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "Expected end of the array or comma"

    invoke-static {v2, v1, v10, v8, v7}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v8

    :cond_1
    :goto_0
    add-int/lit8 v12, v5, 0x1

    iput v12, v0, Lj12;->j:I

    goto/16 :goto_c

    :cond_2
    if-nez v1, :cond_3

    goto/16 :goto_c

    :cond_3
    const-string v1, "array"

    invoke-static {v2, v1}, Lfk0;->S(Lc1;Ljava/lang/String;)V

    throw v8

    :cond_4
    iget v1, v0, Lj12;->j:I

    rem-int/lit8 v5, v1, 0x2

    if-eqz v5, :cond_5

    move v5, v11

    goto :goto_1

    :cond_5
    move v5, v10

    :goto_1
    if-eqz v5, :cond_6

    if-eq v1, v12, :cond_7

    invoke-virtual {v2}, Lc1;->F()Z

    move-result v10

    goto :goto_2

    :cond_6
    invoke-virtual {v2, v9}, Lc1;->h(C)V

    :cond_7
    :goto_2
    invoke-virtual {v2}, Lc1;->c()Z

    move-result v1

    if-eqz v1, :cond_c

    if-eqz v5, :cond_b

    iget v1, v0, Lj12;->j:I

    const/4 v5, 0x4

    if-ne v1, v12, :cond_9

    iget v1, v2, Lc1;->b:I

    if-nez v10, :cond_8

    goto :goto_3

    :cond_8
    const-string v3, "Unexpected leading comma"

    invoke-static {v2, v3, v1, v8, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v8

    :cond_9
    iget v1, v2, Lc1;->b:I

    if-eqz v10, :cond_a

    goto :goto_3

    :cond_a
    const-string v3, "Expected comma after the key-value pair"

    invoke-static {v2, v3, v1, v8, v5}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v8

    :cond_b
    :goto_3
    iget v1, v0, Lj12;->j:I

    add-int/lit8 v12, v1, 0x1

    iput v12, v0, Lj12;->j:I

    goto/16 :goto_c

    :cond_c
    if-nez v10, :cond_d

    goto/16 :goto_c

    :cond_d
    invoke-static {v2, v6}, Lfk0;->S(Lc1;Ljava/lang/String;)V

    throw v8

    :cond_e
    invoke-virtual {v2}, Lc1;->F()Z

    move-result v5

    :goto_4
    invoke-virtual {v2}, Lc1;->c()Z

    move-result v13

    const/16 v14, 0x40

    const-wide/16 v15, 0x1

    iget-object v12, v0, Lj12;->l:LRB0;

    if-eqz v13, :cond_1c

    invoke-virtual {v2}, Lc1;->e()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v9}, Lc1;->h(C)V

    iget-object v13, v0, Lj12;->f:LtB0;

    invoke-static {v1, v13, v5}, LLV1;->A(LAQ1;LtB0;Ljava/lang/String;)I

    move-result v13

    const/4 v9, -0x3

    if-eq v13, v9, :cond_11

    if-eqz v12, :cond_f

    iget-object v1, v12, LRB0;->a:LmZ;

    if-ge v13, v14, :cond_10

    iget-wide v5, v1, LmZ;->c:J

    shl-long v7, v15, v13

    or-long/2addr v5, v7

    iput-wide v5, v1, LmZ;->c:J

    :cond_f
    :goto_5
    move v12, v13

    goto/16 :goto_c

    :cond_10
    ushr-int/lit8 v2, v13, 0x6

    sub-int/2addr v2, v11

    and-int/lit8 v5, v13, 0x3f

    iget-object v1, v1, LmZ;->d:[J

    aget-wide v6, v1, v2

    shl-long v8, v15, v5

    or-long v5, v6, v8

    aput-wide v5, v1, v2

    goto :goto_5

    :cond_11
    iget-object v9, v0, Lj12;->k:LEB0;

    iget-boolean v9, v9, LEB0;->b:Z

    if-eqz v9, :cond_1b

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Lc1;->y()B

    move-result v5

    const/16 v12, 0x8

    if-eq v5, v12, :cond_12

    if-eq v5, v7, :cond_12

    invoke-virtual {v2}, Lc1;->l()Ljava/lang/String;

    goto/16 :goto_9

    :cond_12
    :goto_6
    invoke-virtual {v2}, Lc1;->y()B

    move-result v5

    if-ne v5, v11, :cond_13

    invoke-virtual {v2}, Lc1;->e()Ljava/lang/String;

    goto :goto_6

    :cond_13
    if-eq v5, v12, :cond_1a

    if-ne v5, v7, :cond_14

    goto :goto_7

    :cond_14
    const/16 v13, 0x9

    if-ne v5, v13, :cond_16

    invoke-static {v9}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->byteValue()B

    move-result v5

    if-ne v5, v12, :cond_15

    invoke-static {v9}, Lyz;->C0(Ljava/util/ArrayList;)Ljava/lang/Object;

    goto :goto_8

    :cond_15
    iget v1, v2, Lc1;->b:I

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "found ] instead of } at path: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v2, v3, v1}, Lfk0;->f(Ljava/lang/CharSequence;Ljava/lang/String;I)Lkotlinx/serialization/json/internal/JsonDecodingException;

    move-result-object v1

    throw v1

    :cond_16
    const/4 v13, 0x7

    if-ne v5, v13, :cond_18

    invoke-static {v9}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->byteValue()B

    move-result v5

    if-ne v5, v7, :cond_17

    invoke-static {v9}, Lyz;->C0(Ljava/util/ArrayList;)Ljava/lang/Object;

    goto :goto_8

    :cond_17
    iget v1, v2, Lc1;->b:I

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "found } instead of ] at path: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lc1;->u()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v2, v3, v1}, Lfk0;->f(Ljava/lang/CharSequence;Ljava/lang/String;I)Lkotlinx/serialization/json/internal/JsonDecodingException;

    move-result-object v1

    throw v1

    :cond_18
    const/16 v13, 0xa

    if-eq v5, v13, :cond_19

    goto :goto_8

    :cond_19
    const-string v1, "Unexpected end of input due to malformed JSON during ignoring unknown keys"

    invoke-static {v2, v1, v10, v8, v7}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v8

    :cond_1a
    :goto_7
    invoke-static {v5}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v5

    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_8
    invoke-virtual {v2}, Lc1;->f()B

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-nez v5, :cond_12

    :goto_9
    invoke-virtual {v2}, Lc1;->F()Z

    move-result v5

    const/16 v9, 0x3a

    const/4 v12, -0x1

    goto/16 :goto_4

    :cond_1b
    iget v1, v2, Lc1;->b:I

    invoke-virtual {v2, v10, v1}, Lc1;->E(II)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v5, v10, v7}, Lx12;->N0(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    move-result v1

    const-string v3, "Encountered an unknown key \'"

    const/16 v4, 0x27

    invoke-static {v4, v3, v5}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "Use \'ignoreUnknownKeys = true\' in \'Json {}\' builder to ignore unknown keys."

    invoke-virtual {v2, v1, v3, v4}, Lc1;->p(ILjava/lang/String;Ljava/lang/String;)V

    throw v8

    :cond_1c
    if-nez v5, :cond_23

    if-eqz v12, :cond_21

    iget-object v1, v12, LRB0;->a:LmZ;

    iget-object v2, v1, LmZ;->b:LGg;

    iget-object v5, v1, LmZ;->a:LAQ1;

    invoke-interface {v5}, LAQ1;->e()I

    move-result v6

    :cond_1d
    iget-wide v7, v1, LmZ;->c:J

    const-wide/16 v11, -0x1

    cmp-long v9, v7, v11

    if-eqz v9, :cond_1e

    not-long v7, v7

    invoke-static {v7, v8}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v7

    iget-wide v8, v1, LmZ;->c:J

    shl-long v11, v15, v7

    or-long/2addr v8, v11

    iput-wide v8, v1, LmZ;->c:J

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v2, v5, v8}, LGg;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_1d

    move v12, v7

    goto :goto_c

    :cond_1e
    if-le v6, v14, :cond_21

    iget-object v1, v1, LmZ;->d:[J

    array-length v6, v1

    :goto_a
    if-ge v10, v6, :cond_21

    add-int/lit8 v7, v10, 0x1

    mul-int/lit8 v8, v7, 0x40

    aget-wide v13, v1, v10

    :goto_b
    cmp-long v9, v13, v11

    if-eqz v9, :cond_20

    not-long v11, v13

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v9

    shl-long v11, v15, v9

    or-long/2addr v13, v11

    add-int/2addr v9, v8

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v2, v5, v11}, LGg;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    if-eqz v11, :cond_1f

    aput-wide v13, v1, v10

    move v12, v9

    goto :goto_c

    :cond_1f
    const-wide/16 v11, -0x1

    goto :goto_b

    :cond_20
    aput-wide v13, v1, v10

    move v10, v7

    const-wide/16 v11, -0x1

    goto :goto_a

    :cond_21
    const/4 v12, -0x1

    :goto_c
    sget-object v1, LQv2;->e:LQv2;

    if-eq v4, v1, :cond_22

    iget-object v1, v3, LH9;->d:Ljava/lang/Object;

    check-cast v1, [I

    iget v2, v3, LH9;->b:I

    aput v12, v1, v2

    :cond_22
    return v12

    :cond_23
    invoke-static {v2, v6}, Lfk0;->S(Lc1;Ljava/lang/String;)V

    throw v8
.end method

.method public final z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lj12;->h:Lc1;

    iget-object v0, v0, Lc1;->c:Ljava/lang/Object;

    check-cast v0, LH9;

    const-string v1, "descriptor"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "deserializer"

    invoke-static {p3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lj12;->g:LQv2;

    sget-object v2, LQv2;->e:LQv2;

    const/4 v3, 0x1

    if-ne v1, v2, :cond_0

    and-int/lit8 v1, p2, 0x1

    if-nez v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const/4 v2, -0x2

    if-eqz v1, :cond_1

    iget-object v4, v0, LH9;->d:Ljava/lang/Object;

    check-cast v4, [I

    iget v5, v0, LH9;->b:I

    aget v4, v4, v5

    if-ne v4, v2, :cond_1

    iget-object v4, v0, LH9;->c:Ljava/lang/Object;

    check-cast v4, [Ljava/lang/Object;

    sget-object v6, LW81;->f:LW81;

    aput-object v6, v4, v5

    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, LFB1;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz v1, :cond_3

    iget-object p2, v0, LH9;->d:Ljava/lang/Object;

    check-cast p2, [I

    iget p3, v0, LH9;->b:I

    aget p2, p2, p3

    if-eq p2, v2, :cond_2

    add-int/2addr p3, v3

    iput p3, v0, LH9;->b:I

    iget-object p2, v0, LH9;->c:Ljava/lang/Object;

    check-cast p2, [Ljava/lang/Object;

    array-length p4, p2

    if-ne p3, p4, :cond_2

    mul-int/lit8 p3, p3, 0x2

    invoke-static {p2, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    const-string p4, "copyOf(...)"

    invoke-static {p2, p4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, v0, LH9;->c:Ljava/lang/Object;

    iget-object p2, v0, LH9;->d:Ljava/lang/Object;

    check-cast p2, [I

    invoke-static {p2, p3}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object p2

    invoke-static {p2, p4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, v0, LH9;->d:Ljava/lang/Object;

    :cond_2
    iget-object p2, v0, LH9;->c:Ljava/lang/Object;

    check-cast p2, [Ljava/lang/Object;

    iget p3, v0, LH9;->b:I

    aput-object p1, p2, p3

    iget-object p2, v0, LH9;->d:Ljava/lang/Object;

    check-cast p2, [I

    aput v2, p2, p3

    :cond_3
    return-object p1
.end method
