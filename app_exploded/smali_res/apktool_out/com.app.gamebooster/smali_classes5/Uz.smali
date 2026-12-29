.class public abstract LUz;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/LinkedHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 154

    const/16 v0, 0xf0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0xf8

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0xff

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v0, v1, v2, v2}, [Ljava/lang/Integer;

    move-result-object v3

    new-instance v4, Lkotlin/Pair;

    const-string v5, "aliceblue"

    invoke-direct {v4, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v3, 0xfa

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v5, 0xeb

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v6, 0xd7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    filled-new-array {v3, v5, v7, v2}, [Ljava/lang/Integer;

    move-result-object v7

    new-instance v8, Lkotlin/Pair;

    const-string v9, "antiquewhite"

    invoke-direct {v8, v9, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v153, 0x0

    invoke-static/range {v153 .. v153}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    filled-new-array {v7, v2, v2, v2}, [Ljava/lang/Integer;

    move-result-object v9

    move v10, v6

    new-instance v6, Lkotlin/Pair;

    const-string v11, "aqua"

    invoke-direct {v6, v11, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v9, 0x7f

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v11, 0xd4

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    filled-new-array {v9, v2, v11, v2}, [Ljava/lang/Integer;

    move-result-object v11

    new-instance v12, Lkotlin/Pair;

    const-string v13, "aquamarine"

    invoke-direct {v12, v13, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v2, v2, v2}, [Ljava/lang/Integer;

    move-result-object v11

    move-object v13, v8

    new-instance v8, Lkotlin/Pair;

    const-string v14, "azure"

    invoke-direct {v8, v14, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v11, 0xf5

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    const/16 v14, 0xdc

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    filled-new-array {v11, v11, v14, v2}, [Ljava/lang/Integer;

    move-result-object v15

    move/from16 v16, v10

    new-instance v10, Lkotlin/Pair;

    move-object/from16 v17, v4

    const-string v4, "beige"

    invoke-direct {v10, v4, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xe4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v15, 0xc4

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v2, v4, v15, v2}, [Ljava/lang/Integer;

    move-result-object v15

    move-object/from16 v18, v10

    new-instance v10, Lkotlin/Pair;

    move-object/from16 v19, v6

    const-string v6, "bisque"

    invoke-direct {v10, v6, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v7, v7, v2}, [Ljava/lang/Integer;

    move-result-object v6

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v20, v8

    const-string v8, "black"

    invoke-direct {v15, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v6, 0xcd

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    filled-new-array {v2, v5, v6, v2}, [Ljava/lang/Integer;

    move-result-object v8

    move-object/from16 v21, v12

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v22, v10

    const-string v10, "blanchedalmond"

    invoke-direct {v12, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v7, v2, v2}, [Ljava/lang/Integer;

    move-result-object v8

    move-object v10, v13

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v23, v10

    const-string v10, "blue"

    invoke-direct {v13, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v8, 0x8a

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v10, 0x2b

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/16 v24, 0xe2

    move-object/from16 v25, v12

    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    filled-new-array {v8, v10, v12, v2}, [Ljava/lang/Integer;

    move-result-object v8

    new-instance v10, Lkotlin/Pair;

    const-string v12, "blueviolet"

    invoke-direct {v10, v12, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v8, 0xa5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    const/16 v24, 0x2a

    move/from16 v26, v8

    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    move-object/from16 v27, v10

    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v12, v8, v10, v2}, [Ljava/lang/Integer;

    move-result-object v8

    move-object v10, v15

    new-instance v15, Lkotlin/Pair;

    const-string v12, "brown"

    invoke-direct {v15, v12, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v8, 0xde

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v12, 0xb8

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    const/16 v24, 0x87

    move-object/from16 v28, v10

    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v8, v12, v10, v2}, [Ljava/lang/Integer;

    move-result-object v10

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v29, v13

    const-string v13, "burlywood"

    invoke-direct {v12, v13, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v10, 0x5f

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/16 v13, 0x9e

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/16 v30, 0xa0

    move-object/from16 v31, v12

    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    filled-new-array {v10, v13, v12, v2}, [Ljava/lang/Integer;

    move-result-object v10

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v30, v15

    const-string v15, "cadetblue"

    invoke-direct {v13, v15, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v9, v2, v7, v2}, [Ljava/lang/Integer;

    move-result-object v10

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v32, v13

    const-string v13, "chartreuse"

    invoke-direct {v15, v13, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v10, 0xd2

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/16 v33, 0x69

    move/from16 v34, v10

    invoke-static/range {v33 .. v33}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/16 v33, 0x1e

    move-object/from16 v35, v15

    invoke-static/range {v33 .. v33}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v13, v10, v15, v2}, [Ljava/lang/Integer;

    move-result-object v13

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v33, v5

    const-string v5, "chocolate"

    invoke-direct {v15, v5, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0x50

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v2, v9, v5, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v36, v15

    const-string v15, "coral"

    invoke-direct {v13, v15, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0x64

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v15, 0x95

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v37, 0xed

    move-object/from16 v38, v13

    invoke-static/range {v37 .. v37}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v5, v15, v13, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v13, Lkotlin/Pair;

    const-string v15, "cornflowerblue"

    invoke-direct {v13, v15, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v1, v14, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v37, v13

    const-string v13, "cornsilk"

    invoke-direct {v15, v13, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0x14

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v13, 0x3c

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v14, v5, v13, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v39, v15

    const-string v15, "crimson"

    invoke-direct {v13, v15, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v2, v2, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v40, v13

    const-string v13, "cyan"

    invoke-direct {v15, v13, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0x8b

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v7, v7, v5, v2}, [Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v41, v15

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v42, v9

    const-string v9, "darkblue"

    invoke-direct {v15, v9, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v5, v5, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v43, v15

    const-string v15, "darkcyan"

    invoke-direct {v13, v15, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v9, 0xb8

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v15, 0x86

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v44, 0xb

    move-object/from16 v45, v13

    invoke-static/range {v44 .. v44}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v9, v15, v13, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v13, Lkotlin/Pair;

    const-string v15, "darkgoldenrod"

    invoke-direct {v13, v15, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v9, 0xa9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v9, v9, v9, v2}, [Ljava/lang/Integer;

    move-result-object v15

    move-object/from16 v44, v13

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v46, v4

    const-string v4, "darkgray"

    invoke-direct {v13, v4, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x64

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v7, v4, v7, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v47, v13

    const-string v13, "darkgreen"

    invoke-direct {v15, v13, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v9, v9, v9, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    const-string v13, "darkgrey"

    invoke-direct {v9, v13, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xbd

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v13, 0xb7

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/16 v48, 0x6b

    move-object/from16 v49, v9

    invoke-static/range {v48 .. v48}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v4, v13, v9, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    const-string v13, "darkkhaki"

    invoke-direct {v9, v13, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v5, v7, v5, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v50, v9

    const-string v9, "darkmagenta"

    invoke-direct {v13, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x55

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static/range {v48 .. v48}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v51, 0x2f

    move-object/from16 v52, v13

    invoke-static/range {v51 .. v51}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v4, v9, v13, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    move-object/from16 v51, v15

    const-string v15, "darkolivegreen"

    invoke-direct {v9, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x8c

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v2, v15, v7, v2}, [Ljava/lang/Integer;

    move-result-object v15

    move/from16 v53, v4

    new-instance v4, Lkotlin/Pair;

    move-object/from16 v54, v9

    const-string v9, "darkorange"

    invoke-direct {v4, v9, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v9, 0x99

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v15, 0x32

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v55, 0xcc

    move-object/from16 v56, v4

    invoke-static/range {v55 .. v55}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v9, v15, v4, v2}, [Ljava/lang/Integer;

    move-result-object v4

    move-object/from16 v55, v15

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v57, v8

    const-string v8, "darkorchid"

    invoke-direct {v15, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v5, v7, v7, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v58, v15

    const-string v15, "darkred"

    invoke-direct {v8, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xe9

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v15, 0x96

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v59, 0x7a

    move-object/from16 v60, v8

    invoke-static/range {v59 .. v59}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v4, v15, v8, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v8, Lkotlin/Pair;

    const-string v15, "darksalmon"

    invoke-direct {v8, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x8f

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v15, 0xbc

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v4, v15, v4, v2}, [Ljava/lang/Integer;

    move-result-object v15

    move-object/from16 v59, v8

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v61, v4

    const-string v4, "darkseagreen"

    invoke-direct {v8, v4, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x48

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v15, 0x3d

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v4, v15, v5, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v62, v8

    const-string v8, "darkslateblue"

    invoke-direct {v15, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x4f

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v13, v4, v4, v2}, [Ljava/lang/Integer;

    move-result-object v8

    move-object/from16 v63, v15

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v64, v9

    const-string v9, "darkslategray"

    invoke-direct {v15, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v13, v4, v4, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v8, Lkotlin/Pair;

    const-string v9, "darkslategrey"

    invoke-direct {v8, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xce

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v65, 0xd1

    move/from16 v66, v4

    invoke-static/range {v65 .. v65}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v7, v9, v4, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    move-object/from16 v65, v8

    const-string v8, "darkturquoise"

    invoke-direct {v9, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x94

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v8, 0xd3

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v4, v7, v8, v2}, [Ljava/lang/Integer;

    move-result-object v4

    move-object/from16 v67, v9

    new-instance v9, Lkotlin/Pair;

    move-object/from16 v68, v15

    const-string v15, "darkviolet"

    invoke-direct {v9, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x14

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v69, 0x93

    invoke-static/range {v69 .. v69}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v2, v4, v15, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v70, v9

    const-string v9, "deeppink"

    invoke-direct {v15, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xbf

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v7, v4, v2, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    move-object/from16 v71, v15

    const-string v15, "deepskyblue"

    invoke-direct {v9, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v10, v10, v10, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v72, v9

    const-string v9, "dimgray"

    invoke-direct {v15, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v10, v10, v10, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    move-object/from16 v73, v15

    const-string v15, "dimgrey"

    invoke-direct {v9, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x1e

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v15, 0x90

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v4, v15, v2, v2}, [Ljava/lang/Integer;

    move-result-object v4

    move-object/from16 v74, v9

    new-instance v9, Lkotlin/Pair;

    move-object/from16 v75, v12

    const-string v12, "dodgerblue"

    invoke-direct {v9, v12, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xb2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v12, 0x22

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    filled-new-array {v4, v12, v12, v2}, [Ljava/lang/Integer;

    move-result-object v4

    move-object/from16 v76, v9

    new-instance v9, Lkotlin/Pair;

    move-object/from16 v77, v15

    const-string v15, "firebrick"

    invoke-direct {v9, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v3, v0, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v78, v9

    const-string v9, "floralwhite"

    invoke-direct {v15, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v12, v5, v12, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    const-string v12, "forestgreen"

    invoke-direct {v9, v12, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v7, v2, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v79, v9

    const-string v9, "fuchsia"

    invoke-direct {v12, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v14, v14, v14, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    const-string v14, "gainsboro"

    invoke-direct {v9, v14, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v1, v2, v2}, [Ljava/lang/Integer;

    move-result-object v1

    new-instance v4, Lkotlin/Pair;

    const-string v14, "ghostwhite"

    invoke-direct {v4, v14, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v2, v1, v7, v2}, [Ljava/lang/Integer;

    move-result-object v1

    new-instance v14, Lkotlin/Pair;

    move-object/from16 v16, v4

    const-string v4, "gold"

    invoke-direct {v14, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v1, 0xda

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    move/from16 v80, v1

    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v81, 0x20

    move-object/from16 v82, v9

    invoke-static/range {v81 .. v81}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v4, v1, v9, v2}, [Ljava/lang/Integer;

    move-result-object v1

    new-instance v4, Lkotlin/Pair;

    const-string v9, "goldenrod"

    invoke-direct {v4, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v1, 0x80

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v1, v1, v1, v2}, [Ljava/lang/Integer;

    move-result-object v9

    move-object/from16 v81, v4

    new-instance v4, Lkotlin/Pair;

    move-object/from16 v83, v12

    const-string v12, "gray"

    invoke-direct {v4, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v1, v7, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v84, v4

    const-string v4, "green"

    invoke-direct {v12, v4, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xad

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v9, v2, v13, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v13, Lkotlin/Pair;

    move/from16 v85, v4

    const-string v4, "greenyellow"

    invoke-direct {v13, v4, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v1, v1, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    move-object/from16 v86, v12

    const-string v12, "grey"

    invoke-direct {v9, v12, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v2, v0, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v87, v9

    const-string v9, "honeydew"

    invoke-direct {v12, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xb4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v2, v10, v9, v2}, [Ljava/lang/Integer;

    move-result-object v9

    move/from16 v88, v4

    new-instance v4, Lkotlin/Pair;

    move-object/from16 v89, v12

    const-string v12, "hotpink"

    invoke-direct {v4, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v9, 0x5c

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v12, 0x5c

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    filled-new-array {v6, v9, v12, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v90, v4

    const-string v4, "indianred"

    invoke-direct {v12, v4, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x4b

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v91, 0x82

    invoke-static/range {v91 .. v91}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v4, v7, v9, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v9, Lkotlin/Pair;

    move-object/from16 v92, v12

    const-string v12, "indigo"

    invoke-direct {v9, v12, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v2, v0, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v93, v9

    const-string v9, "ivory"

    invoke-direct {v12, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xe6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static/range {v53 .. v53}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v0, v4, v9, v2}, [Ljava/lang/Integer;

    move-result-object v9

    move-object/from16 v94, v12

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v95, v13

    const-string v13, "khaki"

    invoke-direct {v12, v13, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v4, v4, v3, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v96, v12

    const-string v12, "lavender"

    invoke-direct {v13, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v0, v11, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v97, v13

    const-string v13, "lavenderblush"

    invoke-direct {v12, v13, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v9, 0x7c

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v13, 0xfc

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v9, v13, v7, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v98, v12

    const-string v12, "lawngreen"

    invoke-direct {v13, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v3, v6, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v99, v13

    const-string v13, "lemonchiffon"

    invoke-direct {v12, v13, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v85 .. v85}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v100, 0xd8

    invoke-static/range {v100 .. v100}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v9, v13, v4, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v101, v12

    const-string v12, "lightblue"

    invoke-direct {v13, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1, v1, v2}, [Ljava/lang/Integer;

    move-result-object v9

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v102, v13

    const-string v13, "lightcoral"

    invoke-direct {v12, v13, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v9, 0xe0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v9, v2, v2, v2}, [Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v103, v12

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v104, v14

    const-string v14, "lightcyan"

    invoke-direct {v12, v14, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v34 .. v34}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v3, v3, v13, v2}, [Ljava/lang/Integer;

    move-result-object v13

    new-instance v14, Lkotlin/Pair;

    move-object/from16 v105, v12

    const-string v12, "lightgoldenrodyellow"

    invoke-direct {v14, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v8, v8, v8, v2}, [Ljava/lang/Integer;

    move-result-object v12

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v106, v14

    const-string v14, "lightgray"

    invoke-direct {v13, v14, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v12, 0xee

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    move-object/from16 v14, v77

    move-object/from16 v77, v13

    filled-new-array {v14, v12, v14, v2}, [Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v107, v15

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v108, v14

    const-string v14, "lightgreen"

    invoke-direct {v15, v14, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v8, v8, v8, v2}, [Ljava/lang/Integer;

    move-result-object v13

    new-instance v14, Lkotlin/Pair;

    move-object/from16 v109, v15

    const-string v15, "lightgrey"

    invoke-direct {v14, v15, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v13, 0xb6

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/16 v15, 0xc1

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v2, v13, v15, v2}, [Ljava/lang/Integer;

    move-result-object v13

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v110, v14

    const-string v14, "lightpink"

    invoke-direct {v15, v14, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v13, 0x7a

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v14, v75

    filled-new-array {v2, v14, v13, v2}, [Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v75, v15

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v111, v5

    const-string v5, "lightsalmon"

    invoke-direct {v15, v5, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0x20

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v13, 0xb2

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/16 v112, 0xaa

    move-object/from16 v113, v15

    invoke-static/range {v112 .. v112}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v5, v13, v15, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v13, Lkotlin/Pair;

    const-string v15, "lightseagreen"

    invoke-direct {v13, v15, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static/range {v66 .. v66}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v5, v15, v3, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v114, v13

    const-string v13, "lightskyblue"

    invoke-direct {v15, v13, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0x77

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v13, 0x88

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v115, v15

    move-object/from16 v15, v64

    filled-new-array {v5, v13, v15, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v64, v10

    const-string v10, "lightslategray"

    invoke-direct {v13, v10, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0x77

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v10, 0x88

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v5, v10, v15, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v10, Lkotlin/Pair;

    move-object/from16 v116, v13

    const-string v13, "lightslategrey"

    invoke-direct {v10, v13, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0xb0

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v13, 0xc4

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v117, v10

    move-object/from16 v10, v57

    filled-new-array {v5, v13, v10, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v57, v15

    const-string v15, "lightsteelblue"

    invoke-direct {v13, v15, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v2, v9, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v118, v13

    const-string v13, "lightyellow"

    invoke-direct {v15, v13, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v2, v7, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v119, v15

    const-string v15, "lime"

    invoke-direct {v13, v15, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v5, v55

    filled-new-array {v5, v6, v5, v2}, [Ljava/lang/Integer;

    move-result-object v15

    move-object/from16 v55, v13

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v120, v5

    const-string v5, "limegreen"

    invoke-direct {v13, v5, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v0, v4, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    const-string v15, "linen"

    invoke-direct {v5, v15, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v7, v2, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v121, v5

    const-string v5, "magenta"

    invoke-direct {v15, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v7, v7, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v122, v13

    const-string v13, "maroon"

    invoke-direct {v5, v13, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x66

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v112 .. v112}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v0, v6, v13, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v123, v5

    const-string v5, "mediumaquamarine"

    invoke-direct {v13, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v7, v6, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v124, v13

    const-string v13, "mediumblue"

    invoke-direct {v5, v13, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xba

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v13, 0x55

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v0, v13, v8, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    const-string v13, "mediumorchid"

    invoke-direct {v8, v13, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v69 .. v69}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v13, 0x70

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/16 v125, 0xdb

    move-object/from16 v126, v5

    invoke-static/range {v125 .. v125}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v13, v5, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v125, v8

    const-string v8, "mediumpurple"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x3c

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0xb3

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v127, 0x71

    move-object/from16 v128, v5

    invoke-static/range {v127 .. v127}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v8, v5, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    const-string v8, "mediumseagreen"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x7b

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0x68

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v0, v8, v12, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v127, v5

    const-string v5, "mediumslateblue"

    invoke-direct {v8, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x9a

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v7, v3, v0, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v129, v8

    const-string v8, "mediumspringgreen"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x48

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0xd1

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v130, 0xcc

    move-object/from16 v131, v5

    invoke-static/range {v130 .. v130}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v8, v5, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    const-string v8, "mediumturquoise"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xc7

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0x15

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v130, 0x85

    move-object/from16 v132, v5

    invoke-static/range {v130 .. v130}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v8, v5, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    const-string v8, "mediumvioletred"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x19

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0x19

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v0, v8, v13, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v130, v5

    const-string v5, "midnightblue"

    invoke-direct {v8, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v11, v2, v3, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v133, v8

    const-string v8, "mintcream"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xe1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v8, v46

    filled-new-array {v2, v8, v0, v2}, [Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v46, v5

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v134, v15

    const-string v15, "mistyrose"

    invoke-direct {v5, v15, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xb5

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v2, v8, v0, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    const-string v15, "moccasin"

    invoke-direct {v8, v15, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v85 .. v85}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v2, v10, v0, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v85, v5

    const-string v5, "navajowhite"

    invoke-direct {v15, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v7, v1, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v135, v8

    const-string v8, "navy"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xfd

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0, v11, v4, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v136, v5

    const-string v5, "oldlace"

    invoke-direct {v8, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v1, v7, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v137, v8

    const-string v8, "olive"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v48 .. v48}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0x8e

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v48, 0x23

    move-object/from16 v138, v5

    invoke-static/range {v48 .. v48}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v8, v5, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    const-string v8, "olivedrab"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v2, v0, v7, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v26, v5

    const-string v5, "orange"

    invoke-direct {v8, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x45

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v2, v0, v7, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v48, v8

    const-string v8, "orangered"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v80 .. v80}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0xd6

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v0, v13, v8, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v139, v5

    const-string v5, "orchid"

    invoke-direct {v8, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xe8

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v112 .. v112}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v12, v0, v5, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v112, v8

    const-string v8, "palegoldenrod"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x98

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0xfb

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v140, 0x98

    move-object/from16 v141, v5

    invoke-static/range {v140 .. v140}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v8, v5, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    const-string v8, "palegreen"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xaf

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0, v12, v12, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v140, v5

    const-string v5, "paleturquoise"

    invoke-direct {v8, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xdb

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v69 .. v69}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v13, v5, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v69, v8

    const-string v8, "palevioletred"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xef

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0xd5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v2, v0, v8, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v142, v5

    const-string v5, "papayawhip"

    invoke-direct {v8, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v80 .. v80}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v5, 0xb9

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v2, v0, v5, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v80, v8

    const-string v8, "peachpuff"

    invoke-direct {v5, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x85

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v8, 0x3f

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v6, v0, v8, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v143, v5

    const-string v5, "peru"

    invoke-direct {v8, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xc0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v5, 0xcb

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v2, v0, v5, v2}, [Ljava/lang/Integer;

    move-result-object v5

    move-object/from16 v144, v8

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v145, v15

    const-string v15, "pink"

    invoke-direct {v8, v15, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0xdd

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v15, 0xdd

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v5, v14, v15, v2}, [Ljava/lang/Integer;

    move-result-object v5

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v146, v8

    const-string v8, "plum"

    invoke-direct {v15, v8, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0xb0

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v5, v9, v4, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    const-string v8, "powderblue"

    invoke-direct {v5, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v7, v1, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v147, v5

    const-string v5, "purple"

    invoke-direct {v8, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x66

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v5, 0x33

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    move-object/from16 v148, v8

    move-object/from16 v8, v57

    filled-new-array {v4, v5, v8, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    const-string v8, "rebeccapurple"

    invoke-direct {v5, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v7, v7, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v57, v5

    const-string v5, "red"

    invoke-direct {v8, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xbc

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    move-object/from16 v5, v61

    filled-new-array {v4, v5, v5, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v61, v8

    const-string v8, "rosybrown"

    invoke-direct {v5, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x41

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v8, 0xe1

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    move-object/from16 v149, v5

    move-object/from16 v5, v64

    filled-new-array {v4, v5, v8, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    const-string v8, "royalblue"

    invoke-direct {v5, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x45

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v8, 0x13

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    move-object/from16 v64, v5

    move-object/from16 v5, v111

    filled-new-array {v5, v4, v8, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v8, Lkotlin/Pair;

    move-object/from16 v111, v15

    const-string v15, "saddlebrown"

    invoke-direct {v8, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x72

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v3, v1, v4, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v150, v8

    const-string v8, "salmon"

    invoke-direct {v15, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0xf4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v8, 0xa4

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v151, 0x60

    move-object/from16 v152, v15

    invoke-static/range {v151 .. v151}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v4, v8, v15, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v8, Lkotlin/Pair;

    const-string v15, "sandybrown"

    invoke-direct {v8, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x2e

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v15, 0x57

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    filled-new-array {v4, v5, v15, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    const-string v15, "seagreen"

    invoke-direct {v5, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v11, v12, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v15, Lkotlin/Pair;

    move-object/from16 v151, v5

    const-string v5, "seashell"

    invoke-direct {v15, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x52

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v5, 0x2d

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v14, v4, v5, v2}, [Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    const-string v14, "sienna"

    invoke-direct {v5, v14, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v0, v0, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v4, Lkotlin/Pair;

    const-string v14, "silver"

    invoke-direct {v4, v14, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v66 .. v66}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    move-object/from16 v24, v4

    move-object/from16 v4, v33

    filled-new-array {v0, v14, v4, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v4, Lkotlin/Pair;

    const-string v14, "skyblue"

    invoke-direct {v4, v14, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x6a

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v14, 0x5a

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    filled-new-array {v0, v14, v6, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v14, Lkotlin/Pair;

    move-object/from16 v33, v4

    const-string v4, "slateblue"

    invoke-direct {v14, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v0, v108

    filled-new-array {v13, v1, v0, v2}, [Ljava/lang/Integer;

    move-result-object v4

    move-object/from16 v66, v5

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v108, v8

    const-string v8, "slategray"

    invoke-direct {v5, v8, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v13, v1, v0, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v4, Lkotlin/Pair;

    const-string v8, "slategrey"

    invoke-direct {v4, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v3, v3, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lkotlin/Pair;

    const-string v8, "snow"

    invoke-direct {v3, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v0, v42

    filled-new-array {v7, v2, v0, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, Lkotlin/Pair;

    const-string v13, "springgreen"

    invoke-direct {v8, v13, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x46

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v91 .. v91}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v42, v3

    invoke-static/range {v88 .. v88}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v0, v13, v3, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lkotlin/Pair;

    const-string v13, "steelblue"

    invoke-direct {v3, v13, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v34 .. v34}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v88 .. v88}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v34, v3

    invoke-static/range {v53 .. v53}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v0, v13, v3, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lkotlin/Pair;

    const-string v13, "tan"

    invoke-direct {v3, v13, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v1, v1, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v13, "teal"

    invoke-direct {v1, v13, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v100 .. v100}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v13, 0xbf

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v53, v1

    invoke-static/range {v100 .. v100}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v0, v13, v1, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v13, "thistle"

    invoke-direct {v1, v13, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x63

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v13, 0x47

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    filled-new-array {v2, v0, v13, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v13, Lkotlin/Pair;

    move-object/from16 v88, v1

    const-string v1, "tomato"

    invoke-direct {v13, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v7, v7, v7}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    move-object/from16 v100, v3

    const-string v3, "transparent"

    invoke-direct {v1, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x40

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v3, 0xd0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v0, v9, v3, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lkotlin/Pair;

    const-string v9, "turquoise"

    invoke-direct {v3, v9, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {v91 .. v91}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v12, v0, v12, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v9, Lkotlin/Pair;

    const-string v12, "violet"

    invoke-direct {v9, v12, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0xb3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v11, v10, v0, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v10, Lkotlin/Pair;

    const-string v12, "wheat"

    invoke-direct {v10, v12, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v2, v2, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v12, Lkotlin/Pair;

    move-object/from16 v91, v1

    const-string v1, "white"

    invoke-direct {v12, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v11, v11, v11, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v11, "whitesmoke"

    invoke-direct {v1, v11, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v2, v7, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v7, Lkotlin/Pair;

    const-string v11, "yellow"

    invoke-direct {v7, v11, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x9a

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v11, v120

    filled-new-array {v0, v6, v11, v2}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v2, Lkotlin/Pair;

    const-string v6, "yellowgreen"

    invoke-direct {v2, v6, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v6, v109

    move-object/from16 v109, v48

    move-object/from16 v48, v76

    move-object/from16 v76, v6

    move-object/from16 v6, v19

    move-object/from16 v11, v28

    move-object/from16 v19, v36

    move-object/from16 v28, v47

    move-object/from16 v36, v60

    move-object/from16 v47, v74

    move-object/from16 v60, v87

    move-object/from16 v74, v106

    move-object/from16 v120, v111

    move-object/from16 v111, v112

    move-object/from16 v87, v122

    move-object/from16 v106, v137

    move-object/from16 v112, v141

    move-object/from16 v122, v148

    move-object/from16 v137, v4

    move-object/from16 v148, v10

    move-object/from16 v4, v17

    move-object/from16 v10, v22

    move-object/from16 v17, v32

    move-object/from16 v22, v39

    move-object/from16 v32, v52

    move-object/from16 v39, v63

    move-object/from16 v52, v83

    move-object/from16 v63, v92

    move-object/from16 v141, v100

    move-object/from16 v83, v117

    move-object/from16 v92, v126

    move-object/from16 v100, v133

    move-object/from16 v117, v143

    move-object/from16 v133, v24

    move-object/from16 v24, v41

    move-object/from16 v126, v64

    move-object/from16 v41, v65

    move-object/from16 v143, v88

    move-object/from16 v64, v93

    move-object/from16 v65, v94

    move-object/from16 v88, v121

    move-object/from16 v93, v125

    move-object/from16 v94, v128

    move-object/from16 v121, v147

    move-object/from16 v125, v149

    move-object/from16 v128, v152

    move-object/from16 v152, v2

    move-object/from16 v147, v9

    move-object/from16 v149, v12

    move-object/from16 v9, v18

    move-object/from16 v12, v25

    move-object/from16 v18, v35

    move-object/from16 v25, v43

    move-object/from16 v35, v58

    move-object/from16 v43, v70

    move-object/from16 v58, v86

    move-object/from16 v70, v101

    move-object/from16 v101, v46

    move-object/from16 v86, v55

    move-object/from16 v46, v73

    move-object/from16 v55, v104

    move-object/from16 v73, v105

    move-object/from16 v105, v136

    move-object/from16 v104, v145

    move-object/from16 v136, v5

    move-object/from16 v5, v23

    move-object/from16 v23, v40

    move-object/from16 v40, v68

    move-object/from16 v145, v91

    move-object/from16 v68, v98

    move-object/from16 v91, v124

    move-object/from16 v98, v132

    move-object/from16 v124, v61

    move-object/from16 v132, v66

    move-object/from16 v61, v89

    move-object/from16 v66, v96

    move-object/from16 v96, v129

    move-object/from16 v89, v134

    move-object/from16 v134, v33

    move-object/from16 v33, v54

    move-object/from16 v129, v108

    move-object/from16 v54, v16

    move-object/from16 v108, v26

    move-object/from16 v16, v31

    move-object/from16 v26, v45

    move-object/from16 v31, v50

    move-object/from16 v45, v72

    move-object/from16 v72, v103

    move-object/from16 v50, v107

    move-object/from16 v103, v135

    move-object/from16 v107, v138

    move-object/from16 v135, v14

    move-object/from16 v14, v27

    move-object/from16 v138, v42

    move-object/from16 v27, v44

    move-object/from16 v42, v67

    move-object/from16 v44, v71

    move-object/from16 v67, v97

    move-object/from16 v71, v102

    move-object/from16 v97, v131

    move-object/from16 v131, v15

    move-object/from16 v15, v30

    move-object/from16 v30, v49

    move-object/from16 v49, v78

    move-object/from16 v102, v85

    move-object/from16 v85, v119

    move-object/from16 v119, v146

    move-object/from16 v146, v3

    move-object/from16 v78, v75

    move-object/from16 v75, v77

    move-object/from16 v77, v110

    move-object/from16 v110, v139

    move-object/from16 v139, v8

    move-object/from16 v8, v20

    move-object/from16 v20, v38

    move-object/from16 v38, v62

    move-object/from16 v62, v90

    move-object/from16 v90, v123

    move-object/from16 v123, v57

    move-object/from16 v57, v84

    move-object/from16 v84, v118

    move-object/from16 v118, v144

    move-object/from16 v144, v13

    move-object/from16 v13, v29

    move-object/from16 v29, v51

    move-object/from16 v51, v79

    move-object/from16 v79, v113

    move-object/from16 v113, v140

    move-object/from16 v140, v34

    move-object/from16 v34, v56

    move-object/from16 v56, v81

    move-object/from16 v81, v115

    move-object/from16 v115, v142

    move-object/from16 v142, v53

    move-object/from16 v53, v82

    move-object/from16 v82, v116

    move-object/from16 v116, v80

    move-object/from16 v80, v114

    move-object/from16 v114, v69

    move-object/from16 v69, v99

    move-object/from16 v99, v130

    move-object/from16 v130, v151

    move-object/from16 v151, v7

    move-object/from16 v7, v21

    move-object/from16 v21, v37

    move-object/from16 v37, v59

    move-object/from16 v59, v95

    move-object/from16 v95, v127

    move-object/from16 v127, v150

    move-object/from16 v150, v1

    filled-new-array/range {v4 .. v152}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v2

    invoke-static {v2}, LgW0;->e0(I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/lang/Integer;

    new-instance v4, Ljava/util/ArrayList;

    array-length v5, v2

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    array-length v5, v2

    move/from16 v6, v153

    :goto_1
    if-ge v6, v5, :cond_0

    aget-object v7, v2, v6

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    int-to-float v7, v7

    const/high16 v8, 0x437f0000    # 255.0f

    div-float/2addr v7, v8

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_0
    invoke-interface {v1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    sput-object v1, LUz;->a:Ljava/util/LinkedHashMap;

    return-void
.end method
