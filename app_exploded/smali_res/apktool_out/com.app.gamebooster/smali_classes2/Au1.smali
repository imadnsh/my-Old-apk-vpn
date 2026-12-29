.class public final LAu1;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final h:LAu1;

.field public static final i:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:I

.field public c:Lzu1;

.field public d:LCu1;

.field public e:I

.field public f:B

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, LAu1;->i:LtD0;

    new-instance v0, LAu1;

    invoke-direct {v0}, LAu1;-><init>()V

    sput-object v0, LAu1;->h:LAu1;

    sget-object v1, Lzu1;->d:Lzu1;

    iput-object v1, v0, LAu1;->c:Lzu1;

    sget-object v1, LCu1;->t:LCu1;

    iput-object v1, v0, LAu1;->d:LCu1;

    const/4 v1, 0x0

    iput v1, v0, LAu1;->e:I

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LAu1;->f:B

    .line 3
    iput v0, p0, LAu1;->g:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, LAu1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 9

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, LAu1;->f:B

    .line 7
    iput v0, p0, LAu1;->g:I

    .line 8
    sget-object v0, Lzu1;->d:Lzu1;

    iput-object v0, p0, LAu1;->c:Lzu1;

    .line 9
    sget-object v1, LCu1;->t:LCu1;

    .line 10
    iput-object v1, p0, LAu1;->d:LCu1;

    const/4 v1, 0x0

    .line 11
    iput v1, p0, LAu1;->e:I

    .line 12
    new-instance v2, Lts;

    invoke-direct {v2}, Lts;-><init>()V

    const/4 v3, 0x1

    .line 13
    invoke-static {v2, v3}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v4

    :cond_0
    :goto_0
    if-nez v1, :cond_c

    .line 14
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v5

    if-eqz v5, :cond_1

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v8, 0x2

    if-eq v5, v6, :cond_6

    const/16 v6, 0x12

    if-eq v5, v6, :cond_3

    const/16 v6, 0x18

    if-eq v5, v6, :cond_2

    .line 15
    invoke-virtual {p1, v5, v4}, Lez;->q(ILaj;)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v1, v3

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto/16 :goto_3

    .line 16
    :cond_2
    iget v5, p0, LAu1;->b:I

    or-int/lit8 v5, v5, 0x4

    iput v5, p0, LAu1;->b:I

    .line 17
    invoke-virtual {p1}, Lez;->k()I

    move-result v5

    .line 18
    iput v5, p0, LAu1;->e:I

    goto :goto_0

    .line 19
    :cond_3
    iget v5, p0, LAu1;->b:I

    and-int/2addr v5, v8

    if-ne v5, v8, :cond_4

    .line 20
    iget-object v5, p0, LAu1;->d:LCu1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {v5}, LCu1;->p(LCu1;)LBu1;

    move-result-object v7

    .line 22
    :cond_4
    sget-object v5, LCu1;->u:LtD0;

    invoke-virtual {p1, v5, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v5

    check-cast v5, LCu1;

    iput-object v5, p0, LAu1;->d:LCu1;

    if-eqz v7, :cond_5

    .line 23
    invoke-virtual {v7, v5}, LBu1;->g(LCu1;)LBu1;

    .line 24
    invoke-virtual {v7}, LBu1;->e()LCu1;

    move-result-object v5

    iput-object v5, p0, LAu1;->d:LCu1;

    .line 25
    :cond_5
    iget v5, p0, LAu1;->b:I

    or-int/2addr v5, v8

    iput v5, p0, LAu1;->b:I

    goto :goto_0

    .line 26
    :cond_6
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    if-eqz v6, :cond_a

    if-eq v6, v3, :cond_9

    if-eq v6, v8, :cond_8

    const/4 v8, 0x3

    if-eq v6, v8, :cond_7

    goto :goto_1

    .line 27
    :cond_7
    sget-object v7, Lzu1;->e:Lzu1;

    goto :goto_1

    :cond_8
    move-object v7, v0

    goto :goto_1

    .line 28
    :cond_9
    sget-object v7, Lzu1;->c:Lzu1;

    goto :goto_1

    .line 29
    :cond_a
    sget-object v7, Lzu1;->b:Lzu1;

    :goto_1
    if-nez v7, :cond_b

    .line 30
    invoke-virtual {v4, v5}, Laj;->J(I)V

    .line 31
    invoke-virtual {v4, v6}, Laj;->J(I)V

    goto :goto_0

    .line 32
    :cond_b
    iget v5, p0, LAu1;->b:I

    or-int/2addr v5, v3

    iput v5, p0, LAu1;->b:I

    .line 33
    iput-object v7, p0, LAu1;->c:Lzu1;
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 34
    :goto_2
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 35
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 36
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 37
    throw p2

    .line 38
    :goto_3
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 39
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    :goto_4
    :try_start_2
    invoke-virtual {v4}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 41
    :catch_2
    invoke-virtual {v2}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LAu1;->a:Lvs;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v2}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LAu1;->a:Lvs;

    .line 42
    throw p1

    .line 43
    :goto_5
    throw p1

    .line 44
    :cond_c
    :try_start_3
    invoke-virtual {v4}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 45
    :catch_3
    invoke-virtual {v2}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, LAu1;->a:Lvs;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v2}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LAu1;->a:Lvs;

    .line 46
    throw p1
