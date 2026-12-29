.class public final Lvu1;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final h:Lvu1;

.field public static final i:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:I

.field public c:I

.field public d:I

.field public e:Luu1;

.field public f:B

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, Lvu1;->i:LtD0;

    new-instance v0, Lvu1;

    invoke-direct {v0}, Lvu1;-><init>()V

    sput-object v0, Lvu1;->h:Lvu1;

    const/4 v1, -0x1

    iput v1, v0, Lvu1;->c:I

    const/4 v1, 0x0

    iput v1, v0, Lvu1;->d:I

    sget-object v1, Luu1;->c:Luu1;

    iput-object v1, v0, Lvu1;->e:Luu1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, Lvu1;->f:B

    .line 3
    iput v0, p0, Lvu1;->g:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, Lvu1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;)V
    .locals 8

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, Lvu1;->f:B

    .line 7
    iput v0, p0, Lvu1;->g:I

    .line 8
    iput v0, p0, Lvu1;->c:I

    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lvu1;->d:I

    .line 10
    sget-object v1, Luu1;->c:Luu1;

    iput-object v1, p0, Lvu1;->e:Luu1;

    .line 11
    new-instance v2, Lts;

    invoke-direct {v2}, Lts;-><init>()V

    const/4 v3, 0x1

    .line 12
    invoke-static {v2, v3}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v4

    :cond_0
    :goto_0
    if-nez v0, :cond_9

    .line 13
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v5

    if-eqz v5, :cond_1

    const/16 v6, 0x8

    if-eq v5, v6, :cond_8

    const/16 v6, 0x10

    const/4 v7, 0x2

    if-eq v5, v6, :cond_7

    const/16 v6, 0x18

    if-eq v5, v6, :cond_2

    .line 14
    invoke-virtual {p1, v5, v4}, Lez;->q(ILaj;)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v0, v3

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
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    if-eqz v6, :cond_5

    if-eq v6, v3, :cond_4

    if-eq v6, v7, :cond_3

    const/4 v7, 0x0

    goto :goto_1

    .line 16
    :cond_3
    sget-object v7, Luu1;->d:Luu1;

    goto :goto_1

    :cond_4
    move-object v7, v1

    goto :goto_1

    .line 17
    :cond_5
    sget-object v7, Luu1;->b:Luu1;

    :goto_1
    if-nez v7, :cond_6

    .line 18
    invoke-virtual {v4, v5}, Laj;->J(I)V

    .line 19
    invoke-virtual {v4, v6}, Laj;->J(I)V

    goto :goto_0

    .line 20
    :cond_6
    iget v5, p0, Lvu1;->b:I

    or-int/lit8 v5, v5, 0x4

    iput v5, p0, Lvu1;->b:I

    .line 21
    iput-object v7, p0, Lvu1;->e:Luu1;

    goto :goto_0

    .line 22
    :cond_7
    iget v5, p0, Lvu1;->b:I

    or-int/2addr v5, v7

    iput v5, p0, Lvu1;->b:I

    .line 23
    invoke-virtual {p1}, Lez;->k()I

    move-result v5

    .line 24
    iput v5, p0, Lvu1;->d:I

    goto :goto_0

    .line 25
    :cond_8
    iget v5, p0, Lvu1;->b:I

    or-int/2addr v5, v3

    iput v5, p0, Lvu1;->b:I

    .line 26
    invoke-virtual {p1}, Lez;->k()I

    move-result v5

    .line 27
    iput v5, p0, Lvu1;->c:I
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 28
    :goto_2
    :try_start_1
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 29
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 30
    iput-object p0, v0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 31
    throw v0

    .line 32
    :goto_3
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 33
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    :goto_4
    :try_start_2
    invoke-virtual {v4}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 35
    :catch_2
    invoke-virtual {v2}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, Lvu1;->a:Lvs;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v2}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, Lvu1;->a:Lvs;

    .line 36
    throw p1

    .line 37
    :goto_5
    throw p1

    .line 38
    :cond_9
    :try_start_3
    invoke-virtual {v4}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 39
    :catch_3
    invoke-virtual {v2}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, Lvu1;->a:Lvs;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v2}, Lts;->g()Lvs;

    move-result-object v0

    iput-object v0, p0, Lvu1;->a:Lvs;

    .line 40
    throw p1
.end method

.method public constructor <init>(Ltu1;)V
    .locals 1

    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 42
    iput-byte v0, p0, Lvu1;->f:B

    .line 43
    iput v0, p0, Lvu1;->g:I

    .line 44
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 45
    iput-object p1, p0, Lvu1;->a:Lvs;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 3

    iget v0, p0, Lvu1;->g:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, Lvu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget v0, p0, Lvu1;->c:I

    invoke-static {v1, v0}, Laj;->f(II)I

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, Lvu1;->b:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    iget v1, p0, Lvu1;->d:I

    invoke-static {v2, v1}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_2
    iget v1, p0, Lvu1;->b:I

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_3

    iget-object v1, p0, Lvu1;->e:Luu1;

    iget v1, v1, Luu1;->a:I

    const/4 v2, 0x3

    invoke-static {v2, v1}, Laj;->e(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_3
    iget-object v1, p0, Lvu1;->a:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, Lvu1;->g:I

    return v1
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, Ltu1;->e()Ltu1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, Ltu1;->e()Ltu1;

    move-result-object v0

    invoke-virtual {v0, p0}, Ltu1;->f(Lvu1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 2

    invoke-virtual {p0}, Lvu1;->a()I

    iget v0, p0, Lvu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    iget v0, p0, Lvu1;->c:I

    invoke-virtual {p1, v1, v0}, Laj;->A(II)V

    :cond_0
    iget v0, p0, Lvu1;->b:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget v0, p0, Lvu1;->d:I

    invoke-virtual {p1, v1, v0}, Laj;->A(II)V

    :cond_1
    iget v0, p0, Lvu1;->b:I

    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Lvu1;->e:Luu1;

    iget v0, v0, Luu1;->a:I

    const/4 v1, 0x3

    invoke-virtual {p1, v1, v0}, Laj;->z(II)V

    :cond_2
    iget-object v0, p0, Lvu1;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, Lvu1;->f:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, Lvu1;->b:I

    const/4 v3, 0x2

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_2

    iput-byte v1, p0, Lvu1;->f:B

    return v1

    :cond_2
    iput-byte v2, p0, Lvu1;->f:B

    return v2
.end method
