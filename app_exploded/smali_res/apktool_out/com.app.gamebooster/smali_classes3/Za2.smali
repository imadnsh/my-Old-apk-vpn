.class public final LZa2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# instance fields
.field public final synthetic a:F


# direct methods
.method public constructor <init>(F)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LZa2;->a:F

    return-void
.end method


# virtual methods
.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 13

    iget v1, p0, LZa2;->a:F

    invoke-interface {p1, v1}, LcR;->f0(F)F

    move-result v8

    const/4 v6, 0x0

    const/16 v7, 0xa

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-wide/from16 v1, p3

    invoke-static/range {v1 .. v7}, LqE;->a(JIIIII)J

    move-result-wide v3

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    move v6, v5

    :goto_0
    sget-object v7, LgJ0;->b:LgJ0;

    sget-object v9, LgJ0;->a:LgJ0;

    if-ge v6, v2, :cond_1

    invoke-interface {p2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, LiX0;

    invoke-static {v11}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v12

    if-eq v12, v9, :cond_0

    invoke-static {v11}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v9

    if-eq v9, v7, :cond_0

    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v6

    invoke-direct {v2, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v6

    move v10, v5

    :goto_1
    if-ge v10, v6, :cond_2

    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LiX0;

    invoke-interface {v11, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v11

    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_2
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    move v6, v5

    :goto_2
    const/4 v10, 0x0

    if-ge v6, v1, :cond_4

    invoke-interface {p2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, LiX0;

    invoke-static {v12}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v9, :cond_3

    goto :goto_3

    :cond_3
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_4
    move-object v11, v10

    :goto_3
    check-cast v11, LiX0;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    :goto_4
    if-ge v5, v1, :cond_6

    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v9, v6

    check-cast v9, LiX0;

    invoke-static {v9}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v7, :cond_5

    goto :goto_5

    :cond_5
    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_6
    move-object v6, v10

    :goto_5
    check-cast v6, LiX0;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    int-to-float v0, v0

    const v1, 0x40c90fdb

    div-float v9, v1, v0

    if-eqz v11, :cond_7

    invoke-interface {v11, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v0

    goto :goto_6

    :cond_7
    move-object v0, v10

    :goto_6
    if-eqz v6, :cond_8

    invoke-interface {v6, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v10

    :cond_8
    move-object v5, v10

    invoke-static/range {p3 .. p4}, LqE;->j(J)I

    move-result v1

    invoke-static/range {p3 .. p4}, LqE;->i(J)I

    move-result v10

    move-object v4, v2

    new-instance v2, LYa2;

    move-wide/from16 v6, p3

    move-object v3, v0

    invoke-direct/range {v2 .. v9}, LYa2;-><init>(Leo1;Ljava/util/ArrayList;Leo1;JFF)V

    sget-object v0, Lt00;->a:Lt00;

    invoke-interface {p1, v1, v10, v0, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
