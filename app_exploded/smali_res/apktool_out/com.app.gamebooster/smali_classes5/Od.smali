.class public final LOd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Ljava/util/LinkedHashMap;


# instance fields
.field public final a:LiV1;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-static {}, LMd;->values()[LMd;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, v1, v3

    iget-object v5, v4, LMd;->a:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_0

    invoke-interface {v0, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    sput-object v0, LOd;->c:Ljava/util/LinkedHashMap;

    return-void
.end method

.method public constructor <init>(LiV1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOd;->a:LiV1;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, LOd;->b:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static a(Ljava/lang/Object;Z)Ljava/util/ArrayList;
    .locals 4

    check-cast p0, LId;

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LId;->a()Ljava/util/Map;

    move-result-object p0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo41;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKD;

    if-eqz p1, :cond_1

    sget-object v3, LKC0;->b:Lo41;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    sget-object v1, Ls00;->a:Ls00;

    goto :goto_2

    :cond_1
    :goto_1
    invoke-static {v1}, LOd;->j(LKD;)Ljava/util/List;

    move-result-object v1

    :goto_2
    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1, v0}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_2
    return-object v0
.end method

.method public static c(Ljava/lang/Object;LRc0;)Ljava/lang/Object;
    .locals 2

    invoke-static {p0}, LOd;->e(Ljava/lang/Object;)Ljava/lang/Iterable;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LOd;->d(Ljava/lang/Object;)LRc0;

    move-result-object v1

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static d(Ljava/lang/Object;)LRc0;
    .locals 1

    check-cast p0, LId;

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LId;->b()LRc0;

    move-result-object p0

    return-object p0
.end method

.method public static e(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 1

    check-cast p0, LId;

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LIR;->d(LId;)Ldx;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lrd;->getAnnotations()LUd;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    sget-object p0, Ls00;->a:Ls00;

    return-object p0
.end method

.method public static f(Ljava/lang/Object;LRc0;)Z
    .locals 1

    invoke-static {p0}, LOd;->e(Ljava/lang/Object;)Ljava/lang/Iterable;

    move-result-object p0

    instance-of v0, p0, Ljava/util/Collection;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LOd;->d(Ljava/lang/Object;)LRc0;

    move-result-object v0

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_0
    const/4 p0, 0x0

    return p0
.end method

.method public static j(LKD;)Ljava/util/List;
    .locals 2

    instance-of v0, p0, Lki;

    if-eqz v0, :cond_1

    check-cast p0, Lki;

    iget-object p0, p0, LKD;->a:Ljava/lang/Object;

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKD;

    invoke-static {v1}, LOd;->j(LKD;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1, v0}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    instance-of v0, p0, LB10;

    if-eqz v0, :cond_2

    check-cast p0, LB10;

    iget-object p0, p0, LB10;->c:Lo41;

    invoke-virtual {p0}, Lo41;->c()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_2
    sget-object p0, Ls00;->a:Ls00;

    return-object p0
.end method


# virtual methods
.method public final b(LSA0;LUd;)LSA0;
    .locals 12

    const-string v0, "annotations"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOd;->a:LiV1;

    iget-boolean v1, v0, LiV1;->b:Z

    if-eqz v1, :cond_0

    goto/16 :goto_13

    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v3, :cond_1e

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    const/4 v6, 0x0

    if-eqz v1, :cond_3

    :cond_2
    :goto_1
    move-object v10, v6

    goto :goto_5

    :cond_3
    sget-object v7, LiA0;->e:Ljava/util/LinkedHashMap;

    invoke-static {v3}, LOd;->d(Ljava/lang/Object;)LRc0;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LhA0;

    if-eqz v7, :cond_2

    invoke-static {v3}, LOd;->d(Ljava/lang/Object;)LRc0;

    move-result-object v8

    if-eqz v8, :cond_4

    sget-object v9, LiA0;->c:Ljava/lang/Object;

    invoke-interface {v9, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4

    iget-object v9, v0, LiV1;->d:Ljava/lang/Object;

    check-cast v9, LH;

    invoke-virtual {v9, v8}, LH;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LiH1;

    goto :goto_2

    :cond_4
    invoke-virtual {p0, v3}, LOd;->h(Ljava/lang/Object;)LiH1;

    move-result-object v8

    if-eqz v8, :cond_5

    goto :goto_2

    :cond_5
    iget-object v8, v0, LiV1;->c:Ljava/lang/Object;

    check-cast v8, LIC0;

    iget-object v8, v8, LIC0;->a:LiH1;

    :goto_2
    sget-object v9, LiH1;->b:LiH1;

    if-eq v8, v9, :cond_6

    goto :goto_3

    :cond_6
    move-object v8, v6

    :goto_3
    if-nez v8, :cond_7

    goto :goto_1

    :cond_7
    iget-object v9, v7, LhA0;->a:Lyc1;

    sget-object v10, LiH1;->c:LiH1;

    if-ne v8, v10, :cond_8

    move v8, v4

    goto :goto_4

    :cond_8
    move v8, v5

    :goto_4
    invoke-static {v9, v6, v8, v4}, Lyc1;->a(Lyc1;Lxc1;ZI)Lyc1;

    move-result-object v8

    iget-object v9, v7, LhA0;->b:Ljava/util/Collection;

    iget-boolean v7, v7, LhA0;->c:Z

    const-string v10, "qualifierApplicabilityTypes"

    invoke-static {v9, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v10, LhA0;

    invoke-direct {v10, v8, v9, v7}, LhA0;-><init>(Lyc1;Ljava/util/Collection;Z)V

    :goto_5
    if-eqz v10, :cond_9

    move-object v6, v10

    goto/16 :goto_f

    :cond_9
    iget-object v7, v0, LiV1;->c:Ljava/lang/Object;

    check-cast v7, LIC0;

    iget-boolean v7, v7, LIC0;->d:Z

    if-eqz v7, :cond_a

    :goto_6
    move-object v7, v6

    goto/16 :goto_9

    :cond_a
    sget-object v7, LLC0;->f:LRc0;

    invoke-static {v3, v7}, LOd;->c(Ljava/lang/Object;LRc0;)Ljava/lang/Object;

    move-result-object v7

    if-nez v7, :cond_b

    goto :goto_6

    :cond_b
    invoke-static {v3}, LOd;->e(Ljava/lang/Object;)Ljava/lang/Iterable;

    move-result-object v8

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_c
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_d

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {p0, v9}, LOd;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-eqz v10, :cond_c

    goto :goto_7

    :cond_d
    move-object v9, v6

    :goto_7
    if-nez v9, :cond_e

    goto :goto_6

    :cond_e
    invoke-static {v7, v4}, LOd;->a(Ljava/lang/Object;Z)Ljava/util/ArrayList;

    move-result-object v7

    new-instance v8, Ljava/util/LinkedHashSet;

    invoke-direct {v8}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_f
    :goto_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_10

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    sget-object v11, LOd;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {v11, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LMd;

    if-eqz v10, :cond_f

    invoke-interface {v8, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_10
    new-instance v7, Lkotlin/Pair;

    sget-object v10, LMd;->e:LMd;

    invoke-interface {v8, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_11

    invoke-static {}, LMd;->values()[LMd;

    move-result-object v10

    invoke-static {v10}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v10

    sget-object v11, LMd;->f:LMd;

    invoke-static {v10, v11}, LlS1;->r0(Ljava/util/Set;Ljava/io/Serializable;)Ljava/util/LinkedHashSet;

    move-result-object v10

    invoke-static {v10, v8}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v8

    :cond_11
    invoke-direct {v7, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_9
    if-nez v7, :cond_12

    goto/16 :goto_f

    :cond_12
    iget-object v8, v7, Lkotlin/Pair;->a:Ljava/lang/Object;

    iget-object v7, v7, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v7, Ljava/util/Set;

    invoke-virtual {p0, v3}, LOd;->h(Ljava/lang/Object;)LiH1;

    move-result-object v3

    if-nez v3, :cond_14

    invoke-virtual {p0, v8}, LOd;->h(Ljava/lang/Object;)LiH1;

    move-result-object v3

    if-eqz v3, :cond_13

    goto :goto_a

    :cond_13
    iget-object v3, v0, LiV1;->c:Ljava/lang/Object;

    check-cast v3, LIC0;

    iget-object v3, v3, LIC0;->a:LiH1;

    :cond_14
    :goto_a
    sget-object v9, LiH1;->b:LiH1;

    if-ne v3, v9, :cond_15

    goto :goto_f

    :cond_15
    const-string v10, "$this$extractNullability"

    invoke-static {v8, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v8, v5}, LOd;->g(Ljava/lang/Object;Z)Lyc1;

    move-result-object v10

    if-eqz v10, :cond_16

    goto :goto_e

    :cond_16
    invoke-virtual {p0, v8}, LOd;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_18

    :cond_17
    :goto_b
    move-object v10, v6

    goto :goto_e

    :cond_18
    invoke-virtual {p0, v8}, LOd;->h(Ljava/lang/Object;)LiH1;

    move-result-object v8

    if-eqz v8, :cond_19

    goto :goto_c

    :cond_19
    iget-object v8, v0, LiV1;->c:Ljava/lang/Object;

    check-cast v8, LIC0;

    iget-object v8, v8, LIC0;->a:LiH1;

    :goto_c
    if-ne v8, v9, :cond_1a

    goto :goto_b

    :cond_1a
    invoke-virtual {p0, v10, v5}, LOd;->g(Ljava/lang/Object;Z)Lyc1;

    move-result-object v9

    if-eqz v9, :cond_17

    sget-object v10, LiH1;->c:LiH1;

    if-ne v8, v10, :cond_1b

    move v8, v4

    goto :goto_d

    :cond_1b
    move v8, v5

    :goto_d
    invoke-static {v9, v6, v8, v4}, Lyc1;->a(Lyc1;Lxc1;ZI)Lyc1;

    move-result-object v10

    :goto_e
    if-nez v10, :cond_1c

    goto :goto_f

    :cond_1c
    new-instance v8, LhA0;

    sget-object v9, LiH1;->c:LiH1;

    if-ne v3, v9, :cond_1d

    move v5, v4

    :cond_1d
    invoke-static {v10, v6, v5, v4}, Lyc1;->a(Lyc1;Lxc1;ZI)Lyc1;

    move-result-object v3

    check-cast v7, Ljava/util/Collection;

    invoke-direct {v8, v3, v7}, LhA0;-><init>(Lyc1;Ljava/util/Collection;)V

    move-object v6, v8

    :goto_f
    if-eqz v6, :cond_1

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_1e
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_1f

    goto :goto_13

    :cond_1f
    new-instance p2, Ljava/util/EnumMap;

    const-class v0, LMd;

    invoke-direct {p2, v0}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_20
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_21

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LhA0;

    iget-object v3, v2, LhA0;->b:Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_20

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LMd;

    invoke-virtual {p2, v6}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    invoke-virtual {p2, v6, v2}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_10

    :cond_21
    if-eqz p1, :cond_22

    iget-object v0, p1, LSA0;->a:Ljava/util/EnumMap;

    new-instance v1, Ljava/util/EnumMap;

    invoke-direct {v1, v0}, Ljava/util/EnumMap;-><init>(Ljava/util/EnumMap;)V

    goto :goto_11

    :cond_22
    new-instance v1, Ljava/util/EnumMap;

    invoke-direct {v1, v0}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    :goto_11
    invoke-virtual {p2}, Ljava/util/EnumMap;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_23
    :goto_12
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_24

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMd;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LhA0;

    if-eqz v0, :cond_23

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move v5, v4

    goto :goto_12

    :cond_24
    if-nez v5, :cond_25

    :goto_13
    return-object p1

    :cond_25
    new-instance p1, LSA0;

    invoke-direct {p1, v1}, LSA0;-><init>(Ljava/util/EnumMap;)V

    return-object p1
.end method

.method public final g(Ljava/lang/Object;Z)Lyc1;
    .locals 5

    invoke-static {p1}, LOd;->d(Ljava/lang/Object;)LRc0;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v2, p0, LOd;->a:LiV1;

    iget-object v2, v2, LiV1;->d:Ljava/lang/Object;

    check-cast v2, LH;

    invoke-virtual {v2, v0}, LH;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiH1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LiH1;->b:LiH1;

    if-ne v2, v3, :cond_1

    return-object v1

    :cond_1
    sget-object v3, LLC0;->k:Ljava/util/Set;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    sget-object p1, Lxc1;->c:Lxc1;

    goto :goto_1

    :cond_2
    sget-object v3, LLC0;->l:Ljava/util/Set;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    sget-object p1, Lxc1;->b:Lxc1;

    goto :goto_1

    :cond_3
    sget-object v3, LLC0;->m:Ljava/util/Set;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    sget-object p1, Lxc1;->a:Lxc1;

    goto :goto_1

    :cond_4
    sget-object v3, LLC0;->g:LRc0;

    invoke-virtual {v0, v3}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-static {p1, v4}, LOd;->a(Ljava/lang/Object;Z)Ljava/util/ArrayList;

    move-result-object p1

    invoke-static {p1}, Ltz;->R0(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_3

    :sswitch_0
    const-string v0, "ALWAYS"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    goto :goto_0

    :sswitch_1
    const-string v0, "UNKNOWN"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_3

    :cond_5
    sget-object p1, Lxc1;->a:Lxc1;

    goto :goto_1

    :sswitch_2
    const-string v0, "NEVER"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_3

    :sswitch_3
    const-string v0, "MAYBE"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_3

    :cond_6
    sget-object p1, Lxc1;->b:Lxc1;

    goto :goto_1

    :cond_7
    :goto_0
    sget-object p1, Lxc1;->c:Lxc1;

    :goto_1
    new-instance v0, Lyc1;

    sget-object v1, LiH1;->c:LiH1;

    if-ne v2, v1, :cond_8

    goto :goto_2

    :cond_8
    if-eqz p2, :cond_9

    :goto_2
    const/4 v4, 0x1

    :cond_9
    invoke-direct {v0, p1, v4}, Lyc1;-><init>(Lxc1;Z)V

    return-object v0

    :cond_a
    :goto_3
    return-object v1

    :sswitch_data_0
    .sparse-switch
        0x45bf448 -> :sswitch_3
        0x46bd26c -> :sswitch_2
        0x19d1382a -> :sswitch_1
        0x7342860f -> :sswitch_0
    .end sparse-switch
.end method

.method public final h(Ljava/lang/Object;)LiH1;
    .locals 3

    iget-object v0, p0, LOd;->a:LiV1;

    iget-object v0, v0, LiV1;->c:Ljava/lang/Object;

    check-cast v0, LIC0;

    iget-object v1, v0, LIC0;->c:Ljava/util/Map;

    invoke-static {p1}, LOd;->d(Ljava/lang/Object;)LRc0;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LiH1;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    sget-object v1, LLC0;->p:LRc0;

    invoke-static {p1, v1}, LOd;->c(Ljava/lang/Object;LRc0;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_9

    const/4 v1, 0x0

    invoke-static {p1, v1}, LOd;->a(Ljava/lang/Object;Z)Ljava/util/ArrayList;

    move-result-object p1

    invoke-static {p1}, Ltz;->R0(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, v0, LIC0;->b:LiH1;

    if-nez v0, :cond_8

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, -0x7f610e2e

    if-eq v0, v1, :cond_6

    const v1, -0x6d97ad37

    if-eq v0, v1, :cond_4

    const v1, 0x288a86

    if-eq v0, v1, :cond_2

    goto :goto_0

    :cond_2
    const-string v0, "WARN"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    sget-object p1, LiH1;->c:LiH1;

    return-object p1

    :cond_4
    const-string v0, "STRICT"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_0

    :cond_5
    sget-object p1, LiH1;->d:LiH1;

    return-object p1

    :cond_6
    const-string v0, "IGNORE"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_0

    :cond_7
    sget-object p1, LiH1;->b:LiH1;

    return-object p1

    :cond_8
    return-object v0

    :cond_9
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final i(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    const-string v0, "annotation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOd;->a:LiV1;

    iget-object v0, v0, LiV1;->c:Ljava/lang/Object;

    check-cast v0, LIC0;

    iget-boolean v0, v0, LIC0;->d:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    sget-object v0, LLC0;->j:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {p1}, LOd;->d(Ljava/lang/Object;)LRc0;

    move-result-object v2

    invoke-static {v0, v2}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    sget-object v0, LLC0;->d:LRc0;

    invoke-static {p1, v0}, LOd;->f(Ljava/lang/Object;LRc0;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_2

    :cond_1
    sget-object v0, LLC0;->e:LRc0;

    invoke-static {p1, v0}, LOd;->f(Ljava/lang/Object;LRc0;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    move-object v0, p1

    check-cast v0, LId;

    invoke-static {v0}, LIR;->d(LId;)Ldx;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, p0, LOd;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_7

    invoke-static {p1}, LOd;->e(Ljava/lang/Object;)Ljava/lang/Iterable;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v3}, LOd;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_3

    goto :goto_0

    :cond_4
    move-object v3, v1

    :goto_0
    if-nez v3, :cond_5

    :goto_1
    return-object v1

    :cond_5
    invoke-virtual {v2, v0, v3}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_6

    return-object v3

    :cond_6
    return-object p1

    :cond_7
    return-object v3

    :cond_8
    :goto_2
    return-object p1
.end method
