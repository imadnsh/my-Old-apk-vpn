.class public final LUO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LUO0;->a:I

    iput-object p1, p0, LUO0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-wide/from16 v3, p3

    iget v5, v0, LUO0;->a:I

    packed-switch v5, :pswitch_data_0

    iget-object v5, v0, LUO0;->b:Ljava/lang/Object;

    check-cast v5, LbW1;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x0

    move v8, v7

    :goto_0
    const-string v9, "Collection contains no element matching the predicate."

    if-ge v8, v6, :cond_4

    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LiX0;

    invoke-static {v10}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v11

    sget-object v12, LQV1;->a:LQV1;

    if-ne v11, v12, :cond_3

    invoke-interface {v10, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v6

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    move v10, v7

    :goto_1
    if-ge v10, v8, :cond_2

    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LiX0;

    invoke-static {v11}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v12

    sget-object v13, LQV1;->b:LQV1;

    if-ne v12, v13, :cond_1

    iget v2, v6, Leo1;->a:I

    neg-int v2, v2

    const/4 v8, 0x2

    invoke-static {v2, v7, v8, v3, v4}, LtE;->j(IIIJ)J

    move-result-wide v12

    const/16 v17, 0x0

    const/16 v18, 0xb

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v12 .. v18}, LqE;->a(JIIIII)J

    move-result-wide v2

    invoke-interface {v11, v2, v3}, LiX0;->P(J)Leo1;

    move-result-object v14

    iget v2, v6, Leo1;->a:I

    iget v3, v14, Leo1;->a:I

    add-int/2addr v2, v3

    iget v3, v14, Leo1;->b:I

    iget v4, v6, Leo1;->b:I

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    iget v4, v14, Leo1;->b:I

    int-to-float v4, v4

    iget-object v7, v5, LbW1;->h:LKl1;

    invoke-virtual {v7, v4}, LKl1;->i(F)V

    iget-object v4, v5, LbW1;->f:LLl1;

    invoke-virtual {v4, v2}, LLl1;->i(I)V

    iget v4, v6, Leo1;->a:I

    div-int/lit8 v15, v4, 0x2

    iget v4, v14, Leo1;->a:I

    int-to-float v4, v4

    iget-object v7, v5, LbW1;->b:Lbz;

    iget v9, v7, Lbz;->a:F

    iget v7, v7, Lbz;->b:F

    iget-object v5, v5, LbW1;->c:LKl1;

    invoke-virtual {v5}, LKl1;->h()F

    move-result v5

    invoke-static {v5, v9, v7}, Lfk0;->q(FFF)F

    move-result v5

    sub-float/2addr v7, v9

    const/4 v10, 0x0

    cmpg-float v11, v7, v10

    if-nez v11, :cond_0

    move v5, v10

    goto :goto_2

    :cond_0
    sub-float/2addr v5, v9

    div-float/2addr v5, v7

    :goto_2
    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v5, v10, v7}, Lfk0;->q(FFF)F

    move-result v5

    mul-float/2addr v5, v4

    invoke-static {v5}, Lfk0;->l0(F)I

    move-result v18

    iget v4, v14, Leo1;->b:I

    sub-int v4, v3, v4

    div-int/lit8 v16, v4, 0x2

    iget v4, v6, Leo1;->b:I

    sub-int v4, v3, v4

    div-int/lit8 v19, v4, 0x2

    new-instance v13, LUV1;

    move-object/from16 v17, v6

    invoke-direct/range {v13 .. v19}, LUV1;-><init>(Leo1;IILeo1;II)V

    sget-object v4, Lt00;->a:Lt00;

    invoke-interface {v1, v2, v3, v4, v13}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v1

    return-object v1

    :cond_1
    move-object/from16 v17, v6

    add-int/lit8 v10, v10, 0x1

    goto/16 :goto_1

    :cond_2
    new-instance v1, Ljava/util/NoSuchElementException;

    invoke-direct {v1, v9}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    add-int/lit8 v8, v8, 0x1

    goto/16 :goto_0

    :cond_4
    new-instance v1, Ljava/util/NoSuchElementException;

    invoke-direct {v1, v9}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    invoke-static {v3, v4}, LqE;->h(J)I

    move-result v5

    invoke-static {v3, v4}, LqE;->g(J)I

    move-result v3

    new-instance v4, LS;

    const/16 v6, 0x13

    invoke-direct {v4, v6, v2, v0}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Lt00;->a:Lt00;

    invoke-interface {v1, v5, v3, v2, v4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v1

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
