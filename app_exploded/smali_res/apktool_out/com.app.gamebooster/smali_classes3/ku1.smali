.class public final Lku1;
.super LOf0;
.source "SourceFile"


# static fields
.field public static final y:Lku1;

.field public static final z:LtD0;


# instance fields
.field public final b:Lvs;

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:LCu1;

.field public h:I

.field public i:Ljava/util/List;

.field public j:LCu1;

.field public k:I

.field public l:Ljava/util/List;

.field public m:Ljava/util/List;

.field public n:I

.field public o:Ljava/util/List;

.field public p:Ljava/util/List;

.field public q:LIu1;

.field public r:Ljava/util/List;

.field public s:LZt1;

.field public t:Ljava/util/List;

.field public u:Ljava/util/List;

.field public v:Ljava/util/List;

.field public w:B

.field public x:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, Lku1;->z:LtD0;

    new-instance v0, Lku1;

    invoke-direct {v0}, Lku1;-><init>()V

    sput-object v0, Lku1;->y:Lku1;

    invoke-virtual {v0}, Lku1;->n()V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 7
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lku1;->n:I

    .line 9
    iput-byte v0, p0, Lku1;->w:B

    .line 10
    iput v0, p0, Lku1;->x:I

    .line 11
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, Lku1;->b:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    .line 12
    invoke-direct {v1}, LOf0;-><init>()V

    const/4 v3, -0x1

    .line 13
    iput v3, v1, Lku1;->n:I

    .line 14
    iput-byte v3, v1, Lku1;->w:B

    .line 15
    iput v3, v1, Lku1;->x:I

    .line 16
    invoke-virtual {v1}, Lku1;->n()V

    .line 17
    new-instance v3, Lts;

    invoke-direct {v3}, Lts;-><init>()V

    const/4 v4, 0x1

    .line 18
    invoke-static {v3, v4}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v5

    const/4 v6, 0x0

    move v7, v6

    :goto_0
    const/16 v8, 0x800

    const/high16 v9, 0x10000

    const/16 v10, 0x400

    const v11, 0x8000

    const/high16 v12, 0x20000

    const/16 v14, 0x200

    const/16 v15, 0x2000

    move/from16 v16, v4

    const/16 v4, 0x100

    if-nez v6, :cond_1f

    const/16 v17, 0x20

    .line 19
    :try_start_0
    invoke-virtual {v0}, Lez;->n()I

    move-result v13

    const/16 v18, 0x0

    sparse-switch v13, :sswitch_data_0

    .line 20
    invoke-virtual {v1, v0, v5, v2, v13}, LOf0;->l(Lez;Laj;LX40;I)Z

    move-result v4

    if-nez v4, :cond_15

    :sswitch_0
    move/from16 v6, v16

    goto/16 :goto_6

    :catchall_0
    move-exception v0

    move/from16 v20, v11

    move/from16 v19, v12

    goto/16 :goto_9

    :catch_0
    move-exception v0

    move/from16 v20, v11

    move/from16 v19, v12

    goto/16 :goto_7

    :catch_1
    move-exception v0

    move/from16 v20, v11

    move/from16 v19, v12

    goto/16 :goto_8

    :sswitch_1
    and-int v13, v7, v12

    if-eq v13, v12, :cond_0

    .line 21
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    iput-object v13, v1, Lku1;->v:Ljava/util/List;
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    or-int/2addr v7, v12

    .line 22
    :cond_0
    :try_start_1
    iget-object v13, v1, Lku1;->v:Ljava/util/List;
    :try_end_1
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move/from16 v19, v12

    :try_start_2
    sget-object v12, LRt1;->h:LtD0;

    invoke-virtual {v0, v12, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v12

    invoke-interface {v13, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :catchall_1
    move-exception v0

    :goto_1
    move/from16 v20, v11

    goto/16 :goto_9

    :catch_2
    move-exception v0

    :goto_2
    move/from16 v20, v11

    goto/16 :goto_7

    :catch_3
    move-exception v0

    :goto_3
    move/from16 v20, v11

    goto/16 :goto_8

    :catchall_2
    move-exception v0

    move/from16 v19, v12

    goto :goto_1

    :catch_4
    move-exception v0

    move/from16 v19, v12

    goto :goto_2

    :catch_5
    move-exception v0

    move/from16 v19, v12

    goto :goto_3

    :sswitch_2
    move/from16 v19, v12

    and-int v12, v7, v11

    if-eq v12, v11, :cond_1

    .line 23
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    iput-object v12, v1, Lku1;->t:Ljava/util/List;

    or-int/2addr v7, v11

    .line 24
    :cond_1
    iget-object v12, v1, Lku1;->t:Ljava/util/List;

    sget-object v13, LVt1;->h:LtD0;

    invoke-virtual {v0, v13, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v13

    invoke-interface {v12, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :sswitch_3
    move/from16 v19, v12

    .line 25
    iget v12, v1, Lku1;->c:I

    and-int/2addr v12, v4

    if-ne v12, v4, :cond_2

    .line 26
    iget-object v12, v1, Lku1;->s:LZt1;

    invoke-virtual {v12}, LZt1;->g()LYt1;

    move-result-object v18

    :cond_2
    move-object/from16 v12, v18

    .line 27
    sget-object v13, LZt1;->f:LtD0;

    invoke-virtual {v0, v13, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v13

    check-cast v13, LZt1;

    iput-object v13, v1, Lku1;->s:LZt1;

    if-eqz v12, :cond_3

    .line 28
    invoke-virtual {v12, v13}, LYt1;->h(LZt1;)V

    .line 29
    invoke-virtual {v12}, LYt1;->d()LZt1;

    move-result-object v12

    iput-object v12, v1, Lku1;->s:LZt1;

    .line 30
    :cond_3
    iget v12, v1, Lku1;->c:I

    or-int/2addr v12, v4

    iput v12, v1, Lku1;->c:I

    goto/16 :goto_6

    :sswitch_4
    move/from16 v19, v12

    .line 31
    invoke-virtual {v0}, Lez;->k()I

    move-result v12

    .line 32
    invoke-virtual {v0, v12}, Lez;->d(I)I

    move-result v12

    and-int/lit16 v13, v7, 0x2000

    if-eq v13, v15, :cond_4

    .line 33
    invoke-virtual {v0}, Lez;->b()I

    move-result v13

    if-lez v13, :cond_4

    .line 34
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    iput-object v13, v1, Lku1;->r:Ljava/util/List;

    or-int/lit16 v7, v7, 0x2000

    .line 35
    :cond_4
    :goto_4
    invoke-virtual {v0}, Lez;->b()I

    move-result v13

    if-lez v13, :cond_5

    .line 36
    iget-object v13, v1, Lku1;->r:Ljava/util/List;

    .line 37
    invoke-virtual {v0}, Lez;->k()I

    move-result v18
    :try_end_2
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move/from16 v20, v11

    .line 38
    :try_start_3
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-interface {v13, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move/from16 v11, v20

    goto :goto_4

    :catchall_3
    move-exception v0

    goto/16 :goto_9

    :catch_6
    move-exception v0

    goto/16 :goto_7

    :catch_7
    move-exception v0

    goto/16 :goto_8

    :cond_5
    move/from16 v20, v11

    .line 39
    invoke-virtual {v0, v12}, Lez;->c(I)V

    goto/16 :goto_6

    :sswitch_5
    move/from16 v20, v11

    move/from16 v19, v12

    and-int/lit16 v11, v7, 0x2000

    if-eq v11, v15, :cond_6

    .line 40
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iput-object v11, v1, Lku1;->r:Ljava/util/List;

    or-int/lit16 v7, v7, 0x2000

    .line 41
    :cond_6
    iget-object v11, v1, Lku1;->r:Ljava/util/List;

    .line 42
    invoke-virtual {v0}, Lez;->k()I

    move-result v12

    .line 43
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :sswitch_6
    move/from16 v20, v11

    move/from16 v19, v12

    .line 44
    iget v11, v1, Lku1;->c:I

    const/16 v12, 0x80

    and-int/2addr v11, v12

    if-ne v11, v12, :cond_7

    .line 45
    iget-object v11, v1, Lku1;->q:LIu1;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {v11}, LIu1;->g(LIu1;)LQt1;

    move-result-object v18

    :cond_7
    move-object/from16 v11, v18

    .line 47
    sget-object v13, LIu1;->h:LtD0;

    invoke-virtual {v0, v13, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v13

    check-cast v13, LIu1;

    iput-object v13, v1, Lku1;->q:LIu1;

    if-eqz v11, :cond_8

    .line 48
    invoke-virtual {v11, v13}, LQt1;->h(LIu1;)V

    .line 49
    invoke-virtual {v11}, LQt1;->e()LIu1;

    move-result-object v11

    iput-object v11, v1, Lku1;->q:LIu1;

    .line 50
    :cond_8
    iget v11, v1, Lku1;->c:I

    or-int/2addr v11, v12

    iput v11, v1, Lku1;->c:I

    goto/16 :goto_6

    :sswitch_7
    move/from16 v20, v11

    move/from16 v19, v12

    and-int/lit16 v11, v7, 0x400

    if-eq v11, v10, :cond_9

    .line 51
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iput-object v11, v1, Lku1;->o:Ljava/util/List;

    or-int/lit16 v7, v7, 0x400

    .line 52
    :cond_9
    iget-object v11, v1, Lku1;->o:Ljava/util/List;

    sget-object v12, LKu1;->o:LtD0;

    invoke-virtual {v0, v12, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :sswitch_8
    move/from16 v20, v11

    move/from16 v19, v12

    and-int v11, v7, v9

    if-eq v11, v9, :cond_a

    .line 53
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iput-object v11, v1, Lku1;->u:Ljava/util/List;

    or-int/2addr v7, v9

    .line 54
    :cond_a
    iget-object v11, v1, Lku1;->u:Ljava/util/List;

    sget-object v12, LRt1;->h:LtD0;

    invoke-virtual {v0, v12, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :sswitch_9
    move/from16 v20, v11

    move/from16 v19, v12

    .line 55
    invoke-virtual {v0}, Lez;->k()I

    move-result v11

    .line 56
    invoke-virtual {v0, v11}, Lez;->d(I)I

    move-result v11

    and-int/lit16 v12, v7, 0x200

    if-eq v12, v14, :cond_b

    .line 57
    invoke-virtual {v0}, Lez;->b()I

    move-result v12

    if-lez v12, :cond_b

    .line 58
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    iput-object v12, v1, Lku1;->m:Ljava/util/List;

    or-int/lit16 v7, v7, 0x200

    .line 59
    :cond_b
    :goto_5
    invoke-virtual {v0}, Lez;->b()I

    move-result v12

    if-lez v12, :cond_c

    .line 60
    iget-object v12, v1, Lku1;->m:Ljava/util/List;

    .line 61
    invoke-virtual {v0}, Lez;->k()I

    move-result v13

    .line 62
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-interface {v12, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 63
    :cond_c
    invoke-virtual {v0, v11}, Lez;->c(I)V

    goto/16 :goto_6

    :sswitch_a
    move/from16 v20, v11

    move/from16 v19, v12

    and-int/lit16 v11, v7, 0x200

    if-eq v11, v14, :cond_d

    .line 64
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iput-object v11, v1, Lku1;->m:Ljava/util/List;

    or-int/lit16 v7, v7, 0x200

    .line 65
    :cond_d
    iget-object v11, v1, Lku1;->m:Ljava/util/List;

    .line 66
    invoke-virtual {v0}, Lez;->k()I

    move-result v12

    .line 67
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :sswitch_b
    move/from16 v20, v11

    move/from16 v19, v12

    and-int/lit16 v11, v7, 0x100

    if-eq v11, v4, :cond_e

    .line 68
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iput-object v11, v1, Lku1;->l:Ljava/util/List;

    or-int/lit16 v7, v7, 0x100

    .line 69
    :cond_e
    iget-object v11, v1, Lku1;->l:Ljava/util/List;

    sget-object v12, LCu1;->u:LtD0;

    invoke-virtual {v0, v12, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :sswitch_c
    move/from16 v20, v11

    move/from16 v19, v12

    .line 70
    iget v11, v1, Lku1;->c:I

    or-int/lit8 v11, v11, 0x1

    iput v11, v1, Lku1;->c:I

    .line 71
    invoke-virtual {v0}, Lez;->k()I

    move-result v11

    .line 72
    iput v11, v1, Lku1;->d:I

    goto/16 :goto_6

    :sswitch_d
    move/from16 v20, v11

    move/from16 v19, v12

    .line 73
    iget v11, v1, Lku1;->c:I

    or-int/lit8 v11, v11, 0x40

    iput v11, v1, Lku1;->c:I

    .line 74
    invoke-virtual {v0}, Lez;->k()I

    move-result v11

    .line 75
    iput v11, v1, Lku1;->k:I

    goto/16 :goto_6

    :sswitch_e
    move/from16 v20, v11

    move/from16 v19, v12

    .line 76
    iget v11, v1, Lku1;->c:I

    or-int/lit8 v11, v11, 0x10

    iput v11, v1, Lku1;->c:I

    .line 77
    invoke-virtual {v0}, Lez;->k()I

    move-result v11

    .line 78
    iput v11, v1, Lku1;->h:I

    goto/16 :goto_6

    :sswitch_f
    move/from16 v20, v11

    move/from16 v19, v12

    and-int/lit16 v11, v7, 0x800

    if-eq v11, v8, :cond_f

    .line 79
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iput-object v11, v1, Lku1;->p:Ljava/util/List;

    or-int/lit16 v7, v7, 0x800

    .line 80
    :cond_f
    iget-object v11, v1, Lku1;->p:Ljava/util/List;

    sget-object v12, LKu1;->o:LtD0;

    invoke-virtual {v0, v12, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :sswitch_10
    move/from16 v20, v11

    move/from16 v19, v12

    .line 81
    iget v11, v1, Lku1;->c:I

    and-int/lit8 v11, v11, 0x20

    move/from16 v12, v17

    if-ne v11, v12, :cond_10

    .line 82
    iget-object v11, v1, Lku1;->j:LCu1;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-static {v11}, LCu1;->p(LCu1;)LBu1;

    move-result-object v18

    :cond_10
    move-object/from16 v11, v18

    .line 84
    sget-object v12, LCu1;->u:LtD0;

    invoke-virtual {v0, v12, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v12

    check-cast v12, LCu1;

    iput-object v12, v1, Lku1;->j:LCu1;

    if-eqz v11, :cond_11

    .line 85
    invoke-virtual {v11, v12}, LBu1;->g(LCu1;)LBu1;

    .line 86
    invoke-virtual {v11}, LBu1;->e()LCu1;

    move-result-object v11

    iput-object v11, v1, Lku1;->j:LCu1;

    .line 87
    :cond_11
    iget v11, v1, Lku1;->c:I

    const/16 v17, 0x20

    or-int/lit8 v11, v11, 0x20

    iput v11, v1, Lku1;->c:I

    goto/16 :goto_6

    :sswitch_11
    move/from16 v20, v11

    move/from16 v19, v12

    and-int/lit8 v11, v7, 0x20

    const/16 v12, 0x20

    if-eq v11, v12, :cond_12

    .line 88
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iput-object v11, v1, Lku1;->i:Ljava/util/List;

    or-int/lit8 v7, v7, 0x20

    .line 89
    :cond_12
    iget-object v11, v1, Lku1;->i:Ljava/util/List;

    sget-object v12, LHu1;->n:LtD0;

    invoke-virtual {v0, v12, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :sswitch_12
    move/from16 v20, v11

    move/from16 v19, v12

    .line 90
    iget v11, v1, Lku1;->c:I

    const/16 v12, 0x8

    and-int/2addr v11, v12

    if-ne v11, v12, :cond_13

    .line 91
    iget-object v11, v1, Lku1;->g:LCu1;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    invoke-static {v11}, LCu1;->p(LCu1;)LBu1;

    move-result-object v18

    :cond_13
    move-object/from16 v11, v18

    .line 93
    sget-object v13, LCu1;->u:LtD0;

    invoke-virtual {v0, v13, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v13

    check-cast v13, LCu1;

    iput-object v13, v1, Lku1;->g:LCu1;

    if-eqz v11, :cond_14

    .line 94
    invoke-virtual {v11, v13}, LBu1;->g(LCu1;)LBu1;

    .line 95
    invoke-virtual {v11}, LBu1;->e()LCu1;

    move-result-object v11

    iput-object v11, v1, Lku1;->g:LCu1;

    .line 96
    :cond_14
    iget v11, v1, Lku1;->c:I

    or-int/2addr v11, v12

    iput v11, v1, Lku1;->c:I

    goto :goto_6

    :sswitch_13
    move/from16 v20, v11

    move/from16 v19, v12

    .line 97
    iget v11, v1, Lku1;->c:I

    or-int/lit8 v11, v11, 0x4

    iput v11, v1, Lku1;->c:I

    .line 98
    invoke-virtual {v0}, Lez;->k()I

    move-result v11

    .line 99
    iput v11, v1, Lku1;->f:I

    goto :goto_6

    :sswitch_14
    move/from16 v20, v11

    move/from16 v19, v12

    .line 100
    iget v11, v1, Lku1;->c:I

    or-int/lit8 v11, v11, 0x2

    iput v11, v1, Lku1;->c:I

    .line 101
    invoke-virtual {v0}, Lez;->k()I

    move-result v11

    .line 102
    iput v11, v1, Lku1;->e:I
    :try_end_3
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_3 .. :try_end_3} :catch_7
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_6
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :cond_15
    :goto_6
    move/from16 v4, v16

    goto/16 :goto_0

    .line 103
    :goto_7
    :try_start_4
    new-instance v2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 104
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 105
    iput-object v1, v2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 106
    throw v2

    .line 107
    :goto_8
    iput-object v1, v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 108
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :goto_9
    and-int/lit8 v2, v7, 0x20

    const/16 v12, 0x20

    if-ne v2, v12, :cond_16

    .line 109
    iget-object v2, v1, Lku1;->i:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lku1;->i:Ljava/util/List;

    :cond_16
    and-int/lit16 v2, v7, 0x800

    if-ne v2, v8, :cond_17

    .line 110
    iget-object v2, v1, Lku1;->p:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lku1;->p:Ljava/util/List;

    :cond_17
    and-int/lit16 v2, v7, 0x100

    if-ne v2, v4, :cond_18

    .line 111
    iget-object v2, v1, Lku1;->l:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lku1;->l:Ljava/util/List;

    :cond_18
    and-int/lit16 v2, v7, 0x200

    if-ne v2, v14, :cond_19

    .line 112
    iget-object v2, v1, Lku1;->m:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lku1;->m:Ljava/util/List;

    :cond_19
    and-int v2, v7, v9

    if-ne v2, v9, :cond_1a

    .line 113
    iget-object v2, v1, Lku1;->u:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lku1;->u:Ljava/util/List;

    :cond_1a
    and-int/lit16 v2, v7, 0x400

    if-ne v2, v10, :cond_1b

    .line 114
    iget-object v2, v1, Lku1;->o:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lku1;->o:Ljava/util/List;

    :cond_1b
    and-int/lit16 v2, v7, 0x2000

    if-ne v2, v15, :cond_1c

    .line 115
    iget-object v2, v1, Lku1;->r:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lku1;->r:Ljava/util/List;

    :cond_1c
    and-int v2, v7, v20

    move/from16 v4, v20

    if-ne v2, v4, :cond_1d

    .line 116
    iget-object v2, v1, Lku1;->t:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lku1;->t:Ljava/util/List;

    :cond_1d
    and-int v2, v7, v19

    move/from16 v4, v19

    if-ne v2, v4, :cond_1e

    .line 117
    iget-object v2, v1, Lku1;->v:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lku1;->v:Ljava/util/List;

    .line 118
    :cond_1e
    :try_start_5
    invoke-virtual {v5}, Laj;->m()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_8
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 119
    :catch_8
    invoke-virtual {v3}, Lts;->g()Lvs;

    move-result-object v2

    iput-object v2, v1, Lku1;->b:Lvs;

    goto :goto_a

    :catchall_4
    move-exception v0

    invoke-virtual {v3}, Lts;->g()Lvs;

    move-result-object v2

    iput-object v2, v1, Lku1;->b:Lvs;

    .line 120
    throw v0

    .line 121
    :goto_a
    invoke-virtual {v1}, LOf0;->k()V

    .line 122
    throw v0

    :cond_1f
    and-int/lit8 v0, v7, 0x20

    const/16 v12, 0x20

    if-ne v0, v12, :cond_20

    .line 123
    iget-object v0, v1, Lku1;->i:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lku1;->i:Ljava/util/List;

    :cond_20
    and-int/lit16 v0, v7, 0x800

    if-ne v0, v8, :cond_21

    .line 124
    iget-object v0, v1, Lku1;->p:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lku1;->p:Ljava/util/List;

    :cond_21
    and-int/lit16 v0, v7, 0x100

    if-ne v0, v4, :cond_22

    .line 125
    iget-object v0, v1, Lku1;->l:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lku1;->l:Ljava/util/List;

    :cond_22
    and-int/lit16 v0, v7, 0x200

    if-ne v0, v14, :cond_23

    .line 126
    iget-object v0, v1, Lku1;->m:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lku1;->m:Ljava/util/List;

    :cond_23
    and-int v0, v7, v9

    if-ne v0, v9, :cond_24

    .line 127
    iget-object v0, v1, Lku1;->u:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lku1;->u:Ljava/util/List;

    :cond_24
    and-int/lit16 v0, v7, 0x400

    if-ne v0, v10, :cond_25

    .line 128
    iget-object v0, v1, Lku1;->o:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lku1;->o:Ljava/util/List;

    :cond_25
    and-int/lit16 v0, v7, 0x2000

    if-ne v0, v15, :cond_26

    .line 129
    iget-object v0, v1, Lku1;->r:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lku1;->r:Ljava/util/List;

    :cond_26
    const v4, 0x8000

    and-int v0, v7, v4

    if-ne v0, v4, :cond_27

    .line 130
    iget-object v0, v1, Lku1;->t:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lku1;->t:Ljava/util/List;

    :cond_27
    const/high16 v4, 0x20000

    and-int v0, v7, v4

    if-ne v0, v4, :cond_28

    .line 131
    iget-object v0, v1, Lku1;->v:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lku1;->v:Ljava/util/List;

    .line 132
    :cond_28
    :try_start_6
    invoke-virtual {v5}, Laj;->m()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_9
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 133
    :catch_9
    invoke-virtual {v3}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, v1, Lku1;->b:Lvs;

    goto :goto_b

    :catchall_5
    move-exception v0

    invoke-virtual {v3}, Lts;->g()Lvs;

    move-result-object v2

    iput-object v2, v1, Lku1;->b:Lvs;

    .line 134
    throw v0

    .line 135
    :goto_b
    invoke-virtual {v1}, LOf0;->k()V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x8 -> :sswitch_14
        0x10 -> :sswitch_13
        0x1a -> :sswitch_12
        0x22 -> :sswitch_11
        0x2a -> :sswitch_10
        0x32 -> :sswitch_f
        0x38 -> :sswitch_e
        0x40 -> :sswitch_d
        0x48 -> :sswitch_c
        0x52 -> :sswitch_b
        0x58 -> :sswitch_a
        0x5a -> :sswitch_9
        0x62 -> :sswitch_8
        0x6a -> :sswitch_7
        0xf2 -> :sswitch_6
        0xf8 -> :sswitch_5
        0xfa -> :sswitch_4
        0x102 -> :sswitch_3
        0x10a -> :sswitch_2
        0x112 -> :sswitch_1
    .end sparse-switch
.end method

.method public constructor <init>(Lju1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LOf0;-><init>(LNf0;)V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lku1;->n:I

    .line 3
    iput-byte v0, p0, Lku1;->w:B

    .line 4
    iput v0, p0, Lku1;->x:I

    .line 5
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 6
    iput-object p1, p0, Lku1;->b:Lvs;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 9

    iget v0, p0, Lku1;->x:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, Lku1;->c:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v0, v1, :cond_1

    iget v0, p0, Lku1;->e:I

    invoke-static {v3, v0}, Laj;->f(II)I

    move-result v0

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    iget v4, p0, Lku1;->c:I

    const/4 v5, 0x4

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_2

    iget v4, p0, Lku1;->f:I

    invoke-static {v1, v4}, Laj;->f(II)I

    move-result v4

    add-int/2addr v0, v4

    :cond_2
    iget v4, p0, Lku1;->c:I

    const/16 v6, 0x8

    and-int/2addr v4, v6

    if-ne v4, v6, :cond_3

    const/4 v4, 0x3

    iget-object v7, p0, Lku1;->g:LCu1;

    invoke-static {v4, v7}, Laj;->h(ILD1;)I

    move-result v4

    add-int/2addr v0, v4

    :cond_3
    move v4, v2

    :goto_1
    iget-object v7, p0, Lku1;->i:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    if-ge v4, v7, :cond_4

    iget-object v7, p0, Lku1;->i:Ljava/util/List;

    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LD1;

    invoke-static {v5, v7}, Laj;->h(ILD1;)I

    move-result v7

    add-int/2addr v0, v7

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_4
    iget v4, p0, Lku1;->c:I

    const/16 v5, 0x20

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_5

    const/4 v4, 0x5

    iget-object v7, p0, Lku1;->j:LCu1;

    invoke-static {v4, v7}, Laj;->h(ILD1;)I

    move-result v4

    add-int/2addr v0, v4

    :cond_5
    move v4, v2

    :goto_2
    iget-object v7, p0, Lku1;->p:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    if-ge v4, v7, :cond_6

    iget-object v7, p0, Lku1;->p:Ljava/util/List;

    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LD1;

    const/4 v8, 0x6

    invoke-static {v8, v7}, Laj;->h(ILD1;)I

    move-result v7

    add-int/2addr v0, v7

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_6
    iget v4, p0, Lku1;->c:I

    const/16 v7, 0x10

    and-int/2addr v4, v7

    if-ne v4, v7, :cond_7

    const/4 v4, 0x7

    iget v7, p0, Lku1;->h:I

    invoke-static {v4, v7}, Laj;->f(II)I

    move-result v4

    add-int/2addr v0, v4

    :cond_7
    iget v4, p0, Lku1;->c:I

    const/16 v7, 0x40

    and-int/2addr v4, v7

    if-ne v4, v7, :cond_8

    iget v4, p0, Lku1;->k:I

    invoke-static {v6, v4}, Laj;->f(II)I

    move-result v4

    add-int/2addr v0, v4

    :cond_8
    iget v4, p0, Lku1;->c:I

    and-int/2addr v4, v3

    if-ne v4, v3, :cond_9

    const/16 v3, 0x9

    iget v4, p0, Lku1;->d:I

    invoke-static {v3, v4}, Laj;->f(II)I

    move-result v3

    add-int/2addr v0, v3

    :cond_9
    move v3, v2

    :goto_3
    iget-object v4, p0, Lku1;->l:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_a

    iget-object v4, p0, Lku1;->l:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD1;

    const/16 v6, 0xa

    invoke-static {v6, v4}, Laj;->h(ILD1;)I

    move-result v4

    add-int/2addr v0, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_a
    move v3, v2

    move v4, v3

    :goto_4
    iget-object v6, p0, Lku1;->m:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-ge v3, v6, :cond_b

    iget-object v6, p0, Lku1;->m:Ljava/util/List;

    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static {v6}, Laj;->g(I)I

    move-result v6

    add-int/2addr v4, v6

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_b
    add-int/2addr v0, v4

    iget-object v3, p0, Lku1;->m:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_c

    add-int/lit8 v0, v0, 0x1

    invoke-static {v4}, Laj;->g(I)I

    move-result v3

    add-int/2addr v0, v3

    :cond_c
    iput v4, p0, Lku1;->n:I

    move v3, v2

    :goto_5
    iget-object v4, p0, Lku1;->u:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_d

    iget-object v4, p0, Lku1;->u:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD1;

    const/16 v6, 0xc

    invoke-static {v6, v4}, Laj;->h(ILD1;)I

    move-result v4

    add-int/2addr v0, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :cond_d
    move v3, v2

    :goto_6
    iget-object v4, p0, Lku1;->o:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_e

    iget-object v4, p0, Lku1;->o:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD1;

    const/16 v6, 0xd

    invoke-static {v6, v4}, Laj;->h(ILD1;)I

    move-result v4

    add-int/2addr v0, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_6

    :cond_e
    iget v3, p0, Lku1;->c:I

    const/16 v4, 0x80

    and-int/2addr v3, v4

    if-ne v3, v4, :cond_f

    const/16 v3, 0x1e

    iget-object v4, p0, Lku1;->q:LIu1;

    invoke-static {v3, v4}, Laj;->h(ILD1;)I

    move-result v3

    add-int/2addr v0, v3

    :cond_f
    move v3, v2

    move v4, v3

    :goto_7
    iget-object v6, p0, Lku1;->r:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-ge v3, v6, :cond_10

    iget-object v6, p0, Lku1;->r:Ljava/util/List;

    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static {v6}, Laj;->g(I)I

    move-result v6

    add-int/2addr v4, v6

    add-int/lit8 v3, v3, 0x1

    goto :goto_7

    :cond_10
    add-int/2addr v0, v4

    iget-object v3, p0, Lku1;->r:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    mul-int/2addr v3, v1

    add-int/2addr v3, v0

    iget v0, p0, Lku1;->c:I

    const/16 v1, 0x100

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_11

    iget-object v0, p0, Lku1;->s:LZt1;

    invoke-static {v5, v0}, Laj;->h(ILD1;)I

    move-result v0

    add-int/2addr v3, v0

    :cond_11
    move v0, v2

    :goto_8
    iget-object v1, p0, Lku1;->t:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_12

    iget-object v1, p0, Lku1;->t:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    const/16 v4, 0x21

    invoke-static {v4, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_8

    :cond_12
    :goto_9
    iget-object v0, p0, Lku1;->v:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v2, v0, :cond_13

    iget-object v0, p0, Lku1;->v:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD1;

    const/16 v1, 0x22

    invoke-static {v1, v0}, Laj;->h(ILD1;)I

    move-result v0

    add-int/2addr v3, v0

    add-int/lit8 v2, v2, 0x1

    goto :goto_9

    :cond_13
    invoke-virtual {p0}, LOf0;->h()I

    move-result v0

    add-int/2addr v0, v3

    iget-object v1, p0, Lku1;->b:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, Lku1;->x:I

    return v1
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, Lju1;->f()Lju1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, Lju1;->f()Lju1;

    move-result-object v0

    invoke-virtual {v0, p0}, Lju1;->g(Lku1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 8

    invoke-virtual {p0}, Lku1;->a()I

    new-instance v0, Lgz2;

    invoke-direct {v0, p0}, Lgz2;-><init>(LOf0;)V

    iget v1, p0, Lku1;->c:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    const/4 v3, 0x1

    if-ne v1, v2, :cond_0

    iget v1, p0, Lku1;->e:I

    invoke-virtual {p1, v3, v1}, Laj;->A(II)V

    :cond_0
    iget v1, p0, Lku1;->c:I

    const/4 v4, 0x4

    and-int/2addr v1, v4

    if-ne v1, v4, :cond_1

    iget v1, p0, Lku1;->f:I

    invoke-virtual {p1, v2, v1}, Laj;->A(II)V

    :cond_1
    iget v1, p0, Lku1;->c:I

    const/16 v2, 0x8

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    const/4 v1, 0x3

    iget-object v5, p0, Lku1;->g:LCu1;

    invoke-virtual {p1, v1, v5}, Laj;->C(ILD1;)V

    :cond_2
    const/4 v1, 0x0

    move v5, v1

    :goto_0
    iget-object v6, p0, Lku1;->i:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-ge v5, v6, :cond_3

    iget-object v6, p0, Lku1;->i:Ljava/util/List;

    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LD1;

    invoke-virtual {p1, v4, v6}, Laj;->C(ILD1;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    iget v4, p0, Lku1;->c:I

    const/16 v5, 0x20

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_4

    const/4 v4, 0x5

    iget-object v6, p0, Lku1;->j:LCu1;

    invoke-virtual {p1, v4, v6}, Laj;->C(ILD1;)V

    :cond_4
    move v4, v1

    :goto_1
    iget-object v6, p0, Lku1;->p:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-ge v4, v6, :cond_5

    iget-object v6, p0, Lku1;->p:Ljava/util/List;

    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LD1;

    const/4 v7, 0x6

    invoke-virtual {p1, v7, v6}, Laj;->C(ILD1;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_5
    iget v4, p0, Lku1;->c:I

    const/16 v6, 0x10

    and-int/2addr v4, v6

    if-ne v4, v6, :cond_6

    const/4 v4, 0x7

    iget v6, p0, Lku1;->h:I

    invoke-virtual {p1, v4, v6}, Laj;->A(II)V

    :cond_6
    iget v4, p0, Lku1;->c:I

    const/16 v6, 0x40

    and-int/2addr v4, v6

    if-ne v4, v6, :cond_7

    iget v4, p0, Lku1;->k:I

    invoke-virtual {p1, v2, v4}, Laj;->A(II)V

    :cond_7
    iget v2, p0, Lku1;->c:I

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_8

    const/16 v2, 0x9

    iget v3, p0, Lku1;->d:I

    invoke-virtual {p1, v2, v3}, Laj;->A(II)V

    :cond_8
    move v2, v1

    :goto_2
    iget-object v3, p0, Lku1;->l:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_9

    iget-object v3, p0, Lku1;->l:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/16 v4, 0xa

    invoke-virtual {p1, v4, v3}, Laj;->C(ILD1;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_9
    iget-object v2, p0, Lku1;->m:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_a

    const/16 v2, 0x5a

    invoke-virtual {p1, v2}, Laj;->J(I)V

    iget v2, p0, Lku1;->n:I

    invoke-virtual {p1, v2}, Laj;->J(I)V

    :cond_a
    move v2, v1

    :goto_3
    iget-object v3, p0, Lku1;->m:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_b

    iget-object v3, p0, Lku1;->m:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {p1, v3}, Laj;->B(I)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_b
    move v2, v1

    :goto_4
    iget-object v3, p0, Lku1;->u:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_c

    iget-object v3, p0, Lku1;->u:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/16 v4, 0xc

    invoke-virtual {p1, v4, v3}, Laj;->C(ILD1;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_c
    move v2, v1

    :goto_5
    iget-object v3, p0, Lku1;->o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_d

    iget-object v3, p0, Lku1;->o:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/16 v4, 0xd

    invoke-virtual {p1, v4, v3}, Laj;->C(ILD1;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_d
    iget v2, p0, Lku1;->c:I

    const/16 v3, 0x80

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_e

    const/16 v2, 0x1e

    iget-object v3, p0, Lku1;->q:LIu1;

    invoke-virtual {p1, v2, v3}, Laj;->C(ILD1;)V

    :cond_e
    move v2, v1

    :goto_6
    iget-object v3, p0, Lku1;->r:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_f

    iget-object v3, p0, Lku1;->r:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/16 v4, 0x1f

    invoke-virtual {p1, v4, v3}, Laj;->A(II)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_6

    :cond_f
    iget v2, p0, Lku1;->c:I

    const/16 v3, 0x100

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_10

    iget-object v2, p0, Lku1;->s:LZt1;

    invoke-virtual {p1, v5, v2}, Laj;->C(ILD1;)V

    :cond_10
    move v2, v1

    :goto_7
    iget-object v3, p0, Lku1;->t:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_11

    iget-object v3, p0, Lku1;->t:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/16 v4, 0x21

    invoke-virtual {p1, v4, v3}, Laj;->C(ILD1;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_7

    :cond_11
    :goto_8
    iget-object v2, p0, Lku1;->v:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_12

    iget-object v2, p0, Lku1;->v:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD1;

    const/16 v3, 0x22

    invoke-virtual {p1, v3, v2}, Laj;->C(ILD1;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_8

    :cond_12
    const/16 v1, 0x4a38

    invoke-virtual {v0, v1, p1}, Lgz2;->w(ILaj;)V

    iget-object v0, p0, Lku1;->b:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final getDefaultInstanceForType()LD1;
    .locals 1

    sget-object v0, Lku1;->y:Lku1;

    return-object v0
.end method

.method public final isInitialized()Z
    .locals 5

    iget-byte v0, p0, Lku1;->w:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, Lku1;->c:I

    and-int/lit8 v3, v0, 0x4

    const/4 v4, 0x4

    if-ne v3, v4, :cond_15

    const/16 v3, 0x8

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_2

    iget-object v0, p0, Lku1;->g:LCu1;

    invoke-virtual {v0}, LCu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_2

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_2
    move v0, v2

    :goto_0
    iget-object v3, p0, Lku1;->i:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_4

    iget-object v3, p0, Lku1;->i:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LHu1;

    invoke-virtual {v3}, LHu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_3

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_4
    iget v0, p0, Lku1;->c:I

    const/16 v3, 0x20

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_5

    iget-object v0, p0, Lku1;->j:LCu1;

    invoke-virtual {v0}, LCu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_5

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_5
    move v0, v2

    :goto_1
    iget-object v3, p0, Lku1;->l:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_7

    iget-object v3, p0, Lku1;->l:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LCu1;

    invoke-virtual {v3}, LCu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_6

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_6
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_7
    move v0, v2

    :goto_2
    iget-object v3, p0, Lku1;->o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_9

    iget-object v3, p0, Lku1;->o:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LKu1;

    invoke-virtual {v3}, LKu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_8

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_8
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_9
    move v0, v2

    :goto_3
    iget-object v3, p0, Lku1;->p:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_b

    iget-object v3, p0, Lku1;->p:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LKu1;

    invoke-virtual {v3}, LKu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_a

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_a
    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_b
    iget v0, p0, Lku1;->c:I

    const/16 v3, 0x80

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_c

    iget-object v0, p0, Lku1;->q:LIu1;

    invoke-virtual {v0}, LIu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_c

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_c
    iget v0, p0, Lku1;->c:I

    const/16 v3, 0x100

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_d

    iget-object v0, p0, Lku1;->s:LZt1;

    invoke-virtual {v0}, LZt1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_d

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_d
    move v0, v2

    :goto_4
    iget-object v3, p0, Lku1;->t:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_f

    iget-object v3, p0, Lku1;->t:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LVt1;

    invoke-virtual {v3}, LVt1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_e

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_e
    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_f
    move v0, v2

    :goto_5
    iget-object v3, p0, Lku1;->u:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_11

    iget-object v3, p0, Lku1;->u:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRt1;

    invoke-virtual {v3}, LRt1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_10

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_10
    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :cond_11
    move v0, v2

    :goto_6
    iget-object v3, p0, Lku1;->v:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_13

    iget-object v3, p0, Lku1;->v:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRt1;

    invoke-virtual {v3}, LRt1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_12

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_12
    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_13
    invoke-virtual {p0}, LOf0;->g()Z

    move-result v0

    if-nez v0, :cond_14

    iput-byte v2, p0, Lku1;->w:B

    return v2

    :cond_14
    iput-byte v1, p0, Lku1;->w:B

    return v1

    :cond_15
    iput-byte v2, p0, Lku1;->w:B

    return v2
.end method

.method public final n()V
    .locals 3

    const/4 v0, 0x6

    iput v0, p0, Lku1;->d:I

    iput v0, p0, Lku1;->e:I

    const/4 v0, 0x0

    iput v0, p0, Lku1;->f:I

    sget-object v1, LCu1;->t:LCu1;

    iput-object v1, p0, Lku1;->g:LCu1;

    iput v0, p0, Lku1;->h:I

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, p0, Lku1;->i:Ljava/util/List;

    iput-object v1, p0, Lku1;->j:LCu1;

    iput v0, p0, Lku1;->k:I

    iput-object v2, p0, Lku1;->l:Ljava/util/List;

    iput-object v2, p0, Lku1;->m:Ljava/util/List;

    iput-object v2, p0, Lku1;->o:Ljava/util/List;

    iput-object v2, p0, Lku1;->p:Ljava/util/List;

    sget-object v0, LIu1;->g:LIu1;

    iput-object v0, p0, Lku1;->q:LIu1;

    iput-object v2, p0, Lku1;->r:Ljava/util/List;

    sget-object v0, LZt1;->e:LZt1;

    iput-object v0, p0, Lku1;->s:LZt1;

    iput-object v2, p0, Lku1;->t:Ljava/util/List;

    iput-object v2, p0, Lku1;->u:Ljava/util/List;

    iput-object v2, p0, Lku1;->v:Ljava/util/List;

    return-void
.end method
