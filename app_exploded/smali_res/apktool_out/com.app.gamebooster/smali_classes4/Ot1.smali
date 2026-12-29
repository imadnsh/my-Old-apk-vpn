.class public final LOt1;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final p:LOt1;

.field public static final q:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:I

.field public c:LNt1;

.field public d:J

.field public e:F

.field public f:D

.field public g:I

.field public h:I

.field public i:I

.field public j:LRt1;

.field public k:Ljava/util/List;

.field public l:I

.field public m:I

.field public n:B

.field public o:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, LOt1;->q:LtD0;

    new-instance v0, LOt1;

    invoke-direct {v0}, LOt1;-><init>()V

    sput-object v0, LOt1;->p:LOt1;

    invoke-virtual {v0}, LOt1;->g()V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LOt1;->n:B

    .line 3
    iput v0, p0, LOt1;->o:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, LOt1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(LMt1;)V
    .locals 1

    .line 70
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 71
    iput-byte v0, p0, LOt1;->n:B

    .line 72
    iput v0, p0, LOt1;->o:I

    .line 73
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 74
    iput-object p1, p0, LOt1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 12

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, LOt1;->n:B

    .line 7
    iput v0, p0, LOt1;->o:I

    .line 8
    invoke-virtual {p0}, LOt1;->g()V

    .line 9
    new-instance v0, Lts;

    invoke-direct {v0}, Lts;-><init>()V

    const/4 v1, 0x1

    .line 10
    invoke-static {v0, v1}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    :cond_0
    :goto_0
    const/16 v5, 0x100

    if-nez v3, :cond_6

    .line 11
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v6

    sparse-switch v6, :sswitch_data_0

    .line 12
    invoke-virtual {p1, v6, v2}, Lez;->q(ILaj;)Z

    move-result v5

    if-nez v5, :cond_0

    :sswitch_0
    move v3, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :catch_0
    move-exception p1

    goto/16 :goto_2

    :catch_1
    move-exception p1

    goto/16 :goto_3

    .line 13
    :sswitch_1
    iget v6, p0, LOt1;->b:I

    or-int/2addr v6, v5

    iput v6, p0, LOt1;->b:I

    .line 14
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 15
    iput v6, p0, LOt1;->l:I

    goto :goto_0

    .line 16
    :sswitch_2
    iget v6, p0, LOt1;->b:I

    or-int/lit16 v6, v6, 0x200

    iput v6, p0, LOt1;->b:I

    .line 17
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 18
    iput v6, p0, LOt1;->m:I

    goto :goto_0

    :sswitch_3
    and-int/lit16 v6, v4, 0x100

    if-eq v6, v5, :cond_1

    .line 19
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, p0, LOt1;->k:Ljava/util/List;

    move v4, v5

    .line 20
    :cond_1
    iget-object v6, p0, LOt1;->k:Ljava/util/List;

    sget-object v7, LOt1;->q:LtD0;

    invoke-virtual {p1, v7, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 21
    :sswitch_4
    iget v6, p0, LOt1;->b:I

    const/16 v7, 0x80

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_2

    .line 22
    iget-object v6, p0, LOt1;->j:LRt1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    new-instance v8, LQt1;

    const/4 v9, 0x0

    .line 24
    invoke-direct {v8, v9}, LQt1;-><init>(I)V

    .line 25
    sget-object v9, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v9, v8, LQt1;->d:Ljava/util/List;

    .line 26
    invoke-virtual {v8, v6}, LQt1;->g(LRt1;)V

    goto :goto_1

    :cond_2
    const/4 v8, 0x0

    .line 27
    :goto_1
    sget-object v6, LRt1;->h:LtD0;

    invoke-virtual {p1, v6, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v6

    check-cast v6, LRt1;

    iput-object v6, p0, LOt1;->j:LRt1;

    if-eqz v8, :cond_3

    .line 28
    invoke-virtual {v8, v6}, LQt1;->g(LRt1;)V

    .line 29
    invoke-virtual {v8}, LQt1;->d()LRt1;

    move-result-object v6

    iput-object v6, p0, LOt1;->j:LRt1;

    .line 30
    :cond_3
    iget v6, p0, LOt1;->b:I

    or-int/2addr v6, v7

    iput v6, p0, LOt1;->b:I

    goto/16 :goto_0

    .line 31
    :sswitch_5
    iget v6, p0, LOt1;->b:I

    or-int/lit8 v6, v6, 0x40

    iput v6, p0, LOt1;->b:I

    .line 32
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 33
    iput v6, p0, LOt1;->i:I

    goto/16 :goto_0

    .line 34
    :sswitch_6
    iget v6, p0, LOt1;->b:I

    or-int/lit8 v6, v6, 0x20

    iput v6, p0, LOt1;->b:I

    .line 35
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 36
    iput v6, p0, LOt1;->h:I

    goto/16 :goto_0

    .line 37
    :sswitch_7
    iget v6, p0, LOt1;->b:I

    or-int/lit8 v6, v6, 0x10

    iput v6, p0, LOt1;->b:I

    .line 38
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 39
    iput v6, p0, LOt1;->g:I

    goto/16 :goto_0

    .line 40
    :sswitch_8
    iget v6, p0, LOt1;->b:I

    or-int/lit8 v6, v6, 0x8

    iput v6, p0, LOt1;->b:I

    .line 41
    invoke-virtual {p1}, Lez;->j()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v6

    .line 42
    iput-wide v6, p0, LOt1;->f:D

    goto/16 :goto_0

    .line 43
    :sswitch_9
    iget v6, p0, LOt1;->b:I

    or-int/lit8 v6, v6, 0x4

    iput v6, p0, LOt1;->b:I

    .line 44
    invoke-virtual {p1}, Lez;->i()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    .line 45
    iput v6, p0, LOt1;->e:F

    goto/16 :goto_0

    .line 46
    :sswitch_a
    iget v6, p0, LOt1;->b:I

    or-int/lit8 v6, v6, 0x2

    iput v6, p0, LOt1;->b:I

    .line 47
    invoke-virtual {p1}, Lez;->l()J

    move-result-wide v6

    ushr-long v8, v6, v1

    const-wide/16 v10, 0x1

    and-long/2addr v6, v10

    neg-long v6, v6

    xor-long/2addr v6, v8

    .line 48
    iput-wide v6, p0, LOt1;->d:J

    goto/16 :goto_0

    .line 49
    :sswitch_b
    invoke-virtual {p1}, Lez;->k()I

    move-result v7

    .line 50
    invoke-static {v7}, LNt1;->a(I)LNt1;

    move-result-object v8

    if-nez v8, :cond_4

    .line 51
    invoke-virtual {v2, v6}, Laj;->J(I)V

    .line 52
    invoke-virtual {v2, v7}, Laj;->J(I)V

    goto/16 :goto_0

    .line 53
    :cond_4
    iget v6, p0, LOt1;->b:I

    or-int/2addr v6, v1

    iput v6, p0, LOt1;->b:I

    .line 54
    iput-object v8, p0, LOt1;->c:LNt1;
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 55
    :goto_2
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 56
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 57
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 58
    throw p2

    .line 59
    :goto_3
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 60
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_4
    and-int/lit16 p2, v4, 0x100

    if-ne p2, v5, :cond_5

    .line 61
    iget-object p2, p0, LOt1;->k:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LOt1;->k:Ljava/util/List;

    .line 62
    :cond_5
    :try_start_2
    invoke-virtual {v2}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 63
    :catch_2
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LOt1;->a:Lvs;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LOt1;->a:Lvs;

    .line 64
    throw p1

    .line 65
    :goto_5
    throw p1

    :cond_6
    and-int/lit16 p1, v4, 0x100

    if-ne p1, v5, :cond_7

    .line 66
    iget-object p1, p0, LOt1;->k:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LOt1;->k:Ljava/util/List;

    .line 67
    :cond_7
    :try_start_3
    invoke-virtual {v2}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 68
    :catch_3
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, LOt1;->a:Lvs;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LOt1;->a:Lvs;

    .line 69
    throw p1

    nop

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x8 -> :sswitch_b
        0x10 -> :sswitch_a
        0x1d -> :sswitch_9
        0x21 -> :sswitch_8
        0x28 -> :sswitch_7
        0x30 -> :sswitch_6
        0x38 -> :sswitch_5
        0x42 -> :sswitch_4
        0x4a -> :sswitch_3
        0x50 -> :sswitch_2
        0x58 -> :sswitch_1
    .end sparse-switch
.end method

.method public static h(LOt1;)LMt1;
    .locals 1

    invoke-static {}, LMt1;->e()LMt1;

    move-result-object v0

    invoke-virtual {v0, p0}, LMt1;->f(LOt1;)V

    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 9

    iget v0, p0, LOt1;->o:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, LOt1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LOt1;->c:LNt1;

    iget v0, v0, LNt1;->a:I

    invoke-static {v1, v0}, Laj;->e(II)I

    move-result v0

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    iget v3, p0, LOt1;->b:I

    const/4 v4, 0x2

    and-int/2addr v3, v4

    if-ne v3, v4, :cond_2

    iget-wide v5, p0, LOt1;->d:J

    invoke-static {v4}, Laj;->l(I)I

    move-result v3

    shl-long v7, v5, v1

    const/16 v1, 0x3f

    shr-long v4, v5, v1

    xor-long/2addr v4, v7

    invoke-static {v4, v5}, Laj;->k(J)I

    move-result v1

    add-int/2addr v1, v3

    add-int/2addr v0, v1

    :cond_2
    iget v1, p0, LOt1;->b:I

    const/4 v3, 0x4

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_3

    const/4 v1, 0x3

    invoke-static {v1}, Laj;->l(I)I

    move-result v1

    add-int/2addr v1, v3

    add-int/2addr v0, v1

    :cond_3
    iget v1, p0, LOt1;->b:I

    const/16 v4, 0x8

    and-int/2addr v1, v4

    if-ne v1, v4, :cond_4

    invoke-static {v3}, Laj;->l(I)I

    move-result v1

    add-int/2addr v1, v4

    add-int/2addr v0, v1

    :cond_4
    iget v1, p0, LOt1;->b:I

    const/16 v3, 0x10

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_5

    const/4 v1, 0x5

    iget v3, p0, LOt1;->g:I

    invoke-static {v1, v3}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_5
    iget v1, p0, LOt1;->b:I

    const/16 v3, 0x20

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_6

    const/4 v1, 0x6

    iget v3, p0, LOt1;->h:I

    invoke-static {v1, v3}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_6
    iget v1, p0, LOt1;->b:I

    const/16 v3, 0x40

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_7

    const/4 v1, 0x7

    iget v3, p0, LOt1;->i:I

    invoke-static {v1, v3}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_7
    iget v1, p0, LOt1;->b:I

    const/16 v3, 0x80

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_8

    iget-object v1, p0, LOt1;->j:LRt1;

    invoke-static {v4, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_8
    :goto_1
    iget-object v1, p0, LOt1;->k:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v2, v1, :cond_9

    iget-object v1, p0, LOt1;->k:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    const/16 v3, 0x9

    invoke-static {v3, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_9
    iget v1, p0, LOt1;->b:I

    const/16 v2, 0x200

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_a

    const/16 v1, 0xa

    iget v2, p0, LOt1;->m:I

    invoke-static {v1, v2}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_a
    iget v1, p0, LOt1;->b:I

    const/16 v2, 0x100

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_b

    const/16 v1, 0xb

    iget v2, p0, LOt1;->l:I

    invoke-static {v1, v2}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_b
    iget-object v1, p0, LOt1;->a:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, LOt1;->o:I

    return v1
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, LMt1;->e()LMt1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {p0}, LOt1;->h(LOt1;)LMt1;

    move-result-object v0

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 8

    invoke-virtual {p0}, LOt1;->a()I

    iget v0, p0, LOt1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LOt1;->c:LNt1;

    iget v0, v0, LNt1;->a:I

    invoke-virtual {p1, v1, v0}, Laj;->z(II)V

    :cond_0
    iget v0, p0, LOt1;->b:I

    const/4 v2, 0x2

    and-int/2addr v0, v2

    const/4 v3, 0x0

    if-ne v0, v2, :cond_1

    iget-wide v4, p0, LOt1;->d:J

    invoke-virtual {p1, v2, v3}, Laj;->L(II)V

    shl-long v6, v4, v1

    const/16 v0, 0x3f

    shr-long/2addr v4, v0

    xor-long/2addr v4, v6

    invoke-virtual {p1, v4, v5}, Laj;->K(J)V

    :cond_1
    iget v0, p0, LOt1;->b:I

    const/4 v2, 0x4

    and-int/2addr v0, v2

    const/4 v4, 0x5

    if-ne v0, v2, :cond_2

    iget v0, p0, LOt1;->e:F

    const/4 v5, 0x3

    invoke-virtual {p1, v5, v4}, Laj;->L(II)V

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    invoke-virtual {p1, v0}, Laj;->H(I)V

    :cond_2
    iget v0, p0, LOt1;->b:I

    const/16 v5, 0x8

    and-int/2addr v0, v5

    if-ne v0, v5, :cond_3

    iget-wide v6, p0, LOt1;->f:D

    invoke-virtual {p1, v2, v1}, Laj;->L(II)V

    invoke-static {v6, v7}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Laj;->I(J)V

    :cond_3
    iget v0, p0, LOt1;->b:I

    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_4

    iget v0, p0, LOt1;->g:I

    invoke-virtual {p1, v4, v0}, Laj;->A(II)V

    :cond_4
    iget v0, p0, LOt1;->b:I

    const/16 v1, 0x20

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_5

    const/4 v0, 0x6

    iget v1, p0, LOt1;->h:I

    invoke-virtual {p1, v0, v1}, Laj;->A(II)V

    :cond_5
    iget v0, p0, LOt1;->b:I

    const/16 v1, 0x40

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_6

    const/4 v0, 0x7

    iget v1, p0, LOt1;->i:I

    invoke-virtual {p1, v0, v1}, Laj;->A(II)V

    :cond_6
    iget v0, p0, LOt1;->b:I

    const/16 v1, 0x80

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_7

    iget-object v0, p0, LOt1;->j:LRt1;

    invoke-virtual {p1, v5, v0}, Laj;->C(ILD1;)V

    :cond_7
    :goto_0
    iget-object v0, p0, LOt1;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v3, v0, :cond_8

    iget-object v0, p0, LOt1;->k:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD1;

    const/16 v1, 0x9

    invoke-virtual {p1, v1, v0}, Laj;->C(ILD1;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_8
    iget v0, p0, LOt1;->b:I

    const/16 v1, 0x200

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_9

    const/16 v0, 0xa

    iget v1, p0, LOt1;->m:I

    invoke-virtual {p1, v0, v1}, Laj;->A(II)V

    :cond_9
    iget v0, p0, LOt1;->b:I

    const/16 v1, 0x100

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_a

    const/16 v0, 0xb

    iget v1, p0, LOt1;->l:I

    invoke-virtual {p1, v0, v1}, Laj;->A(II)V

    :cond_a
    iget-object v0, p0, LOt1;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final g()V
    .locals 2

    sget-object v0, LNt1;->b:LNt1;

    iput-object v0, p0, LOt1;->c:LNt1;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LOt1;->d:J

    const/4 v0, 0x0

    iput v0, p0, LOt1;->e:F

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LOt1;->f:D

    const/4 v0, 0x0

    iput v0, p0, LOt1;->g:I

    iput v0, p0, LOt1;->h:I

    iput v0, p0, LOt1;->i:I

    sget-object v1, LRt1;->g:LRt1;

    iput-object v1, p0, LOt1;->j:LRt1;

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, LOt1;->k:Ljava/util/List;

    iput v0, p0, LOt1;->l:I

    iput v0, p0, LOt1;->m:I

    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, LOt1;->n:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, LOt1;->b:I

    const/16 v3, 0x80

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_2

    iget-object v0, p0, LOt1;->j:LRt1;

    invoke-virtual {v0}, LRt1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_2

    iput-byte v2, p0, LOt1;->n:B

    return v2

    :cond_2
    move v0, v2

    :goto_0
    iget-object v3, p0, LOt1;->k:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_4

    iget-object v3, p0, LOt1;->k:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LOt1;

    invoke-virtual {v3}, LOt1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_3

    iput-byte v2, p0, LOt1;->n:B

    return v2

    :cond_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_4
    iput-byte v1, p0, LOt1;->n:B

    return v1
.end method
