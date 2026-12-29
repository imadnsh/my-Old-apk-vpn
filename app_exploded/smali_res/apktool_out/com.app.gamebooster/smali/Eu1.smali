.class public final LEu1;
.super LOf0;
.source "SourceFile"


# static fields
.field public static final p:LEu1;

.field public static final q:LtD0;


# instance fields
.field public final b:Lvs;

.field public c:I

.field public d:I

.field public e:I

.field public f:Ljava/util/List;

.field public g:LCu1;

.field public h:I

.field public i:LCu1;

.field public j:I

.field public k:Ljava/util/List;

.field public l:Ljava/util/List;

.field public m:Ljava/util/List;

.field public n:B

.field public o:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LtD0;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, LEu1;->q:LtD0;

    new-instance v0, LEu1;

    invoke-direct {v0}, LEu1;-><init>()V

    sput-object v0, LEu1;->p:LEu1;

    const/4 v1, 0x6

    iput v1, v0, LEu1;->d:I

    const/4 v1, 0x0

    iput v1, v0, LEu1;->e:I

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, v0, LEu1;->f:Ljava/util/List;

    sget-object v3, LCu1;->t:LCu1;

    iput-object v3, v0, LEu1;->g:LCu1;

    iput v1, v0, LEu1;->h:I

    iput-object v3, v0, LEu1;->i:LCu1;

    iput v1, v0, LEu1;->j:I

    iput-object v2, v0, LEu1;->k:Ljava/util/List;

    iput-object v2, v0, LEu1;->l:Ljava/util/List;

    iput-object v2, v0, LEu1;->m:Ljava/util/List;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, LEu1;->n:B

    .line 8
    iput v0, p0, LEu1;->o:I

    .line 9
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, LEu1;->b:Lvs;

    return-void
.end method

