.class public abstract Lp2;
.super LoM;
.source "SourceFile"

# interfaces
.implements LEg2;


# instance fields
.field public final f:LRl2;

.field public final g:Z

.field public final h:I

.field public final i:LvR0;

.field public final j:LvR0;

.field public final k:LyR0;


# direct methods
.method public constructor <init>(LV02;LlM;LUd;Lo41;LRl2;ZILV81;)V
    .locals 1

    const/4 v0, 0x0

    if-eqz p1, :cond_5

    if-eqz p2, :cond_4

    if-eqz p3, :cond_3

    if-eqz p4, :cond_2

    if-eqz p5, :cond_1

    if-eqz p8, :cond_0

    sget-object v0, LIX1;->j9:Ltd1;

    invoke-direct {p0, p2, p3, p4, v0}, LoM;-><init>(LlM;LUd;Lo41;LIX1;)V

    iput-object p5, p0, Lp2;->f:LRl2;

    iput-boolean p6, p0, Lp2;->g:Z

    iput p7, p0, Lp2;->h:I

    new-instance p2, Lm2;

    invoke-direct {p2, p0, p1, p8}, Lm2;-><init>(Lp2;LV02;LV81;)V

    check-cast p1, LyR0;

    new-instance p3, LvR0;

    invoke-direct {p3, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p3, p0, Lp2;->i:LvR0;

    new-instance p2, Ln2;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p4, p3}, Ln2;-><init>(LoM;Ljava/lang/Object;I)V

    new-instance p3, LvR0;

    invoke-direct {p3, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p3, p0, Lp2;->j:LvR0;

    iput-object p1, p0, Lp2;->k:LyR0;

    return-void

    :cond_0
    const/4 p1, 0x6

    invoke-static {p1}, Lp2;->t0(I)V

    throw v0

    :cond_1
    const/4 p1, 0x4

    invoke-static {p1}, Lp2;->t0(I)V

    throw v0

    :cond_2
    const/4 p1, 0x3

    invoke-static {p1}, Lp2;->t0(I)V

    throw v0

    :cond_3
    const/4 p1, 0x2

    invoke-static {p1}, Lp2;->t0(I)V

    throw v0

    :cond_4
    const/4 p1, 0x1

    invoke-static {p1}, Lp2;->t0(I)V

    throw v0

    :cond_5
    const/4 p1, 0x0

    invoke-static {p1}, Lp2;->t0(I)V

    throw v0
.end method

.method public static synthetic t0(I)V
    .locals 6

    packed-switch p0, :pswitch_data_0

    :pswitch_0
    const-string v0, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    goto :goto_0

    :pswitch_1
    const-string v0, "@NotNull method %s.%s must not return null"

    :goto_0
    const/4 v1, 0x2

    packed-switch p0, :pswitch_data_1

    :pswitch_2
    const/4 v2, 0x3

    goto :goto_1

    :pswitch_3
    move v2, v1

    :goto_1
    new-array v2, v2, [Ljava/lang/Object;

    const-string v3, "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor"

    const/4 v4, 0x0

    packed-switch p0, :pswitch_data_2

    const-string v5, "storageManager"

    aput-object v5, v2, v4

    goto :goto_2

    :pswitch_4
    const-string v5, "bounds"

    aput-object v5, v2, v4

    goto :goto_2

    :pswitch_5
    aput-object v3, v2, v4

    goto :goto_2

    :pswitch_6
    const-string v5, "supertypeLoopChecker"

    aput-object v5, v2, v4

    goto :goto_2

    :pswitch_7
    const-string v5, "source"

    aput-object v5, v2, v4

    goto :goto_2

    :pswitch_8
    const-string v5, "variance"

    aput-object v5, v2, v4

    goto :goto_2

    :pswitch_9
    const-string v5, "name"

    aput-object v5, v2, v4

    goto :goto_2

    :pswitch_a
    const-string v5, "annotations"

    aput-object v5, v2, v4

    goto :goto_2

    :pswitch_b
    const-string v5, "containingDeclaration"

    aput-object v5, v2, v4

    :goto_2
    const-string v4, "processBoundsWithoutCycles"

    const/4 v5, 0x1

    packed-switch p0, :pswitch_data_3

    :pswitch_c
    aput-object v3, v2, v5

    goto :goto_3

    :pswitch_d
    const-string v3, "getStorageManager"

    aput-object v3, v2, v5

    goto :goto_3

    :pswitch_e
    aput-object v4, v2, v5

    goto :goto_3

    :pswitch_f
    const-string v3, "getOriginal"

    aput-object v3, v2, v5

    goto :goto_3

    :pswitch_10
    const-string v3, "getDefaultType"

    aput-object v3, v2, v5

    goto :goto_3

    :pswitch_11
    const-string v3, "getTypeConstructor"

    aput-object v3, v2, v5

    goto :goto_3

    :pswitch_12
    const-string v3, "getUpperBounds"

    aput-object v3, v2, v5

    goto :goto_3

    :pswitch_13
    const-string v3, "getVariance"

    aput-object v3, v2, v5

    :goto_3
    packed-switch p0, :pswitch_data_4

    const-string v3, "<init>"

    aput-object v3, v2, v1

    goto :goto_4

    :pswitch_14
    aput-object v4, v2, v1

    :goto_4
    :pswitch_15
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    packed-switch p0, :pswitch_data_5

    :pswitch_16
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :pswitch_17
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_5
    throw p0

    nop

    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x7
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_3
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_5
        :pswitch_5
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x7
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_c
        :pswitch_e
        :pswitch_d
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x7
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_14
        :pswitch_15
        :pswitch_15
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x7
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_17
        :pswitch_17
    .end packed-switch
.end method


# virtual methods
.method public final F()LV02;
    .locals 1

    iget-object v0, p0, Lp2;->k:LyR0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0xe

    invoke-static {v0}, Lp2;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final G0()LnM;
    .locals 0

    return-object p0
.end method

.method public H0(Ljava/util/List;)Ljava/util/List;
    .locals 0

    return-object p1
.end method

.method public abstract I0()Ljava/util/List;
.end method

.method public final K()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final a()LEg2;
    .locals 0

    .line 3
    return-object p0
.end method

.method public final a()LlM;
    .locals 0

    .line 2
    return-object p0
.end method

.method public final a()Lzx;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p1, p0, p2}, LpM;->A(Lp2;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getIndex()I
    .locals 1

    iget v0, p0, Lp2;->h:I

    return v0
.end method

.method public final getUpperBounds()Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, Lp2;->o()Lig2;

    move-result-object v0

    check-cast v0, Lo2;

    invoke-virtual {v0}, Ll2;->i()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x8

    invoke-static {v0}, Lp2;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final h()LKU1;
    .locals 1

    iget-object v0, p0, Lp2;->j:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKU1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0xa

    invoke-static {v0}, Lp2;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final o()Lig2;
    .locals 1

    iget-object v0, p0, Lp2;->i:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lig2;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x9

    invoke-static {v0}, Lp2;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final p()Z
    .locals 1

    iget-boolean v0, p0, Lp2;->g:Z

    return v0
.end method

.method public final s()LRl2;
    .locals 1

    iget-object v0, p0, Lp2;->f:LRl2;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/4 v0, 0x7

    invoke-static {v0}, Lp2;->t0(I)V

    const/4 v0, 0x0

    throw v0
.end method
