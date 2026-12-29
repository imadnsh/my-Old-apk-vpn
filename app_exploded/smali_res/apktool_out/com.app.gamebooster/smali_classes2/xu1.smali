.class public final Lxu1;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final e:Lxu1;

.field public static final f:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:LLM0;

.field public c:B

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, Lxu1;->f:LtD0;

    new-instance v0, Lxu1;

    invoke-direct {v0}, Lxu1;-><init>()V

    sput-object v0, Lxu1;->e:Lxu1;

    sget-object v1, LHM0;->b:Lyj2;

    iput-object v1, v0, Lxu1;->b:LLM0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, Lxu1;->c:B

    .line 3
    iput v0, p0, Lxu1;->d:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, Lxu1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(LYt1;)V
    .locals 1

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 32
    iput-byte v0, p0, Lxu1;->c:B

    .line 33
    iput v0, p0, Lxu1;->d:I

    .line 34
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 35
    iput-object p1, p0, Lxu1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;)V
    .locals 7

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, Lxu1;->c:B

    .line 7
    iput v0, p0, Lxu1;->d:I

    .line 8
    sget-object v0, LHM0;->b:Lyj2;

    iput-object v0, p0, Lxu1;->b:LLM0;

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
    if-nez v3, :cond_5

    .line 11
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v5

    if-eqz v5, :cond_1

    const/16 v6, 0xa

    if-eq v5, v6, :cond_2

    .line 12
    invoke-virtual {p1, v5, v2}, Lez;->q(ILaj;)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v3, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    .line 13
    :cond_2
    invoke-virtual {p1}, Lez;->e()LOP0;

    move-result-object v5

    if-eq v4, v1, :cond_3

    .line 14
    new-instance v6, LHM0;

    invoke-direct {v6}, LHM0;-><init>()V

    iput-object v6, p0, Lxu1;->b:LLM0;

    move v4, v1

    .line 15
    :cond_3
    iget-object v6, p0, Lxu1;->b:LLM0;

    invoke-interface {v6, v5}, LLM0;->D(LOP0;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 16
    :goto_1
    :try_start_1
    new-instance v3, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v3, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 18
    iput-object p0, v3, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 19
    throw v3

    .line 20
    :goto_2
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 21
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    if-ne v4, v1, :cond_4

    .line 22
    iget-object v1, p0, Lxu1;->b:LLM0;

    invoke-interface {v1}, LLM0;->e()Lyj2;

    move-result-object v1

    iput-object v1, p0, Lxu1;->b:LLM0;

    .line 23
    :cond_4
    :try_start_2
    invoke-virtual {v2}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 24
    :catch_2
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, Lxu1;->a:Lvs;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, Lxu1;->a:Lvs;

    .line 25
    throw p1

    .line 26
    :goto_4
    throw p1

    :cond_5
    if-ne v4, v1, :cond_6

    .line 27
    iget-object p1, p0, Lxu1;->b:LLM0;

    invoke-interface {p1}, LLM0;->e()Lyj2;

    move-result-object p1

    iput-object p1, p0, Lxu1;->b:LLM0;

    .line 28
    :cond_6
    :try_start_3
    invoke-virtual {v2}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 29
    :catch_3
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, Lxu1;->a:Lvs;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, Lxu1;->a:Lvs;

    .line 30
    throw p1
.end method


# virtual methods
.method public final a()I
    .locals 4

    iget v0, p0, Lxu1;->d:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Lxu1;->b:LLM0;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_1

    iget-object v2, p0, Lxu1;->b:LLM0;

    invoke-interface {v2, v0}, LLM0;->C(I)Lvs;

    move-result-object v2

    invoke-virtual {v2}, Lvs;->size()I

    move-result v3

    invoke-static {v3}, Laj;->j(I)I

    move-result v3

    invoke-virtual {v2}, Lvs;->size()I

    move-result v2

    add-int/2addr v2, v3

    add-int/2addr v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lxu1;->b:LLM0;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/2addr v0, v1

    iget-object v1, p0, Lxu1;->a:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, Lxu1;->d:I

    return v1
.end method

.method public final b()LIf0;
    .locals 2

    new-instance v0, LYt1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LYt1;-><init>(I)V

    sget-object v1, LHM0;->b:Lyj2;

    iput-object v1, v0, LYt1;->d:Ljava/util/List;

    return-object v0
.end method

.method public final c()LIf0;
    .locals 2

    new-instance v0, LYt1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LYt1;-><init>(I)V

    sget-object v1, LHM0;->b:Lyj2;

    iput-object v1, v0, LYt1;->d:Ljava/util/List;

    invoke-virtual {v0, p0}, LYt1;->j(Lxu1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 4

    invoke-virtual {p0}, Lxu1;->a()I

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lxu1;->b:LLM0;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Lxu1;->b:LLM0;

    invoke-interface {v1, v0}, LLM0;->C(I)Lvs;

    move-result-object v1

    const/4 v2, 0x2

    const/4 v3, 0x1

    invoke-virtual {p1, v3, v2}, Laj;->L(II)V

    invoke-virtual {v1}, Lvs;->size()I

    move-result v2

    invoke-virtual {p1, v2}, Laj;->J(I)V

    invoke-virtual {p1, v1}, Laj;->F(Lvs;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lxu1;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final isInitialized()Z
    .locals 2

    iget-byte v0, p0, Lxu1;->c:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    iput-byte v1, p0, Lxu1;->c:B

    return v1
.end method
