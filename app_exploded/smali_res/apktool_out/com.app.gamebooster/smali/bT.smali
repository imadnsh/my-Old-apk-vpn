.class public final LbT;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0002\u0007\u0008B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\t"
    }
    d2 = {
        "LbT;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "XS",
        "Z81",
        "expo-device_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ln11;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lq11;
    .locals 28

    move-object/from16 v1, p0

    const-class v0, Ljava/lang/Double;

    const-class v2, Ljava/lang/Boolean;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-class v4, LbT;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ".ModuleDefinition"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "[ExpoModulesCore] "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v3, LXw;

    const/4 v4, 0x0

    invoke-direct {v3, v1, v4}, LXw;-><init>(Ln11;Z)V

    iget-object v5, v3, LXw;->f:Ljava/util/LinkedHashMap;

    iget-object v6, v3, LXw;->i:Ljava/util/LinkedHashMap;

    const-string v7, "ExpoDevice"

    iput-object v7, v3, LXw;->k:Ljava/lang/String;

    const-string v7, "isDevice"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LaT;

    invoke-direct {v9, v4}, LaT;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "brand"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LaT;

    const/4 v10, 0x1

    invoke-direct {v9, v10}, LaT;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "manufacturer"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LaT;

    const/4 v11, 0x2

    invoke-direct {v9, v11}, LaT;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "modelName"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LaT;

    const/4 v12, 0x3

    invoke-direct {v9, v12}, LaT;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "designName"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LaT;

    const/4 v13, 0x4

    invoke-direct {v9, v13}, LaT;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "productName"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LaT;

    const/4 v14, 0x5

    invoke-direct {v9, v14}, LaT;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "deviceYearClass"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LZS;

    invoke-direct {v9, v1, v11}, LZS;-><init>(LbT;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "totalMemory"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LZS;

    invoke-direct {v9, v1, v12}, LZS;-><init>(LbT;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "deviceType"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LZS;

    invoke-direct {v9, v1, v13}, LZS;-><init>(LbT;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "supportedCpuArchitectures"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lh61;

    const/16 v15, 0x18

    invoke-direct {v9, v15}, Lh61;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "osName"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LZS;

    invoke-direct {v9, v1, v4}, LZS;-><init>(LbT;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "osVersion"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lh61;

    const/16 v15, 0x19

    invoke-direct {v9, v15}, Lh61;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "osBuildId"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lh61;

    const/16 v15, 0x1a

    invoke-direct {v9, v15}, Lh61;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "osInternalBuildId"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lh61;

    const/16 v15, 0x1b

    invoke-direct {v9, v15}, Lh61;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "osBuildFingerprint"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lh61;

    const/16 v15, 0x1c

    invoke-direct {v9, v15}, Lh61;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "platformApiLevel"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lh61;

    const/16 v15, 0x1d

    invoke-direct {v9, v15}, Lh61;-><init>(I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "deviceName"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, LZS;

    invoke-direct {v9, v1, v10}, LZS;-><init>(LbT;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v16, "getDeviceTypeAsync"

    new-array v6, v4, [Lje;

    new-instance v7, LYS;

    invoke-direct {v7, v1, v4}, LYS;-><init>(LbT;I)V

    const-class v8, Ljava/lang/Integer;

    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v11, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v10, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    sget-object v14, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const-class v13, Ljava/lang/String;

    if-eqz v15, :cond_0

    :try_start_1
    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x3

    move-object/from16 v17, v6

    move-object/from16 v18, v7

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_0
    move-object/from16 v6, v16

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_e

    :cond_0
    move-object/from16 v17, v6

    move-object/from16 v18, v7

    invoke-virtual {v8, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_1
    invoke-virtual {v8, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x1

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_2
    invoke-virtual {v8, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x2

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_3
    invoke-virtual {v8, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x4

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v6, v16

    goto :goto_1

    :cond_4
    move-object/from16 v6, v16

    move-object/from16 v7, v17

    move-object/from16 v8, v18

    new-instance v15, LIi;

    invoke-direct {v15, v6, v7, v8}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_1
    invoke-interface {v5, v6, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v23, "getUptimeAsync"

    new-array v6, v4, [Lje;

    new-instance v7, LMH;

    invoke-direct {v7, v12}, LMH;-><init>(I)V

    invoke-virtual {v0, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_5

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x3

    move-object/from16 v24, v6

    move-object/from16 v25, v7

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_2
    move-object/from16 v15, v22

    move-object/from16 v6, v23

    goto :goto_3

    :cond_5
    move-object/from16 v24, v6

    move-object/from16 v25, v7

    invoke-virtual {v0, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x0

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_6
    invoke-virtual {v0, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x1

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_7
    invoke-virtual {v0, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x2

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_8
    invoke-virtual {v0, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_9

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x4

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v6, v23

    move-object/from16 v15, v22

    goto :goto_3

    :cond_9
    move-object/from16 v6, v23

    move-object/from16 v7, v24

    move-object/from16 v8, v25

    new-instance v15, LIi;

    invoke-direct {v15, v6, v7, v8}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_3
    invoke-interface {v5, v6, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v23, "getMaxMemoryAsync"

    new-array v6, v4, [Lje;

    new-instance v7, LMH;

    const/4 v8, 0x4

    invoke-direct {v7, v8}, LMH;-><init>(I)V

    invoke-virtual {v0, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_a

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x3

    move-object/from16 v24, v6

    move-object/from16 v25, v7

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_4
    move-object/from16 v8, v22

    move-object/from16 v0, v23

    goto :goto_5

    :cond_a
    move-object/from16 v24, v6

    move-object/from16 v25, v7

    invoke-virtual {v0, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_b

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x0

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_4

    :cond_b
    invoke-virtual {v0, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_c

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x1

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_4

    :cond_c
    invoke-virtual {v0, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_d

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x2

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_4

    :cond_d
    invoke-virtual {v0, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x4

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v23

    move-object/from16 v8, v22

    goto :goto_5

    :cond_e
    move-object/from16 v0, v23

    move-object/from16 v6, v24

    move-object/from16 v7, v25

    new-instance v8, LIi;

    invoke-direct {v8, v0, v6, v7}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_5
    invoke-interface {v5, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v16, "isRootedExperimentalAsync"

    new-array v0, v4, [Lje;

    new-instance v6, LMH;

    const/4 v7, 0x5

    invoke-direct {v6, v7}, LMH;-><init>(I)V

    invoke-virtual {v2, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_f

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x3

    move-object/from16 v17, v0

    move-object/from16 v18, v6

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_6
    move-object/from16 v0, v16

    goto :goto_7

    :cond_f
    move-object/from16 v17, v0

    move-object/from16 v18, v6

    invoke-virtual {v2, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_6

    :cond_10
    invoke-virtual {v2, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x1

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_6

    :cond_11
    invoke-virtual {v2, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x2

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_6

    :cond_12
    invoke-virtual {v2, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x4

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v16

    goto :goto_7

    :cond_13
    move-object/from16 v0, v16

    move-object/from16 v6, v17

    move-object/from16 v7, v18

    new-instance v15, LIi;

    invoke-direct {v15, v0, v6, v7}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_7
    invoke-interface {v5, v0, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v23, "isSideLoadingEnabledAsync"

    new-array v0, v4, [Lje;

    new-instance v6, LYS;

    const/4 v7, 0x1

    invoke-direct {v6, v1, v7}, LYS;-><init>(LbT;I)V

    invoke-virtual {v2, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_14

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x3

    move-object/from16 v24, v0

    move-object/from16 v25, v6

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_8
    move-object/from16 v8, v22

    move-object/from16 v0, v23

    goto :goto_9

    :cond_14
    move-object/from16 v24, v0

    move-object/from16 v25, v6

    invoke-virtual {v2, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x0

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_8

    :cond_15
    invoke-virtual {v2, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x1

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_8

    :cond_16
    invoke-virtual {v2, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_17

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x2

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_8

    :cond_17
    invoke-virtual {v2, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_18

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x4

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v23

    move-object/from16 v8, v22

    goto :goto_9

    :cond_18
    move-object/from16 v0, v23

    move-object/from16 v6, v24

    move-object/from16 v7, v25

    new-instance v8, LIi;

    invoke-direct {v8, v0, v6, v7}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_9
    invoke-interface {v5, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v16, "getPlatformFeaturesAsync"

    new-array v0, v4, [Lje;

    new-instance v6, LYS;

    const/4 v7, 0x2

    invoke-direct {v6, v1, v7}, LYS;-><init>(LbT;I)V

    const-class v7, Ljava/util/List;

    invoke-virtual {v7, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_19

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x3

    move-object/from16 v17, v0

    move-object/from16 v18, v6

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_a
    move-object/from16 v0, v16

    goto :goto_b

    :cond_19
    move-object/from16 v17, v0

    move-object/from16 v18, v6

    invoke-virtual {v7, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_a

    :cond_1a
    invoke-virtual {v7, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x1

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_a

    :cond_1b
    invoke-virtual {v7, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1c

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x2

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_a

    :cond_1c
    invoke-virtual {v7, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1d

    new-instance v15, Lmp;

    const/16 v19, 0x0

    const/16 v20, 0x4

    invoke-direct/range {v15 .. v20}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v16

    goto :goto_b

    :cond_1d
    move-object/from16 v0, v16

    move-object/from16 v6, v17

    move-object/from16 v7, v18

    new-instance v15, LIi;

    invoke-direct {v15, v0, v6, v7}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_b
    invoke-interface {v5, v0, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "hasPlatformFeatureAsync"

    const-class v6, Lkt1;

    invoke-virtual {v13, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1e

    new-instance v2, LIi;

    new-array v4, v4, [Lje;

    new-instance v6, Lgh;

    const/4 v8, 0x4

    invoke-direct {v6, v1, v8}, Lgh;-><init>(Ln11;I)V

    invoke-direct {v2, v0, v4, v6}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    goto/16 :goto_d

    :cond_1e
    sget-object v6, Lme;->a:LGV0;

    new-instance v6, Lkotlin/Pair;

    sget-object v7, LIF1;->a:LJF1;

    invoke-virtual {v7, v13}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v6, v8, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v8, Lme;->a:LGV0;

    invoke-virtual {v8, v6}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lje;

    if-nez v6, :cond_1f

    sget-object v6, LLH;->f:LLH;

    new-instance v8, Lje;

    new-instance v15, LqL0;

    invoke-virtual {v7, v13}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-direct {v15, v7, v4, v6}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v4, 0x0

    invoke-direct {v8, v15, v4}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v6, v8

    :cond_1f
    filled-new-array {v6}, [Lje;

    move-result-object v18

    new-instance v4, LYS;

    invoke-direct {v4, v1, v12}, LYS;-><init>(LbT;I)V

    invoke-virtual {v2, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_20

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x3

    move-object/from16 v17, v0

    move-object/from16 v19, v4

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_c
    move-object/from16 v2, v16

    move-object/from16 v0, v17

    goto :goto_d

    :cond_20
    move-object/from16 v17, v0

    move-object/from16 v19, v4

    invoke-virtual {v2, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_21

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_c

    :cond_21
    invoke-virtual {v2, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_22

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x1

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_c

    :cond_22
    invoke-virtual {v2, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_23

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x2

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_c

    :cond_23
    invoke-virtual {v2, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_24

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x4

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v17

    move-object/from16 v2, v16

    goto :goto_d

    :cond_24
    move-object/from16 v0, v17

    move-object/from16 v2, v18

    move-object/from16 v4, v19

    new-instance v6, LIi;

    invoke-direct {v6, v0, v2, v4}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object v2, v6

    :goto_d
    invoke-interface {v5, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_e
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public final d()Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 1

    invoke-virtual {p0}, Ln11;->b()Lhg;

    move-result-object v0

    invoke-virtual {v0}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;

    invoke-direct {v0}, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;-><init>()V

    throw v0
.end method
