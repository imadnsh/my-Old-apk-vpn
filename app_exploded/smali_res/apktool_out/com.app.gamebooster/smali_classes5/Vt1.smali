.class public final LVt1;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final g:LVt1;

.field public static final h:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:I

.field public c:I

.field public d:LOP0;

.field public e:B

.field public f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, LVt1;->h:LtD0;

    new-instance v0, LVt1;

    invoke-direct {v0}, LVt1;-><init>()V

    sput-object v0, LVt1;->g:LVt1;

    const/4 v1, 0x0

    iput v1, v0, LVt1;->c:I

    sget-object v1, Lvs;->a:LOP0;

    iput-object v1, v0, LVt1;->d:LOP0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LVt1;->e:B

    .line 3
    iput v0, p0, LVt1;->f:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, LVt1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(LLt1;)V
    .locals 1

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 33
    iput-byte v0, p0, LVt1;->e:B

    .line 34
    iput v0, p0, LVt1;->f:I

    .line 35
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 36
    iput-object p1, p0, LVt1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;)V
    .locals 6

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, LVt1;->e:B

    .line 7
    iput v0, p0, LVt1;->f:I

    const/4 v0, 0x0

    .line 8
    iput v0, p0, LVt1;->c:I

    .line 9
    sget-object v1, Lvs;->a:LOP0;

    iput-object v1, p0, LVt1;->d:LOP0;

    .line 10
    new-instance v1, Lts;

    invoke-direct {v1}, Lts;-><init>()V

    const/4 v2, 0x1

    .line 11
    invoke-static {v1, v2}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v3

    :cond_0
    :goto_0
    if-nez v0, :cond_4

    .line 12
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_3

    const/16 v5, 0x12

    if-eq v4, v5, :cond_2

    .line 13
    invoke-virtual {p1, v4, v3}, Lez;->q(ILaj;)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v0, v2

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

    .line 14
    :cond_2
    iget v4, p0, LVt1;->b:I

    or-int/lit8 v4, v4, 0x2

    iput v4, p0, LVt1;->b:I

    .line 15
    invoke-virtual {p1}, Lez;->e()LOP0;

    move-result-object v4

    iput-object v4, p0, LVt1;->d:LOP0;

    goto :goto_0

    .line 16
    :cond_3
    iget v4, p0, LVt1;->b:I

    or-int/2addr v4, v2

    iput v4, p0, LVt1;->b:I

    .line 17
    invoke-virtual {p1}, Lez;->k()I

    move-result v4

    .line 18
    iput v4, p0, LVt1;->c:I
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 19
    :goto_1
    :try_start_1
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 21
    iput-object p0, v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 22
    throw v0

    .line 23
    :goto_2
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 24
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    :goto_3
    :try_start_2
    invoke-virtual {v3}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 26
    :catch_2
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, LVt1;->a:Lvs;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, LVt1;->a:Lvs;

    .line 27
    throw p1

    .line 28
    :goto_4
    throw p1

    .line 29
    :cond_4
    :try_start_3
    invoke-virtual {v3}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 30
    :catch_3
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, LVt1;->a:Lvs;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, LVt1;->a:Lvs;

    .line 31
    throw p1
.end method


# virtual methods
.method public final a()I
    .locals 4

    iget v0, p0, LVt1;->f:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, LVt1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget v0, p0, LVt1;->c:I

    invoke-static {v1, v0}, Laj;->f(II)I

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, LVt1;->b:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    iget-object v1, p0, LVt1;->d:LOP0;

    invoke-static {v2}, Laj;->l(I)I

    move-result v2

    invoke-virtual {v1}, LOP0;->size()I

    move-result v3

    invoke-static {v3}, Laj;->j(I)I

    move-result v3

    invoke-virtual {v1}, LOP0;->size()I

    move-result v1

    add-int/2addr v1, v3

    add-int/2addr v1, v2

    add-int/2addr v0, v1

    :cond_2
    iget-object v1, p0, LVt1;->a:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, LVt1;->f:I

    return v1
.end method

.method public final b()LIf0;
    .locals 2

    new-instance v0, LLt1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LLt1;-><init>(I)V

    sget-object v1, Lvs;->a:LOP0;

    iput-object v1, v0, LLt1;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final c()LIf0;
    .locals 2

    new-instance v0, LLt1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LLt1;-><init>(I)V

    sget-object v1, Lvs;->a:LOP0;

    iput-object v1, v0, LLt1;->e:Ljava/lang/Object;

    invoke-virtual {v0, p0}, LLt1;->g(LVt1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 2

    invoke-virtual {p0}, LVt1;->a()I

    iget v0, p0, LVt1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    iget v0, p0, LVt1;->c:I

    invoke-virtual {p1, v1, v0}, Laj;->A(II)V

    :cond_0
    iget v0, p0, LVt1;->b:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LVt1;->d:LOP0;

    invoke-virtual {p1, v1, v1}, Laj;->L(II)V

    invoke-virtual {v0}, LOP0;->size()I

    move-result v1

    invoke-virtual {p1, v1}, Laj;->J(I)V

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    :cond_1
    iget-object v0, p0, LVt1;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, LVt1;->e:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, LVt1;->b:I

    and-int/lit8 v3, v0, 0x1

    if-ne v3, v1, :cond_3

    const/4 v3, 0x2

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_2

    iput-byte v1, p0, LVt1;->e:B

    return v1

    :cond_2
    iput-byte v2, p0, LVt1;->e:B

    return v2

    :cond_3
    iput-byte v2, p0, LVt1;->e:B

    return v2
.end method