.method public constructor <init>(LDu1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LOf0;-><init>(LNf0;)V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LEu1;->n:B

    .line 3
    iput v0, p0, LEu1;->o:I

    .line 4
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 5
    iput-object p1, p0, LEu1;->b:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 12

    .line 10
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, LEu1;->n:B

    .line 12
    iput v0, p0, LEu1;->o:I

    const/4 v0, 0x6

    .line 13
    iput v0, p0, LEu1;->d:I

    const/4 v0, 0x0

    .line 14
    iput v0, p0, LEu1;->e:I

    .line 15
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, LEu1;->f:Ljava/util/List;

    .line 16
    sget-object v2, LCu1;->t:LCu1;

    .line 17
    iput-object v2, p0, LEu1;->g:LCu1;

    .line 18
    iput v0, p0, LEu1;->h:I

    .line 19
    iput-object v2, p0, LEu1;->i:LCu1;

    .line 20
    iput v0, p0, LEu1;->j:I

    .line 21
    iput-object v1, p0, LEu1;->k:Ljava/util/List;

    .line 22
    iput-object v1, p0, LEu1;->l:Ljava/util/List;

    .line 23
    iput-object v1, p0, LEu1;->m:Ljava/util/List;

    .line 24
    new-instance v1, Lts;

    invoke-direct {v1}, Lts;-><init>()V

    const/4 v2, 0x1

    .line 25
    invoke-static {v1, v2}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v3

    move v4, v0

    :cond_0
    :goto_0
    const/16 v5, 0x80

    const/16 v6, 0x200

    const/4 v7, 0x4

    const/16 v8, 0x100

    if-nez v0, :cond_f

    .line 26
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v9

    const/4 v10, 0x0

    sparse-switch v9, :sswitch_data_0

    .line 27
    invoke-virtual {p0, p1, v3, p2, v9}, LOf0;->l(Lez;Laj;LX40;I)Z

    move-result v5

    if-nez v5, :cond_0

    :sswitch_0
    move v0, v2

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

    :sswitch_1
    and-int/lit16 v9, v4, 0x200

    if-eq v9, v6, :cond_1

    .line 28
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    iput-object v9, p0, LEu1;->m:Ljava/util/List;

    or-int/lit16 v4, v4, 0x200

    .line 29
    :cond_1
    iget-object v9, p0, LEu1;->m:Ljava/util/List;

    sget-object v10, LVt1;->h:LtD0;

    invoke-virtual {p1, v10, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v10

    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 30
    :sswitch_2
    invoke-virtual {p1}, Lez;->k()I

    move-result v9

    .line 31
    invoke-virtual {p1, v9}, Lez;->d(I)I

    move-result v9

    and-int/lit16 v10, v4, 0x100

    if-eq v10, v8, :cond_2

    .line 32
    invoke-virtual {p1}, Lez;->b()I

    move-result v10

    if-lez v10, :cond_2

    .line 33
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    iput-object v10, p0, LEu1;->l:Ljava/util/List;

    or-int/lit16 v4, v4, 0x100

    .line 34
    :cond_2
    :goto_1
    invoke-virtual {p1}, Lez;->b()I

    move-result v10

    if-lez v10, :cond_3

    .line 35
    iget-object v10, p0, LEu1;->l:Ljava/util/List;

    .line 36
    invoke-virtual {p1}, Lez;->k()I

    move-result v11

    .line 37
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-interface {v10, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 38
    :cond_3
    invoke-virtual {p1, v9}, Lez;->c(I)V

    goto :goto_0

    :sswitch_3
    and-int/lit16 v9, v4, 0x100

    if-eq v9, v8, :cond_4

    .line 39
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    iput-object v9, p0, LEu1;->l:Ljava/util/List;

    or-int/lit16 v4, v4, 0x100

    .line 40
    :cond_4
    iget-object v9, p0, LEu1;->l:Ljava/util/List;

    .line 41
    invoke-virtual {p1}, Lez;->k()I

    move-result v10

    .line 42
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :sswitch_4
    and-int/lit16 v9, v4, 0x80

    if-eq v9, v5, :cond_5

    .line 43
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    iput-object v9, p0, LEu1;->k:Ljava/util/List;

    or-int/lit16 v4, v4, 0x80

    .line 44
    :cond_5
    iget-object v9, p0, LEu1;->k:Ljava/util/List;

    sget-object v10, LRt1;->h:LtD0;

    invoke-virtual {p1, v10, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v10

    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 45
    :sswitch_5
    iget v9, p0, LEu1;->c:I

    or-int/lit8 v9, v9, 0x20

    iput v9, p0, LEu1;->c:I

    .line 46
    invoke-virtual {p1}, Lez;->k()I

    move-result v9

    .line 47
    iput v9, p0, LEu1;->j:I

    goto/16 :goto_0

    .line 48
    :sswitch_6
    iget v9, p0, LEu1;->c:I

    const/16 v11, 0x10

    and-int/2addr v9, v11

    if-ne v9, v11, :cond_6

    .line 49
    iget-object v9, p0, LEu1;->i:LCu1;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {v9}, LCu1;->p(LCu1;)LBu1;

    move-result-object v10

    .line 51
    :cond_6
    sget-object v9, LCu1;->u:LtD0;

    invoke-virtual {p1, v9, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v9

    check-cast v9, LCu1;

    iput-object v9, p0, LEu1;->i:LCu1;

    if-eqz v10, :cond_7

    .line 52
    invoke-virtual {v10, v9}, LBu1;->g(LCu1;)LBu1;

    .line 53
    invoke-virtual {v10}, LBu1;->e()LCu1;

    move-result-object v9

    iput-object v9, p0, LEu1;->i:LCu1;

    .line 54
    :cond_7
    iget v9, p0, LEu1;->c:I

    or-int/2addr v9, v11

    iput v9, p0, LEu1;->c:I

    goto/16 :goto_0

    .line 55
    :sswitch_7
    iget v9, p0, LEu1;->c:I

    or-int/lit8 v9, v9, 0x8

    iput v9, p0, LEu1;->c:I

    .line 56
    invoke-virtual {p1}, Lez;->k()I

    move-result v9

    .line 57
    iput v9, p0, LEu1;->h:I

    goto/16 :goto_0

    .line 58
    :sswitch_8
    iget v9, p0, LEu1;->c:I

    and-int/2addr v9, v7

    if-ne v9, v7, :cond_8

    .line 59
    iget-object v9, p0, LEu1;->g:LCu1;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {v9}, LCu1;->p(LCu1;)LBu1;

    move-result-object v10

    .line 61
    :cond_8
    sget-object v9, LCu1;->u:LtD0;

    invoke-virtual {p1, v9, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v9

    check-cast v9, LCu1;

    iput-object v9, p0, LEu1;->g:LCu1;

    if-eqz v10, :cond_9

    .line 62
    invoke-virtual {v10, v9}, LBu1;->g(LCu1;)LBu1;

    .line 63
    invoke-virtual {v10}, LBu1;->e()LCu1;

    move-result-object v9

    iput-object v9, p0, LEu1;->g:LCu1;

    .line 64
    :cond_9
    iget v9, p0, LEu1;->c:I

    or-int/2addr v9, v7

    iput v9, p0, LEu1;->c:I

    goto/16 :goto_0

    :sswitch_9
    and-int/lit8 v9, v4, 0x4

    if-eq v9, v7, :cond_a

    .line 65
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    iput-object v9, p0, LEu1;->f:Ljava/util/List;

    or-int/lit8 v4, v4, 0x4

    .line 66
    :cond_a
    iget-object v9, p0, LEu1;->f:Ljava/util/List;

    sget-object v10, LHu1;->n:LtD0;

    invoke-virtual {p1, v10, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v10

    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 67
    :sswitch_a
    iget v9, p0, LEu1;->c:I

    or-int/lit8 v9, v9, 0x2

    iput v9, p0, LEu1;->c:I

    .line 68
    invoke-virtual {p1}, Lez;->k()I

    move-result v9

    .line 69
    iput v9, p0, LEu1;->e:I

    goto/16 :goto_0

    .line 70
    :sswitch_b
    iget v9, p0, LEu1;->c:I

    or-int/2addr v9, v2

    iput v9, p0, LEu1;->c:I

    .line 71
    invoke-virtual {p1}, Lez;->k()I

    move-result v9

    .line 72
    iput v9, p0, LEu1;->d:I
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 73
    :goto_2
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 74
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 75
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 76
    throw p2

    .line 77
    :goto_3
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 78
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_4
    and-int/lit8 p2, v4, 0x4

    if-ne p2, v7, :cond_b

    .line 79
    iget-object p2, p0, LEu1;->f:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LEu1;->f:Ljava/util/List;

    :cond_b
    and-int/lit16 p2, v4, 0x80

    if-ne p2, v5, :cond_c

    .line 80
    iget-object p2, p0, LEu1;->k:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LEu1;->k:Ljava/util/List;

    :cond_c
    and-int/lit16 p2, v4, 0x100

    if-ne p2, v8, :cond_d

    .line 81
    iget-object p2, p0, LEu1;->l:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LEu1;->l:Ljava/util/List;

    :cond_d
    and-int/lit16 p2, v4, 0x200

    if-ne p2, v6, :cond_e

    .line 82
    iget-object p2, p0, LEu1;->m:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LEu1;->m:Ljava/util/List;

    .line 83
    :cond_e
    :try_start_2
    invoke-virtual {v3}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 84
    :catch_2
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LEu1;->b:Lvs;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LEu1;->b:Lvs;

    .line 85
    throw p1

    .line 86
    :goto_5
    invoke-virtual {p0}, LOf0;->k()V

    .line 87
    throw p1

    :cond_f
    and-int/lit8 p1, v4, 0x4

    if-ne p1, v7, :cond_10

    .line 88
    iget-object p1, p0, LEu1;->f:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LEu1;->f:Ljava/util/List;

    :cond_10
    and-int/lit16 p1, v4, 0x80

    if-ne p1, v5, :cond_11

    .line 89
    iget-object p1, p0, LEu1;->k:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LEu1;->k:Ljava/util/List;

    :cond_11
    and-int/lit16 p1, v4, 0x100

    if-ne p1, v8, :cond_12

    .line 90
    iget-object p1, p0, LEu1;->l:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LEu1;->l:Ljava/util/List;

    :cond_12
    and-int/lit16 p1, v4, 0x200

    if-ne p1, v6, :cond_13

    .line 91
    iget-object p1, p0, LEu1;->m:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LEu1;->m:Ljava/util/List;

    .line 92
    :cond_13
    :try_start_3
    invoke-virtual {v3}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 93
    :catch_3
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, LEu1;->b:Lvs;

    goto :goto_6

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LEu1;->b:Lvs;

    .line 94
    throw p1

    .line 95
    :goto_6
    invoke-virtual {p0}, LOf0;->k()V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x8 -> :sswitch_b
        0x10 -> :sswitch_a
        0x1a -> :sswitch_9
        0x22 -> :sswitch_8
        0x28 -> :sswitch_7
        0x32 -> :sswitch_6
        0x38 -> :sswitch_5
        0x42 -> :sswitch_4
        0xf8 -> :sswitch_3
        0xfa -> :sswitch_2
        0x102 -> :sswitch_1
    .end sparse-switch
.end method


# virtual methods
.method public final a()I
    .locals 7

    iget v0, p0, LEu1;->o:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, LEu1;->c:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_1

    iget v0, p0, LEu1;->d:I

    invoke-static {v1, v0}, Laj;->f(II)I

    move-result v0

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    iget v1, p0, LEu1;->c:I

    const/4 v3, 0x2

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_2

    iget v1, p0, LEu1;->e:I

    invoke-static {v3, v1}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_2
    move v1, v2

    :goto_1
    iget-object v4, p0, LEu1;->f:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v1, v4, :cond_3

    iget-object v4, p0, LEu1;->f:Ljava/util/List;

    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD1;

    const/4 v5, 0x3

    invoke-static {v5, v4}, Laj;->h(ILD1;)I

    move-result v4

    add-int/2addr v0, v4

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    iget v1, p0, LEu1;->c:I

    const/4 v4, 0x4

    and-int/2addr v1, v4

    if-ne v1, v4, :cond_4

    iget-object v1, p0, LEu1;->g:LCu1;

    invoke-static {v4, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_4
    iget v1, p0, LEu1;->c:I

    const/16 v4, 0x8

    and-int/2addr v1, v4

    if-ne v1, v4, :cond_5

    const/4 v1, 0x5

    iget v5, p0, LEu1;->h:I

    invoke-static {v1, v5}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_5
    iget v1, p0, LEu1;->c:I

    const/16 v5, 0x10

    and-int/2addr v1, v5

    if-ne v1, v5, :cond_6

    const/4 v1, 0x6

    iget-object v5, p0, LEu1;->i:LCu1;

    invoke-static {v1, v5}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_6
    iget v1, p0, LEu1;->c:I

    const/16 v5, 0x20

    and-int/2addr v1, v5

    if-ne v1, v5, :cond_7

    const/4 v1, 0x7

    iget v6, p0, LEu1;->j:I

    invoke-static {v1, v6}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_7
    move v1, v2

    :goto_2
    iget-object v6, p0, LEu1;->k:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-ge v1, v6, :cond_8

    iget-object v6, p0, LEu1;->k:Ljava/util/List;

    invoke-interface {v6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LD1;

    invoke-static {v4, v6}, Laj;->h(ILD1;)I

    move-result v6

    add-int/2addr v0, v6

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_8
    move v1, v2

    move v4, v1

    :goto_3
    iget-object v6, p0, LEu1;->l:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-ge v1, v6, :cond_9

    iget-object v6, p0, LEu1;->l:Ljava/util/List;

    invoke-interface {v6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static {v6}, Laj;->g(I)I

    move-result v6

    add-int/2addr v4, v6

    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_9
    add-int/2addr v0, v4

    iget-object v1, p0, LEu1;->l:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    mul-int/2addr v1, v3

    add-int/2addr v1, v0

    :goto_4
    iget-object v0, p0, LEu1;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v2, v0, :cond_a

    iget-object v0, p0, LEu1;->m:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD1;

    invoke-static {v5, v0}, Laj;->h(ILD1;)I

    move-result v0

    add-int/2addr v1, v0

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_a
    invoke-virtual {p0}, LOf0;->h()I

    move-result v0

    add-int/2addr v0, v1

    iget-object v1, p0, LEu1;->b:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, LEu1;->o:I

    return v1
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, LDu1;->f()LDu1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, LDu1;->f()LDu1;

    move-result-object v0

    invoke-virtual {v0, p0}, LDu1;->g(LEu1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 6

    invoke-virtual {p0}, LEu1;->a()I

    new-instance v0, Lgz2;

    invoke-direct {v0, p0}, Lgz2;-><init>(LOf0;)V

    iget v1, p0, LEu1;->c:I

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_0

    iget v1, p0, LEu1;->d:I

    invoke-virtual {p1, v2, v1}, Laj;->A(II)V

    :cond_0
    iget v1, p0, LEu1;->c:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1

    iget v1, p0, LEu1;->e:I

    invoke-virtual {p1, v2, v1}, Laj;->A(II)V

    :cond_1
    const/4 v1, 0x0

    move v2, v1

    :goto_0
    iget-object v3, p0, LEu1;->f:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_2

    iget-object v3, p0, LEu1;->f:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/4 v4, 0x3

    invoke-virtual {p1, v4, v3}, Laj;->C(ILD1;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    iget v2, p0, LEu1;->c:I

    const/4 v3, 0x4

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_3

    iget-object v2, p0, LEu1;->g:LCu1;

    invoke-virtual {p1, v3, v2}, Laj;->C(ILD1;)V

    :cond_3
    iget v2, p0, LEu1;->c:I

    const/16 v3, 0x8

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_4

    const/4 v2, 0x5

    iget v4, p0, LEu1;->h:I

    invoke-virtual {p1, v2, v4}, Laj;->A(II)V

    :cond_4
    iget v2, p0, LEu1;->c:I

    const/16 v4, 0x10

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_5

    const/4 v2, 0x6

    iget-object v4, p0, LEu1;->i:LCu1;

    invoke-virtual {p1, v2, v4}, Laj;->C(ILD1;)V

    :cond_5
    iget v2, p0, LEu1;->c:I

    const/16 v4, 0x20

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_6

    const/4 v2, 0x7

    iget v5, p0, LEu1;->j:I

    invoke-virtual {p1, v2, v5}, Laj;->A(II)V

    :cond_6
    move v2, v1

    :goto_1
    iget-object v5, p0, LEu1;->k:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-ge v2, v5, :cond_7

    iget-object v5, p0, LEu1;->k:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD1;

    invoke-virtual {p1, v3, v5}, Laj;->C(ILD1;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_7
    move v2, v1

    :goto_2
    iget-object v3, p0, LEu1;->l:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_8

    iget-object v3, p0, LEu1;->l:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/16 v5, 0x1f

    invoke-virtual {p1, v5, v3}, Laj;->A(II)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_8
    :goto_3
    iget-object v2, p0, LEu1;->m:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_9

    iget-object v2, p0, LEu1;->m:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD1;

    invoke-virtual {p1, v4, v2}, Laj;->C(ILD1;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_9
    const/16 v1, 0xc8

    invoke-virtual {v0, v1, p1}, Lgz2;->w(ILaj;)V

    iget-object v0, p0, LEu1;->b:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final getDefaultInstanceForType()LD1;
    .locals 1

    sget-object v0, LEu1;->p:LEu1;

    return-object v0
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, LEu1;->n:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, LEu1;->c:I

    const/4 v3, 0x2

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_b

    move v0, v2

    :goto_0
    iget-object v3, p0, LEu1;->f:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_3

    iget-object v3, p0, LEu1;->f:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LHu1;

    invoke-virtual {v3}, LHu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_2

    iput-byte v2, p0, LEu1;->n:B

    return v2

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    iget v0, p0, LEu1;->c:I

    const/4 v3, 0x4

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_4

    iget-object v0, p0, LEu1;->g:LCu1;

    invoke-virtual {v0}, LCu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_4

    iput-byte v2, p0, LEu1;->n:B

    return v2

    :cond_4
    iget v0, p0, LEu1;->c:I

    const/16 v3, 0x10

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_5

    iget-object v0, p0, LEu1;->i:LCu1;

    invoke-virtual {v0}, LCu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_5

    iput-byte v2, p0, LEu1;->n:B

    return v2

    :cond_5
    move v0, v2

    :goto_1
    iget-object v3, p0, LEu1;->k:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_7

    iget-object v3, p0, LEu1;->k:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRt1;

    invoke-virtual {v3}, LRt1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_6

    iput-byte v2, p0, LEu1;->n:B

    return v2

    :cond_6
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_7
    move v0, v2

    :goto_2
    iget-object v3, p0, LEu1;->m:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_9

    iget-object v3, p0, LEu1;->m:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LVt1;

    invoke-virtual {v3}, LVt1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_8

    iput-byte v2, p0, LEu1;->n:B

    return v2

    :cond_8
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_9
    invoke-virtual {p0}, LOf0;->g()Z

    move-result v0

    if-nez v0, :cond_a

    iput-byte v2, p0, LEu1;->n:B

    return v2

    :cond_a
    iput-byte v1, p0, LEu1;->n:B

    return v1

    :cond_b
    iput-byte v2, p0, LEu1;->n:B

    return v2
.end method
