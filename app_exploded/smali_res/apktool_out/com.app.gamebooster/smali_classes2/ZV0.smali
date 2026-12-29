.class public final LZV0;
.super Lpf2;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LTi0;Lpf2;Ljava/lang/reflect/Type;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LZV0;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, LZV0;->b:Ljava/lang/Object;

    .line 7
    iput-object p2, p0, LZV0;->c:Ljava/lang/Object;

    .line 8
    iput-object p3, p0, LZV0;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 11

    const/4 v0, 0x2

    iput v0, p0, LZV0;->a:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LZV0;->b:Ljava/lang/Object;

    .line 11
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LZV0;->c:Ljava/lang/Object;

    .line 12
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LZV0;->d:Ljava/lang/Object;

    .line 13
    :try_start_0
    new-instance v0, LWf2;

    invoke-direct {v0, p1}, LWf2;-><init>(Ljava/lang/Class;)V

    .line 14
    invoke-static {v0}, Ljava/security/AccessController;->doPrivileged(Ljava/security/PrivilegedAction;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/reflect/Field;

    .line 15
    array-length v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, p1, v2

    const/4 v4, 0x0

    .line 16
    invoke-virtual {v3, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Enum;

    .line 17
    invoke-virtual {v4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v5

    .line 18
    invoke-virtual {v4}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v6

    .line 19
    const-class v7, LJQ1;

    invoke-virtual {v3, v7}, Ljava/lang/reflect/Field;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v3

    check-cast v3, LJQ1;

    if-eqz v3, :cond_0

    .line 20
    invoke-interface {v3}, LJQ1;->value()Ljava/lang/String;

    move-result-object v5

    .line 21
    invoke-interface {v3}, LJQ1;->alternate()[Ljava/lang/String;

    move-result-object v3

    array-length v7, v3

    move v8, v1

    :goto_1
    if-ge v8, v7, :cond_0

    aget-object v9, v3, v8

    .line 22
    iget-object v10, p0, LZV0;->b:Ljava/lang/Object;

    check-cast v10, Ljava/util/HashMap;

    invoke-virtual {v10, v9, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    .line 23
    :cond_0
    iget-object v3, p0, LZV0;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashMap;

    invoke-virtual {v3, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    iget-object v3, p0, LZV0;->c:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashMap;

    invoke-virtual {v3, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    iget-object v3, p0, LZV0;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashMap;

    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void

    .line 26
    :goto_2
    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0
.end method

.method public constructor <init>(Lsz;LTi0;Ljava/lang/reflect/Type;Lpf2;Ljava/lang/reflect/Type;Lpf2;LPc1;)V
    .locals 0

    const/4 p1, 0x0

    iput p1, p0, LZV0;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance p1, LZV0;

    invoke-direct {p1, p2, p4, p3}, LZV0;-><init>(LTi0;Lpf2;Ljava/lang/reflect/Type;)V

    iput-object p1, p0, LZV0;->b:Ljava/lang/Object;

    .line 3
    new-instance p1, LZV0;

    invoke-direct {p1, p2, p6, p5}, LZV0;-><init>(LTi0;Lpf2;Ljava/lang/reflect/Type;)V

    iput-object p1, p0, LZV0;->c:Ljava/lang/Object;

    .line 4
    iput-object p7, p0, LZV0;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final read(LpC0;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LZV0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v0

    sget-object v1, LtC0;->i:LtC0;

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, LpC0;->nextNull()V

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LpC0;->nextString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LZV0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Enum;

    if-nez v0, :cond_1

    iget-object v0, p0, LZV0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Enum;

    goto :goto_0

    :cond_1
    move-object p1, v0

    :goto_0
    return-object p1

    :pswitch_0
    iget-object v0, p0, LZV0;->c:Ljava/lang/Object;

    check-cast v0, Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_1
    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v0

    sget-object v1, LtC0;->i:LtC0;

    if-ne v0, v1, :cond_2

    invoke-virtual {p1}, LpC0;->nextNull()V

    const/4 p1, 0x0

    goto/16 :goto_5

    :cond_2
    iget-object v1, p0, LZV0;->d:Ljava/lang/Object;

    check-cast v1, LPc1;

    invoke-interface {v1}, LPc1;->w()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    sget-object v2, LtC0;->a:LtC0;

    const-string v3, "duplicate key: "

    if-ne v0, v2, :cond_5

    invoke-virtual {p1}, LpC0;->beginArray()V

    :goto_1
    invoke-virtual {p1}, LpC0;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, LpC0;->beginArray()V

    iget-object v0, p0, LZV0;->b:Ljava/lang/Object;

    check-cast v0, LZV0;

    iget-object v0, v0, LZV0;->c:Ljava/lang/Object;

    check-cast v0, Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object v0

    iget-object v2, p0, LZV0;->c:Ljava/lang/Object;

    check-cast v2, LZV0;

    iget-object v2, v2, LZV0;->c:Ljava/lang/Object;

    check-cast v2, Lpf2;

    invoke-virtual {v2, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_3

    invoke-virtual {p1}, LpC0;->endArray()V

    goto :goto_1

    :cond_3
    new-instance p1, Lcom/google/gson/JsonSyntaxException;

    invoke-static {v0, v3}, Lvk;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    invoke-virtual {p1}, LpC0;->endArray()V

    :goto_2
    move-object p1, v1

    goto/16 :goto_5

    :cond_5
    invoke-virtual {p1}, LpC0;->beginObject()V

    :goto_3
    invoke-virtual {p1}, LpC0;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    sget-object v0, LX81;->g:LX81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, LCC0;

    if-eqz v0, :cond_6

    move-object v0, p1

    check-cast v0, LCC0;

    sget-object v2, LtC0;->e:LtC0;

    invoke-virtual {v0, v2}, LCC0;->g0(LtC0;)V

    invoke-virtual {v0}, LCC0;->k0()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Iterator;

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v0, v4}, LCC0;->m0(Ljava/lang/Object;)V

    new-instance v4, LlC0;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-direct {v4, v2}, LlC0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v4}, LCC0;->m0(Ljava/lang/Object;)V

    goto :goto_4

    :cond_6
    iget v0, p1, LpC0;->peeked:I

    if-nez v0, :cond_7

    invoke-virtual {p1}, LpC0;->doPeek()I

    move-result v0

    :cond_7
    const/16 v2, 0xd

    if-ne v0, v2, :cond_8

    const/16 v0, 0x9

    iput v0, p1, LpC0;->peeked:I

    goto :goto_4

    :cond_8
    const/16 v2, 0xc

    if-ne v0, v2, :cond_9

    const/16 v0, 0x8

    iput v0, p1, LpC0;->peeked:I

    goto :goto_4

    :cond_9
    const/16 v2, 0xe

    if-ne v0, v2, :cond_b

    const/16 v0, 0xa

    iput v0, p1, LpC0;->peeked:I

    :goto_4
    iget-object v0, p0, LZV0;->b:Ljava/lang/Object;

    check-cast v0, LZV0;

    iget-object v0, v0, LZV0;->c:Ljava/lang/Object;

    check-cast v0, Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object v0

    iget-object v2, p0, LZV0;->c:Ljava/lang/Object;

    check-cast v2, LZV0;

    iget-object v2, v2, LZV0;->c:Ljava/lang/Object;

    check-cast v2, Lpf2;

    invoke-virtual {v2, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_a

    goto :goto_3

    :cond_a
    new-instance p1, Lcom/google/gson/JsonSyntaxException;

    invoke-static {v0, v3}, Lvk;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    const-string v0, "a name"

    invoke-static {p1, v0}, LpC0;->access$000(LpC0;Ljava/lang/String;)Ljava/lang/IllegalStateException;

    move-result-object p1

    throw p1

    :cond_c
    invoke-virtual {p1}, LpC0;->endObject()V

    goto/16 :goto_2

    :goto_5
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final write(LHC0;Ljava/lang/Object;)V
    .locals 4

    iget v0, p0, LZV0;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p2, Ljava/lang/Enum;

    if-nez p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LZV0;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    :goto_0
    invoke-virtual {p1, p2}, LHC0;->Q(Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LZV0;->c:Ljava/lang/Object;

    check-cast v0, Lpf2;

    iget-object v1, p0, LZV0;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/reflect/Type;

    if-eqz p2, :cond_2

    instance-of v2, v1, Ljava/lang/Class;

    if-nez v2, :cond_1

    instance-of v2, v1, Ljava/lang/reflect/TypeVariable;

    if-eqz v2, :cond_2

    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    goto :goto_1

    :cond_2
    move-object v2, v1

    :goto_1
    if-eq v2, v1, :cond_7

    iget-object v1, p0, LZV0;->b:Ljava/lang/Object;

    check-cast v1, LTi0;

    invoke-static {v2}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object v2

    invoke-virtual {v1, v2}, LTi0;->f(LRg2;)Lpf2;

    move-result-object v1

    instance-of v2, v1, LSF1;

    if-nez v2, :cond_3

    goto :goto_4

    :cond_3
    move-object v2, v0

    :goto_2
    instance-of v3, v2, LIQ1;

    if-eqz v3, :cond_5

    move-object v3, v2

    check-cast v3, LIQ1;

    invoke-virtual {v3}, LIQ1;->a()Lpf2;

    move-result-object v3

    if-ne v3, v2, :cond_4

    goto :goto_3

    :cond_4
    move-object v2, v3

    goto :goto_2

    :cond_5
    :goto_3
    instance-of v2, v2, LSF1;

    if-nez v2, :cond_6

    goto :goto_5

    :cond_6
    :goto_4
    move-object v0, v1

    :cond_7
    :goto_5
    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void

    :pswitch_1
    check-cast p2, Ljava/util/Map;

    iget-object v0, p0, LZV0;->c:Ljava/lang/Object;

    check-cast v0, LZV0;

    if-nez p2, :cond_8

    invoke-virtual {p1}, LHC0;->i()LHC0;

    goto :goto_7

    :cond_8
    invoke-virtual {p1}, LHC0;->beginObject()V

    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, LHC0;->g(Ljava/lang/String;)V

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, LZV0;->write(LHC0;Ljava/lang/Object;)V

    goto :goto_6

    :cond_9
    invoke-virtual {p1}, LHC0;->endObject()V

    :goto_7
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
