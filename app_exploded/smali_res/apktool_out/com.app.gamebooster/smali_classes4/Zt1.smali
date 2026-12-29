.class public final LZt1;
.super LUf0;
.source "SourceFile"


# static fields
.field public static final e:LZt1;

.field public static final f:LtD0;


# instance fields
.field public final a:Lvs;

.field public b:Ljava/util/List;

.field public c:B

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LtD0;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LtD0;-><init>(I)V

    sput-object v0, LZt1;->f:LtD0;

    new-instance v0, LZt1;

    invoke-direct {v0}, LZt1;-><init>()V

    sput-object v0, LZt1;->e:LZt1;

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, LZt1;->b:Ljava/util/List;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LZt1;->c:B

    .line 3
    iput v0, p0, LZt1;->d:I

    .line 4
    sget-object v0, Lvs;->a:LOP0;

    iput-object v0, p0, LZt1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(LYt1;)V
    .locals 1

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 31
    iput-byte v0, p0, LZt1;->c:B

    .line 32
    iput v0, p0, LZt1;->d:I

    .line 33
    iget-object p1, p1, LIf0;->a:Lvs;

    .line 34
    iput-object p1, p0, LZt1;->a:Lvs;

    return-void
.end method

.method public constructor <init>(Lez;LX40;)V
    .locals 7

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, LZt1;->c:B

    .line 7
    iput v0, p0, LZt1;->d:I

    .line 8
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, LZt1;->b:Ljava/util/List;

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

    :cond_2
    if-eq v4, v1, :cond_3

    .line 13
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iput-object v5, p0, LZt1;->b:Ljava/util/List;

    move v4, v1

    .line 14
    :cond_3
    iget-object v5, p0, LZt1;->b:Ljava/util/List;

    sget-object v6, Ldu1;->j:LtD0;

    invoke-virtual {p1, v6, p2}, Lez;->g(LXl1;LX40;)LD1;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 15
    :goto_1
    :try_start_1
    new-instance p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    .line 16
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    .line 17
    iput-object p0, p2, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 18
    throw p2

    .line 19
    :goto_2
    iput-object p0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    .line 20
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    if-ne v4, v1, :cond_4

    .line 21
    iget-object p2, p0, LZt1;->b:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LZt1;->b:Ljava/util/List;

    .line 22
    :cond_4
    :try_start_2
    invoke-virtual {v2}, Laj;->m()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 23
    :catch_2
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LZt1;->a:Lvs;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LZt1;->a:Lvs;

    .line 24
    throw p1

    .line 25
    :goto_4
    throw p1

    :cond_5
    if-ne v4, v1, :cond_6

    .line 26
    iget-object p1, p0, LZt1;->b:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LZt1;->b:Ljava/util/List;

    .line 27
    :cond_6
    :try_start_3
    invoke-virtual {v2}, Laj;->m()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 28
    :catch_3
    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p1

    iput-object p1, p0, LZt1;->a:Lvs;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lts;->g()Lvs;

    move-result-object p2

    iput-object p2, p0, LZt1;->a:Lvs;

    .line 29
    throw p1
.end method


# virtual methods
.method public final a()I
    .locals 4

    iget v0, p0, LZt1;->d:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, LZt1;->b:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_1

    iget-object v2, p0, LZt1;->b:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD1;

    const/4 v3, 0x1

    invoke-static {v3, v2}, Laj;->h(ILD1;)I

    move-result v2

    add-int/2addr v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, LZt1;->a:Lvs;

    invoke-virtual {v0}, Lvs;->size()I

    move-result v0

    add-int/2addr v0, v1

    iput v0, p0, LZt1;->d:I

    return v0
.end method

.method public final b()LIf0;
    .locals 2

    new-instance v0, LYt1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LYt1;-><init>(I)V

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, LYt1;->d:Ljava/util/List;

    return-object v0
.end method

.method public final c()LIf0;
    .locals 2

    new-instance v0, LYt1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LYt1;-><init>(I)V

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, LYt1;->d:Ljava/util/List;

    invoke-virtual {v0, p0}, LYt1;->h(LZt1;)V

    return-object v0
.end method

.method public final d(Laj;)V
    .locals 3

    invoke-virtual {p0}, LZt1;->a()I

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, LZt1;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    iget-object v1, p0, LZt1;->b:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;

    const/4 v2, 0x1

    invoke-virtual {p1, v2, v1}, Laj;->C(ILD1;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, LZt1;->a:Lvs;

    invoke-virtual {p1, v0}, Laj;->F(Lvs;)V

    return-void
.end method

.method public final g()LYt1;
    .locals 2

    new-instance v0, LYt1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LYt1;-><init>(I)V

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, LYt1;->d:Ljava/util/List;

    invoke-virtual {v0, p0}, LYt1;->h(LZt1;)V

    return-object v0
.end method

.method public final isInitialized()Z
    .locals 4

    iget-byte v0, p0, LZt1;->c:B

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
    iget-object v3, p0, LZt1;->b:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_3

    iget-object v3, p0, LZt1;->b:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ldu1;

    invoke-virtual {v3}, Ldu1;->isInitialized()Z

    move-result v3

    if-nez v3, :cond_2

    iput-byte v2, p0, LZt1;->c:B

    return v2

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    iput-byte v1, p0, LZt1;->c:B

    return v1
.end method
