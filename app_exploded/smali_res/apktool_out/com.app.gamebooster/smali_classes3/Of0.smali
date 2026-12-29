.class public abstract LOf0;
.super LUf0;
.source "SourceFile"


# instance fields
.field public final a:LK60;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LK60;

    invoke-direct {v0}, LK60;-><init>()V

    .line 3
    iput-object v0, p0, LOf0;->a:LK60;

    return-void
.end method

.method public constructor <init>(LNf0;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget-object v0, p1, LNf0;->b:LK60;

    .line 6
    invoke-virtual {v0}, LK60;->f()V

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p1, LNf0;->c:Z

    .line 8
    iget-object p1, p1, LNf0;->b:LK60;

    .line 9
    iput-object p1, p0, LOf0;->a:LK60;

    return-void
.end method


# virtual methods
.method public final g()Z
    .locals 4

    iget-object v0, p0, LOf0;->a:LK60;

    iget-object v0, v0, LK60;->a:LoW1;

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    iget-object v3, v0, LoW1;->b:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_1

    iget-object v3, v0, LoW1;->b:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-static {v3}, LK60;->e(Ljava/util/Map$Entry;)Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LoW1;->c()Ljava/lang/Iterable;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-static {v2}, LK60;->e(Ljava/util/Map$Entry;)Z

    move-result v2

    if-nez v2, :cond_2

    :goto_1
    return v1

    :cond_3
    const/4 v0, 0x1

    return v0
.end method

.method public final h()I
    .locals 5

    iget-object v0, p0, LOf0;->a:LK60;

    iget-object v0, v0, LK60;->a:LoW1;

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    iget-object v3, v0, LoW1;->b:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_0

    iget-object v3, v0, LoW1;->b:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LPf0;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4, v3}, LK60;->d(LPf0;Ljava/lang/Object;)I

    move-result v3

    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LoW1;->c()Ljava/lang/Iterable;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LPf0;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v3, v1}, LK60;->d(LPf0;Ljava/lang/Object;)I

    move-result v1

    add-int/2addr v2, v1

    goto :goto_1

    :cond_1
    return v2
.end method

.method public final i(LRf0;)Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0, p1}, LOf0;->m(LRf0;)V

    iget-object v0, p1, LRf0;->d:LPf0;

    iget-object v1, p0, LOf0;->a:LK60;

    iget-object v1, v1, LK60;->a:LoW1;

    invoke-virtual {v1, v0}, LoW1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    iget-object p1, p1, LRf0;->b:Ljava/lang/Object;

    return-object p1

    :cond_0
    iget-boolean v2, v0, LPf0;->c:Z

    if-eqz v2, :cond_3

    iget-object v0, v0, LPf0;->b:LBu2;

    iget-object v0, v0, LBu2;->a:LEu2;

    sget-object v2, LEu2;->i:LEu2;

    if-ne v0, v2, :cond_2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p1, v2}, LRf0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0

    :cond_2
    return-object v1

    :cond_3
    invoke-virtual {p1, v1}, LRf0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final j(LRf0;)Z
    .locals 2

    invoke-virtual {p0, p1}, LOf0;->m(LRf0;)V

    iget-object p1, p1, LRf0;->d:LPf0;

    iget-object v0, p0, LOf0;->a:LK60;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-boolean v1, p1, LPf0;->c:Z

    if-nez v1, :cond_1

    iget-object v0, v0, LK60;->a:LoW1;

    invoke-virtual {v0, p1}, LoW1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "hasField() can only be called on non-repeated fields."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final k()V
    .locals 1

    iget-object v0, p0, LOf0;->a:LK60;

    invoke-virtual {v0}, LK60;->f()V

    return-void
.end method

