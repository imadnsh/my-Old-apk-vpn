.class public final LOu1;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final k:LOu1;

.field public static final l:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:I

.field public c:I

.field public d:I

.field public e:LMu1;

.field public f:I

.field public g:I

.field public h:LNu1;

.field public i:B

.field public j:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LtD0;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, LOu1;->l:LtD0;

    new-instance v0, LOu1;

    invoke-direct {v0}, LOu1;-><init>()V

    sput-object v0, LOu1;->k:LOu1;

    const/4 v1, 0x0

    iput v1, v0, LOu1;->c:I

    iput v1, v0, LOu1;->d:I

    sget-object v2, LMu1;->c:LMu1;

    iput-object v2, v0, LOu1;->e:LMu1;

    iput v1, v0, LOu1;->f:I

    iput v1, v0, LOu1;->g:I

    sget-object v1, LNu1;->b:LNu1;

    iput-object v1, v0, LOu1;->h:LNu1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LOu1;->i:B

    .line 3
    iput v0, p0, LOu1;->j:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, LOu1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(LLu1;)V
    .locals 1

    .line 57
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 58
    iput-byte v0, p0, LOu1;->i:B

    .line 59
    iput v0, p0, LOu1;->j:I

    .line 60
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 61
    iput-object p1, p0, LOu1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;)V
    .locals 12

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, LOu1;->i:B

    .line 7
    iput v0, p0, LOu1;->j:I

    const/4 v0, 0x0

    .line 8
    iput v0, p0, LOu1;->c:I

    .line 9
    iput v0, p0, LOu1;->d:I

    .line 10
    sget-object v1, LMu1;->c:LMu1;

    iput-object v1, p0, LOu1;->e:LMu1;

    .line 11
    iput v0, p0, LOu1;->f:I

    .line 12
    iput v0, p0, LOu1;->g:I

    .line 13
    sget-object v2, LNu1;->b:LNu1;

    iput-object v2, p0, LOu1;->h:LNu1;

    .line 14
    new-instance v3, Lts;

    invoke-direct {v3}, Lts;-><init>()V

    const/4 v4, 0x1

    .line 15
    invoke-static {v3, v4}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v5

    :cond_0
    :goto_0
    if-nez v0, :cond_10

    .line 16
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v6

    if-eqz v6, :cond_1

    const/16 v7, 0x8

    if-eq v6, v7, :cond_f

    const/4 v8, 0x2

    const/16 v9, 0x10

    if-eq v6, v9, :cond_e

    const/16 v10, 0x18

    const/4 v11, 0x0

    if-eq v6, v10, :cond_9

    const/16 v10, 0x20

    if-eq v6, v10, :cond_8

    const/16 v7, 0x28

    if-eq v6, v7, :cond_7

    const/16 v7, 0x30

    if-eq v6, v7, :cond_2

    .line 17
    invoke-virtual {p1, v6, v5}, Lez;->q(ILaj;)Z

    move-result v6

    if-nez v6, :cond_0

    :cond_1
    move v0, v4

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :catch_0
    move-exception p1

    goto/16 :goto_3

    :catch_1
    move-exception p1

    goto/16 :goto_4

    .line 18
    :cond_2
    invoke-virtual {p1}, Lez;->k()I

    move-result v7

    if-eqz v7, :cond_5

    if-eq v7, v4, :cond_4

    if-eq v7, v8, :cond_3

    goto :goto_1

    .line 19
    :cond_3
    sget-object v11, LNu1;->d:LNu1;

    goto :goto_1

    .line 20
    :cond_4
    sget-object v11, LNu1;->c:LNu1;

    goto :goto_1

    :cond_5
    move-object v11, v2

    :goto_1
    if-nez v11, :cond_6

    .line 21
    invoke-virtual {v5, v6}, Laj;->J(I)V

    .line 22
    invoke-virtual {v5, v7}, Laj;->J(I)V

    goto :goto_0

    .line 23
    :cond_6
    iget v6, p0, LOu1;->b:I

    or-int/2addr v6, v10

    iput v6, p0, LOu1;->b:I

    .line 24
    iput-object v11, p0, LOu1;->h:LNu1;

    goto :goto_0

    .line 25
    :cond_7
    iget v6, p0, LOu1;->b:I

    or-int/2addr v6, v9

    iput v6, p0, LOu1;->b:I

    .line 26
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 27
    iput v6, p0, LOu1;->g:I

    goto :goto_0

    .line 28
    :cond_8
    iget v6, p0, LOu1;->b:I

    or-int/2addr v6, v7

    iput v6, p0, LOu1;->b:I

    .line 29
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 30
    iput v6, p0, LOu1;->f:I

    goto :goto_0

    .line 31
    :cond_9
    invoke-virtual {p1}, Lez;->k()I

    move-result v7

    if-eqz v7, :cond_c

    if-eq v7, v4, :cond_b

    if-eq v7, v8, :cond_a

    goto :goto_2

    .line 32
    :cond_a
    sget-object v11, LMu1;->d:LMu1;

    goto :goto_2

    :cond_b
    move-object v11, v1

    goto :goto_2

    .line 33
    :cond_c
    sget-object v11, LMu1;->b:LMu1;

    :goto_2
    if-nez v11, :cond_d

    .line 34
    invoke-virtual {v5, v6}, Laj;->J(I)V

    .line 35
    invoke-virtual {v5, v7}, Laj;->J(I)V

    goto/16 :goto_0

    .line 36
    :cond_d
    iget v6, p0, LOu1;->b:I

    or-int/lit8 v6, v6, 0x4

    iput v6, p0, LOu1;->b:I

    .line 37
    iput-object v11, p0, LOu1;->e:LMu1;

    goto/16 :goto_0

    .line 38
    :cond_e
    iget v6, p0, LOu1;->b:I

    or-int/2addr v6, v8

    iput v6, p0, LOu1;->b:I

    .line 39
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 40
    iput v6, p0, LOu1;->d:I

    goto/16 :goto_0

    .line 41
    :cond_f
    iget v6, p0, LOu1;->b:I

    or-int/2addr v6, v4

    iput v6, p0, LOu1;->b:I

    .line 42
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 43
    iput v6, p0, LOu1;->c:I
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 44
    :goto_3
    :try_start_1
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 45
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 46
    iput-object p0, v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 47
    throw v0

    .line 48
    :goto_4
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 49
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    :goto_5
    :try_start_2
    invoke-virtual {v5}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 51
    :catch_2
    invoke-virtual {v3}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, LOu1;->a:Lvs;

    goto :goto_6

    :catchall_1
    move-exception p1

    invoke-virtual {v3}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, LOu1;->a:Lvs;

    .line 52
    throw p1

    .line 53
    :goto_6
    throw p1

    .line 54
    :cond_10
    :try_start_3
    invoke-virtual {v5}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 55
    :catch_3
    invoke-virtual {v3}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, LOu1;->a:Lvs;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v3}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, LOu1;->a:Lvs;

    .line 56
    throw p1
