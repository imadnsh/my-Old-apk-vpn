.class public final Log2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lmg2;


# static fields
.field public static final a:Log2;

.field public static final b:Ljava/util/LinkedHashMap;

.field public static final c:Ljava/lang/Object;

.field public static final d:Ljava/util/LinkedHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 50

    new-instance v0, Log2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Log2;->a:Log2;

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v1, LdH;->d:LdH;

    filled-new-array {v1}, [LdH;

    move-result-object v2

    invoke-direct {v0, v2}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v2, Lng2;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v3, LdH;->e:LdH;

    filled-new-array {v3}, [LdH;

    move-result-object v4

    invoke-direct {v0, v4}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v4, Lng2;

    const/4 v5, 0x1

    invoke-direct {v4, v0, v5}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v5, LdH;->c:LdH;

    filled-new-array {v5}, [LdH;

    move-result-object v6

    invoke-direct {v0, v6}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v6, Lng2;

    const/4 v7, 0x2

    invoke-direct {v6, v0, v7}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v7, LdH;->f:LdH;

    filled-new-array {v7}, [LdH;

    move-result-object v8

    invoke-direct {v0, v8}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v8, Lng2;

    const/4 v9, 0x3

    invoke-direct {v8, v0, v9}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v9, LdH;->g:LdH;

    filled-new-array {v9}, [LdH;

    move-result-object v10

    invoke-direct {v0, v10}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v10, Lng2;

    const/4 v11, 0x4

    invoke-direct {v10, v0, v11}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    sget-object v0, LIF1;->a:LJF1;

    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-virtual {v0, v11}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    new-instance v12, Lkotlin/Pair;

    invoke-direct {v12, v11, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v11, Ljava/lang/Integer;

    invoke-virtual {v0, v11}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    new-instance v13, Lkotlin/Pair;

    invoke-direct {v13, v11, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v14, Lkotlin/Pair;

    invoke-direct {v14, v2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v2, Ljava/lang/Long;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v15, Lkotlin/Pair;

    invoke-direct {v15, v2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v2, Ljava/lang/Double;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v2, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v2, Ljava/lang/Float;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    move-object/from16 v48, v1

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v2, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v2, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v2, Ljava/lang/Boolean;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    move-object/from16 v19, v1

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v2, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v10, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v16, LdH;->h:LdH;

    move-object/from16 v21, v1

    filled-new-array/range {v16 .. v16}, [LdH;

    move-result-object v1

    invoke-direct {v10, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v1, Lng2;

    move-object/from16 v49, v3

    const/4 v3, 0x5

    invoke-direct {v1, v10, v3}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Lcom/facebook/react/bridge/ReadableArray;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v2, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v10, LdH;->k:LdH;

    filled-new-array {v10}, [LdH;

    move-result-object v10

    invoke-direct {v2, v10}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v10, Lng2;

    move-object/from16 v22, v3

    const/4 v3, 0x6

    invoke-direct {v10, v2, v3}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Lcom/facebook/react/bridge/ReadableMap;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v10, LdH;->l:LdH;

    filled-new-array {v10}, [LdH;

    move-result-object v10

    invoke-direct {v3, v10}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v10, Lng2;

    move-object/from16 v23, v2

    const/4 v2, 0x7

    invoke-direct {v10, v3, v2}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, [B

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LZr;

    const/4 v10, 0x0

    invoke-direct {v3, v10}, LZr;-><init>(I)V

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Lexpo/modules/kotlin/jni/JavaScriptValue;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v16, LdH;->j:LdH;

    move-object/from16 v24, v2

    filled-new-array/range {v16 .. v16}, [LdH;

    move-result-object v2

    invoke-direct {v3, v2}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v2, Lng2;

    move-object/from16 v16, v4

    const/16 v4, 0x8

    invoke-direct {v2, v3, v4}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Lexpo/modules/kotlin/jni/JavaScriptObject;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v2, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v4, LdH;->i:LdH;

    filled-new-array {v4}, [LdH;

    move-result-object v4

    invoke-direct {v2, v4}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    new-instance v4, Lng2;

    move-object/from16 v26, v3

    const/16 v3, 0x9

    invoke-direct {v4, v2, v3}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Llx0;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    sget-object v4, Lmx0;->b:Lmx0;

    invoke-direct {v3, v4}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Lhx0;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v27, v2

    sget-object v2, Lix0;->b:Lix0;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Ljx0;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v29, v2

    sget-object v2, Lkx0;->b:Lkx0;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, LCi2;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v30, v2

    sget-object v2, LDi2;->b:LDi2;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, LEi2;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v31, v2

    sget-object v2, LFi2;->b:LFi2;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Lyi2;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v32, v2

    sget-object v2, Lzi2;->b:Lzi2;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, LAi2;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v33, v2

    sget-object v2, LBi2;->b:LBi2;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Lh90;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v34, v2

    sget-object v2, Li90;->b:Li90;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Lj90;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v35, v2

    sget-object v2, Lk90;->b:Lk90;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, LGn;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v36, v2

    sget-object v2, LHn;->b:LHn;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, LJn;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LIn;

    move-object/from16 v37, v2

    sget-object v2, LKn;->b:LKn;

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, LYg2;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lah2;

    move-object/from16 v38, v2

    new-instance v2, LT72;

    move-object/from16 v28, v4

    const/16 v4, 0x8

    invoke-direct {v2, v4}, LT72;-><init>(I)V

    invoke-direct {v3, v2}, LRm;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Ljava/net/URL;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lle;

    invoke-direct {v3, v4}, Lle;-><init>(I)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Landroid/net/Uri;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lle;

    move-object/from16 v39, v2

    const/16 v2, 0x9

    invoke-direct {v3, v2}, Lle;-><init>(I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Ljava/net/URI;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lle;

    move-object/from16 v41, v2

    const/4 v2, 0x5

    invoke-direct {v3, v2}, Lle;-><init>(I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Ljava/io/File;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lle;

    move-object/from16 v42, v2

    const/4 v2, 0x4

    invoke-direct {v3, v2}, Lle;-><init>(I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, LZX;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lle;

    move-object/from16 v43, v2

    const/4 v2, 0x3

    invoke-direct {v3, v2}, Lle;-><init>(I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, Ljava/lang/Object;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lle;

    move-object/from16 v44, v2

    const/4 v2, 0x0

    invoke-direct {v3, v2}, Lle;-><init>(I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, LTi2;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, LZr;

    move-object/from16 v45, v2

    const/4 v2, 0x2

    invoke-direct {v3, v2}, LZr;-><init>(I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, LyV0;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    new-instance v3, Lle;

    move-object/from16 v46, v2

    const/4 v2, 0x7

    invoke-direct {v3, v2}, Lle;-><init>(I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v47, v2

    move-object/from16 v40, v4

    move-object/from16 v18, v6

    move-object/from16 v20, v8

    move-object/from16 v25, v10

    move-object/from16 v17, v11

    filled-new-array/range {v12 .. v47}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    const-class v2, Ljava/nio/file/Path;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v3, Lle;

    const/4 v4, 0x6

    invoke-direct {v3, v4}, Lle;-><init>(I)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v2, Landroid/graphics/Color;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v3, Lle;

    const/4 v6, 0x1

    invoke-direct {v3, v6}, Lle;-><init>(I)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v2, Ljava/time/LocalDate;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v3, Lle;

    const/4 v8, 0x2

    invoke-direct {v3, v8}, Lle;-><init>(I)V

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v4, v6, v8}, [Lkotlin/Pair;

    move-result-object v2

    invoke-static {v2}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v2

    invoke-static {v1, v2}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v1

    sput-object v1, Log2;->b:Ljava/util/LinkedHashMap;

    const-class v1, [I

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-static/range {v48 .. v48}, Lfk0;->I(LdH;)Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v2

    new-instance v3, Lng2;

    const/16 v4, 0xa

    invoke-direct {v3, v2, v4}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, [J

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-static/range {v49 .. v49}, Lfk0;->I(LdH;)Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v3

    new-instance v4, Lng2;

    const/16 v6, 0xb

    invoke-direct {v4, v3, v6}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, [D

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-static {v5}, Lfk0;->I(LdH;)Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v4

    new-instance v5, Lng2;

    const/16 v6, 0xc

    invoke-direct {v5, v4, v6}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v1, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, [F

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-static {v7}, Lfk0;->I(LdH;)Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v5

    new-instance v6, Lng2;

    const/16 v7, 0xd

    invoke-direct {v6, v5, v7}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v1, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v1, [Z

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-static {v9}, Lfk0;->I(LdH;)Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v1

    new-instance v6, Lng2;

    const/16 v7, 0xe

    invoke-direct {v6, v1, v7}, Lng2;-><init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v3, v4, v5, v1}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Log2;->c:Ljava/lang/Object;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, Log2;->d:Ljava/util/LinkedHashMap;

    return-void
.end method


# virtual methods
.method public final a(LzF0;)Llg2;
    .locals 4

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Log2;->b:Ljava/util/LinkedHashMap;

    invoke-interface {p1}, LzF0;->f()LkE0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llg2;

    if-eqz v0, :cond_0

    goto/16 :goto_6

    :cond_0
    invoke-interface {p1}, LzF0;->f()LkE0;

    move-result-object v0

    instance-of v1, v0, LXD0;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    check-cast v0, LXD0;

    goto :goto_0

    :cond_1
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_19

    invoke-static {v0}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->isArray()Z

    move-result v3

    if-nez v3, :cond_13

    const-class v3, [Ljava/lang/Object;

    invoke-virtual {v3, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto/16 :goto_3

    :cond_2
    const-class v3, Ljava/util/List;

    invoke-virtual {v3, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_3

    new-instance v0, Lji;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, Lji;-><init>(Log2;LzF0;I)V

    goto/16 :goto_6

    :cond_3
    const-class v3, Ljava/util/Map;

    invoke-virtual {v3, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_4

    new-instance v0, Lji;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, Lji;-><init>(Log2;LzF0;I)V

    goto/16 :goto_6

    :cond_4
    const-class v3, Lkotlin/Pair;

    invoke-virtual {v3, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_5

    new-instance v0, Lji;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p1, v1}, Lji;-><init>(Log2;LzF0;I)V

    goto/16 :goto_6

    :cond_5
    const-class v3, Ljava/util/Set;

    invoke-virtual {v3, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_6

    new-instance v0, Lji;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, v1}, Lji;-><init>(Log2;LzF0;I)V

    goto/16 :goto_6

    :cond_6
    invoke-virtual {v1}, Ljava/lang/Class;->isEnum()Z

    move-result v3

    if-eqz v3, :cond_7

    new-instance v1, LA10;

    invoke-direct {v1, v0}, LA10;-><init>(LXD0;)V

    :goto_1
    move-object v0, v1

    goto/16 :goto_6

    :cond_7
    sget-object v0, Log2;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llg2;

    if-eqz v3, :cond_8

    move-object v0, v3

    goto/16 :goto_6

    :cond_8
    const-class v3, LXD1;

    invoke-virtual {v3, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_9

    new-instance v1, LA10;

    invoke-direct {v1, p0, p1}, LA10;-><init>(Log2;LzF0;)V

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_9
    const-class v0, Landroid/view/View;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_a

    new-instance v0, LuA0;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LuA0;-><init>(LzF0;I)V

    goto/16 :goto_6

    :cond_a
    const-class v0, Lexpo/modules/kotlin/sharedobjects/SharedRef;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_b

    new-instance v0, LAT1;

    invoke-direct {v0, p1}, LAT1;-><init>(LzF0;)V

    goto/16 :goto_6

    :cond_b
    const-class v0, Lexpo/modules/kotlin/sharedobjects/SharedObject;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_c

    new-instance v0, LZr;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LZr;-><init>(I)V

    goto/16 :goto_6

    :cond_c
    const-class v0, Lexpo/modules/kotlin/jni/JavaScriptFunction;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, LuA0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LuA0;-><init>(LzF0;I)V

    goto/16 :goto_6

    :cond_d
    const-class v0, Lexpo/modules/kotlin/types/ValueOrUndefined;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_e

    new-instance v0, LCc1;

    invoke-direct {v0, p0, p1}, LCc1;-><init>(Log2;LzF0;)V

    goto/16 :goto_6

    :cond_e
    const-class v0, Lexpo/modules/kotlin/types/Either;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_11

    const-class v0, Lexpo/modules/kotlin/types/EitherOfFour;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_f

    new-instance v0, LjZ;

    invoke-direct {v0, p0, p1}, LjZ;-><init>(Log2;LzF0;)V

    goto :goto_2

    :cond_f
    const-class v0, Lexpo/modules/kotlin/types/EitherOfThree;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_10

    new-instance v0, LkZ;

    invoke-direct {v0, p0, p1}, LkZ;-><init>(Log2;LzF0;)V

    goto :goto_2

    :cond_10
    new-instance v0, LlZ;

    invoke-direct {v0, p0, p1}, LlZ;-><init>(Log2;LzF0;)V

    goto :goto_2

    :cond_11
    move-object v0, v2

    :goto_2
    if-eqz v0, :cond_12

    goto/16 :goto_6

    :cond_12
    new-instance v0, Lexpo/modules/kotlin/exception/MissingTypeConverter;

    invoke-direct {v0, p1}, Lexpo/modules/kotlin/exception/MissingTypeConverter;-><init>(LzF0;)V

    throw v0

    :cond_13
    :goto_3
    const-class v0, [Z

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    const-class v0, [B

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    const-class v0, [C

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    const-class v0, [S

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    const-class v0, [I

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    const-class v0, [J

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    const-class v0, [F

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    const-class v0, [D

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    goto :goto_4

    :cond_14
    const/4 v0, 0x0

    goto :goto_5

    :cond_15
    :goto_4
    invoke-interface {p1}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    :goto_5
    if-eqz v0, :cond_17

    sget-object v0, Log2;->c:Ljava/lang/Object;

    invoke-interface {p1}, LzF0;->f()LkE0;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llg2;

    if-eqz v0, :cond_16

    goto :goto_6

    :cond_16
    new-instance v0, Lexpo/modules/kotlin/exception/MissingTypeConverter;

    invoke-direct {v0, p1}, Lexpo/modules/kotlin/exception/MissingTypeConverter;-><init>(LzF0;)V

    throw v0

    :cond_17
    new-instance v0, Lji;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lji;-><init>(Log2;LzF0;I)V

    :goto_6
    invoke-interface {p1}, LzF0;->c()Z

    move-result p1

    if-eqz p1, :cond_18

    new-instance p1, LCc1;

    invoke-direct {p1, v0}, LCc1;-><init>(Llg2;)V

    return-object p1

    :cond_18
    return-object v0

    :cond_19
    new-instance v0, Lexpo/modules/kotlin/exception/MissingTypeConverter;

    invoke-direct {v0, p1}, Lexpo/modules/kotlin/exception/MissingTypeConverter;-><init>(LzF0;)V

    throw v0
.end method
