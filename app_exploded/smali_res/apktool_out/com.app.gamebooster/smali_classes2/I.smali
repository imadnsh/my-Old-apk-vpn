.class public final LI;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final b:LI;

.field public static final c:LI;

.field public static final d:LI;

.field public static final e:LI;

.field public static final f:LI;

.field public static final g:LI;

.field public static final h:LI;

.field public static final i:LI;

.field public static final j:LI;

.field public static final k:LI;

.field public static final l:LI;

.field public static final m:LI;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LI;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->b:LI;

    new-instance v0, LI;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->c:LI;

    new-instance v0, LI;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->d:LI;

    new-instance v0, LI;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->e:LI;

    new-instance v0, LI;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->f:LI;

    new-instance v0, LI;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->g:LI;

    new-instance v0, LI;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->h:LI;

    new-instance v0, LI;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->i:LI;

    new-instance v0, LI;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->j:LI;

    new-instance v0, LI;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->k:LI;

    new-instance v0, LI;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->l:LI;

    new-instance v0, LI;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LI;-><init>(I)V

    sput-object v0, LI;->m:LI;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LI;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    iget v1, v0, LI;->a:I

    const-string v2, "it"

    const-string v3, "$this$loadConstantFromProperty"

    const-string v4, "proto"

    const-string v5, "$this$deserializeToDescriptor"

    const/4 v6, 0x2

    const/high16 v7, 0x3f000000    # 0.5f

    const/4 v8, 0x0

    const-string v9, "<destruct>"

    const-string v10, "<unused var>"

    const-string v11, "promise"

    const/4 v12, 0x0

    const/4 v13, 0x1

    const-string v14, "view"

    sget-object v15, LTi2;->a:LTi2;

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lexpo/modules/fetch/NativeRequest;

    invoke-virtual {v2}, Lexpo/modules/fetch/NativeRequest;->c()V

    return-object v15

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v1, v1, v12

    check-cast v1, Lexpo/modules/fetch/NativeResponse;

    sget-object v3, LfI1;->e:LfI1;

    invoke-static {v3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    new-instance v4, Lw40;

    invoke-direct {v4, v1, v2, v13}, Lw40;-><init>(Lexpo/modules/fetch/NativeResponse;Lkt1;I)V

    invoke-virtual {v1, v3, v4}, Lexpo/modules/fetch/NativeResponse;->h(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    return-object v15

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v1, v1, v12

    check-cast v1, Lexpo/modules/fetch/NativeResponse;

    sget-object v3, LfI1;->e:LfI1;

    invoke-static {v3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    new-instance v4, Lw40;

    invoke-direct {v4, v1, v2, v12}, Lw40;-><init>(Lexpo/modules/fetch/NativeResponse;Lkt1;I)V

    invoke-virtual {v1, v3, v4}, Lexpo/modules/fetch/NativeResponse;->h(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    return-object v15

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lexpo/modules/fetch/NativeResponse;

    invoke-virtual {v2}, Lexpo/modules/fetch/NativeResponse;->g()[B

    return-object v15

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, Landroid/view/View;

    move-object/from16 v2, p2

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-static {v1, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v2, :cond_0

    sget-object v2, Ls00;->a:Ls00;

    invoke-static {v1, v2}, LGa2;->n0(Landroid/view/View;Ljava/util/List;)V

    goto :goto_2

    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    :goto_0
    if-ge v12, v4, :cond_2

    invoke-interface {v2, v12}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v5

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    const-string v7, "getContext(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6, v5}, LC90;->U(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)Lgq;

    move-result-object v5

    if-nez v5, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/lit8 v12, v12, 0x1

    goto :goto_0

    :cond_2
    invoke-static {v1, v3}, LGa2;->n0(Landroid/view/View;Ljava/util/List;)V

    :goto_2
    return-object v15

    :pswitch_4
    move-object/from16 v1, p1

    check-cast v1, Landroid/view/View;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v2, :cond_3

    sget-object v3, LGp;->a:LW81;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LW81;->l(Ljava/lang/String;)LGp;

    move-result-object v2

    goto :goto_3

    :cond_3
    const/4 v2, 0x0

    :goto_3
    invoke-static {v1, v2}, LGa2;->l0(Landroid/view/View;LGp;)V

    return-object v15

    :pswitch_5
    move-object/from16 v1, p1

    check-cast v1, Landroid/view/View;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-static {v1, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v2}, LGa2;->h0(Landroid/view/View;Ljava/lang/Integer;)V

    return-object v15

    :pswitch_6
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, Lzz;

    iget-wide v1, v1, Lzz;->a:J

    const-wide/16 v3, 0x10

    cmp-long v3, v1, v3

    if-nez v3, :cond_4

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_4

    :cond_4
    invoke-static {v1, v2}, LyB2;->a0(J)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :goto_4
    return-object v1

    :pswitch_7
    move-object/from16 v1, p1

    check-cast v1, LzO0;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Boolean;

    invoke-static {v1, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    :cond_5
    invoke-virtual {v1, v13}, LzO0;->setDither(Z)V

    return-object v15

    :pswitch_8
    move-object/from16 v1, p1

    check-cast v1, LzO0;

    move-object/from16 v2, p2

    check-cast v2, [F

    invoke-static {v1, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v2, :cond_7

    const/16 v2, 0x8

    new-array v3, v2, [F

    :goto_5
    if-ge v12, v2, :cond_6

    aput v8, v3, v12

    add-int/lit8 v12, v12, 0x1

    goto :goto_5

    :cond_6
    move-object v2, v3

    :cond_7
    invoke-virtual {v1, v2}, LzO0;->setBorderRadii([F)V

    return-object v15

    :pswitch_9
    move-object/from16 v1, p1

    check-cast v1, LzO0;

    move-object/from16 v2, p2

    check-cast v2, Lkotlin/Pair;

    invoke-static {v1, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v2, :cond_8

    iget-object v3, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v7

    :cond_8
    if-eqz v2, :cond_9

    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    goto :goto_6

    :cond_9
    const/high16 v2, 0x3f800000    # 1.0f

    :goto_6
    new-array v3, v6, [F

    aput v7, v3, v12

    aput v2, v3, v13

    iput-object v3, v1, LzO0;->f:[F

    invoke-virtual {v1}, LzO0;->a()V

    return-object v15

    :pswitch_a
    move-object/from16 v1, p1

    check-cast v1, LzO0;

    move-object/from16 v2, p2

    check-cast v2, Lkotlin/Pair;

    invoke-static {v1, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v2, :cond_a

    iget-object v3, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v7

    :cond_a
    if-eqz v2, :cond_b

    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v8

    :cond_b
    new-array v2, v6, [F

    aput v7, v2, v12

    aput v8, v2, v13

    iput-object v2, v1, LzO0;->e:[F

    invoke-virtual {v1}, LzO0;->a()V

    return-object v15

    :pswitch_b
    move-object/from16 v1, p1

    check-cast v1, LzO0;

    move-object/from16 v2, p2

    check-cast v2, [F

    invoke-static {v1, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v2, :cond_c

    invoke-virtual {v1, v2}, LzO0;->setLocations([F)V

    :cond_c
    return-object v15

    :pswitch_c
    move-object/from16 v1, p1

    check-cast v1, LzO0;

    move-object/from16 v2, p2

    check-cast v2, [I

    invoke-static {v1, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "colors"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, LzO0;->setColors([I)V

    return-object v15

    :pswitch_d
    move-object/from16 v1, p1

    check-cast v1, LVY0;

    move-object/from16 v2, p2

    check-cast v2, Lsu1;

    sget v3, LTE0;->d:I

    invoke-static {v1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2, v13}, LVY0;->f(Lsu1;Z)LjS;

    move-result-object v1

    return-object v1

    :pswitch_e
    move-object/from16 v1, p1

    check-cast v1, LVY0;

    move-object/from16 v2, p2

    check-cast v2, Lsu1;

    sget-object v3, LfE0;->d:Ljava/util/HashSet;

    invoke-static {v1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2, v13}, LVY0;->f(Lsu1;Z)LjS;

    move-result-object v1

    return-object v1

    :pswitch_f
    move-object/from16 v1, p1

    check-cast v1, LlM;

    move-object/from16 v1, p2

    check-cast v1, LlM;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :pswitch_10
    move-object/from16 v1, p1

    check-cast v1, LVd;

    move-object/from16 v4, p2

    check-cast v4, LcZ0;

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, LVd;->b:Ljava/util/HashMap;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :pswitch_11
    move-object/from16 v1, p1

    check-cast v1, LVd;

    move-object/from16 v4, p2

    check-cast v4, LcZ0;

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, LVd;->c:Ljava/util/HashMap;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
