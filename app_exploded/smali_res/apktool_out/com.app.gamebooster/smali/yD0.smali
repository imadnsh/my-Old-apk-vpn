.class public final LyD0;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final j:LyD0;

.field public static final k:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:I

.field public c:LvD0;

.field public d:LwD0;

.field public e:LwD0;

.field public f:LwD0;

.field public g:LwD0;

.field public h:B

.field public i:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, LyD0;->k:LtD0;

    new-instance v0, LyD0;

    invoke-direct {v0}, LyD0;-><init>()V

    sput-object v0, LyD0;->j:LyD0;

    sget-object v1, LvD0;->g:LvD0;

    iput-object v1, v0, LyD0;->c:LvD0;

    sget-object v1, LwD0;->g:LwD0;

    iput-object v1, v0, LyD0;->d:LwD0;

    iput-object v1, v0, LyD0;->e:LwD0;

    iput-object v1, v0, LyD0;->f:LwD0;

    iput-object v1, v0, LyD0;->g:LwD0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LyD0;->h:B

    .line 3
    iput v0, p0, LyD0;->i:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, LyD0;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 7

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, LyD0;->h:B

    .line 7
    iput v0, p0, LyD0;->i:I

    .line 8
    sget-object v0, LvD0;->g:LvD0;

    .line 9
    iput-object v0, p0, LyD0;->c:LvD0;

    .line 10
    sget-object v0, LwD0;->g:LwD0;

    .line 11
    iput-object v0, p0, LyD0;->d:LwD0;

    .line 12
    iput-object v0, p0, LyD0;->e:LwD0;

    .line 13
    iput-object v0, p0, LyD0;->f:LwD0;

    .line 14
    iput-object v0, p0, LyD0;->g:LwD0;

    .line 15
    new-instance v0, Lts;

    invoke-direct {v0}, Lts;-><init>()V

    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v2

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-nez v3, :cond_11

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0xa

    const/4 v6, 0x0

    if-eq v4, v5, :cond_e

    const/16 v5, 0x12

    if-eq v4, v5, :cond_b

    const/16 v5, 0x1a

    if-eq v4, v5, :cond_8

    const/16 v5, 0x22

    if-eq v4, v5, :cond_5

    const/16 v5, 0x2a

    if-eq v4, v5, :cond_2

    .line 18
    invoke-virtual {p1, v4, v2}, Lez;->q(ILaj;)Z

    move-result v4

    if-nez v4, :cond_0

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

    .line 19
    :cond_2
    iget v4, p0, LyD0;->b:I

    const/16 v5, 0x10

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_3

    .line 20
    iget-object v4, p0, LyD0;->g:LwD0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {v4}, LwD0;->g(LwD0;)LuD0;

    move-result-object v6

    .line 22
    :cond_3
    sget-object v4, LwD0;->h:LtD0;

    invoke-virtual {p1, v4, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v4

    check-cast v4, LwD0;

    iput-object v4, p0, LyD0;->g:LwD0;

    if-eqz v6, :cond_4

    .line 23
    invoke-virtual {v6, v4}, LuD0;->g(LwD0;)V

    .line 24
    invoke-virtual {v6}, LuD0;->e()LwD0;

    move-result-object v4

    iput-object v4, p0, LyD0;->g:LwD0;

    .line 25
    :cond_4
    iget v4, p0, LyD0;->b:I

    or-int/2addr v4, v5

    iput v4, p0, LyD0;->b:I

    goto :goto_0

    .line 26
    :cond_5
    iget v4, p0, LyD0;->b:I

    const/16 v5, 0x8

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_6

    .line 27
    iget-object v4, p0, LyD0;->f:LwD0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {v4}, LwD0;->g(LwD0;)LuD0;

    move-result-object v6

    .line 29
    :cond_6
    sget-object v4, LwD0;->h:LtD0;

    invoke-virtual {p1, v4, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v4

    check-cast v4, LwD0;

    iput-object v4, p0, LyD0;->f:LwD0;

    if-eqz v6, :cond_7

    .line 30
    invoke-virtual {v6, v4}, LuD0;->g(LwD0;)V

    .line 31
    invoke-virtual {v6}, LuD0;->e()LwD0;

    move-result-object v4

    iput-object v4, p0, LyD0;->f:LwD0;

    .line 32
    :cond_7
    iget v4, p0, LyD0;->b:I

    or-int/2addr v4, v5

    iput v4, p0, LyD0;->b:I

    goto/16 :goto_0

    .line 33
    :cond_8
    iget v4, p0, LyD0;->b:I

    const/4 v5, 0x4

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_9

    .line 34
    iget-object v4, p0, LyD0;->e:LwD0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {v4}, LwD0;->g(LwD0;)LuD0;

    move-result-object v6

    .line 36
    :cond_9
    sget-object v4, LwD0;->h:LtD0;

    invoke-virtual {p1, v4, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v4

    check-cast v4, LwD0;

    iput-object v4, p0, LyD0;->e:LwD0;

    if-eqz v6, :cond_a

    .line 37
    invoke-virtual {v6, v4}, LuD0;->g(LwD0;)V

    .line 38
    invoke-virtual {v6}, LuD0;->e()LwD0;

    move-result-object v4

    iput-object v4, p0, LyD0;->e:LwD0;

    .line 39
    :cond_a
    iget v4, p0, LyD0;->b:I

    or-int/2addr v4, v5

    iput v4, p0, LyD0;->b:I

    goto/16 :goto_0

    .line 40
    :cond_b
    iget v4, p0, LyD0;->b:I

    const/4 v5, 0x2

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_c

    .line 41
    iget-object v4, p0, LyD0;->d:LwD0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {v4}, LwD0;->g(LwD0;)LuD0;

    move-result-object v6

    .line 43
    :cond_c
    sget-object v4, LwD0;->h:LtD0;

    invoke-virtual {p1, v4, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v4

    check-cast v4, LwD0;

    iput-object v4, p0, LyD0;->d:LwD0;

    if-eqz v6, :cond_d

    .line 44
    invoke-virtual {v6, v4}, LuD0;->g(LwD0;)V

    .line 45
    invoke-virtual {v6}, LuD0;->e()LwD0;

    move-result-object v4

    iput-object v4, p0, LyD0;->d:LwD0;

    .line 46
    :cond_d
    iget v4, p0, LyD0;->b:I

    or-int/2addr v4, v5

    iput v4, p0, LyD0;->b:I

    goto/16 :goto_0

    .line 47
    :cond_e
    iget v4, p0, LyD0;->b:I

    and-int/2addr v4, v1

    if-ne v4, v1, :cond_f

    .line 48
    iget-object v4, p0, LyD0;->c:LvD0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    new-instance v6, LuD0;

    const/4 v5, 0x0

    .line 50
    invoke-direct {v6, v5}, LuD0;-><init>(I)V

    .line 51
    invoke-virtual {v6, v4}, LuD0;->f(LvD0;)V

    .line 52
    :cond_f
    sget-object v4, LvD0;->h:LtD0;

    invoke-virtual {p1, v4, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v4

    check-cast v4, LvD0;

    iput-object v4, p0, LyD0;->c:LvD0;

    if-eqz v6, :cond_10

    .line 53
    invoke-virtual {v6, v4}, LuD0;->f(LvD0;)V

    .line 54
    invoke-virtual {v6}, LuD0;->d()LvD0;

    move-result-object v4

    iput-object v4, p0, LyD0;->c:LvD0;

    .line 55
    :cond_10
    iget v4, p0, LyD0;->b:I

    or-int/2addr v4, v1

    iput v4, p0, LyD0;->b:I
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 56
    :goto_1
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 57
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 58
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 59
    throw p2

    .line 60
    :goto_2
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 61
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    :goto_3
    :try_start_2
    invoke-virtual {v2}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 63
    :catch_2
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LyD0;->a:Lvs;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LyD0;->a:Lvs;

    .line 64
    throw p1

    .line 65
    :goto_4
    throw p1

    .line 66
    :cond_11
    :try_start_3
    invoke-virtual {v2}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 67
    :catch_3
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, LyD0;->a:Lvs;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LyD0;->a:Lvs;

    .line 68
    throw p1
.end method

.method public constructor <init>(LxD0;)V
    .locals 1

    .line 69
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 70
    iput-byte v0, p0, LyD0;->h:B

    .line 71
    iput v0, p0, LyD0;->i:I

    .line 72
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 73
    iput-object p1, p0, LyD0;->a:Lvs;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 4

    iget v0, p0, LyD0;->i:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, LyD0;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LyD0;->c:LvD0;

    invoke-static {v1, v0}, Laj;->h(ILD1;)I

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, LyD0;->b:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    iget-object v1, p0, LyD0;->d:LwD0;

    invoke-static {v2, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_2
    iget v1, p0, LyD0;->b:I

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_3

    const/4 v1, 0x3

    iget-object v3, p0, LyD0;->e:LwD0;

    invoke-static {v1, v3}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_3
    iget v1, p0, LyD0;->b:I

    const/16 v3, 0x8

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_4

    iget-object v1, p0, LyD0;->f:LwD0;

    invoke-static {v2, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_4
    iget v1, p0, LyD0;->b:I

    const/16 v2, 0x10

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_5

    const/4 v1, 0x5

    iget-object v2, p0, LyD0;->g:LwD0;

    invoke-static {v1, v2}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_5
    iget-object v1, p0, LyD0;->a:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, LyD0;->i:I

    return v1
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, LxD0;->e()LxD0;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, LxD0;->e()LxD0;

    move-result-object v0

    invoke-virtual {v0, p0}, LxD0;->f(LyD0;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 3

    invoke-virtual {p0}, LyD0;->a()I

    iget v0, p0, LyD0;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LyD0;->c:LvD0;

    invoke-virtual {p1, v1, v0}, Laj;->C(ILD1;)V

    :cond_0
    iget v0, p0, LyD0;->b:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LyD0;->d:LwD0;

    invoke-virtual {p1, v1, v0}, Laj;->C(ILD1;)V

    :cond_1
    iget v0, p0, LyD0;->b:I

    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    const/4 v0, 0x3

    iget-object v2, p0, LyD0;->e:LwD0;

    invoke-virtual {p1, v0, v2}, Laj;->C(ILD1;)V

    :cond_2
    iget v0, p0, LyD0;->b:I

    const/16 v2, 0x8

    and-int/2addr v0, v2

    if-ne v0, v2, :cond_3

    iget-object v0, p0, LyD0;->f:LwD0;

    invoke-virtual {p1, v1, v0}, Laj;->C(ILD1;)V

    :cond_3
    iget v0, p0, LyD0;->b:I

    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_4

    const/4 v0, 0x5

    iget-object v1, p0, LyD0;->g:LwD0;

    invoke-virtual {p1, v0, v1}, Laj;->C(ILD1;)V

    :cond_4
    iget-object v0, p0, LyD0;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final g()Z
    .locals 2

    iget v0, p0, LyD0;->b:I

    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final isInitialized()Z
    .locals 2

    iget-byte v0, p0, LyD0;->h:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    iput-byte v1, p0, LyD0;->h:B

    return v1
.end method
