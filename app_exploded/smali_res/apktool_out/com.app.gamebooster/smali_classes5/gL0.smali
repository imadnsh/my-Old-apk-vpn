.class public final LgL0;
.super LoL0;
.source "SourceFile"


# instance fields
.field public final n:LxF1;

.field public final o:LaL0;

.field public final p:LuR0;

.field public final q:LwR0;


# direct methods
.method public constructor <init>(LTs;LxF1;LaL0;)V
    .locals 2

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LlL0;-><init>(LTs;LYK0;)V

    iput-object p2, p0, LgL0;->n:LxF1;

    iput-object p3, p0, LgL0;->o:LaL0;

    iget-object p2, p1, LTs;->b:Ljava/lang/Object;

    check-cast p2, LsA0;

    iget-object p2, p2, LsA0;->a:LV02;

    new-instance p3, Ln2;

    const/16 v0, 0xe

    invoke-direct {p3, v0, p1, p0}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    move-object v0, p2

    check-cast v0, LyR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LuR0;

    invoke-direct {v1, v0, p3}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v1, p0, LgL0;->p:LuR0;

    new-instance p3, Ld2;

    const/16 v0, 0xa

    invoke-direct {p3, v0, p0, p1}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    check-cast p2, LyR0;

    invoke-virtual {p2, p3}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, LgL0;->q:LwR0;

    return-void
.end method


# virtual methods
.method public final b(Lo41;LT81;)Ljava/util/Collection;
    .locals 0

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 4

    const-string v0, "kindFilter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget v0, LyR;->l:I

    sget v1, LyR;->e:I

    or-int/2addr v0, v1

    invoke-virtual {p1, v0}, LyR;->a(I)Z

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_0
    iget-object p1, p0, LlL0;->d:LqR0;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LlM;

    instance-of v3, v2, Ldx;

    if-eqz v3, :cond_1

    check-cast v2, Ldx;

    invoke-interface {v2}, LlM;->getName()Lo41;

    move-result-object v2

    const-string v3, "getName(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    return-object v0
.end method

.method public final e(Lo41;LfU0;)Lzx;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "location"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2}, LgL0;->v(Lo41;LnF1;)Ldx;

    move-result-object p1

    return-object p1
.end method

.method public final h(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;
    .locals 1

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget p2, LyR;->e:I

    invoke-virtual {p1, p2}, LyR;->a(I)Z

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, Ly00;->a:Ly00;

    return-object p1

    :cond_0
    iget-object p1, p0, LgL0;->p:LuR0;

    invoke-virtual {p1}, LuR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Set;

    if-eqz p1, :cond_2

    check-cast p1, Ljava/lang/Iterable;

    new-instance p2, Ljava/util/HashSet;

    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object p2

    :cond_2
    iget-object p1, p0, LgL0;->n:LxF1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    return-object p1
.end method

.method public final i(LyR;LC10;)Ljava/util/Set;
    .locals 0

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ly00;->a:Ly00;

    return-object p1
.end method

.method public final k()LsM;
    .locals 1

    sget-object v0, LrM;->a:LrM;

    return-object v0
.end method

.method public final m(Ljava/util/LinkedHashSet;Lo41;)V
    .locals 0

    const-string p1, "name"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final o(LyR;)Ljava/util/Set;
    .locals 1

    const-string v0, "kindFilter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ly00;->a:Ly00;

    return-object p1
.end method

.method public final q()LlM;
    .locals 1

    iget-object v0, p0, LgL0;->o:LaL0;

    return-object v0
.end method

.method public final v(Lo41;LnF1;)Ldx;
    .locals 2

    sget-object v0, LfY1;->a:Lo41;

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_1

    iget-boolean v0, p1, Lo41;->b:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LgL0;->p:LuR0;

    invoke-virtual {v0}, LuR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    if-nez p2, :cond_0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LcL0;

    invoke-direct {v0, p1, p2}, LcL0;-><init>(Lo41;LnF1;)V

    iget-object p1, p0, LgL0;->q:LwR0;

    invoke-virtual {p1, v0}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ldx;

    return-object p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method
