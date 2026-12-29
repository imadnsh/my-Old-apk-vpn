.class public final Lji;
.super LrY;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:LzF0;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Log2;LzF0;I)V
    .locals 4

    iput p3, p0, Lji;->a:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    packed-switch p3, :pswitch_data_0

    const-string p3, "arrayType"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lji;->b:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p2

    invoke-static {p2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LGF0;

    if-eqz p2, :cond_0

    iget-object v1, p2, LGF0;->b:LzF0;

    :cond_0
    if-eqz v1, :cond_1

    invoke-virtual {p1, v1}, Log2;->a(LzF0;)Llg2;

    move-result-object p1

    iput-object p1, p0, Lji;->c:Ljava/lang/Object;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The array type should contain the type of the elements."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    const-string p3, "pairType"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lji;->b:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p3

    const/4 v2, 0x0

    invoke-static {v2, p3}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LGF0;

    if-eqz p3, :cond_2

    iget-object p3, p3, LGF0;->b:LzF0;

    goto :goto_0

    :cond_2
    move-object p3, v1

    :goto_0
    if-eqz p3, :cond_5

    invoke-virtual {p1, p3}, Log2;->a(LzF0;)Llg2;

    move-result-object p3

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p2

    invoke-static {v0, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LGF0;

    if-eqz p2, :cond_3

    iget-object v1, p2, LGF0;->b:LzF0;

    :cond_3
    if-eqz v1, :cond_4

    invoke-virtual {p1, v1}, Log2;->a(LzF0;)Llg2;

    move-result-object p1

    const/4 p2, 0x2

    new-array p2, p2, [Llg2;

    aput-object p3, p2, v2

    aput-object p1, p2, v0

    invoke-static {p2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lji;->c:Ljava/lang/Object;

    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The pair type should contain the type of the second parameter."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The pair type should contain the type of the first parameter."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    const-string p3, "setType"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lji;->b:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p2

    invoke-static {p2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LGF0;

    iget-object p2, p2, LGF0;->b:LzF0;

    if-eqz p2, :cond_6

    invoke-virtual {p1, p2}, Log2;->a(LzF0;)Llg2;

    move-result-object p1

    iput-object p1, p0, Lji;->c:Ljava/lang/Object;

    return-void

    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The set type should contain the type of elements."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_2
    const-string p3, "mapType"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lji;->b:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p3

    invoke-static {p3}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LGF0;

    iget-object p3, p3, LGF0;->b:LzF0;

    if-eqz p3, :cond_7

    invoke-interface {p3}, LzF0;->f()LkE0;

    move-result-object p3

    goto :goto_1

    :cond_7
    move-object p3, v1

    :goto_1
    const-class v2, Ljava/lang/String;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-static {p3, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_a

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p2

    invoke-static {v0, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LGF0;

    if-eqz p2, :cond_8

    iget-object v1, p2, LGF0;->b:LzF0;

    :cond_8
    if-eqz v1, :cond_9

    invoke-virtual {p1, v1}, Log2;->a(LzF0;)Llg2;

    move-result-object p1

    iput-object p1, p0, Lji;->c:Ljava/lang/Object;

    return-void

    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The map type should contain the key type."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "The map key type should be String, but received "

    const-string p3, "."

    invoke-static {p1, p2, p3}, LMm1;->q(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_3
    const-string p3, "listType"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lji;->b:LzF0;

    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p2

    invoke-static {p2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LGF0;

    iget-object p2, p2, LGF0;->b:LzF0;

    if-eqz p2, :cond_b

    invoke-virtual {p1, p2}, Log2;->a(LzF0;)Llg2;

    move-result-object p1

    iput-object p1, p0, Lji;->c:Ljava/lang/Object;

    return-void

    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The list type should contain the type of elements."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final b()Z
    .locals 1

    iget v0, p0, Lji;->a:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    :pswitch_1
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->b()Z

    move-result v0

    return v0

    :pswitch_2
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->b()Z

    move-result v0

    return v0

    :pswitch_3
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->b()Z

    move-result v0

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 4

    iget v0, p0, Lji;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v1, Lexpo/modules/kotlin/jni/SingleType;

    sget-object v2, LdH;->k:LdH;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lexpo/modules/kotlin/jni/SingleType;-><init>(LdH;[Lexpo/modules/kotlin/jni/ExpectedType;)V

    filled-new-array {v1}, [Lexpo/modules/kotlin/jni/SingleType;

    move-result-object v1

    invoke-direct {v0, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([Lexpo/modules/kotlin/jni/SingleType;)V

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    const-string v1, "parameterType"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v2, Lexpo/modules/kotlin/jni/SingleType;

    sget-object v3, LdH;->q:LdH;

    filled-new-array {v0}, [Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    invoke-direct {v2, v3, v0}, Lexpo/modules/kotlin/jni/SingleType;-><init>(LdH;[Lexpo/modules/kotlin/jni/ExpectedType;)V

    filled-new-array {v2}, [Lexpo/modules/kotlin/jni/SingleType;

    move-result-object v0

    invoke-direct {v1, v0}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([Lexpo/modules/kotlin/jni/SingleType;)V

    return-object v1

    :pswitch_1
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    const-string v1, "valueType"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v2, Lexpo/modules/kotlin/jni/SingleType;

    sget-object v3, LdH;->r:LdH;

    filled-new-array {v0}, [Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    invoke-direct {v2, v3, v0}, Lexpo/modules/kotlin/jni/SingleType;-><init>(LdH;[Lexpo/modules/kotlin/jni/ExpectedType;)V

    filled-new-array {v2}, [Lexpo/modules/kotlin/jni/SingleType;

    move-result-object v0

    invoke-direct {v1, v0}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([Lexpo/modules/kotlin/jni/SingleType;)V

    return-object v1

    :pswitch_2
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    const-string v1, "parameterType"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v2, Lexpo/modules/kotlin/jni/SingleType;

    sget-object v3, LdH;->q:LdH;

    filled-new-array {v0}, [Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    invoke-direct {v2, v3, v0}, Lexpo/modules/kotlin/jni/SingleType;-><init>(LdH;[Lexpo/modules/kotlin/jni/ExpectedType;)V

    filled-new-array {v2}, [Lexpo/modules/kotlin/jni/SingleType;

    move-result-object v0

    invoke-direct {v1, v0}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([Lexpo/modules/kotlin/jni/SingleType;)V

    return-object v1

    :pswitch_3
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    const-string v1, "parameterType"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v2, Lexpo/modules/kotlin/jni/SingleType;

    sget-object v3, LdH;->p:LdH;

    filled-new-array {v0}, [Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    invoke-direct {v2, v3, v0}, Lexpo/modules/kotlin/jni/SingleType;-><init>(LdH;[Lexpo/modules/kotlin/jni/ExpectedType;)V

    filled-new-array {v2}, [Lexpo/modules/kotlin/jni/SingleType;

    move-result-object v0

    invoke-direct {v1, v0}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([Lexpo/modules/kotlin/jni/SingleType;)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lji;->a:I

    packed-switch v0, :pswitch_data_0

    instance-of v0, p1, Lcom/facebook/react/bridge/ReadableArray;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/facebook/react/bridge/ReadableArray;

    new-instance v0, Lkotlin/Pair;

    const/4 v1, 0x0

    invoke-virtual {p0, p2, p1, v1, p3}, Lji;->g(Lhg;Lcom/facebook/react/bridge/ReadableArray;IZ)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {p0, p2, p1, v2, p3}, Lji;->g(Lhg;Lcom/facebook/react/bridge/ReadableArray;IZ)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    move-object v0, p1

    check-cast v0, Lkotlin/Pair;

    :goto_0
    return-object v0

    :pswitch_0
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->b()Z

    move-result v1

    if-eqz v1, :cond_1

    if-nez p3, :cond_1

    check-cast p1, Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    goto :goto_3

    :cond_1
    check-cast p1, Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p1, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    :try_start_0
    invoke-interface {v0, v2, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :catchall_0
    move-exception p1

    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_3

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_2

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_2
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_3
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_2
    new-instance p1, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    iget-object p3, p0, Lji;->b:LzF0;

    invoke-interface {p3}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGF0;

    iget-object v0, v0, LGF0;->b:LzF0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-direct {p1, p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;LXD0;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1

    :cond_4
    invoke-static {v1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    :goto_3
    return-object p1

    :pswitch_1
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->b()Z

    move-result v1

    if-eqz v1, :cond_5

    if-nez p3, :cond_5

    check-cast p1, Ljava/util/Map;

    goto/16 :goto_6

    :cond_5
    check-cast p1, Ljava/util/Map;

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v2

    invoke-static {v2}, LgW0;->e0(I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    :try_start_1
    invoke-interface {v0, v2, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :catchall_1
    move-exception p1

    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_7

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_6

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_5

    :cond_6
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_5

    :cond_7
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_5
    new-instance p1, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    iget-object p3, p0, Lji;->b:LzF0;

    invoke-interface {p3}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGF0;

    iget-object v0, v0, LGF0;->b:LzF0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-direct {p1, p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;LXD0;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1

    :cond_8
    move-object p1, v1

    :goto_6
    return-object p1

    :pswitch_2
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->b()Z

    move-result v1

    if-eqz v1, :cond_9

    if-nez p3, :cond_9

    check-cast p1, Ljava/util/List;

    goto :goto_9

    :cond_9
    check-cast p1, Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p1, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_c

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    :try_start_2
    invoke-interface {v0, v2, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :catchall_2
    move-exception p1

    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_b

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_a

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_8

    :cond_a
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_8

    :cond_b
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_8
    new-instance p1, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    iget-object p3, p0, Lji;->b:LzF0;

    invoke-interface {p3}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGF0;

    iget-object v0, v0, LGF0;->b:LzF0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-direct {p1, p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;LXD0;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1

    :cond_c
    move-object p1, v1

    :goto_9
    return-object p1

    :pswitch_3
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {v0}, Llg2;->b()Z

    move-result v1

    if-eqz v1, :cond_d

    if-nez p3, :cond_d

    check-cast p1, [Ljava/lang/Object;

    goto :goto_c

    :cond_d
    check-cast p1, [Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayList;

    array-length v2, p1

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    array-length v2, p1

    const/4 v3, 0x0

    move v4, v3

    :goto_a
    if-ge v4, v2, :cond_10

    aget-object v5, p1, v4

    :try_start_3
    invoke-interface {v0, v5, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_a

    :catchall_3
    move-exception p1

    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_f

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_e

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_b

    :cond_e
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_b

    :cond_f
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_b
    new-instance p1, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    iget-object p3, p0, Lji;->b:LzF0;

    invoke-interface {p3}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGF0;

    iget-object v0, v0, LGF0;->b:LzF0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-direct {p1, p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;LXD0;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1

    :cond_10
    new-array p1, v3, [Ljava/lang/Object;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    :goto_c
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final f(Lcom/facebook/react/bridge/Dynamic;Lhg;Z)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lji;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance v0, Lkotlin/Pair;

    const/4 v1, 0x0

    invoke-virtual {p0, p2, p1, v1, p3}, Lji;->g(Lhg;Lcom/facebook/react/bridge/ReadableArray;IZ)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {p0, p2, p1, v2, p3}, Lji;->g(Lhg;Lcom/facebook/react/bridge/ReadableArray;IZ)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :cond_0
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_3

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableArray;->getDynamic(I)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v3

    :try_start_0
    iget-object v4, p0, Lji;->c:Ljava/lang/Object;

    check-cast v4, Llg2;

    invoke-interface {v4, v3, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v3}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_1
    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_2

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_1

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    move-object p3, p1

    check-cast p3, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p3}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    move-object v0, p1

    check-cast v0, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_1
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_2
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_1
    new-instance p1, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    iget-object p3, p0, Lji;->b:LzF0;

    invoke-interface {p3}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGF0;

    iget-object v0, v0, LGF0;->b:LzF0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v3}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v1

    invoke-direct {p1, p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;Lcom/facebook/react/bridge/ReadableType;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_2
    invoke-interface {v3}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    throw p1

    :cond_3
    invoke-static {v1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    return-object p1

    :cond_4
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_1
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asMap()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    if-eqz p1, :cond_8

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    new-instance v3, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v3, v1}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    :try_start_2
    iget-object v1, p0, Lji;->c:Ljava/lang/Object;

    check-cast v1, Llg2;

    invoke-interface {v1, v3, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    invoke-interface {v3}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    goto :goto_3

    :catchall_2
    move-exception p1

    :try_start_3
    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_6

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_5

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    move-object p3, p1

    check-cast p3, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p3}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    move-object v0, p1

    check-cast v0, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :catchall_3
    move-exception p1

    goto :goto_5

    :cond_5
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_4

    :cond_6
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_4
    new-instance p1, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    iget-object p3, p0, Lji;->b:LzF0;

    invoke-interface {p3}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGF0;

    iget-object v0, v0, LGF0;->b:LzF0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v3}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v1

    invoke-direct {p1, p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;Lcom/facebook/react/bridge/ReadableType;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :goto_5
    invoke-interface {v3}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    throw p1

    :cond_7
    return-object v0

    :cond_8
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableMap;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_2
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Llg2;

    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v1

    sget-object v2, Lcom/facebook/react/bridge/ReadableType;->Array:Lcom/facebook/react/bridge/ReadableType;

    iget-object v3, p0, Lji;->b:LzF0;

    if-eq v1, v2, :cond_b

    :try_start_4
    invoke-interface {v0, p1, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    invoke-static {p1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_a

    :catchall_4
    move-exception p2

    instance-of p3, p2, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p3, :cond_a

    instance-of p3, p2, Lexpo/modules/core/errors/CodedException;

    if-eqz p3, :cond_9

    new-instance p3, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p2, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p2}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    invoke-direct {p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_6

    :cond_9
    new-instance p3, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p3, p2}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_6

    :cond_a
    move-object p3, p2

    check-cast p3, Lexpo/modules/kotlin/exception/CodedException;

    :goto_6
    new-instance p2, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    invoke-interface {v3}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGF0;

    iget-object v0, v0, LGF0;->b:LzF0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-direct {p2, v3, v0, p1, p3}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;LXD0;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p2

    :cond_b
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_f

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v4, 0x0

    :goto_7
    if-ge v4, v1, :cond_e

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableArray;->getDynamic(I)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v5

    :try_start_5
    invoke-interface {v0, v5, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    invoke-interface {v5}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_7

    :catchall_5
    move-exception p1

    :try_start_6
    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_d

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_c

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    move-object p3, p1

    check-cast p3, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p3}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    move-object v0, p1

    check-cast v0, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_8

    :catchall_6
    move-exception p1

    goto :goto_9

    :cond_c
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_8

    :cond_d
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_8
    new-instance p1, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    invoke-interface {v3}, LzF0;->j()Ljava/util/List;

    move-result-object p3

    invoke-static {p3}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LGF0;

    iget-object p3, p3, LGF0;->b:LzF0;

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v5}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    invoke-direct {p1, v3, p3, v0, p2}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;Lcom/facebook/react/bridge/ReadableType;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    :goto_9
    invoke-interface {v5}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    throw p1

    :cond_e
    move-object p1, v2

    :goto_a
    return-object p1

    :cond_f
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_3
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_13

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v0

    iget-object v1, p0, Lji;->b:LzF0;

    invoke-interface {v1}, LzF0;->j()Ljava/util/List;

    move-result-object v2

    invoke-static {v2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LGF0;

    iget-object v2, v2, LGF0;->b:LzF0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v2}, LzF0;->f()LkE0;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type kotlin.reflect.KClass<*>"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LXD0;

    invoke-static {v2}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2, v0}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, [Ljava/lang/Object;

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_b
    if-ge v3, v2, :cond_12

    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableArray;->getDynamic(I)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v4

    :try_start_7
    iget-object v5, p0, Lji;->c:Ljava/lang/Object;

    check-cast v5, Llg2;

    invoke-interface {v5, v4, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    invoke-interface {v4}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    aput-object v5, v0, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_b

    :catchall_7
    move-exception p1

    :try_start_8
    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_11

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_10

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    move-object p3, p1

    check-cast p3, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p3}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    move-object v0, p1

    check-cast v0, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_c

    :catchall_8
    move-exception p1

    goto :goto_d

    :cond_10
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_c

    :cond_11
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_c
    new-instance p1, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    invoke-interface {v1}, LzF0;->j()Ljava/util/List;

    move-result-object p3

    invoke-static {p3}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LGF0;

    iget-object p3, p3, LGF0;->b:LzF0;

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v4}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    invoke-direct {p1, v1, p3, v0, p2}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;Lcom/facebook/react/bridge/ReadableType;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    :goto_d
    invoke-interface {v4}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    throw p1

    :cond_12
    return-object v0

    :cond_13
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public g(Lhg;Lcom/facebook/react/bridge/ReadableArray;IZ)Ljava/lang/Object;
    .locals 2

    invoke-interface {p2, p3}, Lcom/facebook/react/bridge/ReadableArray;->getDynamic(I)Lcom/facebook/react/bridge/Dynamic;

    move-result-object p2

    :try_start_0
    iget-object v0, p0, Lji;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llg2;

    invoke-interface {v0, p2, p1, p4}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    instance-of p4, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p4, :cond_1

    instance-of p4, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p4, :cond_0

    new-instance p4, Lexpo/modules/kotlin/exception/CodedException;

    move-object v0, p1

    check-cast v0, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v0}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v0

    move-object v1, p1

    check-cast v1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p4, v0, v1, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p4, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p4, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_1
    move-object p4, p1

    check-cast p4, Lexpo/modules/kotlin/exception/CodedException;

    :goto_0
    new-instance p1, Lexpo/modules/kotlin/exception/CollectionElementCastException;

    iget-object v0, p0, Lji;->b:LzF0;

    invoke-interface {v0}, LzF0;->j()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LGF0;

    iget-object p3, p3, LGF0;->b:LzF0;

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v1

    invoke-direct {p1, v0, p3, v1, p4}, Lexpo/modules/kotlin/exception/CollectionElementCastException;-><init>(LzF0;LzF0;Lcom/facebook/react/bridge/ReadableType;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_1
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    throw p1
.end method
