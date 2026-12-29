.class public final LKu1;
.super LOf0;
.source "SourceFile"


# static fields
.field public static final n:LKu1;

.field public static final o:LtD0;


# instance fields
.field public final b:Lvs;

.field public c:I

.field public d:I

.field public e:I

.field public f:LCu1;

.field public g:I

.field public h:LCu1;

.field public i:I

.field public j:Ljava/util/List;

.field public k:LOt1;

.field public l:B

.field public m:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LtD0;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, LKu1;->o:LtD0;

    new-instance v0, LKu1;

    invoke-direct {v0}, LKu1;-><init>()V

    sput-object v0, LKu1;->n:LKu1;

    const/4 v1, 0x0

    iput v1, v0, LKu1;->d:I

    iput v1, v0, LKu1;->e:I

    sget-object v2, LCu1;->t:LCu1;

    iput-object v2, v0, LKu1;->f:LCu1;

    iput v1, v0, LKu1;->g:I

    iput-object v2, v0, LKu1;->h:LCu1;

    iput v1, v0, LKu1;->i:I

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, LKu1;->j:Ljava/util/List;

    sget-object v1, LOt1;->p:LOt1;

    iput-object v1, v0, LKu1;->k:LOt1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, LKu1;->l:B

    .line 8
    iput v0, p0, LKu1;->m:I

    .line 9
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, LKu1;->b:Lvs;

    return-void
.end method

