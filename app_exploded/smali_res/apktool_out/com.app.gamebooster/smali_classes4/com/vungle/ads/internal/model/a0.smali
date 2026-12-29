.class public final Lcom/vungle/ads/internal/model/a0;
.super LuC0;
.source "SourceFile"


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/a0;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/model/a0;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/a0;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/a0;->a:Lcom/vungle/ads/internal/model/a0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    sget-object v0, Lv12;->a:Lv12;

    invoke-static {v0}, Lbz0;->a(LyF0;)LUh;

    move-result-object v0

    invoke-static {v0}, Lbz0;->c(LyF0;)LBj0;

    move-result-object v0

    invoke-direct {p0, v0}, LuC0;-><init>(LBj0;)V

    return-void
.end method


# virtual methods
.method public final transformDeserialize(LOB0;)LOB0;
    .locals 4

    const-string v0, "element"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LQB0;->a:Low0;

    instance-of v0, p1, LfC0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LfC0;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_3

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iget-object v0, v0, LfC0;->a:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-string v3, "moat"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p1, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    new-instance v0, LfC0;

    invoke-direct {v0, p1}, LfC0;-><init>(Ljava/util/Map;)V

    return-object v0

    :cond_3
    const-string v0, "JsonObject"

    invoke-static {p1, v0}, LQB0;->c(LOB0;Ljava/lang/String;)V

    throw v1
.end method
