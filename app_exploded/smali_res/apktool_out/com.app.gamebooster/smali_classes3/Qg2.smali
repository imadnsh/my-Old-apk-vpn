.class public final LQg2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:LQg2;


# instance fields
.field public final a:LOg2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LQg2;

    sget-object v1, LOg2;->a:LNg2;

    invoke-direct {v0, v1}, LQg2;-><init>(LOg2;)V

    sput-object v0, LQg2;->b:LQg2;

    return-void
.end method

.method public constructor <init>(LOg2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQg2;->a:LOg2;

    return-void
.end method

.method public static synthetic a(I)V
    .locals 13

    const/16 v0, 0x25

    const/16 v1, 0x22

    const/16 v2, 0x8

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eq p0, v4, :cond_0

    if-eq p0, v3, :cond_0

    if-eq p0, v2, :cond_0

    if-eq p0, v1, :cond_0

    if-eq p0, v0, :cond_0

    packed-switch p0, :pswitch_data_0

    packed-switch p0, :pswitch_data_1

    packed-switch p0, :pswitch_data_2

    packed-switch p0, :pswitch_data_3

    const-string v5, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    goto :goto_0

    :cond_0
    :pswitch_0
    const-string v5, "@NotNull method %s.%s must not return null"

    :goto_0
    if-eq p0, v4, :cond_1

    if-eq p0, v3, :cond_1

    if-eq p0, v2, :cond_1

    if-eq p0, v1, :cond_1

    if-eq p0, v0, :cond_1

    packed-switch p0, :pswitch_data_4

    packed-switch p0, :pswitch_data_5

    packed-switch p0, :pswitch_data_6

    packed-switch p0, :pswitch_data_7

    const/4 v6, 0x3

    goto :goto_1

    :cond_1
    :pswitch_1
    move v6, v3

    :goto_1
    new-array v6, v6, [Ljava/lang/Object;

    const-string v7, "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor"

    const/4 v8, 0x0

    packed-switch p0, :pswitch_data_8

    :pswitch_2
    const-string v9, "substitution"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_3
    const-string v9, "projectionKind"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_4
    const-string v9, "typeParameterVariance"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_5
    const-string v9, "annotations"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_6
    const-string v9, "substituted"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_7
    const-string v9, "originalType"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_8
    const-string v9, "originalProjection"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_9
    const-string v9, "typeProjection"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_a
    const-string v9, "howThisTypeIsUsed"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_b
    const-string v9, "type"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_c
    const-string v9, "context"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_d
    const-string v9, "substitutionContext"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_e
    const-string v9, "second"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_f
    const-string v9, "first"

    aput-object v9, v6, v8

    goto :goto_2

    :pswitch_10
    aput-object v7, v6, v8

    :goto_2
    const-string v8, "safeSubstitute"

    const-string v9, "unsafeSubstitute"

    const-string v10, "projectedTypeForConflictedTypeWithUnsafeVariance"

    const-string v11, "filterOutUnsafeVariance"

    const-string v12, "combine"

    if-eq p0, v4, :cond_6

    if-eq p0, v3, :cond_5

    if-eq p0, v2, :cond_4

    if-eq p0, v1, :cond_3

    if-eq p0, v0, :cond_2

    packed-switch p0, :pswitch_data_9

    packed-switch p0, :pswitch_data_a

    packed-switch p0, :pswitch_data_b

    packed-switch p0, :pswitch_data_c

    aput-object v7, v6, v4

    goto :goto_3

    :pswitch_11
    aput-object v10, v6, v4

    goto :goto_3

    :pswitch_12
    aput-object v9, v6, v4

    goto :goto_3

    :pswitch_13
    aput-object v8, v6, v4

    goto :goto_3

    :cond_2
    :pswitch_14
    aput-object v12, v6, v4

    goto :goto_3

    :cond_3
    aput-object v11, v6, v4

    goto :goto_3

    :cond_4
    const-string v7, "getSubstitution"

    aput-object v7, v6, v4

    goto :goto_3

    :cond_5
    const-string v7, "replaceWithContravariantApproximatingSubstitution"

    aput-object v7, v6, v4

    goto :goto_3

    :cond_6
    const-string v7, "replaceWithNonApproximatingSubstitution"

    aput-object v7, v6, v4

    :goto_3
    packed-switch p0, :pswitch_data_d

    :pswitch_15
    const-string v7, "create"

    aput-object v7, v6, v3

    goto :goto_4

    :pswitch_16
    aput-object v12, v6, v3

    goto :goto_4

    :pswitch_17
    aput-object v11, v6, v3

    goto :goto_4

    :pswitch_18
    aput-object v10, v6, v3

    goto :goto_4

    :pswitch_19
    aput-object v9, v6, v3

    goto :goto_4

    :pswitch_1a
    const-string v7, "substituteWithoutApproximation"

    aput-object v7, v6, v3

    goto :goto_4

    :pswitch_1b
    const-string v7, "substitute"

    aput-object v7, v6, v3

    goto :goto_4

    :pswitch_1c
    aput-object v8, v6, v3

    goto :goto_4

    :pswitch_1d
    const-string v7, "<init>"

    aput-object v7, v6, v3

    goto :goto_4

    :pswitch_1e
    const-string v7, "createChainedSubstitutor"

    aput-object v7, v6, v3

    :goto_4
    :pswitch_1f
    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    if-eq p0, v4, :cond_7

    if-eq p0, v3, :cond_7

    if-eq p0, v2, :cond_7

    if-eq p0, v1, :cond_7

    if-eq p0, v0, :cond_7

    packed-switch p0, :pswitch_data_e

    packed-switch p0, :pswitch_data_f

    packed-switch p0, :pswitch_data_10

    packed-switch p0, :pswitch_data_11

    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :cond_7
    :pswitch_20
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_5
    throw p0

    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x13
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1d
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x28
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0xb
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x13
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_6
    .packed-switch 0x1d
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_7
    .packed-switch 0x28
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_8
    .packed-switch 0x1
        :pswitch_10
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_2
        :pswitch_10
        :pswitch_b
        :pswitch_a
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_7
        :pswitch_6
        :pswitch_8
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_10
        :pswitch_5
        :pswitch_10
        :pswitch_4
        :pswitch_9
        :pswitch_10
        :pswitch_4
        :pswitch_3
        :pswitch_10
        :pswitch_10
        :pswitch_10
    .end packed-switch

    :pswitch_data_9
    .packed-switch 0xb
        :pswitch_13
        :pswitch_13
        :pswitch_13
    .end packed-switch

    :pswitch_data_a
    .packed-switch 0x13
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
    .end packed-switch

    :pswitch_data_b
    .packed-switch 0x1d
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_11
    .end packed-switch

    :pswitch_data_c
    .packed-switch 0x28
        :pswitch_14
        :pswitch_14
        :pswitch_14
    .end packed-switch

    :pswitch_data_d
    .packed-switch 0x1
        :pswitch_1f
        :pswitch_1f
        :pswitch_1e
        :pswitch_1e
        :pswitch_15
        :pswitch_15
        :pswitch_1d
        :pswitch_1f
        :pswitch_1c
        :pswitch_1c
        :pswitch_1f
        :pswitch_1f
        :pswitch_1f
        :pswitch_1b
        :pswitch_1b
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_1f
        :pswitch_1f
        :pswitch_1f
        :pswitch_1f
        :pswitch_1f
        :pswitch_1f
        :pswitch_1f
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_1f
        :pswitch_1f
        :pswitch_1f
        :pswitch_1f
        :pswitch_17
        :pswitch_1f
        :pswitch_16
        :pswitch_16
        :pswitch_1f
        :pswitch_16
        :pswitch_16
        :pswitch_1f
        :pswitch_1f
        :pswitch_1f
    .end packed-switch

    :pswitch_data_e
    .packed-switch 0xb
        :pswitch_20
        :pswitch_20
        :pswitch_20
    .end packed-switch

    :pswitch_data_f
    .packed-switch 0x13
        :pswitch_20
        :pswitch_20
        :pswitch_20
        :pswitch_20
        :pswitch_20
        :pswitch_20
        :pswitch_20
    .end packed-switch

    :pswitch_data_10
    .packed-switch 0x1d
        :pswitch_20
        :pswitch_20
        :pswitch_20
        :pswitch_20
    .end packed-switch

    :pswitch_data_11
    .packed-switch 0x28
        :pswitch_20
        :pswitch_20
        :pswitch_20
    .end packed-switch
.end method

.method public static b(LRl2;LRl2;)LRl2;
    .locals 3

    const/4 v0, 0x0

    if-eqz p0, :cond_7

    if-eqz p1, :cond_6

    sget-object v1, LRl2;->c:LRl2;

    if-ne p0, v1, :cond_1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    const/16 p0, 0x28

    invoke-static {p0}, LQg2;->a(I)V

    throw v0

    :cond_1
    if-ne p1, v1, :cond_3

    if-eqz p0, :cond_2

    return-object p0

    :cond_2
    const/16 p0, 0x29

    invoke-static {p0}, LQg2;->a(I)V

    throw v0

    :cond_3
    if-ne p0, p1, :cond_5

    if-eqz p1, :cond_4

    return-object p1

    :cond_4
    const/16 p0, 0x2a

    invoke-static {p0}, LQg2;->a(I)V

    throw v0

    :cond_5
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Variance conflict: type parameter variance \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, "\' and projection kind \'"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, "\' cannot be combined"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_6
    const/16 p0, 0x27

    invoke-static {p0}, LQg2;->a(I)V

    throw v0

    :cond_7
    const/16 p0, 0x26

    invoke-static {p0}, LQg2;->a(I)V

    throw v0
.end method

.method public static c(LRl2;LRl2;)I
    .locals 2

    sget-object v0, LRl2;->d:LRl2;

    if-ne p0, v0, :cond_0

    sget-object v1, LRl2;->e:LRl2;

    if-ne p1, v1, :cond_0

    const/4 p0, 0x3

    return p0

    :cond_0
    sget-object v1, LRl2;->e:LRl2;

    if-ne p0, v1, :cond_1

    if-ne p1, v0, :cond_1

    const/4 p0, 0x2

    return p0

    :cond_1
    const/4 p0, 0x1

    return p0
.end method

.method public static d(LtI0;)LQg2;
    .locals 2

    if-eqz p0, :cond_0

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object p0

    sget-object v1, Lkg2;->b:Lyj1;

    invoke-virtual {v1, v0, p0}, Lyj1;->f(Lig2;Ljava/util/List;)LOg2;

    move-result-object p0

    new-instance v0, LQg2;

    invoke-direct {v0, p0}, LQg2;-><init>(LOg2;)V

    return-object v0

    :cond_0
    const/4 p0, 0x6

    invoke-static {p0}, LQg2;->a(I)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static e(LOg2;LOg2;)LQg2;
    .locals 1

    const/4 v0, 0x0

    if-eqz p0, :cond_3

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LOg2;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    move-object p0, p1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LOg2;->e()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, LgU;

    invoke-direct {v0, p0, p1}, LgU;-><init>(LOg2;LOg2;)V

    move-object p0, v0

    :goto_0
    new-instance p1, LQg2;

    invoke-direct {p1, p0}, LQg2;-><init>(LOg2;)V

    return-object p1

    :cond_2
    const/4 p0, 0x4

    invoke-static {p0}, LQg2;->a(I)V

    throw v0

    :cond_3
    const/4 p0, 0x3

    invoke-static {p0}, LQg2;->a(I)V

    throw v0
.end method

.method public static h(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    invoke-static {p0}, LeM;->Y(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[Exception while computing toString(): "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, "]"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    check-cast p0, Ljava/lang/RuntimeException;

    throw p0
.end method


# virtual methods
.method public final f()LOg2;
    .locals 1

    iget-object v0, p0, LQg2;->a:LOg2;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x8

    invoke-static {v0}, LQg2;->a(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final g(LtI0;LRl2;)LtI0;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    iget-object v1, p0, LQg2;->a:LOg2;

    invoke-virtual {v1}, LOg2;->e()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p1

    :cond_0
    :try_start_0
    new-instance v1, LIZ1;

    invoke-direct {v1, p1, p2}, LIZ1;-><init>(LtI0;LRl2;)V

    const/4 p1, 0x0

    invoke-virtual {p0, v1, v0, p1}, LQg2;->j(LIg2;LEg2;I)LIg2;

    move-result-object p1

    invoke-virtual {p1}, LIg2;->b()LtI0;

    move-result-object p1
    :try_end_0
    .catch LPg2; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_1

    return-object p1

    :cond_1
    const/16 p1, 0xc

    invoke-static {p1}, LQg2;->a(I)V

    throw v0

    :catch_0
    move-exception p1

    sget-object p2, LW10;->k:LW10;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    return-object p1

    :cond_2
    const/16 p1, 0x9

    invoke-static {p1}, LQg2;->a(I)V

    throw v0
.end method

.method public final i(LtI0;LRl2;)LtI0;
    .locals 5

    const/4 v0, 0x0

    if-eqz p1, :cond_a

    if-eqz p2, :cond_9

    new-instance v1, LIZ1;

    invoke-virtual {p0}, LQg2;->f()LOg2;

    move-result-object v2

    invoke-virtual {v2, p1, p2}, LOg2;->f(LtI0;LRl2;)LtI0;

    move-result-object p1

    invoke-direct {v1, p1, p2}, LIZ1;-><init>(LtI0;LRl2;)V

    iget-object p1, p0, LQg2;->a:LOg2;

    invoke-virtual {p1}, LOg2;->e()Z

    move-result p2

    const/4 v2, 0x0

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-virtual {p0, v1, v0, v2}, LQg2;->j(LIg2;LEg2;I)LIg2;

    move-result-object v1
    :try_end_0
    .catch LPg2; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v1, v0

    :goto_0
    invoke-virtual {p1}, LOg2;->a()Z

    move-result p2

    if-nez p2, :cond_1

    invoke-virtual {p1}, LOg2;->b()Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LOg2;->b()Z

    move-result p1

    if-nez v1, :cond_2

    :catch_1
    move-object v1, v0

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, LIg2;->c()Z

    move-result p2

    if-eqz p2, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v1}, LIg2;->b()LtI0;

    move-result-object p2

    const-string v3, "getType(...)"

    invoke-static {p2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LHd;->j:LHd;

    invoke-static {p2, v3, v0}, LUg2;->c(LtI0;Lkotlin/jvm/functions/Function1;LyW1;)Z

    move-result v3

    if-nez v3, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v1}, LIg2;->a()LRl2;

    move-result-object v3

    const-string v4, "getProjectionKind(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, LRl2;->e:LRl2;

    if-ne v3, v4, :cond_5

    invoke-static {p2}, LC90;->j(LtI0;)LCh;

    move-result-object p1

    new-instance v1, LIZ1;

    iget-object p1, p1, LCh;->b:Ljava/lang/Object;

    check-cast p1, LtI0;

    invoke-direct {v1, p1, v3}, LIZ1;-><init>(LtI0;LRl2;)V

    goto :goto_1

    :cond_5
    if-eqz p1, :cond_6

    invoke-static {p2}, LC90;->j(LtI0;)LCh;

    move-result-object p1

    iget-object p1, p1, LCh;->a:Ljava/lang/Object;

    check-cast p1, LtI0;

    new-instance v1, LIZ1;

    invoke-direct {v1, p1, v3}, LIZ1;-><init>(LtI0;LRl2;)V

    goto :goto_1

    :cond_6
    new-instance p1, LBu;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    new-instance p2, LQg2;

    invoke-direct {p2, p1}, LQg2;-><init>(LOg2;)V

    invoke-virtual {p1}, LOg2;->e()Z

    move-result p1

    if-eqz p1, :cond_7

    goto :goto_1

    :cond_7
    :try_start_1
    invoke-virtual {p2, v1, v0, v2}, LQg2;->j(LIg2;LEg2;I)LIg2;

    move-result-object v1
    :try_end_1
    .catch LPg2; {:try_start_1 .. :try_end_1} :catch_1

    :goto_1
    if-nez v1, :cond_8

    return-object v0

    :cond_8
    invoke-virtual {v1}, LIg2;->b()LtI0;

    move-result-object p1

    return-object p1

    :cond_9
    const/16 p1, 0xf

    invoke-static {p1}, LQg2;->a(I)V

    throw v0

    :cond_a
    const/16 p1, 0xe

    invoke-static {p1}, LQg2;->a(I)V

    throw v0
.end method

.method public final j(LIg2;LEg2;I)LIg2;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move/from16 v2, p3

    const/4 v3, 0x0

    if-eqz p1, :cond_2b

    const/16 v4, 0x64

    iget-object v5, v0, LQg2;->a:LOg2;

    if-gt v2, v4, :cond_2a

    invoke-virtual/range {p1 .. p1}, LIg2;->c()Z

    move-result v4

    if-eqz v4, :cond_0

    goto/16 :goto_10

    :cond_0
    invoke-virtual/range {p1 .. p1}, LIg2;->b()LtI0;

    move-result-object v4

    instance-of v6, v4, LXg2;

    const/4 v7, 0x1

    if-eqz v6, :cond_2

    check-cast v4, LXg2;

    invoke-interface {v4}, LXg2;->Y()Llk2;

    move-result-object v3

    invoke-interface {v4}, LXg2;->G()LtI0;

    move-result-object v4

    new-instance v5, LIZ1;

    invoke-virtual/range {p1 .. p1}, LIg2;->a()LRl2;

    move-result-object v6

    invoke-direct {v5, v3, v6}, LIZ1;-><init>(LtI0;LRl2;)V

    add-int/2addr v2, v7

    invoke-virtual {v0, v5, v1, v2}, LQg2;->j(LIg2;LEg2;I)LIg2;

    move-result-object v1

    invoke-virtual {v1}, LIg2;->c()Z

    move-result v2

    if-eqz v2, :cond_1

    return-object v1

    :cond_1
    invoke-virtual/range {p1 .. p1}, LIg2;->a()LRl2;

    move-result-object v2

    invoke-virtual {v0, v4, v2}, LQg2;->i(LtI0;LRl2;)LtI0;

    move-result-object v2

    invoke-virtual {v1}, LIg2;->b()LtI0;

    move-result-object v3

    invoke-virtual {v3}, LtI0;->v0()Llk2;

    move-result-object v3

    invoke-static {v3, v2}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object v2

    new-instance v3, LIZ1;

    invoke-virtual {v1}, LIg2;->a()LRl2;

    move-result-object v1

    invoke-direct {v3, v2, v1}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v3

    :cond_2
    const-string v6, "<this>"

    invoke-static {v4, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, LtI0;->v0()Llk2;

    invoke-virtual {v4}, LtI0;->v0()Llk2;

    move-result-object v6

    instance-of v6, v6, Lny1;

    if-eqz v6, :cond_3

    goto/16 :goto_10

    :cond_3
    invoke-virtual {v5, v4}, LOg2;->d(LtI0;)LIg2;

    move-result-object v6

    if-eqz v6, :cond_8

    invoke-virtual {v4}, LtI0;->getAnnotations()LUd;

    move-result-object v8

    sget-object v9, LFZ1;->y:LRc0;

    invoke-interface {v8, v9}, LUd;->M(LRc0;)Z

    move-result v8

    if-nez v8, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {v6}, LIg2;->b()LtI0;

    move-result-object v8

    invoke-virtual {v8}, LtI0;->r0()Lig2;

    move-result-object v8

    instance-of v9, v8, LC81;

    if-nez v9, :cond_5

    goto :goto_0

    :cond_5
    check-cast v8, LC81;

    iget-object v8, v8, LC81;->a:LIg2;

    invoke-virtual {v8}, LIg2;->a()LRl2;

    move-result-object v9

    invoke-virtual/range {p1 .. p1}, LIg2;->a()LRl2;

    move-result-object v10

    invoke-static {v10, v9}, LQg2;->c(LRl2;LRl2;)I

    move-result v10

    const/4 v11, 0x3

    if-ne v10, v11, :cond_6

    new-instance v6, LIZ1;

    invoke-virtual {v8}, LIg2;->b()LtI0;

    move-result-object v8

    invoke-direct {v6, v8}, LIZ1;-><init>(LtI0;)V

    goto :goto_0

    :cond_6
    if-nez v1, :cond_7

    goto :goto_0

    :cond_7
    invoke-interface {v1}, LEg2;->s()LRl2;

    move-result-object v10

    invoke-static {v10, v9}, LQg2;->c(LRl2;LRl2;)I

    move-result v9

    if-ne v9, v11, :cond_9

    new-instance v6, LIZ1;

    invoke-virtual {v8}, LIg2;->b()LtI0;

    move-result-object v8

    invoke-direct {v6, v8}, LIZ1;-><init>(LtI0;)V

    goto :goto_0

    :cond_8
    move-object v6, v3

    :cond_9
    :goto_0
    invoke-virtual/range {p1 .. p1}, LIg2;->a()LRl2;

    move-result-object v8

    const/4 v9, 0x0

    if-nez v6, :cond_d

    invoke-static {v4}, LyB2;->J(LtI0;)Z

    move-result v10

    if-eqz v10, :cond_d

    invoke-virtual {v4}, LtI0;->v0()Llk2;

    move-result-object v10

    instance-of v11, v10, LUI;

    if-eqz v11, :cond_a

    check-cast v10, LUI;

    goto :goto_1

    :cond_a
    move-object v10, v3

    :goto_1
    if-eqz v10, :cond_b

    invoke-interface {v10}, LUI;->R()Z

    move-result v10

    goto :goto_2

    :cond_b
    move v10, v9

    :goto_2
    if-nez v10, :cond_d

    invoke-virtual {v4}, LtI0;->v0()Llk2;

    move-result-object v3

    check-cast v3, LW80;

    iget-object v4, v3, LW80;->c:LKU1;

    iget-object v3, v3, LW80;->b:LKU1;

    new-instance v5, LIZ1;

    invoke-direct {v5, v3, v8}, LIZ1;-><init>(LtI0;LRl2;)V

    add-int/2addr v2, v7

    invoke-virtual {v0, v5, v1, v2}, LQg2;->j(LIg2;LEg2;I)LIg2;

    move-result-object v5

    new-instance v6, LIZ1;

    invoke-direct {v6, v4, v8}, LIZ1;-><init>(LtI0;LRl2;)V

    invoke-virtual {v0, v6, v1, v2}, LQg2;->j(LIg2;LEg2;I)LIg2;

    move-result-object v1

    invoke-virtual {v5}, LIg2;->a()LRl2;

    move-result-object v2

    invoke-virtual {v5}, LIg2;->b()LtI0;

    move-result-object v6

    if-ne v6, v3, :cond_c

    invoke-virtual {v1}, LIg2;->b()LtI0;

    move-result-object v3

    if-ne v3, v4, :cond_c

    goto/16 :goto_10

    :cond_c
    invoke-virtual {v5}, LIg2;->b()LtI0;

    move-result-object v3

    invoke-static {v3}, Lqh2;->k(LtI0;)LKU1;

    move-result-object v3

    invoke-virtual {v1}, LIg2;->b()LtI0;

    move-result-object v1

    invoke-static {v1}, Lqh2;->k(LtI0;)LKU1;

    move-result-object v1

    invoke-static {v3, v1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v1

    new-instance v3, LIZ1;

    invoke-direct {v3, v1, v2}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v3

    :cond_d
    invoke-static {v4}, LhI0;->F(LtI0;)Z

    move-result v1

    if-nez v1, :cond_29

    invoke-static {v4}, Lpe0;->C(LtI0;)Z

    move-result v1

    if-eqz v1, :cond_e

    goto/16 :goto_10

    :cond_e
    const/4 v1, 0x2

    if-eqz v6, :cond_1a

    invoke-virtual {v6}, LIg2;->a()LRl2;

    move-result-object v2

    invoke-static {v8, v2}, LQg2;->c(LRl2;LRl2;)I

    move-result v2

    invoke-virtual {v4}, LtI0;->r0()Lig2;

    move-result-object v10

    instance-of v10, v10, LCu;

    if-nez v10, :cond_11

    invoke-static {v2}, LLz;->A(I)I

    move-result v10

    if-eq v10, v7, :cond_10

    if-eq v10, v1, :cond_f

    goto :goto_3

    :cond_f
    new-instance v1, LPg2;

    const-string v2, "Out-projection in in-position"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_10
    new-instance v1, LIZ1;

    sget-object v2, LRl2;->e:LRl2;

    invoke-virtual {v4}, LtI0;->r0()Lig2;

    move-result-object v3

    invoke-interface {v3}, Lig2;->e()LhI0;

    move-result-object v3

    invoke-virtual {v3}, LhI0;->p()LKU1;

    move-result-object v3

    invoke-direct {v1, v3, v2}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v1

    :cond_11
    :goto_3
    invoke-virtual {v4}, LtI0;->v0()Llk2;

    move-result-object v10

    instance-of v11, v10, LUI;

    if-eqz v11, :cond_12

    check-cast v10, LUI;

    goto :goto_4

    :cond_12
    move-object v10, v3

    :goto_4
    if-eqz v10, :cond_13

    invoke-interface {v10}, LUI;->R()Z

    move-result v11

    if-eqz v11, :cond_13

    goto :goto_5

    :cond_13
    move-object v10, v3

    :goto_5
    invoke-virtual {v6}, LIg2;->c()Z

    move-result v11

    if-eqz v11, :cond_14

    return-object v6

    :cond_14
    if-eqz v10, :cond_15

    invoke-virtual {v6}, LIg2;->b()LtI0;

    move-result-object v11

    invoke-interface {v10, v11}, LUI;->D(LtI0;)Llk2;

    move-result-object v10

    goto :goto_6

    :cond_15
    invoke-virtual {v6}, LIg2;->b()LtI0;

    move-result-object v10

    invoke-virtual {v4}, LtI0;->t0()Z

    move-result v11

    invoke-static {v10, v11}, LUg2;->h(LtI0;Z)LtI0;

    move-result-object v10

    :goto_6
    invoke-virtual {v4}, LtI0;->getAnnotations()LUd;

    move-result-object v11

    invoke-interface {v11}, LUd;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_18

    invoke-virtual {v4}, LtI0;->getAnnotations()LUd;

    move-result-object v4

    invoke-virtual {v5, v4}, LOg2;->c(LUd;)LUd;

    move-result-object v4

    if-eqz v4, :cond_17

    sget-object v3, LFZ1;->y:LRc0;

    invoke-interface {v4, v3}, LUd;->M(LRc0;)Z

    move-result v3

    if-nez v3, :cond_16

    goto :goto_7

    :cond_16
    new-instance v3, LQ70;

    new-instance v5, LMH;

    const/16 v11, 0x19

    invoke-direct {v5, v11}, LMH;-><init>(I)V

    invoke-direct {v3, v4, v5}, LQ70;-><init>(LUd;LMH;)V

    move-object v4, v3

    :goto_7
    new-instance v3, LWd;

    invoke-virtual {v10}, LtI0;->getAnnotations()LUd;

    move-result-object v5

    new-array v1, v1, [LUd;

    aput-object v5, v1, v9

    aput-object v4, v1, v7

    invoke-direct {v3, v1}, LWd;-><init>([LUd;)V

    invoke-static {v10, v3}, LUv2;->d0(LtI0;LUd;)LtI0;

    move-result-object v10

    goto :goto_8

    :cond_17
    const/16 v1, 0x21

    invoke-static {v1}, LQg2;->a(I)V

    throw v3

    :cond_18
    :goto_8
    if-ne v2, v7, :cond_19

    invoke-virtual {v6}, LIg2;->a()LRl2;

    move-result-object v1

    invoke-static {v8, v1}, LQg2;->b(LRl2;LRl2;)LRl2;

    move-result-object v8

    :cond_19
    new-instance v1, LIZ1;

    invoke-direct {v1, v10, v8}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v1

    :cond_1a
    invoke-virtual/range {p1 .. p1}, LIg2;->b()LtI0;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, LIg2;->a()LRl2;

    move-result-object v6

    invoke-virtual {v4}, LtI0;->r0()Lig2;

    move-result-object v8

    invoke-interface {v8}, Lig2;->c()Lzx;

    move-result-object v8

    instance-of v8, v8, LEg2;

    if-eqz v8, :cond_1b

    goto/16 :goto_10

    :cond_1b
    invoke-virtual {v4}, LtI0;->v0()Llk2;

    move-result-object v8

    instance-of v10, v8, Lr;

    if-eqz v10, :cond_1c

    check-cast v8, Lr;

    goto :goto_9

    :cond_1c
    move-object v8, v3

    :goto_9
    if-eqz v8, :cond_1d

    iget-object v8, v8, Lr;->c:LKU1;

    goto :goto_a

    :cond_1d
    move-object v8, v3

    :goto_a
    if-eqz v8, :cond_20

    instance-of v3, v5, LFu0;

    if-eqz v3, :cond_1f

    invoke-virtual {v5}, LOg2;->b()Z

    move-result v3

    if-nez v3, :cond_1e

    goto :goto_b

    :cond_1e
    new-instance v3, LQg2;

    new-instance v10, LFu0;

    move-object v11, v5

    check-cast v11, LFu0;

    iget-object v12, v11, LFu0;->b:[LEg2;

    iget-object v11, v11, LFu0;->c:[LIg2;

    invoke-direct {v10, v12, v11, v9}, LFu0;-><init>([LEg2;[LIg2;Z)V

    invoke-direct {v3, v10}, LQg2;-><init>(LOg2;)V

    goto :goto_c

    :cond_1f
    :goto_b
    move-object v3, v0

    :goto_c
    sget-object v10, LRl2;->c:LRl2;

    invoke-virtual {v3, v8, v10}, LQg2;->i(LtI0;LRl2;)LtI0;

    move-result-object v3

    :cond_20
    invoke-virtual {v4}, LtI0;->r0()Lig2;

    move-result-object v8

    invoke-interface {v8}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v8

    invoke-virtual {v4}, LtI0;->l0()Ljava/util/List;

    move-result-object v10

    new-instance v11, Ljava/util/ArrayList;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v12

    invoke-direct {v11, v12}, Ljava/util/ArrayList;-><init>(I)V

    move v12, v9

    :goto_d
    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v13

    if-ge v9, v13, :cond_26

    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LEg2;

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LIg2;

    add-int/lit8 v15, v2, 0x1

    invoke-virtual {v0, v14, v13, v15}, LQg2;->j(LIg2;LEg2;I)LIg2;

    move-result-object v15

    invoke-interface {v13}, LEg2;->s()LRl2;

    move-result-object v1

    invoke-virtual {v15}, LIg2;->a()LRl2;

    move-result-object v7

    invoke-static {v1, v7}, LQg2;->c(LRl2;LRl2;)I

    move-result v1

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    if-eqz v1, :cond_23

    const/4 v7, 0x1

    if-eq v1, v7, :cond_21

    const/4 v7, 0x2

    if-eq v1, v7, :cond_22

    goto :goto_e

    :cond_21
    const/4 v7, 0x2

    :cond_22
    invoke-static {v13}, LUg2;->j(LEg2;)LIZ1;

    move-result-object v15

    goto :goto_e

    :cond_23
    const/4 v7, 0x2

    invoke-interface {v13}, LEg2;->s()LRl2;

    move-result-object v1

    sget-object v13, LRl2;->c:LRl2;

    if-eq v1, v13, :cond_24

    invoke-virtual {v15}, LIg2;->c()Z

    move-result v1

    if-nez v1, :cond_24

    new-instance v1, LIZ1;

    invoke-virtual {v15}, LIg2;->b()LtI0;

    move-result-object v15

    invoke-direct {v1, v15, v13}, LIZ1;-><init>(LtI0;LRl2;)V

    move-object v15, v1

    :cond_24
    :goto_e
    if-eq v15, v14, :cond_25

    const/4 v12, 0x1

    :cond_25
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v9, 0x1

    move v1, v7

    const/4 v7, 0x1

    goto :goto_d

    :cond_26
    if-nez v12, :cond_27

    goto :goto_f

    :cond_27
    move-object v10, v11

    :goto_f
    invoke-virtual {v4}, LtI0;->getAnnotations()LUd;

    move-result-object v1

    invoke-virtual {v5, v1}, LOg2;->c(LUd;)LUd;

    move-result-object v1

    const-string v2, "newArguments"

    invoke-static {v10, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "newAnnotations"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x4

    invoke-static {v4, v10, v1, v2}, Lqh2;->j0(LtI0;Ljava/util/List;LUd;I)LtI0;

    move-result-object v1

    instance-of v2, v1, LKU1;

    if-eqz v2, :cond_28

    instance-of v2, v3, LKU1;

    if-eqz v2, :cond_28

    check-cast v1, LKU1;

    check-cast v3, LKU1;

    invoke-static {v1, v3}, LU51;->N(LKU1;LKU1;)LKU1;

    move-result-object v1

    :cond_28
    new-instance v2, LIZ1;

    invoke-direct {v2, v1, v6}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v2

    :cond_29
    :goto_10
    return-object p1

    :cond_2a
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Recursion too deep. Most likely infinite loop while substituting "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static/range {p1 .. p1}, LQg2;->h(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "; substitution: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v5}, LQg2;->h(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2b
    const/16 v1, 0x12

    invoke-static {v1}, LQg2;->a(I)V

    throw v3
.end method