.method public constructor <init>(LJu1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LOf0;-><init>(LNf0;)V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LKu1;->l:B

    .line 3
    iput v0, p0, LKu1;->m:I

    .line 4
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 5
    iput-object p1, p0, LKu1;->b:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 11

    .line 10
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, LKu1;->l:B

    .line 12
    iput v0, p0, LKu1;->m:I

    const/4 v0, 0x0

    .line 13
    iput v0, p0, LKu1;->d:I

    .line 14
    iput v0, p0, LKu1;->e:I

    .line 15
    sget-object v1, LCu1;->t:LCu1;

    .line 16
    iput-object v1, p0, LKu1;->f:LCu1;

    .line 17
    iput v0, p0, LKu1;->g:I

    .line 18
    iput-object v1, p0, LKu1;->h:LCu1;

    .line 19
    iput v0, p0, LKu1;->i:I

    .line 20
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, LKu1;->j:Ljava/util/List;

    .line 21
    sget-object v1, LOt1;->p:LOt1;

    .line 22
    iput-object v1, p0, LKu1;->k:LOt1;

    .line 23
    new-instance v1, Lts;

    invoke-direct {v1}, Lts;-><init>()V

    const/4 v2, 0x1

    .line 24
    invoke-static {v1, v2}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v3

    move v4, v0

    :cond_0
    :goto_0
    const/16 v5, 0x40

    if-nez v0, :cond_12

    .line 25
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v6

    if-eqz v6, :cond_1

    const/16 v7, 0x8

    if-eq v6, v7, :cond_10

    const/16 v8, 0x10

    if-eq v6, v8, :cond_f

    const/16 v9, 0x1a

    const/4 v10, 0x0

    if-eq v6, v9, :cond_c

    const/16 v9, 0x22

    if-eq v6, v9, :cond_9

    const/16 v8, 0x28

    if-eq v6, v8, :cond_8

    const/16 v7, 0x30

    if-eq v6, v7, :cond_7

    const/16 v7, 0x3a

    if-eq v6, v7, :cond_5

    const/16 v7, 0x42

    if-eq v6, v7, :cond_2

    .line 26
    invoke-virtual {p0, p1, v3, p2, v6}, LOf0;->l(Lez;Laj;LX40;I)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :catch_0
    move-exception p1

    goto/16 :goto_1

    :catch_1
    move-exception p1

    goto/16 :goto_2

    .line 27
    :cond_2
    iget v6, p0, LKu1;->c:I

    and-int/2addr v6, v5

    if-ne v6, v5, :cond_3

    .line 28
    iget-object v6, p0, LKu1;->k:LOt1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {v6}, LOt1;->h(LOt1;)LMt1;

    move-result-object v10

    .line 30
    :cond_3
    sget-object v6, LOt1;->q:LtD0;

    invoke-virtual {p1, v6, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v6

    check-cast v6, LOt1;

    iput-object v6, p0, LKu1;->k:LOt1;

    if-eqz v10, :cond_4

    .line 31
    invoke-virtual {v10, v6}, LMt1;->f(LOt1;)V

    .line 32
    invoke-virtual {v10}, LMt1;->d()LOt1;

    move-result-object v6

    iput-object v6, p0, LKu1;->k:LOt1;

    .line 33
    :cond_4
    iget v6, p0, LKu1;->c:I

    or-int/2addr v6, v5

    iput v6, p0, LKu1;->c:I

    goto :goto_0

    :cond_5
    and-int/lit8 v6, v4, 0x40

    if-eq v6, v5, :cond_6

    .line 34
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, p0, LKu1;->j:Ljava/util/List;

    move v4, v5

    .line 35
    :cond_6
    iget-object v6, p0, LKu1;->j:Ljava/util/List;

    sget-object v7, LRt1;->h:LtD0;

    invoke-virtual {p1, v7, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 36
    :cond_7
    iget v6, p0, LKu1;->c:I

    or-int/lit8 v6, v6, 0x20

    iput v6, p0, LKu1;->c:I

    .line 37
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 38
    iput v6, p0, LKu1;->i:I

    goto/16 :goto_0

    .line 39
    :cond_8
    iget v6, p0, LKu1;->c:I

    or-int/2addr v6, v7

    iput v6, p0, LKu1;->c:I

    .line 40
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 41
    iput v6, p0, LKu1;->g:I

    goto/16 :goto_0

    .line 42
    :cond_9
    iget v6, p0, LKu1;->c:I

    and-int/2addr v6, v8

    if-ne v6, v8, :cond_a

    .line 43
    iget-object v6, p0, LKu1;->h:LCu1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {v6}, LCu1;->p(LCu1;)LBu1;

    move-result-object v10

    .line 45
    :cond_a
    sget-object v6, LCu1;->u:LtD0;

    invoke-virtual {p1, v6, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v6

    check-cast v6, LCu1;

    iput-object v6, p0, LKu1;->h:LCu1;

    if-eqz v10, :cond_b

    .line 46
    invoke-virtual {v10, v6}, LBu1;->g(LCu1;)LBu1;

    .line 47
    invoke-virtual {v10}, LBu1;->e()LCu1;

    move-result-object v6

    iput-object v6, p0, LKu1;->h:LCu1;

    .line 48
    :cond_b
    iget v6, p0, LKu1;->c:I

    or-int/2addr v6, v8

    iput v6, p0, LKu1;->c:I

    goto/16 :goto_0

    .line 49
    :cond_c
    iget v6, p0, LKu1;->c:I

    const/4 v7, 0x4

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_d

    .line 50
    iget-object v6, p0, LKu1;->f:LCu1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {v6}, LCu1;->p(LCu1;)LBu1;

    move-result-object v10

    .line 52
    :cond_d
    sget-object v6, LCu1;->u:LtD0;

    invoke-virtual {p1, v6, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v6

    check-cast v6, LCu1;

    iput-object v6, p0, LKu1;->f:LCu1;

    if-eqz v10, :cond_e

    .line 53
    invoke-virtual {v10, v6}, LBu1;->g(LCu1;)LBu1;

    .line 54
    invoke-virtual {v10}, LBu1;->e()LCu1;

    move-result-object v6

    iput-object v6, p0, LKu1;->f:LCu1;

    .line 55
    :cond_e
    iget v6, p0, LKu1;->c:I

    or-int/2addr v6, v7

    iput v6, p0, LKu1;->c:I

    goto/16 :goto_0

    .line 56
    :cond_f
    iget v6, p0, LKu1;->c:I

    or-int/lit8 v6, v6, 0x2

    iput v6, p0, LKu1;->c:I

    .line 57
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 58
    iput v6, p0, LKu1;->e:I

    goto/16 :goto_0

    .line 59
    :cond_10
    iget v6, p0, LKu1;->c:I

    or-int/2addr v6, v2

    iput v6, p0, LKu1;->c:I

    .line 60
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 61
    iput v6, p0, LKu1;->d:I
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 62
    :goto_1
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 63
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 64
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 65
    throw p2

    .line 66
    :goto_2
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 67
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    and-int/lit8 p2, v4, 0x40

    if-ne p2, v5, :cond_11

    .line 68
    iget-object p2, p0, LKu1;->j:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LKu1;->j:Ljava/util/List;

    .line 69
    :cond_11
    :try_start_2
    invoke-virtual {v3}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 70
    :catch_2
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LKu1;->b:Lvs;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LKu1;->b:Lvs;

    .line 71
    throw p1

    .line 72
    :goto_4
    invoke-virtual {p0}, LOf0;->k()V

    .line 73
    throw p1

    :cond_12
    and-int/lit8 p1, v4, 0x40

    if-ne p1, v5, :cond_13

    .line 74
    iget-object p1, p0, LKu1;->j:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LKu1;->j:Ljava/util/List;

    .line 75
    :cond_13
    :try_start_3
    invoke-virtual {v3}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 76
    :catch_3
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, LKu1;->b:Lvs;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LKu1;->b:Lvs;

    .line 77
    throw p1

    .line 78
    :goto_5
    invoke-virtual {p0}, LOf0;->k()V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 5

    iget v0, p0, LKu1;->m:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, LKu1;->c:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_1

    iget v0, p0, LKu1;->d:I

    invoke-static {v1, v0}, Laj;->f(II)I

    move-result v0

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    iget v1, p0, LKu1;->c:I

    const/4 v3, 0x2

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_2

    iget v1, p0, LKu1;->e:I

    invoke-static {v3, v1}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_2
    iget v1, p0, LKu1;->c:I

    const/4 v3, 0x4

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_3

    const/4 v1, 0x3

    iget-object v4, p0, LKu1;->f:LCu1;

    invoke-static {v1, v4}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_3
    iget v1, p0, LKu1;->c:I

    const/16 v4, 0x10

    and-int/2addr v1, v4

    if-ne v1, v4, :cond_4

    iget-object v1, p0, LKu1;->h:LCu1;

    invoke-static {v3, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_4
    iget v1, p0, LKu1;->c:I

    const/16 v3, 0x8

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_5

    const/4 v1, 0x5

    iget v4, p0, LKu1;->g:I

    invoke-static {v1, v4}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_5
    iget v1, p0, LKu1;->c:I

    const/16 v4, 0x20

    and-int/2addr v1, v4

    if-ne v1, v4, :cond_6

    const/4 v1, 0x6

    iget v4, p0, LKu1;->i:I

    invoke-static {v1, v4}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_6
    :goto_1
    iget-object v1, p0, LKu1;->j:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v2, v1, :cond_7

    iget-object v1, p0, LKu1;->j:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    const/4 v4, 0x7

    invoke-static {v4, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_7
    iget v1, p0, LKu1;->c:I

    const/16 v2, 0x40

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_8

    iget-object v1, p0, LKu1;->k:LOt1;

    invoke-static {v3, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_8
    invoke-virtual {p0}, LOf0;->h()I

    move-result v1

    add-int/2addr v1, v0

    iget-object v0, p0, LKu1;->b:Lvs;

    invoke-virtual {v0}, Lvs;->size()I

    move-result v0

    add-int/2addr v0, v1

    iput v0, p0, LKu1;->m:I

    return v0
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, LJu1;->f()LJu1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, LJu1;->f()LJu1;

    move-result-object v0

    invoke-virtual {v0, p0}, LJu1;->g(LKu1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 5

    invoke-virtual {p0}, LKu1;->a()I

    new-instance v0, Lgz2;

    invoke-direct {v0, p0}, Lgz2;-><init>(LOf0;)V

    iget v1, p0, LKu1;->c:I

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_0

    iget v1, p0, LKu1;->d:I

    invoke-virtual {p1, v2, v1}, Laj;->A(II)V

    :cond_0
    iget v1, p0, LKu1;->c:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1

    iget v1, p0, LKu1;->e:I

    invoke-virtual {p1, v2, v1}, Laj;->A(II)V

    :cond_1
    iget v1, p0, LKu1;->c:I

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    const/4 v1, 0x3

    iget-object v3, p0, LKu1;->f:LCu1;

    invoke-virtual {p1, v1, v3}, Laj;->C(ILD1;)V

    :cond_2
    iget v1, p0, LKu1;->c:I

    const/16 v3, 0x10

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_3

    iget-object v1, p0, LKu1;->h:LCu1;

    invoke-virtual {p1, v2, v1}, Laj;->C(ILD1;)V

    :cond_3
    iget v1, p0, LKu1;->c:I

    const/16 v2, 0x8

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_4

    const/4 v1, 0x5

    iget v3, p0, LKu1;->g:I

    invoke-virtual {p1, v1, v3}, Laj;->A(II)V

    :cond_4
    iget v1, p0, LKu1;->c:I

    const/16 v3, 0x20

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_5

    const/4 v1, 0x6

    iget v3, p0, LKu1;->i:I

    invoke-virtual {p1, v1, v3}, Laj;->A(II)V

    :cond_5
    const/4 v1, 0x0

    :goto_0
    iget-object v3, p0, LKu1;->j:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_6

    iget-object v3, p0, LKu1;->j:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/4 v4, 0x7

    invoke-virtual {p1, v4, v3}, Laj;->C(ILD1;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_6
    iget v1, p0, LKu1;->c:I

    const/16 v3, 0x40

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_7

    iget-object v1, p0, LKu1;->k:LOt1;

    invoke-virtual {p1, v2, v1}, Laj;->C(ILD1;)V

    :cond_7
    const/16 v1, 0xc8

    invoke-virtual {v0, v1, p1}, Lgz2;->w(ILaj;)V

    iget-object v0, p0, LKu1;->b:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final getDefaultInstanceForType()LD1;
    .locals 1

    sget-object v0, LKu1;->n:LKu1;

    return-object v0
.end method

.method public final isInitialized()Z
    .locals 5

    iget-byte v0, p0, LKu1;->l:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, LKu1;->c:I

    and-int/lit8 v3, v0, 0x2

    const/4 v4, 0x2

    if-ne v3, v4, :cond_8

    const/4 v3, 0x4

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_2

    iget-object v0, p0, LKu1;->f:LCu1;

    invoke-virtual {v0}, LCu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_2

    iput-byte v2, p0, LKu1;->l:B

    return v2

    :cond_2
    iget v0, p0, LKu1;->c:I

    const/16 v3, 0x10

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_3

    iget-object v0, p0, LKu1;->h:LCu1;

    invoke-virtual {v0}, LCu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_3

    iput-byte v2, p0, LKu1;->l:B

    return v2

    :cond_3
    move v0, v2

    :goto_0
    iget-object v3, p0, LKu1;->j:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_5

    iget-object v3, p0, LKu1;->j:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRt1;

    invoke-virtual {v3}, LRt1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_4

    iput-byte v2, p0, LKu1;->l:B

    return v2

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_5
    iget v0, p0, LKu1;->c:I

    const/16 v3, 0x40

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_6

    iget-object v0, p0, LKu1;->k:LOt1;

    invoke-virtual {v0}, LOt1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_6

    iput-byte v2, p0, LKu1;->l:B

    return v2

    :cond_6
    invoke-virtual {p0}, LOf0;->g()Z

    move-result v0

    if-nez v0, :cond_7

    iput-byte v2, p0, LKu1;->l:B

    return v2

    :cond_7
    iput-byte v1, p0, LKu1;->l:B

    return v1

    :cond_8
    iput-byte v2, p0, LKu1;->l:B

    return v2
.end method

.method public final n()LJu1;
    .locals 1

    invoke-static {}, LJu1;->f()LJu1;

    move-result-object v0

    invoke-virtual {v0, p0}, LJu1;->g(LKu1;)V

    return-object v0
.end method
