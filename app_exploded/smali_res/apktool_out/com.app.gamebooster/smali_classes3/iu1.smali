.class public final Liu1;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final l:Liu1;

.field public static final m:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:I

.field public c:I

.field public d:I

.field public e:Lhu1;

.field public f:LCu1;

.field public g:I

.field public h:Ljava/util/List;

.field public i:Ljava/util/List;

.field public j:B

.field public k:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LtD0;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, Liu1;->m:LtD0;

    new-instance v0, Liu1;

    invoke-direct {v0}, Liu1;-><init>()V

    sput-object v0, Liu1;->l:Liu1;

    const/4 v1, 0x0

    iput v1, v0, Liu1;->c:I

    iput v1, v0, Liu1;->d:I

    sget-object v2, Lhu1;->b:Lhu1;

    iput-object v2, v0, Liu1;->e:Lhu1;

    sget-object v2, LCu1;->t:LCu1;

    iput-object v2, v0, Liu1;->f:LCu1;

    iput v1, v0, Liu1;->g:I

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Liu1;->h:Ljava/util/List;

    iput-object v1, v0, Liu1;->i:Ljava/util/List;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, Liu1;->j:B

    .line 3
    iput v0, p0, Liu1;->k:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, Liu1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v3, -0x1

    .line 6
    iput-byte v3, v1, Liu1;->j:B

    .line 7
    iput v3, v1, Liu1;->k:I

    const/4 v3, 0x0

    .line 8
    iput v3, v1, Liu1;->c:I

    .line 9
    iput v3, v1, Liu1;->d:I

    .line 10
    sget-object v4, Lhu1;->b:Lhu1;

    iput-object v4, v1, Liu1;->e:Lhu1;

    .line 11
    sget-object v5, LCu1;->t:LCu1;

    .line 12
    iput-object v5, v1, Liu1;->f:LCu1;

    .line 13
    iput v3, v1, Liu1;->g:I

    .line 14
    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v5, v1, Liu1;->h:Ljava/util/List;

    .line 15
    iput-object v5, v1, Liu1;->i:Ljava/util/List;

    .line 16
    new-instance v5, Lts;

    invoke-direct {v5}, Lts;-><init>()V

    const/4 v6, 0x1

    .line 17
    invoke-static {v5, v6}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v7

    move v8, v3

    :cond_0
    :goto_0
    const/16 v9, 0x20

    const/16 v10, 0x40

    if-nez v3, :cond_13

    .line 18
    :try_start_0
    invoke-virtual {v0}, Lez;->n()I

    move-result v11
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v11, :cond_1

    const/16 v12, 0x8

    if-eq v11, v12, :cond_10

    const/4 v13, 0x2

    const/16 v14, 0x10

    if-eq v11, v14, :cond_f

    const/16 v15, 0x18

    const/16 v16, 0x0

    if-eq v11, v15, :cond_a

    const/16 v13, 0x22

    if-eq v11, v13, :cond_7

    const/16 v12, 0x28

    if-eq v11, v12, :cond_6

    const/16 v12, 0x32

    .line 19
    sget-object v13, Liu1;->m:LtD0;

    if-eq v11, v12, :cond_4

    const/16 v12, 0x3a

    if-eq v11, v12, :cond_2

    .line 20
    :try_start_1
    invoke-virtual {v0, v11, v7}, Lez;->q(ILaj;)Z

    move-result v9

    if-nez v9, :cond_0

    :cond_1
    move v3, v6

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_5

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :catch_1
    move-exception v0

    goto/16 :goto_4

    :cond_2
    and-int/lit8 v11, v8, 0x40

    if-eq v11, v10, :cond_3

    .line 21
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iput-object v11, v1, Liu1;->i:Ljava/util/List;

    or-int/lit8 v8, v8, 0x40

    .line 22
    :cond_3
    iget-object v11, v1, Liu1;->i:Ljava/util/List;

    invoke-virtual {v0, v13, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    and-int/lit8 v11, v8, 0x20

    if-eq v11, v9, :cond_5

    .line 23
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iput-object v11, v1, Liu1;->h:Ljava/util/List;

    or-int/lit8 v8, v8, 0x20

    .line 24
    :cond_5
    iget-object v11, v1, Liu1;->h:Ljava/util/List;

    invoke-virtual {v0, v13, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 25
    :cond_6
    iget v11, v1, Liu1;->b:I

    or-int/2addr v11, v14

    iput v11, v1, Liu1;->b:I

    .line 26
    invoke-virtual {v0}, Lez;->k()I

    move-result v11

    .line 27
    iput v11, v1, Liu1;->g:I

    goto :goto_0

    .line 28
    :cond_7
    iget v11, v1, Liu1;->b:I

    and-int/2addr v11, v12

    if-ne v11, v12, :cond_8

    .line 29
    iget-object v11, v1, Liu1;->f:LCu1;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {v11}, LCu1;->p(LCu1;)LBu1;

    move-result-object v16

    :cond_8
    move-object/from16 v11, v16

    .line 31
    sget-object v13, LCu1;->u:LtD0;

    invoke-virtual {v0, v13, v2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v13

    check-cast v13, LCu1;

    iput-object v13, v1, Liu1;->f:LCu1;

    if-eqz v11, :cond_9

    .line 32
    invoke-virtual {v11, v13}, LBu1;->g(LCu1;)LBu1;

    .line 33
    invoke-virtual {v11}, LBu1;->e()LCu1;

    move-result-object v11

    iput-object v11, v1, Liu1;->f:LCu1;

    .line 34
    :cond_9
    iget v11, v1, Liu1;->b:I

    or-int/2addr v11, v12

    iput v11, v1, Liu1;->b:I

    goto/16 :goto_0

    .line 35
    :cond_a
    invoke-virtual {v0}, Lez;->k()I

    move-result v12

    if-eqz v12, :cond_d

    if-eq v12, v6, :cond_c

    if-eq v12, v13, :cond_b

    :goto_1
    move-object/from16 v13, v16

    goto :goto_2

    .line 36
    :cond_b
    sget-object v16, Lhu1;->d:Lhu1;

    goto :goto_1

    .line 37
    :cond_c
    sget-object v16, Lhu1;->c:Lhu1;

    goto :goto_1

    :cond_d
    move-object v13, v4

    :goto_2
    if-nez v13, :cond_e

    .line 38
    invoke-virtual {v7, v11}, Laj;->J(I)V

    .line 39
    invoke-virtual {v7, v12}, Laj;->J(I)V

    goto/16 :goto_0

    .line 40
    :cond_e
    iget v11, v1, Liu1;->b:I

    or-int/lit8 v11, v11, 0x4

    iput v11, v1, Liu1;->b:I

    .line 41
    iput-object v13, v1, Liu1;->e:Lhu1;

    goto/16 :goto_0

    .line 42
    :cond_f
    iget v11, v1, Liu1;->b:I

    or-int/2addr v11, v13

    iput v11, v1, Liu1;->b:I

    .line 43
    invoke-virtual {v0}, Lez;->k()I

    move-result v11

    .line 44
    iput v11, v1, Liu1;->d:I

    goto/16 :goto_0

    .line 45
    :cond_10
    iget v11, v1, Liu1;->b:I

    or-int/2addr v11, v6

    iput v11, v1, Liu1;->b:I

    .line 46
    invoke-virtual {v0}, Lez;->k()I

    move-result v11

    .line 47
    iput v11, v1, Liu1;->c:I
    :try_end_1
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_0

    .line 48
    :goto_3
    :try_start_2
    new-instance v2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 49
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 50
    iput-object v1, v2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 51
    throw v2

    .line 52
    :goto_4
    iput-object v1, v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 53
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_5
    and-int/lit8 v2, v8, 0x20

    if-ne v2, v9, :cond_11

    .line 54
    iget-object v2, v1, Liu1;->h:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Liu1;->h:Ljava/util/List;

    :cond_11
    and-int/lit8 v2, v8, 0x40

    if-ne v2, v10, :cond_12

    .line 55
    iget-object v2, v1, Liu1;->i:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Liu1;->i:Ljava/util/List;

    .line 56
    :cond_12
    :try_start_3
    invoke-virtual {v7}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 57
    :catch_2
    invoke-virtual {v5}, Lts;->g()Lvs;

    move-result-object v2

    iput-object v2, v1, Liu1;->a:Lvs;

    goto :goto_6

    :catchall_1
    move-exception v0

    invoke-virtual {v5}, Lts;->g()Lvs;

    move-result-object v2

    iput-object v2, v1, Liu1;->a:Lvs;

    .line 58
    throw v0

    .line 59
    :goto_6
    throw v0

    :cond_13
    and-int/lit8 v0, v8, 0x20

    if-ne v0, v9, :cond_14

    .line 60
    iget-object v0, v1, Liu1;->h:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Liu1;->h:Ljava/util/List;

    :cond_14
    and-int/lit8 v0, v8, 0x40

    if-ne v0, v10, :cond_15

    .line 61
    iget-object v0, v1, Liu1;->i:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Liu1;->i:Ljava/util/List;

    .line 62
    :cond_15
    :try_start_4
    invoke-virtual {v7}, Laj;->m()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 63
    :catch_3
    invoke-virtual {v5}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, v1, Liu1;->a:Lvs;

    return-void

    :catchall_2
    move-exception v0

    invoke-virtual {v5}, Lts;->g()Lvs;

    move-result-object v2

    iput-object v2, v1, Liu1;->a:Lvs;

    .line 64
    throw v0
.end method

.method public constructor <init>(Lgu1;)V
    .locals 1

    .line 65
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 66
    iput-byte v0, p0, Liu1;->j:B

    .line 67
    iput v0, p0, Liu1;->k:I

    .line 68
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 69
    iput-object p1, p0, Liu1;->a:Lvs;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 5

    iget v0, p0, Liu1;->k:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, Liu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_1

    iget v0, p0, Liu1;->c:I

    invoke-static {v1, v0}, Laj;->f(II)I

    move-result v0

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    iget v1, p0, Liu1;->b:I

    const/4 v3, 0x2

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_2

    iget v1, p0, Liu1;->d:I

    invoke-static {v3, v1}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_2
    iget v1, p0, Liu1;->b:I

    const/4 v3, 0x4

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_3

    iget-object v1, p0, Liu1;->e:Lhu1;

    iget v1, v1, Lhu1;->a:I

    const/4 v4, 0x3

    invoke-static {v4, v1}, Laj;->e(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_3
    iget v1, p0, Liu1;->b:I

    const/16 v4, 0x8

    and-int/2addr v1, v4

    if-ne v1, v4, :cond_4

    iget-object v1, p0, Liu1;->f:LCu1;

    invoke-static {v3, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_4
    iget v1, p0, Liu1;->b:I

    const/16 v3, 0x10

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_5

    const/4 v1, 0x5

    iget v3, p0, Liu1;->g:I

    invoke-static {v1, v3}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_5
    move v1, v2

    :goto_1
    iget-object v3, p0, Liu1;->h:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_6

    iget-object v3, p0, Liu1;->h:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/4 v4, 0x6

    invoke-static {v4, v3}, Laj;->h(ILD1;)I

    move-result v3

    add-int/2addr v0, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_6
    :goto_2
    iget-object v1, p0, Liu1;->i:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v2, v1, :cond_7

    iget-object v1, p0, Liu1;->i:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    const/4 v3, 0x7

    invoke-static {v3, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_7
    iget-object v1, p0, Liu1;->a:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, Liu1;->k:I

    return v1
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, Lgu1;->e()Lgu1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, Lgu1;->e()Lgu1;

    move-result-object v0

    invoke-virtual {v0, p0}, Lgu1;->f(Liu1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 4

    invoke-virtual {p0}, Liu1;->a()I

    iget v0, p0, Liu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    iget v0, p0, Liu1;->c:I

    invoke-virtual {p1, v1, v0}, Laj;->A(II)V

    :cond_0
    iget v0, p0, Liu1;->b:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget v0, p0, Liu1;->d:I

    invoke-virtual {p1, v1, v0}, Laj;->A(II)V

    :cond_1
    iget v0, p0, Liu1;->b:I

    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Liu1;->e:Lhu1;

    iget v0, v0, Lhu1;->a:I

    const/4 v2, 0x3

    invoke-virtual {p1, v2, v0}, Laj;->z(II)V

    :cond_2
    iget v0, p0, Liu1;->b:I

    const/16 v2, 0x8

    and-int/2addr v0, v2

    if-ne v0, v2, :cond_3

    iget-object v0, p0, Liu1;->f:LCu1;

    invoke-virtual {p1, v1, v0}, Laj;->C(ILD1;)V

    :cond_3
    iget v0, p0, Liu1;->b:I

    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_4

    const/4 v0, 0x5

    iget v1, p0, Liu1;->g:I

    invoke-virtual {p1, v0, v1}, Laj;->A(II)V

    :cond_4
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Liu1;->h:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_5

    iget-object v2, p0, Liu1;->h:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD1;

    const/4 v3, 0x6

    invoke-virtual {p1, v3, v2}, Laj;->C(ILD1;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_5
    :goto_1
    iget-object v1, p0, Liu1;->i:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_6

    iget-object v1, p0, Liu1;->i:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    const/4 v2, 0x7

    invoke-virtual {p1, v2, v1}, Laj;->C(ILD1;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_6
    iget-object v0, p0, Liu1;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, Liu1;->j:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, Liu1;->b:I

    const/16 v3, 0x8

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_2

    iget-object v0, p0, Liu1;->f:LCu1;

    invoke-virtual {v0}, LCu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_2

    iput-byte v2, p0, Liu1;->j:B

    return v2

    :cond_2
    move v0, v2

    :goto_0
    iget-object v3, p0, Liu1;->h:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_4

    iget-object v3, p0, Liu1;->h:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Liu1;

    invoke-virtual {v3}, Liu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_3

    iput-byte v2, p0, Liu1;->j:B

    return v2

    :cond_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_4
    move v0, v2

    :goto_1
    iget-object v3, p0, Liu1;->i:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_6

    iget-object v3, p0, Liu1;->i:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Liu1;

    invoke-virtual {v3}, Liu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_5

    iput-byte v2, p0, Liu1;->j:B

    return v2

    :cond_5
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_6
    iput-byte v1, p0, Liu1;->j:B

    return v1
.end method
