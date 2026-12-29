.class public final LKB0;
.super LFB1;
.source "SourceFile"


# instance fields
.field public final f:Lc1;

.field public final g:Lyj1;


# direct methods
.method public constructor <init>(Lc1;LtB0;)V
    .locals 1

    const-string v0, "json"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x5

    invoke-direct {p0, v0}, LFB1;-><init>(I)V

    iput-object p1, p0, LKB0;->f:Lc1;

    iget-object p1, p2, LtB0;->b:Lyj1;

    iput-object p1, p0, LKB0;->g:Lyj1;

    return-void
.end method


# virtual methods
.method public final E()B
    .locals 5

    iget-object v0, p0, LKB0;->f:Lc1;

    invoke-virtual {v0}, Lc1;->l()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "<this>"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LZI;->S(Ljava/lang/String;)Lfi2;

    move-result-object v3

    if-eqz v3, :cond_1

    iget v3, v3, Lfi2;->a:I

    const/16 v4, 0xff

    invoke-static {v3, v4}, Ljava/lang/Integer;->compareUnsigned(II)I

    move-result v4

    if-lez v4, :cond_0

    goto :goto_0

    :cond_0
    int-to-byte v3, v3

    new-instance v4, Lvh2;

    invoke-direct {v4, v3}, Lvh2;-><init>(B)V

    goto :goto_1

    :cond_1
    :goto_0
    move-object v4, v2

    :goto_1
    if-eqz v4, :cond_2

    iget-byte v0, v4, Lvh2;->a:B

    return v0

    :cond_2
    invoke-static {v1}, LE12;->o0(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const-string v3, "Failed to parse type \'UByte\' for input \'"

    const/16 v4, 0x27

    invoke-static {v4, v3, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v0, v1, v3, v2, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final a()Lyj1;
    .locals 1

    iget-object v0, p0, LKB0;->g:Lyj1;

    return-object v0
.end method

.method public final j()I
    .locals 5

    iget-object v0, p0, LKB0;->f:Lc1;

    invoke-virtual {v0}, Lc1;->l()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "<this>"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LZI;->S(Ljava/lang/String;)Lfi2;

    move-result-object v3

    if-eqz v3, :cond_0

    iget v0, v3, Lfi2;->a:I

    return v0

    :cond_0
    invoke-static {v1}, LE12;->o0(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const-string v3, "Failed to parse type \'UInt\' for input \'"

    const/16 v4, 0x27

    invoke-static {v4, v3, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v0, v1, v3, v2, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final m()J
    .locals 5

    iget-object v0, p0, LKB0;->f:Lc1;

    invoke-virtual {v0}, Lc1;->l()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "<this>"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LZI;->T(Ljava/lang/String;)Lki2;

    move-result-object v3

    if-eqz v3, :cond_0

    iget-wide v0, v3, Lki2;->a:J

    return-wide v0

    :cond_0
    invoke-static {v1}, LE12;->o0(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const-string v3, "Failed to parse type \'ULong\' for input \'"

    const/16 v4, 0x27

    invoke-static {v4, v3, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v0, v1, v3, v2, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final p()S
    .locals 5

    iget-object v0, p0, LKB0;->f:Lc1;

    invoke-virtual {v0}, Lc1;->l()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "<this>"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LZI;->S(Ljava/lang/String;)Lfi2;

    move-result-object v3

    if-eqz v3, :cond_1

    iget v3, v3, Lfi2;->a:I

    const v4, 0xffff

    invoke-static {v3, v4}, Ljava/lang/Integer;->compareUnsigned(II)I

    move-result v4

    if-lez v4, :cond_0

    goto :goto_0

    :cond_0
    int-to-short v3, v3

    new-instance v4, Lqi2;

    invoke-direct {v4, v3}, Lqi2;-><init>(S)V

    goto :goto_1

    :cond_1
    :goto_0
    move-object v4, v2

    :goto_1
    if-eqz v4, :cond_2

    iget-short v0, v4, Lqi2;->a:S

    return v0

    :cond_2
    invoke-static {v1}, LE12;->o0(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const-string v3, "Failed to parse type \'UShort\' for input \'"

    const/16 v4, 0x27

    invoke-static {v4, v3, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v0, v1, v3, v2, v4}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final x(LAQ1;)I
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "unsupported"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