.end method


# virtual methods
.method public final a()I
    .locals 4

    iget v0, p0, LOu1;->j:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, LOu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget v0, p0, LOu1;->c:I

    invoke-static {v1, v0}, Laj;->f(II)I

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, LOu1;->b:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    iget v1, p0, LOu1;->d:I

    invoke-static {v2, v1}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_2
    iget v1, p0, LOu1;->b:I

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_3

    iget-object v1, p0, LOu1;->e:LMu1;

    iget v1, v1, LMu1;->a:I

    const/4 v3, 0x3

    invoke-static {v3, v1}, Laj;->e(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_3
    iget v1, p0, LOu1;->b:I

    const/16 v3, 0x8

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_4

    iget v1, p0, LOu1;->f:I

    invoke-static {v2, v1}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_4
    iget v1, p0, LOu1;->b:I

    const/16 v2, 0x10

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_5

    const/4 v1, 0x5

    iget v2, p0, LOu1;->g:I

    invoke-static {v1, v2}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_5
    iget v1, p0, LOu1;->b:I

    const/16 v2, 0x20

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_6

    iget-object v1, p0, LOu1;->h:LNu1;

    iget v1, v1, LNu1;->a:I

    const/4 v2, 0x6

    invoke-static {v2, v1}, Laj;->e(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_6
    iget-object v1, p0, LOu1;->a:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, LOu1;->j:I

    return v1
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, LLu1;->e()LLu1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, LLu1;->e()LLu1;

    move-result-object v0

    invoke-virtual {v0, p0}, LLu1;->f(LOu1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 3

    invoke-virtual {p0}, LOu1;->a()I

    iget v0, p0, LOu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    iget v0, p0, LOu1;->c:I

    invoke-virtual {p1, v1, v0}, Laj;->A(II)V

    :cond_0
    iget v0, p0, LOu1;->b:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget v0, p0, LOu1;->d:I

    invoke-virtual {p1, v1, v0}, Laj;->A(II)V

    :cond_1
    iget v0, p0, LOu1;->b:I

    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LOu1;->e:LMu1;

    iget v0, v0, LMu1;->a:I

    const/4 v2, 0x3

    invoke-virtual {p1, v2, v0}, Laj;->z(II)V

    :cond_2
    iget v0, p0, LOu1;->b:I

    const/16 v2, 0x8

    and-int/2addr v0, v2

    if-ne v0, v2, :cond_3

    iget v0, p0, LOu1;->f:I

    invoke-virtual {p1, v1, v0}, Laj;->A(II)V

    :cond_3
    iget v0, p0, LOu1;->b:I

    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_4

    const/4 v0, 0x5

    iget v1, p0, LOu1;->g:I

    invoke-virtual {p1, v0, v1}, Laj;->A(II)V

    :cond_4
    iget v0, p0, LOu1;->b:I

    const/16 v1, 0x20

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_5

    iget-object v0, p0, LOu1;->h:LNu1;

    iget v0, v0, LNu1;->a:I

    const/4 v1, 0x6

    invoke-virtual {p1, v1, v0}, Laj;->z(II)V

    :cond_5
    iget-object v0, p0, LOu1;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final isInitialized()Z
    .locals 2

    iget-byte v0, p0, LOu1;->i:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    iput-byte v1, p0, LOu1;->i:B

    return v1
.end method
