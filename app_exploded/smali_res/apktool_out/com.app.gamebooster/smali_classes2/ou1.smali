.class public final Lou1;
.super LOf0;
.source "SourceFile"


# static fields
.field public static final k:Lou1;

.field public static final l:LtD0;


# instance fields
.field public final b:Lvs;

.field public c:I

.field public d:Ljava/util/List;

.field public e:Ljava/util/List;

.field public f:Ljava/util/List;

.field public g:LIu1;

.field public h:LPu1;

.field public i:B

.field public j:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, Lou1;->l:LtD0;

    new-instance v0, Lou1;

    invoke-direct {v0}, Lou1;-><init>()V

    sput-object v0, Lou1;->k:Lou1;

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Lou1;->d:Ljava/util/List;

    iput-object v1, v0, Lou1;->e:Ljava/util/List;

    iput-object v1, v0, Lou1;->f:Ljava/util/List;

    sget-object v1, LIu1;->g:LIu1;

    iput-object v1, v0, Lou1;->g:LIu1;

    sget-object v1, LPu1;->e:LPu1;

    iput-object v1, v0, Lou1;->h:LPu1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, Lou1;->i:B

    .line 8
    iput v0, p0, Lou1;->j:I

    .line 9
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, Lou1;->b:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 10

    .line 10
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, Lou1;->i:B

    .line 12
    iput v0, p0, Lou1;->j:I

    .line 13
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lou1;->d:Ljava/util/List;

    .line 14
    iput-object v0, p0, Lou1;->e:Ljava/util/List;

    .line 15
    iput-object v0, p0, Lou1;->f:Ljava/util/List;

    .line 16
    sget-object v0, LIu1;->g:LIu1;

    .line 17
    iput-object v0, p0, Lou1;->g:LIu1;

    .line 18
    sget-object v0, LPu1;->e:LPu1;

    .line 19
    iput-object v0, p0, Lou1;->h:LPu1;

    .line 20
    new-instance v0, Lts;

    invoke-direct {v0}, Lts;-><init>()V

    const/4 v1, 0x1

    .line 21
    invoke-static {v0, v1}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    :cond_0
    :goto_0
    const/4 v5, 0x4

    const/4 v6, 0x2

    if-nez v3, :cond_11

    .line 22
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v7

    if-eqz v7, :cond_1

    const/16 v8, 0x1a

    if-eq v7, v8, :cond_c

    const/16 v8, 0x22

    if-eq v7, v8, :cond_a

    const/16 v8, 0x2a

    if-eq v7, v8, :cond_8

    const/16 v8, 0xf2

    const/4 v9, 0x0

    if-eq v7, v8, :cond_5

    const/16 v8, 0x102

    if-eq v7, v8, :cond_2

    .line 23
    invoke-virtual {p0, p1, v2, p2, v7}, LOf0;->l(Lez;Laj;LX40;I)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v3, v1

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

    .line 24
    :cond_2
    iget v7, p0, Lou1;->c:I

    and-int/2addr v7, v6

    if-ne v7, v6, :cond_3

    .line 25
    iget-object v7, p0, Lou1;->h:LPu1;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    new-instance v9, LYt1;

    const/4 v8, 0x2

    .line 27
    invoke-direct {v9, v8}, LYt1;-><init>(I)V

    .line 28
    sget-object v8, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v8, v9, LYt1;->d:Ljava/util/List;

    .line 29
    invoke-virtual {v9, v7}, LYt1;->k(LPu1;)V

    .line 30
    :cond_3
    sget-object v7, LPu1;->f:LtD0;

    invoke-virtual {p1, v7, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v7

    check-cast v7, LPu1;

    iput-object v7, p0, Lou1;->h:LPu1;

    if-eqz v9, :cond_4

    .line 31
    invoke-virtual {v9, v7}, LYt1;->k(LPu1;)V

    .line 32
    invoke-virtual {v9}, LYt1;->g()LPu1;

    move-result-object v7

    iput-object v7, p0, Lou1;->h:LPu1;

    .line 33
    :cond_4
    iget v7, p0, Lou1;->c:I

    or-int/2addr v7, v6

    iput v7, p0, Lou1;->c:I

    goto :goto_0

    .line 34
    :cond_5
    iget v7, p0, Lou1;->c:I

    and-int/2addr v7, v1

    if-ne v7, v1, :cond_6

    .line 35
    iget-object v7, p0, Lou1;->g:LIu1;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {v7}, LIu1;->g(LIu1;)LQt1;

    move-result-object v9

    .line 37
    :cond_6
    sget-object v7, LIu1;->h:LtD0;

    invoke-virtual {p1, v7, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v7

    check-cast v7, LIu1;

    iput-object v7, p0, Lou1;->g:LIu1;

    if-eqz v9, :cond_7

    .line 38
    invoke-virtual {v9, v7}, LQt1;->h(LIu1;)V

    .line 39
    invoke-virtual {v9}, LQt1;->e()LIu1;

    move-result-object v7

    iput-object v7, p0, Lou1;->g:LIu1;

    .line 40
    :cond_7
    iget v7, p0, Lou1;->c:I

    or-int/2addr v7, v1

    iput v7, p0, Lou1;->c:I

    goto/16 :goto_0

    :cond_8
    and-int/lit8 v7, v4, 0x4

    if-eq v7, v5, :cond_9

    .line 41
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    iput-object v7, p0, Lou1;->f:Ljava/util/List;

    or-int/lit8 v4, v4, 0x4

    .line 42
    :cond_9
    iget-object v7, p0, Lou1;->f:Ljava/util/List;

    sget-object v8, LEu1;->q:LtD0;

    invoke-virtual {p1, v8, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_a
    and-int/lit8 v7, v4, 0x2

    if-eq v7, v6, :cond_b

    .line 43
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    iput-object v7, p0, Lou1;->e:Ljava/util/List;

    or-int/lit8 v4, v4, 0x2

    .line 44
    :cond_b
    iget-object v7, p0, Lou1;->e:Ljava/util/List;

    sget-object v8, Lsu1;->D:LtD0;

    invoke-virtual {p1, v8, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_c
    and-int/lit8 v7, v4, 0x1

    if-eq v7, v1, :cond_d

    .line 45
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    iput-object v7, p0, Lou1;->d:Ljava/util/List;

    or-int/lit8 v4, v4, 0x1

    .line 46
    :cond_d
    iget-object v7, p0, Lou1;->d:Ljava/util/List;

    sget-object v8, Lku1;->z:LtD0;

    invoke-virtual {p1, v8, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 47
    :goto_1
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 48
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 49
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 50
    throw p2

    .line 51
    :goto_2
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 52
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    and-int/lit8 p2, v4, 0x1

    if-ne p2, v1, :cond_e

    .line 53
    iget-object p2, p0, Lou1;->d:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Lou1;->d:Ljava/util/List;

    :cond_e
    and-int/lit8 p2, v4, 0x2

    if-ne p2, v6, :cond_f

    .line 54
    iget-object p2, p0, Lou1;->e:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Lou1;->e:Ljava/util/List;

    :cond_f
    and-int/lit8 p2, v4, 0x4

    if-ne p2, v5, :cond_10

    .line 55
    iget-object p2, p0, Lou1;->f:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Lou1;->f:Ljava/util/List;

    .line 56
    :cond_10
    :try_start_2
    invoke-virtual {v2}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 57
    :catch_2
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, Lou1;->b:Lvs;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, Lou1;->b:Lvs;

    .line 58
    throw p1

    .line 59
    :goto_4
    invoke-virtual {p0}, LOf0;->k()V

    .line 60
    throw p1

    :cond_11
    and-int/lit8 p1, v4, 0x1

    if-ne p1, v1, :cond_12

    .line 61
    iget-object p1, p0, Lou1;->d:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lou1;->d:Ljava/util/List;

    :cond_12
    and-int/lit8 p1, v4, 0x2

    if-ne p1, v6, :cond_13

    .line 62
    iget-object p1, p0, Lou1;->e:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lou1;->e:Ljava/util/List;

    :cond_13
    and-int/lit8 p1, v4, 0x4

    if-ne p1, v5, :cond_14

    .line 63
    iget-object p1, p0, Lou1;->f:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lou1;->f:Ljava/util/List;

    .line 64
    :cond_14
    :try_start_3
    invoke-virtual {v2}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 65
    :catch_3
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, Lou1;->b:Lvs;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, Lou1;->b:Lvs;

    .line 66
    throw p1

    .line 67
    :goto_5
    invoke-virtual {p0}, LOf0;->k()V

    return-void
.end method

.method public constructor <init>(Lnu1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LOf0;-><init>(LNf0;)V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, Lou1;->i:B

    .line 3
    iput v0, p0, Lou1;->j:I

    .line 4
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 5
    iput-object p1, p0, Lou1;->b:Lvs;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 5

    iget v0, p0, Lou1;->j:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    :goto_0
    iget-object v3, p0, Lou1;->d:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_1

    iget-object v3, p0, Lou1;->d:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/4 v4, 0x3

    invoke-static {v4, v3}, Laj;->h(ILD1;)I

    move-result v3

    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    move v1, v0

    :goto_1
    iget-object v3, p0, Lou1;->e:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_2

    iget-object v3, p0, Lou1;->e:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/4 v4, 0x4

    invoke-static {v4, v3}, Laj;->h(ILD1;)I

    move-result v3

    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    iget-object v1, p0, Lou1;->f:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_3

    iget-object v1, p0, Lou1;->f:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    const/4 v3, 0x5

    invoke-static {v3, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_3
    iget v0, p0, Lou1;->c:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_4

    const/16 v0, 0x1e

    iget-object v1, p0, Lou1;->g:LIu1;

    invoke-static {v0, v1}, Laj;->h(ILD1;)I

    move-result v0

    add-int/2addr v2, v0

    :cond_4
    iget v0, p0, Lou1;->c:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_5

    const/16 v0, 0x20

    iget-object v1, p0, Lou1;->h:LPu1;

    invoke-static {v0, v1}, Laj;->h(ILD1;)I

    move-result v0

    add-int/2addr v2, v0

    :cond_5
    invoke-virtual {p0}, LOf0;->h()I

    move-result v0

    add-int/2addr v0, v2

    iget-object v1, p0, Lou1;->b:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, Lou1;->j:I

    return v1
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, Lnu1;->f()Lnu1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, Lnu1;->f()Lnu1;

    move-result-object v0

    invoke-virtual {v0, p0}, Lnu1;->g(Lou1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 5

    invoke-virtual {p0}, Lou1;->a()I

    new-instance v0, Lgz2;

    invoke-direct {v0, p0}, Lgz2;-><init>(LOf0;)V

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    iget-object v3, p0, Lou1;->d:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_0

    iget-object v3, p0, Lou1;->d:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/4 v4, 0x3

    invoke-virtual {p1, v4, v3}, Laj;->C(ILD1;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_1
    iget-object v3, p0, Lou1;->e:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_1

    iget-object v3, p0, Lou1;->e:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    const/4 v4, 0x4

    invoke-virtual {p1, v4, v3}, Laj;->C(ILD1;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    :goto_2
    iget-object v2, p0, Lou1;->f:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_2

    iget-object v2, p0, Lou1;->f:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD1;

    const/4 v3, 0x5

    invoke-virtual {p1, v3, v2}, Laj;->C(ILD1;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_2
    iget v1, p0, Lou1;->c:I

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_3

    const/16 v1, 0x1e

    iget-object v2, p0, Lou1;->g:LIu1;

    invoke-virtual {p1, v1, v2}, Laj;->C(ILD1;)V

    :cond_3
    iget v1, p0, Lou1;->c:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_4

    const/16 v1, 0x20

    iget-object v2, p0, Lou1;->h:LPu1;

    invoke-virtual {p1, v1, v2}, Laj;->C(ILD1;)V

    :cond_4
    const/16 v1, 0xc8

    invoke-virtual {v0, v1, p1}, Lgz2;->w(ILaj;)V

    iget-object v0, p0, Lou1;->b:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final getDefaultInstanceForType()LD1;
    .locals 1

    sget-object v0, Lou1;->k:Lou1;

    return-object v0
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, Lou1;->i:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    move v0, v2

    :goto_0
    iget-object v3, p0, Lou1;->d:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_3

    iget-object v3, p0, Lou1;->d:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lku1;

    invoke-virtual {v3}, Lku1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_2

    iput-byte v2, p0, Lou1;->i:B

    return v2

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    move v0, v2

    :goto_1
    iget-object v3, p0, Lou1;->e:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_5

    iget-object v3, p0, Lou1;->e:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lsu1;

    invoke-virtual {v3}, Lsu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_4

    iput-byte v2, p0, Lou1;->i:B

    return v2

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_5
    move v0, v2

    :goto_2
    iget-object v3, p0, Lou1;->f:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_7

    iget-object v3, p0, Lou1;->f:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEu1;

    invoke-virtual {v3}, LEu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_6

    iput-byte v2, p0, Lou1;->i:B

    return v2

    :cond_6
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_7
    iget v0, p0, Lou1;->c:I

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_8

    iget-object v0, p0, Lou1;->g:LIu1;

    invoke-virtual {v0}, LIu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_8

    iput-byte v2, p0, Lou1;->i:B

    return v2

    :cond_8
    invoke-virtual {p0}, LOf0;->g()Z

    move-result v0

    if-nez v0, :cond_9

    iput-byte v2, p0, Lou1;->i:B

    return v2

    :cond_9
    iput-byte v1, p0, Lou1;->i:B

    return v1
.end method
