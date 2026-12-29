.class public final LxC0;
.super LvC0;
.source "SourceFile"


# instance fields
.field public final j:LfC0;

.field public final k:Ljava/util/List;

.field public final l:I

.field public m:I


# direct methods
.method public constructor <init>(LtB0;LfC0;)V
    .locals 2

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/16 v1, 0xc

    invoke-direct {p0, p1, p2, v0, v1}, LvC0;-><init>(LtB0;LfC0;Ljava/lang/String;I)V

    iput-object p2, p0, LxC0;->j:LfC0;

    iget-object p1, p2, LfC0;->a:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LxC0;->k:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    mul-int/lit8 p1, p1, 0x2

    iput p1, p0, LxC0;->l:I

    const/4 p1, -0x1

    iput p1, p0, LxC0;->m:I

    return-void
.end method


# virtual methods
.method public final R(LAQ1;I)Ljava/lang/String;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    div-int/lit8 p2, p2, 0x2

    iget-object p1, p0, LxC0;->k:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1
.end method

.method public final T()LOB0;
    .locals 1

    iget-object v0, p0, LxC0;->j:LfC0;

    return-object v0
.end method

.method public final Y()LfC0;
    .locals 1

    iget-object v0, p0, LxC0;->j:LfC0;

    return-object v0
.end method

.method public final b(LAQ1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final n(Ljava/lang/String;)LOB0;
    .locals 1

    const-string v0, "tag"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LxC0;->m:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_0

    invoke-static {p1}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, LxC0;->j:LfC0;

    invoke-static {p1, v0}, LfW0;->h0(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOB0;

    return-object p1
.end method

.method public final x(LAQ1;)I
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget p1, p0, LxC0;->m:I

    iget v0, p0, LxC0;->l:I

    add-int/lit8 v0, v0, -0x1

    if-ge p1, v0, :cond_0

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LxC0;->m:I

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method