.end method

.method public constructor <init>(Lyu1;)V
    .locals 1

    .line 47
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 48
    iput-byte v0, p0, LAu1;->f:B

    .line 49
    iput v0, p0, LAu1;->g:I

    .line 50
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 51
    iput-object p1, p0, LAu1;->a:Lvs;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 3

    iget v0, p0, LAu1;->g:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, LAu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LAu1;->c:Lzu1;

    iget v0, v0, Lzu1;->a:I

    invoke-static {v1, v0}, Laj;->e(II)I

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, LAu1;->b:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    iget-object v1, p0, LAu1;->d:LCu1;

    invoke-static {v2, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    :cond_2
    iget v1, p0, LAu1;->b:I

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_3

    const/4 v1, 0x3

    iget v2, p0, LAu1;->e:I

    invoke-static {v1, v2}, Laj;->f(II)I

    move-result v1

    add-int/2addr v0, v1

    :cond_3
    iget-object v1, p0, LAu1;->a:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, LAu1;->g:I

    return v1
.end method

.method public final b()LIf0;
    .locals 1

    invoke-static {}, Lyu1;->e()Lyu1;

    move-result-object v0

    return-object v0
.end method

.method public final c()LIf0;
    .locals 1

    invoke-static {}, Lyu1;->e()Lyu1;

    move-result-object v0

    invoke-virtual {v0, p0}, Lyu1;->f(LAu1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 2

    invoke-virtual {p0}, LAu1;->a()I

    iget v0, p0, LAu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LAu1;->c:Lzu1;

    iget v0, v0, Lzu1;->a:I

    invoke-virtual {p1, v1, v0}, Laj;->z(II)V

    :cond_0
    iget v0, p0, LAu1;->b:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LAu1;->d:LCu1;

    invoke-virtual {p1, v1, v0}, Laj;->C(ILD1;)V

    :cond_1
    iget v0, p0, LAu1;->b:I

    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    const/4 v0, 0x3

    iget v1, p0, LAu1;->e:I

    invoke-virtual {p1, v0, v1}, Laj;->A(II)V

    :cond_2
    iget-object v0, p0, LAu1;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, LAu1;->f:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iget v0, p0, LAu1;->b:I

    const/4 v3, 0x2

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_2

    iget-object v0, p0, LAu1;->d:LCu1;

    invoke-virtual {v0}, LCu1;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_2

    iput-byte v2, p0, LAu1;->f:B

    return v2

    :cond_2
    iput-byte v1, p0, LAu1;->f:B

    return v1
.end method
