.class public final LmD0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LaZ0;


# static fields
.field public static final synthetic f:[LqF0;


# instance fields
.field public final b:LTs;

.field public final c:LaL0;

.field public final d:LgL0;

.field public final e:LvR0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LmD0;

    const-string v2, "kotlinScopes"

    const-string v3, "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LmD0;->f:[LqF0;

    return-void
.end method

.method public constructor <init>(LTs;LxF1;LaL0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LmD0;->b:LTs;

    iput-object p3, p0, LmD0;->c:LaL0;

    new-instance v0, LgL0;

    invoke-direct {v0, p1, p2, p3}, LgL0;-><init>(LTs;LxF1;LaL0;)V

    iput-object v0, p0, LmD0;->d:LgL0;

    iget-object p1, p1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object p1, p1, LsA0;->a:LV02;

    new-instance p2, Li2;

    const/16 p3, 0x14

    invoke-direct {p2, p0, p3}, Li2;-><init>(Ljava/lang/Object;I)V

    check-cast p1, LyR0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p3, LvR0;

    invoke-direct {p3, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p3, p0, LmD0;->e:LvR0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 5

    invoke-virtual {p0}, LmD0;->h()[LaZ0;

    move-result-object v0

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v0, v3

    invoke-interface {v4}, LaZ0;->a()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, LmD0;->d:LgL0;

    invoke-virtual {v0}, LlL0;->a()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    return-object v1
.end method

.method public final b(Lo41;LT81;)Ljava/util/Collection;
    .locals 5

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LmD0;->i(Lo41;LfU0;)V

    invoke-virtual {p0}, LmD0;->h()[LaZ0;

    move-result-object v0

    iget-object v1, p0, LmD0;->d:LgL0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    array-length v1, v0

    sget-object v2, Ls00;->a:Ls00;

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v4, v0, v3

    invoke-interface {v4, p1, p2}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object v4

    invoke-static {v2, v4}, LyB2;->n(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v2

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    if-nez v2, :cond_1

    sget-object p1, Ly00;->a:Ly00;

    return-object p1

    :cond_1
    return-object v2
.end method

.method public final c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 5

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LmD0;->i(Lo41;LfU0;)V

    invoke-virtual {p0}, LmD0;->h()[LaZ0;

    move-result-object v0

    iget-object v1, p0, LmD0;->d:LgL0;

    invoke-virtual {v1, p1, p2}, LlL0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v1

    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v0, v3

    invoke-interface {v4, p1, p2}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v4

    invoke-static {v1, v4}, LyB2;->n(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v1

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    if-nez v1, :cond_1

    sget-object p1, Ly00;->a:Ly00;

    return-object p1

    :cond_1
    return-object v1
.end method

.method public final d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 5

    const-string v0, "kindFilter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LmD0;->h()[LaZ0;

    move-result-object v0

    iget-object v1, p0, LmD0;->d:LgL0;

    invoke-virtual {v1, p1, p2}, LgL0;->d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object v1

    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v0, v3

    invoke-interface {v4, p1, p2}, LGH1;->d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object v4

    invoke-static {v1, v4}, LyB2;->n(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v1

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    if-nez v1, :cond_1

    sget-object p1, Ly00;->a:Ly00;

    return-object p1

    :cond_1
    return-object v1
.end method

.method public final e(Lo41;LfU0;)Lzx;
    .locals 6

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "location"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LmD0;->i(Lo41;LfU0;)V

    iget-object v0, p0, LmD0;->d:LgL0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, LgL0;->v(Lo41;LnF1;)Ldx;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, LmD0;->h()[LaZ0;

    move-result-object v0

    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_3

    aget-object v4, v0, v3

    invoke-interface {v4, p1, p2}, LGH1;->e(Lo41;LfU0;)Lzx;

    move-result-object v4

    if-eqz v4, :cond_2

    instance-of v5, v4, LAx;

    if-eqz v5, :cond_1

    move-object v5, v4

    check-cast v5, LQY0;

    invoke-interface {v5}, LQY0;->Z()Z

    move-result v5

    if-eqz v5, :cond_1

    if-nez v1, :cond_2

    move-object v1, v4

    goto :goto_1

    :cond_1
    return-object v4

    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    return-object v1
.end method

.method public final f()Ljava/util/Set;
    .locals 2

    invoke-virtual {p0}, LmD0;->h()[LaZ0;

    move-result-object v0

    invoke-static {v0}, Lli;->Z([Ljava/lang/Object;)Ljava/lang/Iterable;

    move-result-object v0

    invoke-static {v0}, Lbz0;->F(Ljava/lang/Iterable;)Ljava/util/HashSet;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, LmD0;->d:LgL0;

    invoke-virtual {v1}, LlL0;->f()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final g()Ljava/util/Set;
    .locals 5

    invoke-virtual {p0}, LmD0;->h()[LaZ0;

    move-result-object v0

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v0, v3

    invoke-interface {v4}, LaZ0;->g()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, LmD0;->d:LgL0;

    invoke-virtual {v0}, LlL0;->g()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    return-object v1
.end method

.method public final h()[LaZ0;
    .locals 2

    sget-object v0, LmD0;->f:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, LmD0;->e:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LaZ0;

    return-object v0
.end method

.method public final i(Lo41;LfU0;)V
    .locals 2

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "location"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LmD0;->b:LTs;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->n:LyV0;

    iget-object v1, p0, LmD0;->c:LaL0;

    invoke-static {v0, p2, v1, p1}, Lfk0;->h0(LyV0;LfU0;LUj1;Lo41;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "scope for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LmD0;->c:LaL0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
