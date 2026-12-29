.class public abstract Lug1;
.super Lqh2;
.source "SourceFile"


# static fields
.field public static final d:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 35

    new-instance v1, Lnw;

    sget-object v0, Lvg1;->i:Lo41;

    sget-object v2, LXY0;->e:LXY0;

    new-instance v3, LJl2;

    const/4 v4, 0x1

    invoke-direct {v3, v4}, LJl2;-><init>(I)V

    const/4 v5, 0x2

    new-array v6, v5, [Lhw;

    const/4 v7, 0x0

    aput-object v2, v6, v7

    aput-object v3, v6, v4

    invoke-direct {v1, v0, v6}, Lnw;-><init>(Lo41;[Lhw;)V

    move-object v0, v2

    new-instance v2, Lnw;

    sget-object v3, Lvg1;->j:Lo41;

    new-instance v6, LJl2;

    invoke-direct {v6, v5}, LJl2;-><init>(I)V

    new-array v8, v5, [Lhw;

    aput-object v0, v8, v7

    aput-object v6, v8, v4

    sget-object v6, LC10;->w:LC10;

    invoke-direct {v2, v3, v8, v6}, Lnw;-><init>(Lo41;[Lhw;Lkotlin/jvm/functions/Function1;)V

    new-instance v3, Lnw;

    sget-object v6, Lvg1;->a:Lo41;

    sget-object v8, Lrz0;->c:Lrz0;

    new-instance v9, LJl2;

    invoke-direct {v9, v5}, LJl2;-><init>(I)V

    sget-object v10, Lrz0;->b:Lrz0;

    const/4 v11, 0x4

    new-array v12, v11, [Lhw;

    aput-object v0, v12, v7

    aput-object v8, v12, v4

    aput-object v9, v12, v5

    const/4 v9, 0x3

    aput-object v10, v12, v9

    invoke-direct {v3, v6, v12}, Lnw;-><init>(Lo41;[Lhw;)V

    new-instance v6, Lnw;

    sget-object v12, Lvg1;->b:Lo41;

    new-instance v13, LJl2;

    invoke-direct {v13, v9}, LJl2;-><init>(I)V

    new-array v14, v11, [Lhw;

    aput-object v0, v14, v7

    aput-object v8, v14, v4

    aput-object v13, v14, v5

    aput-object v10, v14, v9

    invoke-direct {v6, v12, v14}, Lnw;-><init>(Lo41;[Lhw;)V

    new-instance v12, Lnw;

    sget-object v13, Lvg1;->c:Lo41;

    new-instance v14, LJl2;

    invoke-direct {v14}, LJl2;-><init>()V

    new-array v15, v11, [Lhw;

    aput-object v0, v15, v7

    aput-object v8, v15, v4

    aput-object v14, v15, v5

    aput-object v10, v15, v9

    invoke-direct {v12, v13, v15}, Lnw;-><init>(Lo41;[Lhw;)V

    move-object v10, v6

    new-instance v6, Lnw;

    sget-object v13, Lvg1;->g:Lo41;

    new-array v14, v4, [Lhw;

    aput-object v0, v14, v7

    invoke-direct {v6, v13, v14}, Lnw;-><init>(Lo41;[Lhw;)V

    move v13, v7

    new-instance v7, Lnw;

    sget-object v14, Lvg1;->f:Lo41;

    sget-object v15, LKl2;->e:LKl2;

    sget-object v16, LwI1;->c:LwI1;

    move/from16 v17, v13

    new-array v13, v11, [Lhw;

    aput-object v0, v13, v17

    aput-object v15, v13, v4

    aput-object v8, v13, v5

    aput-object v16, v13, v9

    invoke-direct {v7, v14, v13}, Lnw;-><init>(Lo41;[Lhw;)V

    move-object v13, v8

    new-instance v8, Lnw;

    sget-object v14, Lvg1;->h:Lo41;

    sget-object v18, LKl2;->d:LKl2;

    new-array v11, v5, [Lhw;

    aput-object v0, v11, v17

    aput-object v18, v11, v4

    invoke-direct {v8, v14, v11}, Lnw;-><init>(Lo41;[Lhw;)V

    new-instance v11, Lnw;

    sget-object v14, Lvg1;->k:Lo41;

    move/from16 v20, v4

    new-array v4, v5, [Lhw;

    aput-object v0, v4, v17

    aput-object v18, v4, v20

    invoke-direct {v11, v14, v4}, Lnw;-><init>(Lo41;[Lhw;)V

    move-object v4, v10

    new-instance v10, Lnw;

    sget-object v14, Lvg1;->l:Lo41;

    move/from16 v21, v5

    new-array v5, v9, [Lhw;

    aput-object v0, v5, v17

    aput-object v18, v5, v20

    aput-object v16, v5, v21

    invoke-direct {v10, v14, v5}, Lnw;-><init>(Lo41;[Lhw;)V

    move-object v5, v11

    new-instance v11, Lnw;

    sget-object v14, Lvg1;->p:Lo41;

    move-object/from16 v16, v0

    new-array v0, v9, [Lhw;

    aput-object v16, v0, v17

    aput-object v15, v0, v20

    aput-object v13, v0, v21

    invoke-direct {v11, v14, v0}, Lnw;-><init>(Lo41;[Lhw;)V

    move-object v0, v5

    move-object v5, v12

    new-instance v12, Lnw;

    sget-object v14, Lvg1;->q:Lo41;

    move-object/from16 v22, v0

    new-array v0, v9, [Lhw;

    aput-object v16, v0, v17

    aput-object v15, v0, v20

    aput-object v13, v0, v21

    invoke-direct {v12, v14, v0}, Lnw;-><init>(Lo41;[Lhw;)V

    move-object v0, v13

    new-instance v13, Lnw;

    sget-object v14, Lvg1;->d:Lo41;

    move/from16 v23, v9

    move/from16 v9, v20

    move-object/from16 v20, v0

    new-array v0, v9, [Lhw;

    sget-object v24, LXY0;->d:LXY0;

    aput-object v24, v0, v17

    move/from16 v24, v9

    sget-object v9, LC10;->x:LC10;

    invoke-direct {v13, v14, v0, v9}, Lnw;-><init>(Lo41;[Lhw;Lkotlin/jvm/functions/Function1;)V

    new-instance v14, Lnw;

    sget-object v0, Lvg1;->e:Lo41;

    move-object/from16 v25, v1

    const/4 v9, 0x4

    new-array v1, v9, [Lhw;

    aput-object v16, v1, v17

    sget-object v9, LxI1;->c:LxI1;

    aput-object v9, v1, v24

    aput-object v15, v1, v21

    aput-object v20, v1, v23

    invoke-direct {v14, v0, v1}, Lnw;-><init>(Lo41;[Lhw;)V

    move-object v0, v15

    new-instance v15, Lnw;

    sget-object v1, Lvg1;->s:Ljava/util/Set;

    check-cast v1, Ljava/util/Collection;

    move-object/from16 v26, v0

    move/from16 v9, v23

    new-array v0, v9, [Lhw;

    aput-object v16, v0, v17

    aput-object v26, v0, v24

    aput-object v20, v0, v21

    invoke-direct {v15, v1, v0}, Lnw;-><init>(Ljava/util/Collection;[Lhw;)V

    new-instance v0, Lnw;

    sget-object v1, Lvg1;->r:Ljava/util/Set;

    check-cast v1, Ljava/util/Collection;

    move-object/from16 v27, v2

    move/from16 v9, v21

    new-array v2, v9, [Lhw;

    aput-object v16, v2, v17

    aput-object v18, v2, v24

    invoke-direct {v0, v1, v2}, Lnw;-><init>(Ljava/util/Collection;[Lhw;)V

    new-instance v1, Lnw;

    sget-object v2, Lvg1;->n:Lo41;

    sget-object v9, Lvg1;->o:Lo41;

    filled-new-array {v2, v9}, [Lo41;

    move-result-object v2

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/util/Collection;

    move/from16 v9, v24

    move-object/from16 v24, v0

    new-array v0, v9, [Lhw;

    aput-object v16, v0, v17

    move/from16 v28, v9

    sget-object v9, LC10;->y:LC10;

    invoke-direct {v1, v2, v0, v9}, Lnw;-><init>(Ljava/util/Collection;[Lhw;Lkotlin/jvm/functions/Function1;)V

    new-instance v0, Lnw;

    sget-object v2, Lvg1;->t:Ljava/util/Set;

    check-cast v2, Ljava/util/Collection;

    const/4 v9, 0x4

    new-array v9, v9, [Lhw;

    aput-object v16, v9, v17

    sget-object v19, LyI1;->c:LyI1;

    aput-object v19, v9, v28

    move-object/from16 v19, v1

    const/4 v1, 0x2

    aput-object v26, v9, v1

    const/16 v23, 0x3

    aput-object v20, v9, v23

    invoke-direct {v0, v2, v9}, Lnw;-><init>(Ljava/util/Collection;[Lhw;)V

    new-instance v29, Lnw;

    sget-object v2, Lvg1;->m:LcG1;

    new-array v9, v1, [Lhw;

    aput-object v16, v9, v17

    aput-object v18, v9, v28

    sget-object v33, LHd;->l:LHd;

    move-object/from16 v18, v0

    const-string v0, "regex"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v9, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v34, v0

    check-cast v34, [Lhw;

    const/16 v30, 0x0

    const/16 v32, 0x0

    move-object/from16 v31, v2

    invoke-direct/range {v29 .. v34}, Lnw;-><init>(Lo41;LcG1;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;[Lhw;)V

    move-object/from16 v17, v19

    move-object/from16 v9, v22

    move-object/from16 v16, v24

    move-object/from16 v1, v25

    move-object/from16 v2, v27

    move-object/from16 v19, v29

    filled-new-array/range {v1 .. v19}, [Lnw;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lug1;->d:Ljava/util/List;

    return-void
.end method
