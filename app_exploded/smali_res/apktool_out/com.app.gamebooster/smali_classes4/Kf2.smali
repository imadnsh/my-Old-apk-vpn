.class public LKf2;
.super Lpf2;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(LpC0;LtC0;)LPB0;
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x5

    if-eq v0, v1, :cond_3

    const/4 v1, 0x6

    if-eq v0, v1, :cond_2

    const/4 v1, 0x7

    if-eq v0, v1, :cond_1

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, LpC0;->nextNull()V

    sget-object p0, LcC0;->a:LcC0;

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unexpected token: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p1, LlC0;

    invoke-virtual {p0}, LpC0;->nextBoolean()Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    invoke-direct {p1, p0}, LlC0;-><init>(Ljava/lang/Boolean;)V

    return-object p1

    :cond_2
    invoke-virtual {p0}, LpC0;->nextString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, LlC0;

    new-instance v0, LgK0;

    invoke-direct {v0, p0}, LgK0;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, v0}, LlC0;-><init>(Ljava/lang/Number;)V

    return-object p1

    :cond_3
    new-instance p1, LlC0;

    invoke-virtual {p0}, LpC0;->nextString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LlC0;-><init>(Ljava/lang/String;)V

    return-object p1
.end method

.method public static b(LHC0;LPB0;)V
    .locals 2

    if-eqz p1, :cond_8

    instance-of v0, p1, LcC0;

    if-eqz v0, :cond_0

    goto/16 :goto_2

    :cond_0
    instance-of v0, p1, LlC0;

    if-eqz v0, :cond_3

    invoke-virtual {p1}, LPB0;->k()LlC0;

    move-result-object p1

    iget-object v0, p1, LlC0;->a:Ljava/io/Serializable;

    instance-of v1, v0, Ljava/lang/Number;

    if-eqz v1, :cond_1

    invoke-virtual {p1}, LlC0;->m()Ljava/lang/Number;

    move-result-object p1

    invoke-virtual {p0, p1}, LHC0;->M(Ljava/lang/Number;)V

    return-void

    :cond_1
    instance-of v0, v0, Ljava/lang/Boolean;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LlC0;->b()Z

    move-result p1

    invoke-virtual {p0, p1}, LHC0;->g0(Z)V

    return-void

    :cond_2
    invoke-virtual {p1}, LlC0;->n()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LHC0;->Q(Ljava/lang/String;)V

    return-void

    :cond_3
    instance-of v0, p1, LzB0;

    if-eqz v0, :cond_5

    invoke-virtual {p0}, LHC0;->beginArray()V

    invoke-virtual {p1}, LPB0;->f()LzB0;

    move-result-object p1

    iget-object p1, p1, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LPB0;

    invoke-static {p0, v0}, LKf2;->b(LHC0;LPB0;)V

    goto :goto_0

    :cond_4
    invoke-virtual {p0}, LHC0;->endArray()V

    return-void

    :cond_5
    instance-of v0, p1, LgC0;

    if-eqz v0, :cond_7

    invoke-virtual {p0}, LHC0;->beginObject()V

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    iget-object p1, p1, LgC0;->a:LRO0;

    invoke-virtual {p1}, LRO0;->entrySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, LPO0;

    invoke-virtual {p1}, LPO0;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    move-object v0, p1

    check-cast v0, LOO0;

    invoke-virtual {v0}, LOO0;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    move-object v0, p1

    check-cast v0, LOO0;

    invoke-virtual {v0}, LOO0;->b()LQO0;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p0, v1}, LHC0;->g(Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LPB0;

    invoke-static {p0, v0}, LKf2;->b(LHC0;LPB0;)V

    goto :goto_1

    :cond_6
    invoke-virtual {p0}, LHC0;->endObject()V

    return-void

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Couldn\'t write "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    :goto_2
    invoke-virtual {p0}, LHC0;->i()LHC0;

    return-void
.end method


# virtual methods
.method public final read(LpC0;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, LCC0;

    if-eqz v0, :cond_1

    check-cast p1, LCC0;

    invoke-virtual {p1}, LCC0;->peek()LtC0;

    move-result-object v0

    sget-object v1, LtC0;->e:LtC0;

    if-eq v0, v1, :cond_0

    sget-object v1, LtC0;->b:LtC0;

    if-eq v0, v1, :cond_0

    sget-object v1, LtC0;->d:LtC0;

    if-eq v0, v1, :cond_0

    sget-object v1, LtC0;->j:LtC0;

    if-eq v0, v1, :cond_0

    invoke-virtual {p1}, LCC0;->k0()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LPB0;

    invoke-virtual {p1}, LCC0;->skipValue()V

    return-object v0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unexpected "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " when reading a JsonElement."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-eqz v1, :cond_3

    if-eq v1, v2, :cond_2

    move-object v1, v3

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, LpC0;->beginObject()V

    new-instance v1, LgC0;

    invoke-direct {v1}, LgC0;-><init>()V

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, LpC0;->beginArray()V

    new-instance v1, LzB0;

    invoke-direct {v1}, LzB0;-><init>()V

    :goto_0
    if-nez v1, :cond_4

    invoke-static {p1, v0}, LKf2;->a(LpC0;LtC0;)LPB0;

    move-result-object p1

    return-object p1

    :cond_4
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    :cond_5
    :goto_1
    invoke-virtual {p1}, LpC0;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    instance-of v4, v1, LgC0;

    if-eqz v4, :cond_6

    invoke-virtual {p1}, LpC0;->nextName()Ljava/lang/String;

    move-result-object v4

    goto :goto_2

    :cond_6
    move-object v4, v3

    :goto_2
    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    if-eqz v6, :cond_8

    if-eq v6, v2, :cond_7

    move-object v6, v3

    goto :goto_3

    :cond_7
    invoke-virtual {p1}, LpC0;->beginObject()V

    new-instance v6, LgC0;

    invoke-direct {v6}, LgC0;-><init>()V

    goto :goto_3

    :cond_8
    invoke-virtual {p1}, LpC0;->beginArray()V

    new-instance v6, LzB0;

    invoke-direct {v6}, LzB0;-><init>()V

    :goto_3
    if-eqz v6, :cond_9

    const/4 v7, 0x1

    goto :goto_4

    :cond_9
    const/4 v7, 0x0

    :goto_4
    if-nez v6, :cond_a

    invoke-static {p1, v5}, LKf2;->a(LpC0;LtC0;)LPB0;

    move-result-object v6

    :cond_a
    instance-of v5, v1, LzB0;

    if-eqz v5, :cond_b

    move-object v4, v1

    check-cast v4, LzB0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v4, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_b
    move-object v5, v1

    check-cast v5, LgC0;

    invoke-virtual {v5, v4, v6}, LgC0;->o(Ljava/lang/String;LPB0;)V

    :goto_5
    if-eqz v7, :cond_5

    invoke-virtual {v0, v1}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    move-object v1, v6

    goto :goto_1

    :cond_c
    instance-of v4, v1, LzB0;

    if-eqz v4, :cond_d

    invoke-virtual {p1}, LpC0;->endArray()V

    goto :goto_6

    :cond_d
    invoke-virtual {p1}, LpC0;->endObject()V

    :goto_6
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_e

    return-object v1

    :cond_e
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->removeLast()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPB0;

    goto :goto_1
.end method

.method public final bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, LPB0;

    invoke-static {p1, p2}, LKf2;->b(LHC0;LPB0;)V

    return-void
.end method
