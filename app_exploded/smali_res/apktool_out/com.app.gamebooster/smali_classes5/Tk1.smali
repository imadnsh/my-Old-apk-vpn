.class public final LTk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt41;
.implements LNm2;
.implements Lcom/google/android/gms/tasks/OnFailureListener;


# static fields
.field public static volatile b:I = -0x1


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LTk1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LX81;)V
    .locals 0

    const/4 p1, 0x4

    iput p1, p0, LTk1;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LyR0;)V
    .locals 3

    const/4 p1, 0x3

    iput p1, p0, LTk1;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v0, LyR0;->d:Ljava/lang/String;

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x2

    invoke-direct {v0, p1, v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    return-void
.end method

.method public static final a(Landroid/net/Uri;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "toString(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x1e

    if-le v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    const-string v0, "substring(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "..."

    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :cond_0
    return-object p0
.end method


# virtual methods
.method public b(Ljava/lang/String;)V
    .locals 7

    sget-object v0, LT41;->c:LT41;

    invoke-virtual {v0}, LT41;->q()Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    const-string v1, ""

    invoke-virtual {v0}, LT41;->q()Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "all_notification_ids"

    invoke-interface {v2, v3, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    const-string v5, ","

    if-eqz v4, :cond_0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    goto :goto_0

    :cond_0
    new-instance v4, Ljava/util/ArrayList;

    invoke-virtual {v1, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    move-object v1, v4

    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, LT41;->q()Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, v3, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_3
    return-void
.end method

.method public c(Lmt;Lkt;ZLTs;LMd;Ltg2;ZLkotlin/jvm/functions/Function1;)LtI0;
    .locals 6

    new-instance v0, LZT1;

    const/4 v5, 0x0

    move-object v1, p2

    move v2, p3

    move-object v3, p4

    move-object v4, p5

    invoke-direct/range {v0 .. v5}, LZT1;-><init>(Lrd;ZLTs;LMd;Z)V

    move-object p2, v0

    invoke-interface {p8, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LtI0;

    invoke-interface {p1}, Lmt;->g()Ljava/util/Collection;

    move-result-object p1

    const-string p4, "getOverriddenDescriptors(...)"

    invoke-static {p1, p4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    new-instance p4, Ljava/util/ArrayList;

    const/16 p5, 0xa

    invoke-static {p1, p5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p5

    invoke-direct {p4, p5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lmt;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {p8, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtI0;

    invoke-virtual {p4, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    move-object p1, p0

    move-object p5, p6

    move p6, p7

    invoke-virtual/range {p1 .. p6}, LTk1;->e(LZT1;LtI0;Ljava/util/List;Ltg2;Z)LtI0;

    move-result-object p2

    return-object p2
.end method

.method public d(Landroid/media/MediaExtractor;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Ljava/nio/ByteBuffer;

    new-instance v0, LMm2;

    invoke-direct {v0, p2}, LMm2;-><init>(Ljava/nio/ByteBuffer;)V

    invoke-virtual {p1, v0}, Landroid/media/MediaExtractor;->setDataSource(Landroid/media/MediaDataSource;)V

    return-void
.end method

.method public e(LZT1;LtI0;Ljava/util/List;Ltg2;Z)LtI0;
    .locals 26

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    iget-object v2, v0, LZT1;->c:Ljava/lang/Object;

    check-cast v2, Lrd;

    iget-object v3, v0, LZT1;->d:Ljava/lang/Object;

    check-cast v3, LTs;

    move-object/from16 v4, p3

    check-cast v4, Ljava/lang/Iterable;

    iget-boolean v5, v0, LZT1;->a:Z

    const-string v6, "<this>"

    invoke-static {v1, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p2}, LZT1;->e(LxI0;)Ljava/util/ArrayList;

    move-result-object v6

    new-instance v7, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-static {v4, v8}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_0

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LxI0;

    invoke-virtual {v0, v9}, LZT1;->e(LxI0;)Ljava/util/ArrayList;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    if-eqz v5, :cond_3

    instance-of v9, v4, Ljava/util/Collection;

    if-eqz v9, :cond_1

    move-object v9, v4

    check-cast v9, Ljava/util/Collection;

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LxI0;

    const-string v10, "other"

    invoke-static {v9, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v10, v3, LTs;->b:Ljava/lang/Object;

    check-cast v10, LsA0;

    iget-object v10, v10, LsA0;->u:LK81;

    check-cast v9, LtI0;

    check-cast v10, LL81;

    invoke-virtual {v10, v1, v9}, LL81;->a(LtI0;LtI0;)Z

    move-result v9

    if-nez v9, :cond_2

    const/4 v4, 0x1

    goto :goto_2

    :cond_3
    :goto_1
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v4

    :goto_2
    new-array v9, v4, [LRA0;

    const/4 v11, 0x0

    :goto_3
    if-ge v11, v4, :cond_50

    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Le2;

    iget-object v13, v0, LZT1;->e:Ljava/lang/Object;

    check-cast v13, LMd;

    iget-object v14, v12, Le2;->a:LxI0;

    iget-object v15, v12, Le2;->c:LEg2;

    sget-object v8, LvU1;->a:LvU1;

    if-nez v14, :cond_5

    if-eqz v15, :cond_4

    invoke-interface {v15}, LEg2;->s()LRl2;

    move-result-object v10

    const-string v1, "getVariance(...)"

    invoke-static {v10, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v10}, Lbv2;->o(LRl2;)LWg2;

    move-result-object v1

    goto :goto_4

    :cond_4
    const/4 v1, 0x0

    :goto_4
    sget-object v10, LWg2;->b:LWg2;

    if-ne v1, v10, :cond_5

    sget-object v1, LRA0;->e:LRA0;

    move-object/from16 v20, v3

    move/from16 v18, v4

    move/from16 v22, v5

    move-object/from16 v24, v6

    move-object/from16 v23, v7

    const/4 v7, 0x0

    goto/16 :goto_26

    :cond_5
    if-nez v15, :cond_6

    const/4 v1, 0x1

    goto :goto_5

    :cond_6
    const/4 v1, 0x0

    :goto_5
    sget-object v10, Ls00;->a:Ls00;

    if-eqz v14, :cond_7

    move-object/from16 v17, v14

    check-cast v17, LtI0;

    invoke-virtual/range {v17 .. v17}, LtI0;->getAnnotations()LUd;

    move-result-object v17

    move-object/from16 v25, v17

    move/from16 v17, v1

    move-object/from16 v1, v25

    goto :goto_6

    :cond_7
    move/from16 v17, v1

    move-object v1, v10

    :goto_6
    if-eqz v14, :cond_8

    invoke-virtual {v8, v14}, LvU1;->f0(LxI0;)Lig2;

    move-result-object v14

    if-eqz v14, :cond_8

    invoke-static {v14}, La61;->O(Ljg2;)LEg2;

    move-result-object v14

    :goto_7
    move/from16 v18, v4

    goto :goto_8

    :cond_8
    const/4 v14, 0x0

    goto :goto_7

    :goto_8
    sget-object v4, LMd;->f:LMd;

    if-ne v13, v4, :cond_9

    const/4 v4, 0x1

    goto :goto_9

    :cond_9
    const/4 v4, 0x0

    :goto_9
    if-nez v17, :cond_a

    move/from16 v19, v4

    goto :goto_a

    :cond_a
    move/from16 v19, v4

    if-nez v4, :cond_b

    iget-object v4, v3, LTs;->b:Ljava/lang/Object;

    check-cast v4, LsA0;

    iget-object v4, v4, LsA0;->t:LyV0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_b
    if-eqz v2, :cond_c

    invoke-interface {v2}, Lrd;->getAnnotations()LUd;

    move-result-object v4

    if-eqz v4, :cond_c

    move-object v10, v4

    :cond_c
    invoke-static {v10, v1}, Ltz;->d1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v1

    :goto_a
    iget-object v4, v3, LTs;->b:Ljava/lang/Object;

    check-cast v4, LsA0;

    iget-object v4, v4, LsA0;->q:LOd;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v10, 0x0

    :goto_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_10

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v21, v1

    invoke-static/range {v20 .. v20}, LOd;->d(Ljava/lang/Object;)LRc0;

    move-result-object v1

    sget-object v20, LLC0;->n:Ljava/util/Set;

    move-object/from16 v22, v4

    move-object/from16 v4, v20

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4, v1}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_d

    sget-object v1, Lh31;->a:Lh31;

    goto :goto_c

    :cond_d
    sget-object v4, LLC0;->o:Ljava/util/Set;

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4, v1}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_f

    sget-object v1, Lh31;->b:Lh31;

    :goto_c
    if-eqz v10, :cond_e

    if-eq v10, v1, :cond_e

    const/4 v10, 0x0

    goto :goto_d

    :cond_e
    move-object v10, v1

    :cond_f
    move-object/from16 v1, v21

    move-object/from16 v4, v22

    goto :goto_b

    :cond_10
    move-object/from16 v21, v1

    :goto_d
    iget-object v1, v3, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->q:LOd;

    new-instance v4, Ld2;

    move-object/from16 v20, v3

    const/4 v3, 0x0

    invoke-direct {v4, v3, v0, v12}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface/range {v21 .. v21}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move-object/from16 v21, v3

    const/4 v3, 0x0

    :goto_e
    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->hasNext()Z

    move-result v22

    if-eqz v22, :cond_1c

    move/from16 v22, v5

    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ld2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Ljava/lang/Boolean;

    move-object/from16 v24, v6

    invoke-virtual/range {v23 .. v23}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-virtual {v1, v5, v6}, LOd;->g(Ljava/lang/Object;Z)Lyc1;

    move-result-object v6

    if-eqz v6, :cond_11

    move-object/from16 v16, v1

    move-object/from16 v23, v7

    :goto_f
    const/4 v7, 0x0

    goto :goto_15

    :cond_11
    invoke-virtual {v1, v5}, LOd;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_13

    move-object/from16 v23, v7

    :cond_12
    move-object/from16 v16, v1

    const/4 v7, 0x0

    goto :goto_14

    :cond_13
    invoke-virtual {v1, v5}, LOd;->h(Ljava/lang/Object;)LiH1;

    move-result-object v5

    if-eqz v5, :cond_14

    :goto_10
    move-object/from16 v23, v7

    goto :goto_11

    :cond_14
    iget-object v5, v1, LOd;->a:LiV1;

    iget-object v5, v5, LiV1;->c:Ljava/lang/Object;

    check-cast v5, LIC0;

    iget-object v5, v5, LIC0;->a:LiH1;

    goto :goto_10

    :goto_11
    sget-object v7, LiH1;->b:LiH1;

    if-ne v5, v7, :cond_15

    move-object/from16 v16, v1

    const/4 v6, 0x0

    goto :goto_f

    :cond_15
    invoke-virtual {v4, v6}, Ld2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    invoke-virtual {v1, v6, v7}, LOd;->g(Ljava/lang/Object;Z)Lyc1;

    move-result-object v6

    if-eqz v6, :cond_12

    sget-object v7, LiH1;->c:LiH1;

    if-ne v5, v7, :cond_16

    const/4 v5, 0x1

    :goto_12
    move-object/from16 v16, v1

    const/4 v1, 0x1

    const/4 v7, 0x0

    goto :goto_13

    :cond_16
    const/4 v5, 0x0

    goto :goto_12

    :goto_13
    invoke-static {v6, v7, v5, v1}, Lyc1;->a(Lyc1;Lxc1;ZI)Lyc1;

    move-result-object v6

    goto :goto_15

    :goto_14
    move-object v6, v7

    :goto_15
    if-nez v3, :cond_17

    goto :goto_16

    :cond_17
    iget-boolean v1, v3, Lyc1;->b:Z

    if-eqz v6, :cond_1b

    invoke-virtual {v6, v3}, Lyc1;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_18

    goto :goto_17

    :cond_18
    iget-boolean v5, v6, Lyc1;->b:Z

    if-eqz v5, :cond_19

    if-nez v1, :cond_19

    goto :goto_17

    :cond_19
    if-nez v5, :cond_1a

    if-eqz v1, :cond_1a

    :goto_16
    move-object v3, v6

    goto :goto_17

    :cond_1a
    move-object v3, v7

    goto :goto_18

    :cond_1b
    :goto_17
    move-object/from16 v1, v16

    move/from16 v5, v22

    move-object/from16 v7, v23

    move-object/from16 v6, v24

    goto/16 :goto_e

    :cond_1c
    move/from16 v22, v5

    move-object/from16 v24, v6

    move-object/from16 v23, v7

    const/4 v7, 0x0

    :goto_18
    if-eqz v3, :cond_1e

    new-instance v1, LRA0;

    iget-object v4, v3, Lyc1;->a:Lxc1;

    sget-object v5, Lxc1;->c:Lxc1;

    if-ne v4, v5, :cond_1d

    if-eqz v14, :cond_1d

    const/4 v5, 0x1

    goto :goto_19

    :cond_1d
    const/4 v5, 0x0

    :goto_19
    iget-boolean v3, v3, Lyc1;->b:Z

    invoke-direct {v1, v4, v10, v5, v3}, LRA0;-><init>(Lxc1;Lh31;ZZ)V

    goto/16 :goto_26

    :cond_1e
    if-nez v17, :cond_20

    if-eqz v19, :cond_1f

    goto :goto_1a

    :cond_1f
    sget-object v13, LMd;->e:LMd;

    :cond_20
    :goto_1a
    iget-object v1, v12, Le2;->b:LSA0;

    if-eqz v1, :cond_21

    iget-object v1, v1, LSA0;->a:Ljava/util/EnumMap;

    invoke-virtual {v1, v13}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LhA0;

    goto :goto_1b

    :cond_21
    move-object v1, v7

    :goto_1b
    if-eqz v14, :cond_22

    invoke-static {v14}, LZT1;->b(LEg2;)Lyc1;

    move-result-object v3

    goto :goto_1c

    :cond_22
    move-object v3, v7

    :goto_1c
    const/4 v4, 0x2

    if-eqz v3, :cond_23

    sget-object v5, Lxc1;->c:Lxc1;

    const/4 v6, 0x0

    invoke-static {v3, v5, v6, v4}, Lyc1;->a(Lyc1;Lxc1;ZI)Lyc1;

    move-result-object v5

    goto :goto_1d

    :cond_23
    if-eqz v1, :cond_24

    iget-object v5, v1, LhA0;->a:Lyc1;

    goto :goto_1d

    :cond_24
    move-object v5, v7

    :goto_1d
    if-eqz v3, :cond_25

    iget-object v3, v3, Lyc1;->a:Lxc1;

    goto :goto_1e

    :cond_25
    move-object v3, v7

    :goto_1e
    sget-object v6, Lxc1;->c:Lxc1;

    if-eq v3, v6, :cond_27

    if-eqz v14, :cond_26

    if-eqz v1, :cond_26

    iget-boolean v1, v1, LhA0;->c:Z

    const/4 v3, 0x1

    if-ne v1, v3, :cond_26

    goto :goto_1f

    :cond_26
    const/4 v3, 0x0

    goto :goto_20

    :cond_27
    :goto_1f
    const/4 v3, 0x1

    :goto_20
    if-eqz v15, :cond_28

    invoke-static {v15}, LZT1;->b(LEg2;)Lyc1;

    move-result-object v1

    if-eqz v1, :cond_28

    iget-object v6, v1, Lyc1;->a:Lxc1;

    sget-object v12, Lxc1;->b:Lxc1;

    if-ne v6, v12, :cond_29

    sget-object v6, Lxc1;->a:Lxc1;

    const/4 v12, 0x0

    invoke-static {v1, v6, v12, v4}, Lyc1;->a(Lyc1;Lxc1;ZI)Lyc1;

    move-result-object v1

    goto :goto_21

    :cond_28
    move-object v1, v7

    :cond_29
    :goto_21
    if-nez v1, :cond_2a

    goto :goto_23

    :cond_2a
    iget-object v4, v1, Lyc1;->a:Lxc1;

    if-nez v5, :cond_2b

    goto :goto_22

    :cond_2b
    iget-object v6, v5, Lyc1;->a:Lxc1;

    iget-boolean v12, v5, Lyc1;->b:Z

    iget-boolean v13, v1, Lyc1;->b:Z

    if-eqz v13, :cond_2c

    if-nez v12, :cond_2c

    goto :goto_23

    :cond_2c
    if-nez v13, :cond_2d

    if-eqz v12, :cond_2d

    goto :goto_22

    :cond_2d
    invoke-virtual {v4, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v12

    if-gez v12, :cond_2e

    goto :goto_23

    :cond_2e
    invoke-virtual {v4, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4

    if-lez v4, :cond_2f

    :goto_22
    move-object v5, v1

    :cond_2f
    :goto_23
    new-instance v1, LRA0;

    if-eqz v5, :cond_30

    iget-object v4, v5, Lyc1;->a:Lxc1;

    goto :goto_24

    :cond_30
    move-object v4, v7

    :goto_24
    if-eqz v5, :cond_31

    iget-boolean v5, v5, Lyc1;->b:Z

    const/4 v6, 0x1

    if-ne v5, v6, :cond_31

    const/4 v5, 0x1

    goto :goto_25

    :cond_31
    const/4 v5, 0x0

    :goto_25
    invoke-direct {v1, v4, v10, v3, v5}, LRA0;-><init>(Lxc1;Lh31;ZZ)V

    :goto_26
    iget-boolean v3, v1, LRA0;->d:Z

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual/range {v23 .. v23}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_32
    :goto_27
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3b

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-static {v11, v6}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Le2;

    if-eqz v6, :cond_3a

    iget-object v6, v6, Le2;->a:LxI0;

    if-eqz v6, :cond_3a

    invoke-static {v6}, LZT1;->d(LxI0;)Lxc1;

    move-result-object v10

    if-nez v10, :cond_34

    move-object v12, v6

    check-cast v12, LtI0;

    invoke-static {v12}, Lgw2;->x(LtI0;)LtI0;

    move-result-object v12

    if-eqz v12, :cond_33

    invoke-static {v12}, LZT1;->d(LxI0;)Lxc1;

    move-result-object v12

    goto :goto_28

    :cond_33
    move-object v12, v7

    goto :goto_28

    :cond_34
    move-object v12, v10

    :goto_28
    sget-object v13, LJA0;->a:Ljava/lang/String;

    invoke-virtual {v8, v6}, LvU1;->P(LxI0;)LKU1;

    move-result-object v13

    invoke-static {v13}, LZT1;->c(LKU1;)LSc0;

    move-result-object v13

    sget-object v14, LJA0;->k:Ljava/util/HashMap;

    invoke-virtual {v14, v13}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_35

    sget-object v13, Lh31;->a:Lh31;

    goto :goto_29

    :cond_35
    invoke-virtual {v8, v6}, LvU1;->v(LxI0;)LKU1;

    move-result-object v13

    invoke-static {v13}, LZT1;->c(LKU1;)LSc0;

    move-result-object v13

    sget-object v14, LJA0;->j:Ljava/util/HashMap;

    invoke-virtual {v14, v13}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_36

    sget-object v13, Lh31;->b:Lh31;

    goto :goto_29

    :cond_36
    move-object v13, v7

    :goto_29
    invoke-virtual {v8, v6}, LvU1;->o(LxI0;)Z

    move-result v14

    if-nez v14, :cond_38

    check-cast v6, LtI0;

    invoke-virtual {v6}, LtI0;->v0()Llk2;

    move-result-object v6

    instance-of v6, v6, LD91;

    if-eqz v6, :cond_37

    goto :goto_2a

    :cond_37
    const/4 v6, 0x0

    goto :goto_2b

    :cond_38
    :goto_2a
    const/4 v6, 0x1

    :goto_2b
    new-instance v14, LRA0;

    if-eq v12, v10, :cond_39

    const/4 v10, 0x1

    goto :goto_2c

    :cond_39
    const/4 v10, 0x0

    :goto_2c
    invoke-direct {v14, v12, v13, v6, v10}, LRA0;-><init>(Lxc1;Lh31;ZZ)V

    goto :goto_2d

    :cond_3a
    move-object v14, v7

    :goto_2d
    if-eqz v14, :cond_32

    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_27

    :cond_3b
    if-nez v11, :cond_3c

    if-eqz v22, :cond_3c

    const/4 v5, 0x1

    goto :goto_2e

    :cond_3c
    const/4 v5, 0x0

    :goto_2e
    if-nez v11, :cond_3d

    instance-of v6, v2, LMl2;

    if-eqz v6, :cond_3d

    move-object v6, v2

    check-cast v6, LMl2;

    iget-object v6, v6, LMl2;->k:LtI0;

    if-eqz v6, :cond_3d

    const/4 v6, 0x1

    goto :goto_2f

    :cond_3d
    const/4 v6, 0x0

    :goto_2f
    iget-object v8, v1, LRA0;->a:Lxc1;

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :cond_3e
    :goto_30
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_40

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LRA0;

    iget-boolean v14, v13, LRA0;->d:Z

    if-eqz v14, :cond_3f

    move-object v13, v7

    goto :goto_31

    :cond_3f
    iget-object v13, v13, LRA0;->a:Lxc1;

    :goto_31
    if-eqz v13, :cond_3e

    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_40
    invoke-static {v10}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v10

    if-eqz v3, :cond_41

    move-object v12, v7

    goto :goto_32

    :cond_41
    move-object v12, v8

    :goto_32
    sget-object v13, Lxc1;->a:Lxc1;

    if-ne v12, v13, :cond_42

    goto :goto_33

    :cond_42
    sget-object v13, Lxc1;->c:Lxc1;

    sget-object v14, Lxc1;->b:Lxc1;

    invoke-static {v10, v13, v14, v12, v5}, LIK1;->v0(Ljava/util/Set;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Z)Ljava/lang/Object;

    move-result-object v10

    move-object v13, v10

    check-cast v13, Lxc1;

    :goto_33
    if-nez v13, :cond_46

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :cond_43
    :goto_34
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_44

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LRA0;

    iget-object v14, v14, LRA0;->a:Lxc1;

    if-eqz v14, :cond_43

    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_34

    :cond_44
    invoke-static {v10}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v10

    sget-object v12, Lxc1;->a:Lxc1;

    if-ne v8, v12, :cond_45

    goto :goto_35

    :cond_45
    sget-object v12, Lxc1;->c:Lxc1;

    sget-object v14, Lxc1;->b:Lxc1;

    invoke-static {v10, v12, v14, v8, v5}, LIK1;->v0(Ljava/util/Set;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Z)Ljava/lang/Object;

    move-result-object v8

    move-object v12, v8

    check-cast v12, Lxc1;

    goto :goto_35

    :cond_46
    move-object v12, v13

    :goto_35
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_47
    :goto_36
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_48

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LRA0;

    iget-object v14, v14, LRA0;->b:Lh31;

    if-eqz v14, :cond_47

    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_36

    :cond_48
    invoke-static {v8}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v8

    sget-object v10, Lh31;->b:Lh31;

    sget-object v14, Lh31;->a:Lh31;

    iget-object v15, v1, LRA0;->b:Lh31;

    invoke-static {v8, v10, v14, v15, v5}, LIK1;->v0(Ljava/util/Set;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Z)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lh31;

    if-eqz v12, :cond_4a

    if-nez p5, :cond_4a

    if-eqz v6, :cond_49

    sget-object v6, Lxc1;->b:Lxc1;

    if-ne v12, v6, :cond_49

    goto :goto_37

    :cond_49
    move-object v10, v12

    goto :goto_38

    :cond_4a
    :goto_37
    move-object v10, v7

    :goto_38
    if-eqz v10, :cond_4b

    if-nez v13, :cond_4b

    const/4 v6, 0x1

    goto :goto_39

    :cond_4b
    const/4 v6, 0x0

    :goto_39
    sget-object v7, Lxc1;->c:Lxc1;

    if-ne v10, v7, :cond_4f

    if-ne v3, v6, :cond_4c

    iget-boolean v1, v1, LRA0;->c:Z

    if-eqz v1, :cond_4c

    goto :goto_3a

    :cond_4c
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4d

    goto :goto_3b

    :cond_4d
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRA0;

    iget-boolean v4, v3, LRA0;->d:Z

    if-ne v4, v6, :cond_4e

    iget-boolean v3, v3, LRA0;->c:Z

    if-eqz v3, :cond_4e

    :goto_3a
    const/4 v3, 0x1

    goto :goto_3c

    :cond_4f
    :goto_3b
    const/4 v3, 0x0

    :goto_3c
    new-instance v1, LRA0;

    invoke-direct {v1, v10, v5, v3, v6}, LRA0;-><init>(Lxc1;Lh31;ZZ)V

    aput-object v1, v9, v11

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v1, p2

    move/from16 v4, v18

    move-object/from16 v3, v20

    move/from16 v5, v22

    move-object/from16 v7, v23

    move-object/from16 v6, v24

    goto/16 :goto_3

    :cond_50
    new-instance v1, Ld2;

    move-object/from16 v2, p4

    const/4 v3, 0x1

    invoke-direct {v1, v3, v2, v9}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-boolean v0, v0, LZT1;->b:Z

    invoke-virtual/range {p2 .. p2}, LtI0;->v0()Llk2;

    move-result-object v2

    const/4 v12, 0x0

    invoke-static {v2, v1, v12, v0}, LX81;->m(Llk2;Ld2;IZ)Ldm;

    move-result-object v0

    iget-object v0, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v0, LtI0;

    return-object v0
.end method

.method public f(LTs;Ljava/util/Collection;)Ljava/util/ArrayList;
    .locals 26

    move-object/from16 v0, p1

    sget-object v1, LOF1;->m:LOF1;

    const-string v2, "c"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Lmt;

    instance-of v5, v7, LdA0;

    if-nez v5, :cond_0

    :goto_1
    move v13, v4

    goto/16 :goto_22

    :cond_0
    invoke-interface {v7}, Lmt;->b()I

    move-result v5

    const/4 v6, 0x2

    const/4 v15, 0x1

    if-ne v5, v6, :cond_1

    invoke-interface {v7}, Lmt;->a()Lmt;

    move-result-object v5

    invoke-interface {v5}, Lmt;->g()Ljava/util/Collection;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    if-ne v5, v15, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v7}, LyB2;->F(LlM;)Lzx;

    move-result-object v5

    if-nez v5, :cond_2

    move-object v5, v7

    check-cast v5, LA;

    invoke-virtual {v5}, LA;->getAnnotations()LUd;

    move-result-object v5

    goto :goto_6

    :cond_2
    instance-of v8, v5, LUK0;

    if-eqz v8, :cond_3

    check-cast v5, LUK0;

    goto :goto_2

    :cond_3
    const/4 v5, 0x0

    :goto_2
    if-eqz v5, :cond_4

    iget-object v5, v5, LUK0;->k:Lv42;

    invoke-virtual {v5}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    goto :goto_3

    :cond_4
    const/4 v5, 0x0

    :goto_3
    move-object v8, v5

    check-cast v8, Ljava/util/Collection;

    if-eqz v8, :cond_8

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_5

    goto :goto_5

    :cond_5
    check-cast v5, Ljava/lang/Iterable;

    new-instance v8, Ljava/util/ArrayList;

    invoke-static {v5, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_6

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LdF1;

    new-instance v10, LRK0;

    invoke-direct {v10, v0, v9, v15}, LRK0;-><init>(LTs;LdF1;Z)V

    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_6
    move-object v5, v7

    check-cast v5, LA;

    invoke-virtual {v5}, LA;->getAnnotations()LUd;

    move-result-object v5

    invoke-static {v5, v8}, Ltz;->d1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v5

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_7

    sget-object v5, LW81;->c:LTd;

    goto :goto_6

    :cond_7
    new-instance v8, LWd;

    const/4 v9, 0x0

    invoke-direct {v8, v5, v9}, LWd;-><init>(Ljava/util/List;I)V

    move-object v5, v8

    goto :goto_6

    :cond_8
    :goto_5
    move-object v5, v7

    check-cast v5, LA;

    invoke-virtual {v5}, LA;->getAnnotations()LUd;

    move-result-object v5

    :goto_6
    invoke-static {v0, v5}, LFB1;->U(LTs;LUd;)LTs;

    move-result-object v10

    instance-of v5, v7, LrA0;

    if-eqz v5, :cond_9

    move-object v5, v7

    check-cast v5, LBt1;

    iget-object v5, v5, LBt1;->x:LCt1;

    if-eqz v5, :cond_9

    iget-boolean v8, v5, Lut1;->f:Z

    if-nez v8, :cond_9

    move-object v8, v5

    goto :goto_7

    :cond_9
    move-object v8, v7

    :goto_7
    invoke-interface {v7}, Lkt;->I()LhK0;

    move-result-object v5

    if-eqz v5, :cond_d

    instance-of v5, v8, LWe0;

    if-eqz v5, :cond_a

    move-object v5, v8

    check-cast v5, LWe0;

    goto :goto_8

    :cond_a
    const/4 v5, 0x0

    :goto_8
    if-eqz v5, :cond_b

    sget-object v9, LoA0;->G:LaS;

    invoke-interface {v5, v9}, Lkt;->n(LaS;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LMl2;

    move-object/from16 v18, v5

    goto :goto_9

    :cond_b
    const/16 v18, 0x0

    :goto_9
    sget-object v24, LOF1;->j:LOF1;

    move-object/from16 v17, v7

    check-cast v17, LdA0;

    if-eqz v18, :cond_c

    move-object/from16 v5, v18

    check-cast v5, LA;

    invoke-virtual {v5}, LA;->getAnnotations()LUd;

    move-result-object v5

    invoke-static {v10, v5}, LFB1;->U(LTs;LUd;)LTs;

    move-result-object v5

    move-object/from16 v20, v5

    goto :goto_a

    :cond_c
    move-object/from16 v20, v10

    :goto_a
    sget-object v21, LMd;->c:LMd;

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object/from16 v16, p0

    invoke-virtual/range {v16 .. v24}, LTk1;->c(Lmt;Lkt;ZLTs;LMd;Ltg2;ZLkotlin/jvm/functions/Function1;)LtI0;

    move-result-object v5

    goto :goto_b

    :cond_d
    const/4 v5, 0x0

    :goto_b
    instance-of v9, v7, LoA0;

    if-eqz v9, :cond_e

    move-object v9, v7

    check-cast v9, LoA0;

    goto :goto_c

    :cond_e
    const/4 v9, 0x0

    :goto_c
    const/4 v11, 0x0

    if-eqz v9, :cond_12

    invoke-virtual {v9}, LoM;->f()LlM;

    move-result-object v12

    const-string v13, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    invoke-static {v12, v13}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Ldx;

    const/4 v13, 0x3

    invoke-static {v9, v13}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v9

    invoke-static {v12, v9}, LY51;->P(Ldx;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_12

    sget-object v12, LOq1;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v12, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LPq1;

    if-eqz v9, :cond_12

    iget-object v12, v9, LPq1;->c:Ljava/lang/String;

    if-eqz v12, :cond_10

    const-string v13, "2."

    invoke-static {v12, v13, v11}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v13

    if-ne v13, v15, :cond_f

    goto :goto_d

    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Check failed."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_10
    :goto_d
    if-nez v12, :cond_11

    goto :goto_e

    :cond_11
    iget-object v9, v9, LPq1;->d:LPq1;

    goto :goto_e

    :cond_12
    const/4 v9, 0x0

    :goto_e
    if-eqz v9, :cond_13

    iget-object v12, v9, LPq1;->b:Ljava/util/ArrayList;

    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    move-object v12, v7

    check-cast v12, LoA0;

    invoke-virtual {v12}, LYe0;->z()Ljava/util/List;

    move-result-object v12

    invoke-interface {v12}, Ljava/util/List;->size()I

    :cond_13
    iget-object v12, v0, LTs;->b:Ljava/lang/Object;

    check-cast v12, LsA0;

    iget-object v12, v12, LsA0;->v:LiV1;

    const-string v13, "javaTypeEnhancementState"

    invoke-static {v12, v13}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v12, v12, LiV1;->d:Ljava/lang/Object;

    check-cast v12, LH;

    sget-object v13, LpA0;->a:LRc0;

    invoke-virtual {v12, v13}, LH;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    sget-object v13, LiH1;->d:LiH1;

    if-ne v12, v13, :cond_14

    instance-of v12, v7, LWe0;

    if-eqz v12, :cond_15

    sget-object v12, LoA0;->H:LaS;

    invoke-interface {v7, v12}, Lkt;->n(LaS;)Ljava/lang/Object;

    move-result-object v12

    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v12, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_15

    move/from16 v23, v15

    goto :goto_f

    :cond_14
    iget-object v12, v10, LTs;->b:Ljava/lang/Object;

    check-cast v12, LsA0;

    iget-object v12, v12, LsA0;->t:LyV0;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_15
    move/from16 v23, v11

    :goto_f
    invoke-interface {v8}, Lkt;->z()Ljava/util/List;

    move-result-object v12

    const-string v13, "getValueParameters(...)"

    invoke-static {v12, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Ljava/lang/Iterable;

    new-instance v14, Ljava/util/ArrayList;

    invoke-static {v12, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v14, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_10
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_18

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LMl2;

    if-eqz v9, :cond_16

    iget-object v11, v9, LPq1;->b:Ljava/util/ArrayList;

    iget v4, v12, LMl2;->g:I

    invoke-static {v4, v11}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ltg2;

    move-object/from16 v22, v4

    goto :goto_11

    :cond_16
    const/16 v22, 0x0

    :goto_11
    new-instance v4, LH;

    const/16 v11, 0x1d

    invoke-direct {v4, v12, v11}, LH;-><init>(Ljava/lang/Object;I)V

    move-object/from16 v17, v7

    check-cast v17, LdA0;

    if-eqz v12, :cond_17

    move-object v11, v12

    check-cast v11, LA;

    invoke-virtual {v11}, LA;->getAnnotations()LUd;

    move-result-object v11

    invoke-static {v10, v11}, LFB1;->U(LTs;LUd;)LTs;

    move-result-object v11

    move-object/from16 v20, v11

    goto :goto_12

    :cond_17
    move-object/from16 v20, v10

    :goto_12
    sget-object v21, LMd;->c:LMd;

    const/16 v19, 0x0

    move-object/from16 v16, p0

    move-object/from16 v24, v4

    move-object/from16 v18, v12

    invoke-virtual/range {v16 .. v24}, LTk1;->c(Lmt;Lkt;ZLTs;LMd;Ltg2;ZLkotlin/jvm/functions/Function1;)LtI0;

    move-result-object v4

    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/16 v4, 0xa

    const/4 v11, 0x0

    goto :goto_10

    :cond_18
    instance-of v4, v7, Lzt1;

    if-eqz v4, :cond_19

    move-object v4, v7

    check-cast v4, Lzt1;

    goto :goto_13

    :cond_19
    const/4 v4, 0x0

    :goto_13
    if-eqz v4, :cond_1a

    invoke-static {v4}, LC90;->Q(Lzt1;)Z

    move-result v4

    if-ne v4, v15, :cond_1a

    sget-object v4, LMd;->d:LMd;

    :goto_14
    move-object v11, v4

    goto :goto_15

    :cond_1a
    sget-object v4, LMd;->b:LMd;

    goto :goto_14

    :goto_15
    if-eqz v9, :cond_1b

    iget-object v4, v9, LPq1;->a:Ltg2;

    move-object v12, v4

    :goto_16
    move-object v4, v14

    goto :goto_17

    :cond_1b
    const/4 v12, 0x0

    goto :goto_16

    :goto_17
    sget-object v14, LOF1;->k:LOF1;

    move-object v6, v13

    const/4 v13, 0x0

    const/4 v9, 0x1

    move-object/from16 p2, v4

    move-object v15, v6

    const/4 v4, 0x0

    const/16 v25, 0x0

    move-object/from16 v6, p0

    invoke-virtual/range {v6 .. v14}, LTk1;->c(Lmt;Lkt;ZLTs;LMd;Ltg2;ZLkotlin/jvm/functions/Function1;)LtI0;

    move-result-object v8

    invoke-interface {v7}, Lkt;->getReturnType()LtI0;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v6, v1, v4}, LUg2;->c(LtI0;Lkotlin/jvm/functions/Function1;LyW1;)Z

    move-result v6

    const-string v9, "getType(...)"

    if-nez v6, :cond_21

    invoke-interface {v7}, Lkt;->I()LhK0;

    move-result-object v6

    if-eqz v6, :cond_1c

    invoke-virtual {v6}, LhK0;->getType()LtI0;

    move-result-object v6

    invoke-static {v6, v1, v4}, LUg2;->c(LtI0;Lkotlin/jvm/functions/Function1;LyW1;)Z

    move-result v11

    goto :goto_18

    :cond_1c
    move/from16 v11, v25

    :goto_18
    if-nez v11, :cond_21

    invoke-interface {v7}, Lkt;->z()Ljava/util/List;

    move-result-object v6

    invoke-static {v6, v15}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/Iterable;

    instance-of v10, v6, Ljava/util/Collection;

    if-eqz v10, :cond_1e

    move-object v10, v6

    check-cast v10, Ljava/util/Collection;

    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_1e

    :cond_1d
    move/from16 v11, v25

    goto :goto_19

    :cond_1e
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1d

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LMl2;

    check-cast v10, LQl2;

    invoke-virtual {v10}, LQl2;->getType()LtI0;

    move-result-object v10

    invoke-static {v10, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v10, v1, v4}, LUg2;->c(LtI0;Lkotlin/jvm/functions/Function1;LyW1;)Z

    move-result v10

    if-eqz v10, :cond_1f

    const/4 v11, 0x1

    :goto_19
    if-eqz v11, :cond_20

    goto :goto_1a

    :cond_20
    move/from16 v11, v25

    goto :goto_1b

    :cond_21
    :goto_1a
    const/4 v11, 0x1

    :goto_1b
    if-eqz v11, :cond_22

    sget-object v6, LHP;->g:LaS;

    new-instance v10, LmR;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v6, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v6, v11

    goto :goto_1c

    :cond_22
    move-object v6, v4

    :goto_1c
    if-nez v5, :cond_28

    if-nez v8, :cond_28

    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_24

    :cond_23
    move/from16 v15, v25

    goto :goto_1e

    :cond_24
    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_25
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_23

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LtI0;

    if-eqz v11, :cond_26

    const/4 v11, 0x1

    goto :goto_1d

    :cond_26
    move/from16 v11, v25

    :goto_1d
    if-eqz v11, :cond_25

    const/4 v15, 0x1

    :goto_1e
    if-nez v15, :cond_28

    if-eqz v6, :cond_27

    goto :goto_1f

    :cond_27
    const/16 v13, 0xa

    goto :goto_22

    :cond_28
    :goto_1f
    move-object v10, v7

    check-cast v10, LdA0;

    if-nez v5, :cond_2a

    invoke-interface {v7}, Lkt;->I()LhK0;

    move-result-object v5

    if-eqz v5, :cond_29

    invoke-virtual {v5}, LhK0;->getType()LtI0;

    move-result-object v5

    goto :goto_20

    :cond_29
    move-object v5, v4

    :cond_2a
    :goto_20
    new-instance v11, Ljava/util/ArrayList;

    move-object/from16 v12, p2

    const/16 v13, 0xa

    invoke-static {v12, v13}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v14

    invoke-direct {v11, v14}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    move/from16 v14, v25

    :goto_21
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_2d

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    add-int/lit8 v16, v14, 0x1

    if-ltz v14, :cond_2c

    check-cast v15, LtI0;

    if-nez v15, :cond_2b

    invoke-interface {v7}, Lkt;->z()Ljava/util/List;

    move-result-object v15

    invoke-interface {v15, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LMl2;

    check-cast v14, LQl2;

    invoke-virtual {v14}, LQl2;->getType()LtI0;

    move-result-object v15

    invoke-static {v15, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_2b
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v14, v16

    goto :goto_21

    :cond_2c
    invoke-static {}, LUv2;->p0()V

    throw v4

    :cond_2d
    if-nez v8, :cond_2e

    invoke-interface {v7}, Lkt;->getReturnType()LtI0;

    move-result-object v8

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    :cond_2e
    invoke-interface {v10, v5, v11, v8, v6}, LdA0;->q0(LtI0;Ljava/util/ArrayList;LtI0;Lkotlin/Pair;)LdA0;

    move-result-object v7

    :goto_22
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v4, v13

    goto/16 :goto_0

    :cond_2f
    return-object v3
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    iget v0, p0, LTk1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "topWillDisappear"

    return-object v0

    :pswitch_0
    const-string v0, "topDismiss"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public h()Ljava/lang/String;
    .locals 1

    iget v0, p0, LTk1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "onWillDisappear"

    return-object v0

    :pswitch_0
    const-string v0, "onDismiss"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public i(Landroid/media/MediaMetadataRetriever;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Ljava/nio/ByteBuffer;

    new-instance v0, LMm2;

    invoke-direct {v0, p2}, LMm2;-><init>(Ljava/nio/ByteBuffer;)V

    invoke-virtual {p1, v0}, Landroid/media/MediaMetadataRetriever;->setDataSource(Landroid/media/MediaDataSource;)V

    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    const-string v0, "@ GeofenceHelper::registerBigGeofence::onFailure"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LTk1;->a:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_0
    const-string v0, "NULL_VALUE"

    return-object v0

    :sswitch_1
    const-string v0, "ReusedSlotId"

    return-object v0

    :sswitch_data_0
    .sparse-switch
        0x6 -> :sswitch_1
        0xa -> :sswitch_0
    .end sparse-switch
.end method
