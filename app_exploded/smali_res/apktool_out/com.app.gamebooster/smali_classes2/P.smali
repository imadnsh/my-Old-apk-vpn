.class public abstract LP;
.super Ll2;
.source "SourceFile"


# direct methods
.method public constructor <init>(LV02;)V
    .locals 0

    if-eqz p1, :cond_0

    invoke-direct {p0, p1}, Ll2;-><init>(LV02;)V

    return-void

    :cond_0
    const/4 p1, 0x0

    invoke-static {p1}, LP;->l(I)V

    const/4 p1, 0x0

    throw p1
.end method

.method public static synthetic l(I)V
    .locals 9

    const/4 v0, 0x4

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-eq p0, v2, :cond_0

    if-eq p0, v1, :cond_0

    if-eq p0, v0, :cond_0

    const-string v3, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    goto :goto_0

    :cond_0
    const-string v3, "@NotNull method %s.%s must not return null"

    :goto_0
    const/4 v4, 0x2

    if-eq p0, v2, :cond_1

    if-eq p0, v1, :cond_1

    if-eq p0, v0, :cond_1

    move v5, v1

    goto :goto_1

    :cond_1
    move v5, v4

    :goto_1
    new-array v5, v5, [Ljava/lang/Object;

    const-string v6, "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor"

    const/4 v7, 0x0

    if-eq p0, v2, :cond_3

    if-eq p0, v4, :cond_2

    if-eq p0, v1, :cond_3

    if-eq p0, v0, :cond_3

    const-string v8, "storageManager"

    aput-object v8, v5, v7

    goto :goto_2

    :cond_2
    const-string v8, "classifier"

    aput-object v8, v5, v7

    goto :goto_2

    :cond_3
    aput-object v6, v5, v7

    :goto_2
    if-eq p0, v2, :cond_5

    if-eq p0, v1, :cond_4

    if-eq p0, v0, :cond_4

    aput-object v6, v5, v2

    goto :goto_3

    :cond_4
    const-string v6, "getAdditionalNeighboursInSupertypeGraph"

    aput-object v6, v5, v2

    goto :goto_3

    :cond_5
    const-string v6, "getBuiltIns"

    aput-object v6, v5, v2

    :goto_3
    if-eq p0, v2, :cond_7

    if-eq p0, v4, :cond_6

    if-eq p0, v1, :cond_7

    if-eq p0, v0, :cond_7

    const-string v6, "<init>"

    aput-object v6, v5, v4

    goto :goto_4

    :cond_6
    const-string v6, "isSameClassifier"

    aput-object v6, v5, v4

    :cond_7
    :goto_4
    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    if-eq p0, v2, :cond_8

    if-eq p0, v1, :cond_8

    if-eq p0, v0, :cond_8

    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_5
    throw p0
.end method


# virtual methods
.method public bridge synthetic c()Lzx;
    .locals 1

    invoke-virtual {p0}, LP;->m()Ldx;

    move-result-object v0

    return-object v0
.end method

.method public final e()LhI0;
    .locals 1

    invoke-virtual {p0}, LP;->m()Ldx;

    move-result-object v0

    invoke-static {v0}, LIR;->e(LlM;)LhI0;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/4 v0, 0x1

    invoke-static {v0}, LP;->l(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final g()LtI0;
    .locals 3

    invoke-virtual {p0}, LP;->m()Ldx;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    sget-object v2, LhI0;->e:Lo41;

    sget-object v2, LFZ1;->a:LSc0;

    invoke-static {v0, v2}, LhI0;->b(Ldx;LSc0;)Z

    move-result v2

    if-nez v2, :cond_1

    sget-object v2, LFZ1;->b:LSc0;

    invoke-static {v0, v2}, LhI0;->b(Ldx;LSc0;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LP;->e()LhI0;

    move-result-object v0

    invoke-virtual {v0}, LhI0;->e()LKU1;

    move-result-object v0

    return-object v0

    :cond_1
    :goto_0
    return-object v1

    :cond_2
    const/16 v0, 0x6b

    invoke-static {v0}, LhI0;->a(I)V

    throw v1
.end method

.method public final j(Lzx;)Z
    .locals 5

    instance-of v0, p1, Ldx;

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    invoke-virtual {p0}, LP;->m()Ldx;

    move-result-object v0

    const-string v2, "first"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0}, LlM;->getName()Lo41;

    move-result-object v2

    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object v3

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_1

    :cond_0
    :goto_0
    move p1, v1

    goto :goto_2

    :cond_1
    invoke-interface {v0}, LlM;->f()LlM;

    move-result-object v0

    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object p1

    :goto_1
    if-eqz v0, :cond_4

    if-eqz p1, :cond_4

    instance-of v2, v0, Ls11;

    if-eqz v2, :cond_2

    instance-of p1, p1, Ls11;

    goto :goto_2

    :cond_2
    instance-of v2, p1, Ls11;

    if-eqz v2, :cond_3

    goto :goto_0

    :cond_3
    instance-of v2, v0, LUj1;

    if-eqz v2, :cond_5

    instance-of v2, p1, LUj1;

    if-eqz v2, :cond_0

    check-cast v0, LUj1;

    check-cast v0, LVj1;

    iget-object v0, v0, LVj1;->f:LRc0;

    check-cast p1, LUj1;

    check-cast p1, LVj1;

    iget-object p1, p1, LVj1;->f:LRc0;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    :cond_4
    move p1, v3

    goto :goto_2

    :cond_5
    instance-of v2, p1, LUj1;

    if-eqz v2, :cond_6

    goto :goto_0

    :cond_6
    invoke-interface {v0}, LlM;->getName()Lo41;

    move-result-object v2

    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object v4

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_0

    :cond_7
    invoke-interface {v0}, LlM;->f()LlM;

    move-result-object v0

    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object p1

    goto :goto_1

    :goto_2
    if-eqz p1, :cond_8

    return v3

    :cond_8
    return v1
.end method

.method public abstract m()Ldx;
.end method
