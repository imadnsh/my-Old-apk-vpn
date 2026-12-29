.class public final Lqu1;
.super LOf0;
.source "SourceFile"


# static fields
.field public static final j:Lqu1;

.field public static final k:LtD0;


# instance fields
.field public final b:Lvs;

.field public c:I

.field public d:Lxu1;

.field public e:Lwu1;

.field public f:Lou1;

.field public g:Ljava/util/List;

.field public h:B

.field public i:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, Lqu1;->k:LtD0;

    new-instance v0, Lqu1;

    invoke-direct {v0}, Lqu1;-><init>()V

    sput-object v0, Lqu1;->j:Lqu1;

    sget-object v1, Lxu1;->e:Lxu1;

    iput-object v1, v0, Lqu1;->d:Lxu1;

    sget-object v1, Lwu1;->e:Lwu1;

    iput-object v1, v0, Lqu1;->e:Lwu1;

    sget-object v1, Lou1;->k:Lou1;

    iput-object v1, v0, Lqu1;->f:Lou1;

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Lqu1;->g:Ljava/util/List;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, Lqu1;->h:B

    .line 8
    iput v0, p0, Lqu1;->i:I

    .line 9
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, Lqu1;->b:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 10

    .line 10
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, Lqu1;->h:B

    .line 12
    iput v0, p0, Lqu1;->i:I

    .line 13
    sget-object v0, Lxu1;->e:Lxu1;

    .line 14
    iput-object v0, p0, Lqu1;->d:Lxu1;

    .line 15
    sget-object v0, Lwu1;->e:Lwu1;

    .line 16
    iput-object v0, p0, Lqu1;->e:Lwu1;

    .line 17
    sget-object v0, Lou1;->k:Lou1;

    .line 18
    iput-object v0, p0, Lqu1;->f:Lou1;

    .line 19
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lqu1;->g:Ljava/util/List;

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
    const/16 v5, 0x8

    if-nez v3, :cond_e

    .line 22
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v6

    if-eqz v6, :cond_1

    const/16 v7, 0xa

    const/4 v8, 0x0

    if-eq v6, v7, :cond_a

    const/16 v7, 0x12

    if-eq v6, v7, :cond_7

    const/16 v7, 0x1a

    if-eq v6, v7, :cond_4

    const/16 v7, 0x22

    if-eq v6, v7, :cond_2

    .line 23
    invoke-virtual {p0, p1, v2, p2, v6}, LOf0;->l(Lez;Laj;LX40;I)Z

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

    :cond_2
    and-int/lit8 v6, v4, 0x8

    if-eq v6, v5, :cond_3

    .line 24
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, p0, Lqu1;->g:Ljava/util/List;

    move v4, v5

    .line 25
    :cond_3
    iget-object v6, p0, Lqu1;->g:Ljava/util/List;

    sget-object v7, LUt1;->M:LtD0;

    invoke-virtual {p1, v7, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 26
    :cond_4
    iget v6, p0, Lqu1;->c:I

    const/4 v7, 0x4

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_5

    .line 27
    iget-object v6, p0, Lqu1;->f:Lou1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Lnu1;->f()Lnu1;

    move-result-object v8

    .line 29
    invoke-virtual {v8, v6}, Lnu1;->g(Lou1;)V

    .line 30
    :cond_5
    sget-object v6, Lou1;->l:LtD0;

    invoke-virtual {p1, v6, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v6

    check-cast v6, Lou1;

    iput-object v6, p0, Lqu1;->f:Lou1;

    if-eqz v8, :cond_6

    .line 31
    invoke-virtual {v8, v6}, Lnu1;->g(Lou1;)V

    .line 32
    invoke-virtual {v8}, Lnu1;->e()Lou1;

    move-result-object v6

    iput-object v6, p0, Lqu1;->f:Lou1;

    .line 33
    :cond_6
    iget v6, p0, Lqu1;->c:I

    or-int/2addr v6, v7

    iput v6, p0, Lqu1;->c:I

    goto :goto_0

    .line 34
    :cond_7
    iget v6, p0, Lqu1;->c:I

    const/4 v7, 0x2

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_8

    .line 35
    iget-object v6, p0, Lqu1;->e:Lwu1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    new-instance v8, LYt1;

    const/4 v9, 0x1

    .line 37
    invoke-direct {v8, v9}, LYt1;-><init>(I)V

    .line 38
    sget-object v9, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v9, v8, LYt1;->d:Ljava/util/List;

    .line 39
    invoke-virtual {v8, v6}, LYt1;->i(Lwu1;)V

    .line 40
    :cond_8
    sget-object v6, Lwu1;->f:LtD0;

    invoke-virtual {p1, v6, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v6

    check-cast v6, Lwu1;

    iput-object v6, p0, Lqu1;->e:Lwu1;

    if-eqz v8, :cond_9

    .line 41
    invoke-virtual {v8, v6}, LYt1;->i(Lwu1;)V

    .line 42
    invoke-virtual {v8}, LYt1;->e()Lwu1;

    move-result-object v6

    iput-object v6, p0, Lqu1;->e:Lwu1;

    .line 43
    :cond_9
    iget v6, p0, Lqu1;->c:I

    or-int/2addr v6, v7

    iput v6, p0, Lqu1;->c:I

    goto/16 :goto_0

    .line 44
    :cond_a
    iget v6, p0, Lqu1;->c:I

    and-int/2addr v6, v1

    if-ne v6, v1, :cond_b

    .line 45
    iget-object v6, p0, Lqu1;->d:Lxu1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    new-instance v8, LYt1;

    const/4 v7, 0x3

    .line 47
    invoke-direct {v8, v7}, LYt1;-><init>(I)V

    .line 48
    sget-object v7, LHM0;->b:Lyj2;

    iput-object v7, v8, LYt1;->d:Ljava/util/List;

    .line 49
    invoke-virtual {v8, v6}, LYt1;->j(Lxu1;)V

    .line 50
    :cond_b
    sget-object v6, Lxu1;->f:LtD0;

    invoke-virtual {p1, v6, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v6

    check-cast v6, Lxu1;

    iput-object v6, p0, Lqu1;->d:Lxu1;

    if-eqz v8, :cond_c

    .line 51
    invoke-virtual {v8, v6}, LYt1;->j(Lxu1;)V

    .line 52
    invoke-virtual {v8}, LYt1;->f()Lxu1;

    move-result-object v6

    iput-object v6, p0, Lqu1;->d:Lxu1;

    .line 53
    :cond_c
    iget v6, p0, Lqu1;->c:I

    or-int/2addr v6, v1

    iput v6, p0, Lqu1;->c:I
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 54
    :goto_1
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 55
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 56
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 57
    throw p2

    .line 58
    :goto_2
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 59
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    and-int/lit8 p2, v4, 0x8

    if-ne p2, v5, :cond_d

    .line 60
    iget-object p2, p0, Lqu1;->g:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Lqu1;->g:Ljava/util/List;

    .line 61
    :cond_d
    :try_start_2
    invoke-virtual {v2}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 62
    :catch_2
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, Lqu1;->b:Lvs;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, Lqu1;->b:Lvs;

    .line 63
    throw p1

    .line 64
    :goto_4
    invoke-virtual {p0}, LOf0;->k()V

    .line 65
    throw p1

    :cond_e
    and-int/lit8 p1, v4, 0x8

    if-ne p1, v5, :cond_f

    .line 66
    iget-object p1, p0, Lqu1;->g:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lqu1;->g:Ljava/util/List;

    .line 67
    :cond_f
    :try_start_3
    invoke-virtual {v2}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 68
    :catch_3
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, Lqu1;->b:Lvs;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, Lqu1;->b:Lvs;

    .line 69
    throw p1

    .line 70
    :goto_5
    invoke-virtual {p0}, LOf0;->k()V

    return-void
.end method

.method public constructor <init>(Lpu1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LOf0;-><init>(LNf0;)V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, Lqu1;->h:B

    .line 3
    iput v0, p0, Lqu1;->i:I

    .line 4
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 5
    iput-object p1, p0, Lqu1;->b:Lvs;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 5

    iget v0, p0, Lqu1;->i:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, Lqu1;->c:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lqu1;->d:Lxu1;

    invoke-static {v1, v0}, Laj;->h(ILD1;)I

    move-result v0

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    iget v1, p0, Lqu1;->c:I

    const/4 v3, 0x2

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_2

    iget-object v1, p0, Lqu1;->e:Lwu1;

    invoke-static {v3, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_2
    iget v1, p0, Lqu1;->c:I

    const/4 v3, 0x4

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_3

    const/4 v1, 0x3

    iget-object v4, p0, Lqu1;->f:Lou1;

    invoke-static {v1, v4}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_3
    :goto_1
    iget-object v1, p0, Lqu1;->g:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v2, v1, :cond_4

    iget-object v1, p0, Lqu1;->g:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    invoke-static {v3, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, LOf0;->h()I

    move-result v1

    add-int/2addr v1, v0

    iget-object v0, p0, Lqu1;->b:Lvs;

    invoke-virtual {v0}, Lvs;->size()I

    move-result v0

    add-int/2addr v0, v1

    iput v0, p0, Lqu1;->i:I

    return v0
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, Lpu1;->f()Lpu1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, Lpu1;->f()Lpu1;

    move-result-object v0

    invoke-virtual {v0, p0}, Lpu1;->g(Lqu1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 4

    invoke-virtual {p0}, Lqu1;->a()I

    new-instance v0, Lgz2;

    invoke-direct {v0, p0}, Lgz2;-><init>(LOf0;)V

    iget v1, p0, Lqu1;->c:I

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lqu1;->d:Lxu1;

    invoke-virtual {p1, v2, v1}, Laj;->C(ILD1;)V

    :cond_0
    iget v1, p0, Lqu1;->c:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1

    iget-object v1, p0, Lqu1;->e:Lwu1;

    invoke-virtual {p1, v2, v1}, Laj;->C(ILD1;)V

    :cond_1
    iget v1, p0, Lqu1;->c:I

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    const/4 v1, 0x3

    iget-object v3, p0, Lqu1;->f:Lou1;

    invoke-virtual {p1, v1, v3}, Laj;->C(ILD1;)V

    :cond_2
    const/4 v1, 0x0

    :goto_0
    iget-object v3, p0, Lqu1;->g:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_3

    iget-object v3, p0, Lqu1;->g:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1;

    invoke-virtual {p1, v2, v3}, Laj;->C(ILD1;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    const/16 v1, 0xc8

    invoke-virtual {v0, v1, p1}, Lgz2;->w(ILaj;)V

    iget-object v0, p0, Lqu1;->b:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final getDefaultInstanceForType()LD1;
    .locals 1

    sget-object v0, Lqu1;->j:Lqu1;

    return-object v0
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, Lqu1;->h:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, Lqu1;->c:I

    const/4 v3, 0x2

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_2

    iget-object v0, p0, Lqu1;->e:Lwu1;

    invoke-virtual {v0}, Lwu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_2

    iput-byte v2, p0, Lqu1;->h:B

    return v2

    :cond_2
    iget v0, p0, Lqu1;->c:I

    const/4 v3, 0x4

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_3

    iget-object v0, p0, Lqu1;->f:Lou1;

    invoke-virtual {v0}, Lou1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_3

    iput-byte v2, p0, Lqu1;->h:B

    return v2

    :cond_3
    move v0, v2

    :goto_0
    iget-object v3, p0, Lqu1;->g:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_5

    iget-object v3, p0, Lqu1;->g:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LUt1;

    invoke-virtual {v3}, LUt1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_4

    iput-byte v2, p0, Lqu1;->h:B

    return v2

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_5
    invoke-virtual {p0}, LOf0;->g()Z

    move-result v0

    if-nez v0, :cond_6

    iput-byte v2, p0, Lqu1;->h:B

    return v2

    :cond_6
    iput-byte v1, p0, Lqu1;->h:B

    return v1
.end method
