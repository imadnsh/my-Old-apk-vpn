.class public final LkV0;
.super LwP;
.source "SourceFile"


# instance fields
.field public final c:Z


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/MainApplication;)V
    .locals 0

    invoke-direct {p0, p1}, LUA1;-><init>(Landroid/app/Application;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LkV0;->c:Z

    return-void
.end method


# virtual methods
.method public final d()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final f()Z
    .locals 1

    iget-boolean v0, p0, LkV0;->c:Z

    return v0
.end method

.method public final getJSMainModuleName()Ljava/lang/String;
    .locals 1

    const-string v0, ".expo/.virtual-metro-entry"

    return-object v0
.end method

.method public final getPackages()Ljava/util/List;
    .locals 45

    new-instance v0, Ljava/util/ArrayList;

    new-instance v1, LnV0;

    invoke-direct {v1}, LnV0;-><init>()V

    new-instance v2, Lx6;

    const/4 v3, 0x7

    invoke-direct {v2, v3}, Lx6;-><init>(I)V

    new-instance v4, Lx6;

    const/16 v5, 0x8

    invoke-direct {v4, v5}, Lx6;-><init>(I)V

    new-instance v6, Lx6;

    const/16 v7, 0xa

    invoke-direct {v6, v7}, Lx6;-><init>(I)V

    new-instance v8, Lx6;

    const/16 v9, 0x9

    invoke-direct {v8, v9}, Lx6;-><init>(I)V

    new-instance v10, LXz0;

    const/4 v11, 0x2

    invoke-direct {v10, v11}, LXz0;-><init>(I)V

    new-instance v12, Lx6;

    const/4 v13, 0x5

    invoke-direct {v12, v13}, Lx6;-><init>(I)V

    new-instance v14, Lx6;

    const/4 v15, 0x6

    invoke-direct {v14, v15}, Lx6;-><init>(I)V

    move/from16 v16, v3

    new-instance v3, LXz0;

    invoke-direct {v3, v15}, LXz0;-><init>(I)V

    move/from16 v17, v5

    new-instance v5, LXz0;

    move/from16 v18, v7

    const/4 v7, 0x4

    invoke-direct {v5, v7}, LXz0;-><init>(I)V

    new-instance v19, LD40;

    invoke-direct/range {v19 .. v19}, LD40;-><init>()V

    move/from16 v20, v9

    new-instance v9, LXz0;

    move/from16 v21, v15

    const/4 v15, 0x0

    invoke-direct {v9, v15}, LXz0;-><init>(I)V

    new-instance v13, Lx6;

    const/4 v7, 0x3

    invoke-direct {v13, v7}, Lx6;-><init>(I)V

    new-instance v24, Lcom/adapty/react/AdaptyPackage;

    invoke-direct/range {v24 .. v24}, Lcom/adapty/react/AdaptyPackage;-><init>()V

    new-instance v11, Lx6;

    invoke-direct {v11, v15}, Lx6;-><init>(I)V

    new-instance v26, Lcom/applovin/reactnative/AppLovinMAXPackage;

    invoke-direct/range {v26 .. v26}, Lcom/applovin/reactnative/AppLovinMAXPackage;-><init>()V

    new-instance v15, LbZ;

    invoke-direct {v15, v7}, LbZ;-><init>(I)V

    new-instance v7, LbZ;

    move-object/from16 v29, v1

    const/4 v1, 0x0

    invoke-direct {v7, v1}, LbZ;-><init>(I)V

    new-instance v1, LLw1;

    invoke-direct {v1}, LLw1;-><init>()V

    move-object/from16 v30, v1

    new-instance v1, LbZ;

    move-object/from16 v31, v2

    const/4 v2, 0x1

    invoke-direct {v1, v2}, LbZ;-><init>(I)V

    new-instance v2, Lx6;

    move-object/from16 v33, v1

    const/4 v1, 0x2

    invoke-direct {v2, v1}, Lx6;-><init>(I)V

    new-instance v34, LO81;

    invoke-direct/range {v34 .. v34}, Ljava/lang/Object;-><init>()V

    move-object/from16 v35, v2

    new-instance v2, LbZ;

    invoke-direct {v2, v1}, LbZ;-><init>(I)V

    new-instance v1, LbB1;

    invoke-direct {v1}, LbB1;-><init>()V

    move-object/from16 v36, v1

    new-instance v1, Lx6;

    move-object/from16 v37, v2

    const/4 v2, 0x4

    invoke-direct {v1, v2}, Lx6;-><init>(I)V

    new-instance v38, Lcom/swmansion/reanimated/ReanimatedPackage;

    invoke-direct/range {v38 .. v38}, Lcom/swmansion/reanimated/ReanimatedPackage;-><init>()V

    new-instance v2, LbZ;

    move-object/from16 v39, v1

    const/4 v1, 0x5

    invoke-direct {v2, v1}, LbZ;-><init>(I)V

    new-instance v1, LbZ;

    move-object/from16 v40, v2

    const/4 v2, 0x4

    invoke-direct {v1, v2}, LbZ;-><init>(I)V

    new-instance v2, LXz0;

    move-object/from16 v41, v1

    const/4 v1, 0x3

    invoke-direct {v2, v1}, LXz0;-><init>(I)V

    new-instance v1, Lcom/horcrux/svg/SvgPackage;

    invoke-direct {v1}, Lcom/horcrux/svg/SvgPackage;-><init>()V

    move-object/from16 v42, v1

    new-instance v1, LXz0;

    move-object/from16 v43, v2

    const/4 v2, 0x5

    invoke-direct {v1, v2}, LXz0;-><init>(I)V

    move/from16 v22, v2

    new-instance v2, LXz0;

    move-object/from16 v44, v1

    const/4 v1, 0x1

    invoke-direct {v2, v1}, LXz0;-><init>(I)V

    move/from16 v32, v1

    const/16 v1, 0x20

    new-array v1, v1, [LmB1;

    const/16 v27, 0x0

    aput-object v29, v1, v27

    aput-object v31, v1, v32

    const/16 v25, 0x2

    aput-object v4, v1, v25

    const/16 v28, 0x3

    aput-object v6, v1, v28

    const/16 v23, 0x4

    aput-object v8, v1, v23

    aput-object v10, v1, v22

    aput-object v12, v1, v21

    aput-object v14, v1, v16

    aput-object v3, v1, v17

    aput-object v5, v1, v20

    aput-object v19, v1, v18

    const/16 v3, 0xb

    aput-object v9, v1, v3

    const/16 v3, 0xc

    aput-object v13, v1, v3

    const/16 v3, 0xd

    aput-object v24, v1, v3

    const/16 v3, 0xe

    aput-object v11, v1, v3

    const/16 v3, 0xf

    aput-object v26, v1, v3

    const/16 v3, 0x10

    aput-object v15, v1, v3

    const/16 v3, 0x11

    aput-object v7, v1, v3

    const/16 v3, 0x12

    aput-object v30, v1, v3

    const/16 v3, 0x13

    aput-object v33, v1, v3

    const/16 v3, 0x14

    aput-object v35, v1, v3

    const/16 v3, 0x15

    aput-object v34, v1, v3

    const/16 v3, 0x16

    aput-object v37, v1, v3

    const/16 v3, 0x17

    aput-object v36, v1, v3

    const/16 v3, 0x18

    aput-object v39, v1, v3

    const/16 v3, 0x19

    aput-object v38, v1, v3

    const/16 v3, 0x1a

    aput-object v40, v1, v3

    const/16 v3, 0x1b

    aput-object v41, v1, v3

    const/16 v3, 0x1c

    aput-object v43, v1, v3

    const/16 v3, 0x1d

    aput-object v42, v1, v3

    const/16 v3, 0x1e

    aput-object v44, v1, v3

    const/16 v3, 0x1f

    aput-object v2, v1, v3

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v1, Lx6;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lx6;-><init>(I)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, LM30;

    invoke-direct {v1}, LM30;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0
.end method
