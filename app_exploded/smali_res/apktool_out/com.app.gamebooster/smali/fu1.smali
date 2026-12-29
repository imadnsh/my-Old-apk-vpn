.class public final Lfu1;
.super LOf0;
.source "SourceFile"


# static fields
.field public static final h:Lfu1;

.field public static final i:LtD0;


# instance fields
.field public final b:Lvs;

.field public c:I

.field public d:I

.field public e:Ljava/util/List;

.field public f:B

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, Lfu1;->i:LtD0;

    new-instance v0, Lfu1;

    invoke-direct {v0}, Lfu1;-><init>()V

    sput-object v0, Lfu1;->h:Lfu1;

    const/4 v1, 0x0

    iput v1, v0, Lfu1;->d:I

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Lfu1;->e:Ljava/util/List;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, Lfu1;->f:B

    .line 8
    iput v0, p0, Lfu1;->g:I

    .line 9
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, Lfu1;->b:Lvs;

    return-void
.end method

.method public constructor <init>(Leu1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LOf0;-><init>(LNf0;)V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, Lfu1;->f:B

    .line 3
    iput v0, p0, Lfu1;->g:I

    .line 4
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 5
    iput-object p1, p0, Lfu1;->b:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 8

    .line 10
    invoke-direct {p0}, LOf0;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, Lfu1;->f:B

    .line 12
    iput v0, p0, Lfu1;->g:I

    const/4 v0, 0x0

    .line 13
    iput v0, p0, Lfu1;->d:I

    .line 14
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Lfu1;->e:Ljava/util/List;

    .line 15
    new-instance v1, Lts;

    invoke-direct {v1}, Lts;-><init>()V

    const/4 v2, 0x1

    .line 16
    invoke-static {v1, v2}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v3

    move v4, v0

    :cond_0
    :goto_0
    const/4 v5, 0x2

    if-nez v0, :cond_6

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lez;->n()I

    move-result v6

    if-eqz v6, :cond_1

    const/16 v7, 0x8

    if-eq v6, v7, :cond_4

    const/16 v7, 0x12

    if-eq v6, v7, :cond_2

    .line 18
    invoke-virtual {p0, p1, v3, p2, v6}, LOf0;->l(Lez;Laj;LX40;I)Z

    move-result v5

    if-nez v5, :cond_0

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

    :cond_2
    and-int/lit8 v6, v4, 0x2

    if-eq v6, v5, :cond_3

    .line 19
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, p0, Lfu1;->e:Ljava/util/List;

    move v4, v5

    .line 20
    :cond_3
    iget-object v6, p0, Lfu1;->e:Ljava/util/List;

    sget-object v7, LRt1;->h:LtD0;

    invoke-virtual {p1, v7, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 21
    :cond_4
    iget v6, p0, Lfu1;->c:I

    or-int/2addr v6, v2

    iput v6, p0, Lfu1;->c:I

    .line 22
    invoke-virtual {p1}, Lez;->k()I

    move-result v6

    .line 23
    iput v6, p0, Lfu1;->d:I
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 24
    :goto_1
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 26
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 27
    throw p2

    .line 28
    :goto_2
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 29
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    and-int/lit8 p2, v4, 0x2

    if-ne p2, v5, :cond_5

    .line 30
    iget-object p2, p0, Lfu1;->e:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Lfu1;->e:Ljava/util/List;

    .line 31
    :cond_5
    :try_start_2
    invoke-virtual {v3}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 32
    :catch_2
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, Lfu1;->b:Lvs;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, Lfu1;->b:Lvs;

    .line 33
    throw p1

    .line 34
    :goto_4
    invoke-virtual {p0}, LOf0;->k()V

    .line 35
    throw p1

    :cond_6
    and-int/lit8 p1, v4, 0x2

    if-ne p1, v5, :cond_7

    .line 36
    iget-object p1, p0, Lfu1;->e:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lfu1;->e:Ljava/util/List;

    .line 37
    :cond_7
    :try_start_3
    invoke-virtual {v3}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 38
    :catch_3
    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, Lfu1;->b:Lvs;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, Lfu1;->b:Lvs;

    .line 39
    throw p1

    .line 40
    :goto_5
    invoke-virtual {p0}, LOf0;->k()V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 4

    iget v0, p0, Lfu1;->g:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, Lfu1;->c:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_1

    iget v0, p0, Lfu1;->d:I

    invoke-static {v1, v0}, Laj;->f(II)I

    move-result v0

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    iget-object v1, p0, Lfu1;->e:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v2, v1, :cond_2

    iget-object v1, p0, Lfu1;->e:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    const/4 v3, 0x2

    invoke-static {v3, v1}, Laj;->h(ILD1;)I

    move-result v1

    add-int/2addr v0, v1

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, LOf0;->h()I

    move-result v1

    add-int/2addr v1, v0

    iget-object v0, p0, Lfu1;->b:Lvs;

    invoke-virtual {v0}, Lvs;->size()I

    move-result v0

    add-int/2addr v0, v1

    iput v0, p0, Lfu1;->g:I

    return v0
.end method

.method public final b()LIf0;
    .locals 2

    new-instance v0, Leu1;

    invoke-direct {v0}, LNf0;-><init>()V

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Leu1;->f:Ljava/util/List;

    return-object v0
.end method

.method public final c()LIf0;
    .locals 2

    new-instance v0, Leu1;

    invoke-direct {v0}, LNf0;-><init>()V

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Leu1;->f:Ljava/util/List;

    invoke-virtual {v0, p0}, Leu1;->f(Lfu1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 4

    invoke-virtual {p0}, Lfu1;->a()I

    new-instance v0, Lgz2;

    invoke-direct {v0, p0}, Lgz2;-><init>(LOf0;)V

    iget v1, p0, Lfu1;->c:I

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_0

    iget v1, p0, Lfu1;->d:I

    invoke-virtual {p1, v2, v1}, Laj;->A(II)V

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lfu1;->e:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Lfu1;->e:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD1;

    const/4 v3, 0x2

    invoke-virtual {p1, v3, v2}, Laj;->C(ILD1;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/16 v1, 0xc8

    invoke-virtual {v0, v1, p1}, Lgz2;->w(ILaj;)V

    iget-object v0, p0, Lfu1;->b:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final getDefaultInstanceForType()LD1;
    .locals 1

    sget-object v0, Lfu1;->h:Lfu1;

    return-object v0
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, Lfu1;->f:B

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
    iget-object v3, p0, Lfu1;->e:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_3

    iget-object v3, p0, Lfu1;->e:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRt1;

    invoke-virtual {v3}, LRt1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_2

    iput-byte v2, p0, Lfu1;->f:B

    return v2

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, LOf0;->g()Z

    move-result v0

    if-nez v0, :cond_4

    iput-byte v2, p0, Lfu1;->f:B

    return v2

    :cond_4
    iput-byte v1, p0, Lfu1;->f:B

    return v1
.end method
