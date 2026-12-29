.class public final Lva;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Lva;->a:I

    iput-object p2, p0, Lva;->b:Ljava/lang/Object;

    iput-object p3, p0, Lva;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget v3, v0, Lva;->a:I

    packed-switch v3, :pswitch_data_0

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v5, :cond_1

    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LiX0;

    invoke-interface {v9}, LSy0;->t()Ljava/lang/Object;

    move-result-object v9

    instance-of v9, v9, Lw92;

    if-nez v9, :cond_0

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_1
    iget-object v5, v0, Lva;->c:Ljava/lang/Object;

    check-cast v5, Lte0;

    invoke-interface {v5}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    if-eqz v5, :cond_5

    new-instance v8, Ljava/util/ArrayList;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v9

    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    move-object v9, v5

    check-cast v9, Ljava/util/Collection;

    invoke-interface {v9}, Ljava/util/Collection;->size()I

    move-result v9

    const/4 v10, 0x0

    :goto_1
    if-ge v10, v9, :cond_4

    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LiE1;

    if-eqz v11, :cond_2

    iget v12, v11, LiE1;->b:F

    iget v13, v11, LiE1;->a:F

    new-instance v14, Lkotlin/Pair;

    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LiX0;

    iget v6, v11, LiE1;->c:F

    sub-float/2addr v6, v13

    move-object/from16 v16, v8

    float-to-double v7, v6

    invoke-static {v7, v8}, Ljava/lang/Math;->floor(D)D

    move-result-wide v6

    double-to-float v6, v6

    float-to-int v6, v6

    iget v7, v11, LiE1;->d:F

    sub-float/2addr v7, v12

    float-to-double v7, v7

    invoke-static {v7, v8}, Ljava/lang/Math;->floor(D)D

    move-result-wide v7

    double-to-float v7, v7

    float-to-int v7, v7

    const/4 v8, 0x5

    invoke-static {v6, v7, v8}, LtE;->b(III)J

    move-result-wide v6

    invoke-interface {v15, v6, v7}, LiX0;->P(J)Leo1;

    move-result-object v6

    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    move-result v7

    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    move-result v8

    int-to-long v11, v7

    const/16 v7, 0x20

    shl-long/2addr v11, v7

    int-to-long v7, v8

    const-wide v17, 0xffffffffL

    and-long v7, v7, v17

    or-long/2addr v7, v11

    new-instance v11, Lyx0;

    invoke-direct {v11, v7, v8}, Lyx0;-><init>(J)V

    invoke-direct {v14, v6, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    move-object/from16 v16, v8

    const/4 v14, 0x0

    :goto_2
    move-object/from16 v6, v16

    if-eqz v14, :cond_3

    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    add-int/lit8 v10, v10, 0x1

    move-object v8, v6

    goto :goto_1

    :cond_4
    move-object v6, v8

    move-object v7, v6

    goto :goto_3

    :cond_5
    const/4 v7, 0x0

    :goto_3
    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v6, 0x0

    :goto_4
    if-ge v6, v4, :cond_7

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v8, v5

    check-cast v8, LiX0;

    invoke-interface {v8}, LSy0;->t()Ljava/lang/Object;

    move-result-object v8

    instance-of v8, v8, Lw92;

    if-eqz v8, :cond_6

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6
    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :cond_7
    iget-object v2, v0, Lva;->b:Ljava/lang/Object;

    check-cast v2, Lte0;

    invoke-static {v3, v2}, LUv2;->i(Ljava/util/List;Lte0;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-static/range {p3 .. p4}, LqE;->h(J)I

    move-result v3

    invoke-static/range {p3 .. p4}, LqE;->g(J)I

    move-result v4

    new-instance v5, LUN1;

    const/4 v6, 0x6

    invoke-direct {v5, v6, v7, v2}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Lt00;->a:Lt00;

    invoke-interface {v1, v3, v4, v2, v5}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v1

    return-object v1

    :pswitch_0
    iget-object v2, v0, Lva;->b:Ljava/lang/Object;

    check-cast v2, Lxq1;

    iget-object v3, v0, Lva;->c:Ljava/lang/Object;

    check-cast v3, LbJ0;

    invoke-virtual {v2, v3}, Lxq1;->setParentLayoutDirection(LbJ0;)V

    sget-object v2, Li3;->q:Li3;

    sget-object v3, Lt00;->a:Lt00;

    const/4 v4, 0x0

    invoke-interface {v1, v4, v4, v3, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v1

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