.method public final l(Lez;Laj;LX40;I)Z
    .locals 9

    invoke-interface {p0}, La01;->getDefaultInstanceForType()LD1;

    move-result-object v0

    and-int/lit8 v1, p4, 0x7

    ushr-int/lit8 v2, p4, 0x3

    iget-object v3, p3, LX40;->a:Ljava/util/Map;

    new-instance v4, LU40;

    invoke-direct {v4, v0, v2}, LU40;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRf0;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v0, :cond_1

    :cond_0
    move v1, v2

    move v4, v3

    goto :goto_0

    :cond_1
    iget-object v4, v0, LRf0;->d:LPf0;

    iget-object v5, v4, LPf0;->b:LBu2;

    sget-object v6, LK60;->c:LK60;

    iget v6, v5, LBu2;->b:I

    if-ne v1, v6, :cond_2

    move v1, v3

    move v4, v1

    goto :goto_0

    :cond_2
    iget-boolean v4, v4, LPf0;->c:Z

    if-eqz v4, :cond_0

    invoke-virtual {v5}, LBu2;->a()Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x2

    if-ne v1, v4, :cond_0

    move v4, v2

    move v1, v3

    :goto_0
    if-eqz v1, :cond_3

    invoke-virtual {p1, p4, p2}, Lez;->q(ILaj;)Z

    move-result p1

    return p1

    :cond_3
    const/4 p2, 0x0

    iget-object p4, p0, LOf0;->a:LK60;

    if-eqz v4, :cond_7

    invoke-virtual {p1}, Lez;->k()I

    move-result p3

    invoke-virtual {p1, p3}, Lez;->d(I)I

    move-result p3

    iget-object v0, v0, LRf0;->d:LPf0;

    iget-object v1, v0, LPf0;->b:LBu2;

    sget-object v3, LBu2;->g:LBu2;

    if-ne v1, v3, :cond_5

    invoke-virtual {p1}, Lez;->b()I

    move-result p4

    if-gtz p4, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {p1}, Lez;->k()I

    throw p2

    :cond_5
    :goto_1
    invoke-virtual {p1}, Lez;->b()I

    move-result p2

    if-lez p2, :cond_6

    iget-object p2, v0, LPf0;->b:LBu2;

    invoke-static {p1, p2}, LK60;->h(Lez;LBu2;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p4, v0, p2}, LK60;->a(LPf0;Ljava/lang/Object;)V

    goto :goto_1

    :cond_6
    :goto_2
    invoke-virtual {p1, p3}, Lez;->c(I)V

    return v2

    :cond_7
    iget-object v1, v0, LRf0;->d:LPf0;

    iget-object v4, v1, LPf0;->b:LBu2;

    iget-boolean v5, v1, LPf0;->c:Z

    iget-object v6, v4, LBu2;->a:LEu2;

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    const/4 v7, 0x7

    if-eq v6, v7, :cond_f

    const/16 v7, 0x8

    if-eq v6, v7, :cond_8

    invoke-static {p1, v4}, LK60;->h(Lez;LBu2;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_4

    :cond_8
    if-nez v5, :cond_9

    iget-object v6, p4, LK60;->a:LoW1;

    invoke-virtual {v6, v1}, LoW1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LD1;

    if-eqz v6, :cond_9

    invoke-virtual {v6}, LD1;->c()LIf0;

    move-result-object p2

    :cond_9
    if-nez p2, :cond_a

    iget-object p2, v0, LRf0;->c:LD1;

    invoke-virtual {p2}, LD1;->b()LIf0;

    move-result-object p2

    :cond_a
    sget-object v6, LBu2;->e:Lsu2;

    const-string v7, "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."

    const/16 v8, 0x40

    if-ne v4, v6, :cond_c

    iget v3, v1, LPf0;->a:I

    iget v4, p1, Lez;->i:I

    if-ge v4, v8, :cond_b

    add-int/2addr v4, v2

    iput v4, p1, Lez;->i:I

    invoke-virtual {p2, p1, p3}, LIf0;->b(Lez;LX40;)LIf0;

    shl-int/lit8 p3, v3, 0x3

    or-int/lit8 p3, p3, 0x4

    invoke-virtual {p1, p3}, Lez;->a(I)V

    iget p3, p1, Lez;->i:I

    sub-int/2addr p3, v2

    iput p3, p1, Lez;->i:I

    goto :goto_3

    :cond_b
    new-instance p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    invoke-direct {p1, v7}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    invoke-virtual {p1}, Lez;->k()I

    move-result v4

    iget v6, p1, Lez;->i:I

    if-ge v6, v8, :cond_e

    invoke-virtual {p1, v4}, Lez;->d(I)I

    move-result v4

    iget v6, p1, Lez;->i:I

    add-int/2addr v6, v2

    iput v6, p1, Lez;->i:I

    invoke-virtual {p2, p1, p3}, LIf0;->b(Lez;LX40;)LIf0;

    invoke-virtual {p1, v3}, Lez;->a(I)V

    iget p3, p1, Lez;->i:I

    sub-int/2addr p3, v2

    iput p3, p1, Lez;->i:I

    invoke-virtual {p1, v4}, Lez;->c(I)V

    :goto_3
    invoke-virtual {p2}, LIf0;->a()LD1;

    move-result-object p1

    :goto_4
    if-eqz v5, :cond_d

    invoke-virtual {v0, p1}, LRf0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p4, v1, p1}, LK60;->a(LPf0;Ljava/lang/Object;)V

    return v2

    :cond_d
    invoke-virtual {v0, p1}, LRf0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p4, v1, p1}, LK60;->i(LPf0;Ljava/lang/Object;)V

    return v2

    :cond_e
    new-instance p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    invoke-direct {p1, v7}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_f
    invoke-virtual {p1}, Lez;->k()I

    throw p2
.end method

.method public final m(LRf0;)V
    .locals 1

    iget-object p1, p1, LRf0;->a:LD1;

    invoke-interface {p0}, La01;->getDefaultInstanceForType()LD1;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
