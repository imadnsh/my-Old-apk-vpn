.class public abstract LNf0;
.super LIf0;
.source "SourceFile"

# interfaces
.implements La01;


# instance fields
.field public b:LK60;

.field public c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, LIf0;-><init>()V

    sget-object v0, LK60;->c:LK60;

    iput-object v0, p0, LNf0;->b:LK60;

    return-void
.end method


# virtual methods
.method public final d(LOf0;)V
    .locals 4

    iget-boolean v0, p0, LNf0;->c:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LNf0;->b:LK60;

    invoke-virtual {v0}, LK60;->b()LK60;

    move-result-object v0

    iput-object v0, p0, LNf0;->b:LK60;

    const/4 v0, 0x1

    iput-boolean v0, p0, LNf0;->c:Z

    :cond_0
    iget-object v0, p0, LNf0;->b:LK60;

    iget-object p1, p1, LOf0;->a:LK60;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p1, LK60;->a:LoW1;

    iget-object v3, v2, LoW1;->b:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_1

    iget-object v2, v2, LoW1;->b:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-virtual {v0, v2}, LK60;->g(Ljava/util/Map$Entry;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, LoW1;->c()Ljava/lang/Iterable;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-virtual {v0, v1}, LK60;->g(Ljava/util/Map$Entry;)V

    goto :goto_1

    :cond_2
    return-void
.end method
