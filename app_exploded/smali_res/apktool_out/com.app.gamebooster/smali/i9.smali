.class public final Li9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# static fields
.field public static final b:Li9;

.field public static final c:Li9;

.field public static final d:Li9;

.field public static final e:Li9;

.field public static final f:Li9;

.field public static final g:LEb;

.field public static final h:Li9;

.field public static final i:Li9;

.field public static final j:Li9;

.field public static final k:Li9;

.field public static final l:Li9;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Li9;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->b:Li9;

    new-instance v0, Li9;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->c:Li9;

    new-instance v0, Li9;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->d:Li9;

    new-instance v0, Li9;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->e:Li9;

    new-instance v0, Li9;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->f:Li9;

    new-instance v0, LEb;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, LEb;-><init>(I)V

    sput-object v0, Li9;->g:LEb;

    new-instance v0, Li9;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->h:Li9;

    new-instance v0, Li9;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->i:Li9;

    new-instance v0, Li9;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->j:Li9;

    new-instance v0, Li9;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->k:Li9;

    new-instance v0, Li9;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Li9;-><init>(I)V

    sput-object v0, Li9;->l:Li9;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Li9;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 13

    iget v1, p0, Li9;->a:I

    packed-switch v1, :pswitch_data_0

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    const/4 v8, 0x0

    move v2, v8

    :goto_0
    if-ge v2, v1, :cond_4

    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v9, v3

    check-cast v9, LiX0;

    invoke-static {v9}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v3

    const-string v10, "Spacer"

    invoke-static {v3, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    sget v1, LAb2;->g:F

    invoke-interface {p1, v1}, LcR;->G(F)I

    move-result v6

    const/4 v7, 0x3

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-wide/from16 v1, p3

    invoke-static/range {v1 .. v7}, LqE;->a(JIIIII)J

    move-result-wide v3

    invoke-interface {v9, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v7

    new-instance v9, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v9, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    move v2, v8

    :goto_1
    if-ge v2, v1, :cond_1

    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LiX0;

    invoke-static {v4}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    new-instance v10, Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v11

    :goto_2
    if-ge v8, v11, :cond_2

    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v0

    check-cast v12, LiX0;

    invoke-static/range {p3 .. p4}, LqE;->g(J)I

    move-result v0

    div-int/lit8 v5, v0, 0x2

    const/4 v6, 0x3

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-wide/from16 v0, p3

    invoke-static/range {v0 .. v6}, LqE;->a(JIIIII)J

    move-result-wide v2

    invoke-interface {v12, v2, v3}, LiX0;->P(J)Leo1;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_2
    invoke-static/range {p3 .. p4}, LqE;->h(J)I

    move-result v0

    invoke-static/range {p3 .. p4}, LqE;->g(J)I

    move-result v1

    new-instance v2, Lnb2;

    const/4 v3, 0x1

    invoke-direct {v2, v10, v7, v3}, Lnb2;-><init>(Ljava/util/ArrayList;Leo1;I)V

    sget-object v3, Lt00;->a:Lt00;

    invoke-interface {p1, v0, v1, v3, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_4
    new-instance p1, Ljava/util/NoSuchElementException;

    const-string v0, "Collection contains no element matching the predicate."

    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    const/4 v8, 0x0

    move v2, v8

    :goto_3
    if-ge v2, v1, :cond_9

    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v9, v3

    check-cast v9, LiX0;

    invoke-static {v9}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v3

    const-string v10, "Spacer"

    invoke-static {v3, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    sget v1, LAb2;->g:F

    invoke-interface {p1, v1}, LcR;->G(F)I

    move-result v4

    const/4 v6, 0x0

    const/16 v7, 0xc

    const/4 v3, 0x0

    const/4 v5, 0x0

    move-wide/from16 v1, p3

    invoke-static/range {v1 .. v7}, LqE;->a(JIIIII)J

    move-result-wide v3

    invoke-interface {v9, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v7

    new-instance v9, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v9, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    move v2, v8

    :goto_4
    if-ge v2, v1, :cond_6

    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LiX0;

    invoke-static {v4}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_6
    new-instance v10, Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v11

    :goto_5
    if-ge v8, v11, :cond_7

    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v0

    check-cast v12, LiX0;

    invoke-static/range {p3 .. p4}, LqE;->h(J)I

    move-result v0

    div-int/lit8 v3, v0, 0x2

    const/4 v5, 0x0

    const/16 v6, 0xc

    const/4 v2, 0x0

    const/4 v4, 0x0

    move-wide/from16 v0, p3

    invoke-static/range {v0 .. v6}, LqE;->a(JIIIII)J

    move-result-wide v2

    move-wide v4, v0

    invoke-interface {v12, v2, v3}, LiX0;->P(J)Leo1;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    :cond_7
    move-wide/from16 v4, p3

    invoke-static {v4, v5}, LqE;->h(J)I

    move-result v0

    invoke-static {v4, v5}, LqE;->g(J)I

    move-result v1

    new-instance v2, Lnb2;

    const/4 v3, 0x0

    invoke-direct {v2, v10, v7, v3}, Lnb2;-><init>(Ljava/util/ArrayList;Leo1;I)V

    sget-object v3, Lt00;->a:Lt00;

    invoke-interface {p1, v0, v1, v3, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    :cond_8
    move-wide/from16 v4, p3

    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_3

    :cond_9
    new-instance p1, Ljava/util/NoSuchElementException;

    const-string v0, "Collection contains no element matching the predicate."

    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    move-wide/from16 v4, p3

    invoke-static {v4, v5}, LqE;->f(J)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    invoke-static {v4, v5}, LqE;->h(J)I

    move-result v0

    goto :goto_6

    :cond_a
    move v0, v1

    :goto_6
    invoke-static {v4, v5}, LqE;->e(J)Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-static {v4, v5}, LqE;->g(J)I

    move-result v1

    :cond_b
    new-instance v2, LEb;

    const/16 v3, 0x1d

    invoke-direct {v2, v3}, LEb;-><init>(I)V

    sget-object v3, Lt00;->a:Lt00;

    invoke-interface {p1, v0, v1, v3, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    :pswitch_2
    move-wide/from16 v4, p3

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    move-object v2, p2

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    move v6, v3

    move v7, v6

    :goto_7
    if-ge v3, v2, :cond_c

    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LiX0;

    invoke-interface {v8, v4, v5}, LiX0;->P(J)Leo1;

    move-result-object v8

    iget v9, v8, Leo1;->a:I

    invoke-static {v6, v9}, Ljava/lang/Math;->max(II)I

    move-result v6

    iget v9, v8, Leo1;->b:I

    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    move-result v7

    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_7

    :cond_c
    new-instance v0, Lzd;

    const/4 v2, 0x2

    invoke-direct {v0, v2, v1}, Lzd;-><init>(ILjava/util/ArrayList;)V

    sget-object v1, Lt00;->a:Lt00;

    invoke-interface {p1, v6, v7, v1, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    :pswitch_3
    move-wide/from16 v4, p3

    invoke-static {v4, v5}, LqE;->j(J)I

    move-result v0

    invoke-static {v4, v5}, LqE;->i(J)I

    move-result v1

    new-instance v2, LEb;

    const/16 v3, 0x1d

    invoke-direct {v2, v3}, LEb;-><init>(I)V

    sget-object v3, Lt00;->a:Lt00;

    invoke-interface {p1, v0, v1, v3, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    :pswitch_4
    move-wide/from16 v4, p3

    invoke-static {v4, v5}, LqE;->h(J)I

    move-result v0

    invoke-static {v4, v5}, LqE;->g(J)I

    move-result v1

    sget-object v2, Li9;->g:LEb;

    sget-object v3, Lt00;->a:Lt00;

    invoke-interface {p1, v0, v1, v3, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    :pswitch_5
    move-wide/from16 v4, p3

    invoke-static {v4, v5}, LqE;->j(J)I

    move-result v0

    invoke-static {v4, v5}, LqE;->i(J)I

    move-result v1

    new-instance v2, LEb;

    const/16 v3, 0x1d

    invoke-direct {v2, v3}, LEb;-><init>(I)V

    sget-object v3, Lt00;->a:Lt00;

    invoke-interface {p1, v0, v1, v3, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    :pswitch_6
    move-wide/from16 v4, p3

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    move-object v2, p2

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_8
    if-ge v3, v2, :cond_d

    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LiX0;

    invoke-interface {v6, v4, v5}, LiX0;->P(J)Leo1;

    move-result-object v6

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_8

    :cond_d
    invoke-static {v4, v5}, LqE;->h(J)I

    move-result v0

    invoke-static {v4, v5}, LqE;->g(J)I

    move-result v2

    new-instance v3, Lzd;

    const/4 v4, 0x0

    invoke-direct {v3, v4, v1}, Lzd;-><init>(ILjava/util/ArrayList;)V

    sget-object v1, Lt00;->a:Lt00;

    invoke-interface {p1, v0, v2, v1, v3}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    :pswitch_7
    move-wide/from16 v4, p3

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    sget-object v2, Lt00;->a:Lt00;

    const/4 v3, 0x0

    if-eqz v1, :cond_10

    const/4 v6, 0x1

    if-eq v1, v6, :cond_f

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v6

    invoke-direct {v1, v6}, Ljava/util/ArrayList;-><init>(I)V

    move-object v6, p2

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    move v7, v3

    move v8, v7

    :goto_9
    if-ge v3, v6, :cond_e

    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LiX0;

    invoke-interface {v9, v4, v5}, LiX0;->P(J)Leo1;

    move-result-object v9

    iget v10, v9, Leo1;->a:I

    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    move-result v7

    iget v10, v9, Leo1;->b:I

    invoke-static {v8, v10}, Ljava/lang/Math;->max(II)I

    move-result v8

    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_e
    new-instance v0, Lh9;

    const/4 v3, 0x1

    invoke-direct {v0, v3, v1}, Lh9;-><init>(ILjava/util/ArrayList;)V

    invoke-interface {p1, v7, v8, v2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    goto :goto_a

    :cond_f
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LiX0;

    invoke-interface {v0, v4, v5}, LiX0;->P(J)Leo1;

    move-result-object v0

    iget v1, v0, Leo1;->a:I

    iget v3, v0, Leo1;->b:I

    new-instance v4, Lk8;

    const/4 v5, 0x1

    invoke-direct {v4, v0, v5}, Lk8;-><init>(Leo1;I)V

    invoke-interface {p1, v1, v3, v2, v4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    goto :goto_a

    :cond_10
    sget-object v0, Li3;->s:Li3;

    invoke-interface {p1, v3, v3, v2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    :goto_a
    return-object p1

    :pswitch_8
    move-wide/from16 v4, p3

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    move-object v2, p2

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    move v6, v3

    move v7, v6

    :goto_b
    if-ge v3, v2, :cond_11

    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LiX0;

    invoke-interface {v8, v4, v5}, LiX0;->P(J)Leo1;

    move-result-object v8

    iget v9, v8, Leo1;->a:I

    invoke-static {v6, v9}, Ljava/lang/Math;->max(II)I

    move-result v6

    iget v9, v8, Leo1;->b:I

    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    move-result v7

    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_b

    :cond_11
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-static {v4, v5}, LqE;->j(J)I

    move-result v6

    invoke-static {v4, v5}, LqE;->i(J)I

    move-result v7

    :cond_12
    new-instance v0, Lh9;

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lh9;-><init>(ILjava/util/ArrayList;)V

    sget-object v1, Lt00;->a:Lt00;

    invoke-interface {p1, v6, v7, v1, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
