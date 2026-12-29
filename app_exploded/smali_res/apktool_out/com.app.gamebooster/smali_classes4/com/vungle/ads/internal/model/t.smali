.class public final Lcom/vungle/ads/internal/model/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/t;

.field public static final b:LyF0;

.field public static final c:Ljava/util/Set;

.field public static final d:Ljava/util/Set;

.field public static final e:LAQ1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/t;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/t;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/t;->a:Lcom/vungle/ads/internal/model/t;

    sget-object v0, Lcom/vungle/ads/internal/model/s;->Companion:Lcom/vungle/ads/internal/model/r;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/r;->serializer()LyF0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->a(LyF0;)LUh;

    move-result-object v0

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/model/t;->b:LyF0;

    const-string v1, "ii_url"

    const-string v2, "appstore_url_pattern"

    const-string v3, "store_view_pattern"

    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    sput-object v1, Lcom/vungle/ads/internal/model/t;->c:Ljava/util/Set;

    const-string v1, "scheme_whitelist"

    invoke-static {v1}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    sput-object v1, Lcom/vungle/ads/internal/model/t;->d:Ljava/util/Set;

    invoke-interface {v0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/model/t;->e:LAQ1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 10

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LJB0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LJB0;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-nez v0, :cond_1

    sget-object v0, Lcom/vungle/ads/internal/model/t;->b:LyF0;

    invoke-interface {v0, p1}, LyF0;->deserialize(LGM;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    return-object p1

    :cond_1
    invoke-interface {v0}, LJB0;->g()LOB0;

    move-result-object p1

    instance-of v2, p1, LyB0;

    if-eqz v2, :cond_2

    check-cast p1, LyB0;

    goto :goto_1

    :cond_2
    move-object p1, v1

    :goto_1
    if-nez p1, :cond_3

    return-object v1

    :cond_3
    invoke-interface {v0}, LJB0;->d()LtB0;

    move-result-object v0

    sget-object v2, Lcom/vungle/ads/internal/model/t;->b:LyF0;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {p1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    iget-object p1, p1, LyB0;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LOB0;

    instance-of v5, v4, LfC0;

    if-eqz v5, :cond_4

    check-cast v4, LfC0;

    goto :goto_3

    :cond_4
    move-object v4, v1

    :goto_3
    if-nez v4, :cond_5

    new-instance v4, LfC0;

    sget-object v5, Lt00;->a:Lt00;

    invoke-direct {v4, v5}, LfC0;-><init>(Ljava/util/Map;)V

    goto/16 :goto_7

    :cond_5
    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    iget-object v4, v4, LfC0;->a:Ljava/util/Map;

    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_6
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LOB0;

    sget-object v9, Lcom/vungle/ads/internal/model/t;->c:Ljava/util/Set;

    invoke-interface {v9, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    instance-of v9, v8, LkC0;

    if-eqz v9, :cond_7

    move-object v9, v8

    check-cast v9, LkC0;

    invoke-virtual {v9}, LkC0;->b()Z

    move-result v9

    if-nez v9, :cond_9

    :cond_7
    sget-object v9, Lcom/vungle/ads/internal/model/t;->d:Ljava/util/Set;

    invoke-interface {v9, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    instance-of v7, v8, LyB0;

    if-eqz v7, :cond_6

    check-cast v8, Ljava/lang/Iterable;

    instance-of v7, v8, Ljava/util/Collection;

    if-eqz v7, :cond_8

    move-object v7, v8

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_8

    goto :goto_6

    :cond_8
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LOB0;

    instance-of v9, v8, LkC0;

    if-eqz v9, :cond_6

    check-cast v8, LkC0;

    invoke-virtual {v8}, LkC0;->b()Z

    move-result v8

    if-eqz v8, :cond_6

    goto :goto_5

    :cond_9
    :goto_6
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v5, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_a
    new-instance v4, LfC0;

    invoke-direct {v4, v5}, LfC0;-><init>(Ljava/util/Map;)V

    :goto_7
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_2

    :cond_b
    new-instance p1, LyB0;

    invoke-direct {p1, v3}, LyB0;-><init>(Ljava/util/List;)V

    invoke-virtual {v0, v2, p1}, LtB0;->a(LyF0;LOB0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    return-object p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/model/t;->e:LAQ1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Ljava/util/List;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/t;->b:LyF0;

    invoke-interface {v0, p1, p2}, LyF0;->serialize(LI00;Ljava/lang/Object;)V

    return-void
.end method
