.class public final LPt1;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final g:LPt1;

.field public static final h:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:I

.field public c:I

.field public d:LOt1;

.field public e:B

.field public f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, LPt1;->h:LtD0;

    new-instance v0, LPt1;

    invoke-direct {v0}, LPt1;-><init>()V

    sput-object v0, LPt1;->g:LPt1;

    const/4 v1, 0x0

    iput v1, v0, LPt1;->c:I

    sget-object v1, LOt1;->p:LOt1;

    iput-object v1, v0, LPt1;->d:LOt1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LPt1;->e:B

    .line 3
    iput v0, p0, LPt1;->f:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, LPt1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(LLt1;)V
    .locals 1

    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 39
    iput-byte v0, p0, LPt1;->e:B

    .line 40
    iput v0, p0, LPt1;->f:I

    .line 41
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 42
    iput-object p1, p0, LPt1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 7

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, LPt1;->e:B

    .line 7
    iput v0, p0, LPt1;->f:I

    const/4 v0, 0x0

    .line 8
    iput v0, p0, LPt1;->c:I

    .line 9
    sget-object v1, LOt1;->p:LOt1;

    .line 10
    iput-object v1, p0, LPt1;->d:LOt1;

    .line 11
    new-instance v1, Lts;

    invoke-direct {v1}, Lts;-><init>()V

    const/4 v2, 0x1

    .line 12
    invoke-static {v1, v2}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v3

    :cond_0
    :goto_0
    if-nez v0, :cond_6

    .line 13
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_5

    const/16 v5, 0x12

    if-eq v4, v5, :cond_2

    .line 14
    invoke-virtual {p1, v4, v3}, Lez;->q(ILaj;)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_3

    .line 15
    :cond_2
    iget v4, p0, LPt1;->b:I

    const/4 v5, 0x2

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_3

    .line 16
    iget-object v4, p0, LPt1;->d:LOt1;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {v4}, LOt1;->h(LOt1;)LMt1;

    move-result-object v4

    goto :goto_1

    :cond_3
    const/4 v4, 0x0

    .line 18
    :goto_1
    sget-object v6, LOt1;->q:LtD0;

    invoke-virtual {p1, v6, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v6

    check-cast v6, LOt1;

    iput-object v6, p0, LPt1;->d:LOt1;

    if-eqz v4, :cond_4

    .line 19
    invoke-virtual {v4, v6}, LMt1;->f(LOt1;)V

    .line 20
    invoke-virtual {v4}, LMt1;->d()LOt1;

    move-result-object v4

    iput-object v4, p0, LPt1;->d:LOt1;

    .line 21
    :cond_4
    iget v4, p0, LPt1;->b:I

    or-int/2addr v4, v5

    iput v4, p0, LPt1;->b:I

    goto :goto_0

    .line 22
    :cond_5
    iget v4, p0, LPt1;->b:I

    or-int/2addr v4, v2

    iput v4, p0, LPt1;->b:I

    .line 23
    invoke-virtual {p1}, Lez;->k()I

    move-result v4

    .line 24
    iput v4, p0, LPt1;->c:I
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 25
    :goto_2
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 26
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 27
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 28
    throw p2

    .line 29
    :goto_3
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 30
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    :goto_4
    :try_start_2
    invoke-virtual {v3}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 32
    :catch_2
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LPt1;->a:Lvs;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LPt1;->a:Lvs;

    .line 33
    throw p1

    .line 34
    :goto_5
    throw p1

    .line 35
    :cond_6
    :try_start_3
    invoke-virtual {v3}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 36
    :catch_3
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, LPt1;->a:Lvs;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LPt1;->a:Lvs;

    .line 37
    throw p1
.end method


# virtual methods
.method public final a()I
    .locals 3

    iget v0, p0, LPt1;->f:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, LPt1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget v0, p0, LPt1;->c:I

    invoke-static {v1, v0}, Laj;->f(II)I

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, LPt1;->b:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    iget-object v1, p0, LPt1;->d:LOt1;

    invoke-static {v2, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_2
    iget-object v1, p0, LPt1;->a:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, LPt1;->f:I

    return v1
.end method

.method public final b()LIf0;
    .locals 2

    new-instance v0, LLt1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LLt1;-><init>(I)V

    sget-object v1, LOt1;->p:LOt1;

    iput-object v1, v0, LLt1;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final c()LIf0;
    .locals 2

    new-instance v0, LLt1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LLt1;-><init>(I)V

    sget-object v1, LOt1;->p:LOt1;

    iput-object v1, v0, LLt1;->e:Ljava/lang/Object;

    invoke-virtual {v0, p0}, LLt1;->f(LPt1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 2

    invoke-virtual {p0}, LPt1;->a()I

    iget v0, p0, LPt1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    iget v0, p0, LPt1;->c:I

    invoke-virtual {p1, v1, v0}, Laj;->A(II)V

    :cond_0
    iget v0, p0, LPt1;->b:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LPt1;->d:LOt1;

    invoke-virtual {p1, v1, v0}, Laj;->C(ILD1;)V

    :cond_1
    iget-object v0, p0, LPt1;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, LPt1;->e:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, LPt1;->b:I

    and-int/lit8 v3, v0, 0x1

    if-ne v3, v1, :cond_4

    const/4 v3, 0x2

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_3

    iget-object v0, p0, LPt1;->d:LOt1;

    invoke-virtual {v0}, LOt1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_2

    iput-byte v2, p0, LPt1;->e:B

    return v2

    :cond_2
    iput-byte v1, p0, LPt1;->e:B

    return v1

    :cond_3
    iput-byte v2, p0, LPt1;->e:B

    return v2

    :cond_4
    iput-byte v2, p0, LPt1;->e:B

    return v2
.end method
