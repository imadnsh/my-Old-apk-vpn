.class public final Lb31;
.super LG1;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field public final transient d:Ljava/util/Map;

.field public transient e:I

.field public transient f:La31;


# direct methods
.method public constructor <init>(Ljava/util/Map;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    invoke-static {v0}, LCg2;->t(Z)V

    iput-object p1, p0, Lb31;->d:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 2

    iget-object v0, p0, LG1;->c:Ljava/util/Map;

    if-nez v0, :cond_2

    iget-object v0, p0, Lb31;->d:Ljava/util/Map;

    instance-of v1, v0, Ljava/util/NavigableMap;

    if-eqz v1, :cond_0

    new-instance v1, Lt1;

    check-cast v0, Ljava/util/NavigableMap;

    invoke-direct {v1, p0, v0}, Lt1;-><init>(Lb31;Ljava/util/NavigableMap;)V

    goto :goto_0

    :cond_0
    instance-of v1, v0, Ljava/util/SortedMap;

    if-eqz v1, :cond_1

    new-instance v1, Lw1;

    check-cast v0, Ljava/util/SortedMap;

    invoke-direct {v1, p0, v0}, Lw1;-><init>(Lb31;Ljava/util/SortedMap;)V

    goto :goto_0

    :cond_1
    new-instance v1, Lr1;

    invoke-direct {v1, p0, v0}, Lr1;-><init>(Lb31;Ljava/util/Map;)V

    :goto_0
    iput-object v1, p0, LG1;->c:Ljava/util/Map;

    return-object v1

    :cond_2
    return-object v0
.end method

.method public final b()V
    .locals 3

    iget-object v0, p0, Lb31;->d:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->clear()V

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    const/4 v0, 0x0

    iput v0, p0, Lb31;->e:I

    return-void
.end method

.method public final c()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, Lb31;->f:La31;

    invoke-virtual {v0}, La31;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method
