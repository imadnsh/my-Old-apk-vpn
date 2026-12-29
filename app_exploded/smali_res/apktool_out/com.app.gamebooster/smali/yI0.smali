.class public final LyI0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LyI0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LyI0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LyI0;->a:LyI0;

    return-void
.end method

.method public static b(LKU1;)LKU1;
    .locals 11

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    instance-of v1, v0, LDu;

    const/16 v2, 0xa

    const/4 v3, 0x0

    if-eqz v1, :cond_4

    check-cast v0, LDu;

    iget-object v1, v0, LDu;->a:LIg2;

    invoke-virtual {v1}, LIg2;->a()LRl2;

    move-result-object v4

    sget-object v5, LRl2;->d:LRl2;

    if-ne v4, v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_1

    invoke-virtual {v1}, LIg2;->b()LtI0;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LtI0;->v0()Llk2;

    move-result-object v1

    move-object v7, v1

    goto :goto_1

    :cond_1
    move-object v7, v3

    :goto_1
    iget-object v1, v0, LDu;->b:LC81;

    if-nez v1, :cond_3

    iget-object v1, v0, LDu;->a:LIg2;

    invoke-virtual {v0}, LDu;->b()Ljava/util/Collection;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v4, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v5, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LtI0;

    invoke-virtual {v4}, LtI0;->v0()Llk2;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    new-instance v2, LC81;

    const-string v4, "projection"

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, LRR;

    const/4 v6, 0x1

    invoke-direct {v4, v6, v5}, LRR;-><init>(ILjava/util/ArrayList;)V

    const/16 v5, 0x8

    invoke-direct {v2, v1, v4, v3, v5}, LC81;-><init>(LIg2;LRR;LEg2;I)V

    iput-object v2, v0, LDu;->b:LC81;

    :cond_3
    new-instance v4, LB81;

    sget-object v5, Lzu;->a:Lzu;

    iget-object v6, v0, LDu;->b:LC81;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0}, LtI0;->o0()Ldg2;

    move-result-object v8

    invoke-virtual {p0}, LtI0;->t0()Z

    move-result v9

    const/16 v10, 0x20

    invoke-direct/range {v4 .. v10}, LB81;-><init>(Lzu;LC81;Llk2;Ldg2;ZI)V

    return-object v4

    :cond_4
    instance-of v1, v0, LHy0;

    if-eqz v1, :cond_9

    invoke-virtual {p0}, LtI0;->t0()Z

    move-result v1

    if-eqz v1, :cond_9

    check-cast v0, LHy0;

    iget-object p0, v0, LHy0;->b:Ljava/util/LinkedHashSet;

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {p0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v2, 0x0

    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LtI0;

    invoke-static {v2}, LUv2;->U(LtI0;)Llk2;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x1

    goto :goto_3

    :cond_5
    if-nez v2, :cond_6

    goto :goto_4

    :cond_6
    iget-object p0, v0, LHy0;->a:LtI0;

    if-eqz p0, :cond_7

    invoke-static {p0}, LUv2;->U(LtI0;)Llk2;

    move-result-object v3

    :cond_7
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    new-instance p0, Ljava/util/LinkedHashSet;

    invoke-direct {p0, v1}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    new-instance v1, LHy0;

    invoke-direct {v1, p0}, LHy0;-><init>(Ljava/util/AbstractCollection;)V

    iput-object v3, v1, LHy0;->a:LtI0;

    move-object v3, v1

    :goto_4
    if-nez v3, :cond_8

    goto :goto_5

    :cond_8
    move-object v0, v3

    :goto_5
    invoke-virtual {v0}, LHy0;->f()LKU1;

    move-result-object p0

    :cond_9
    return-object p0
.end method


# virtual methods
.method public final a(LxI0;)Llk2;
    .locals 9

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LtI0;

    if-eqz v0, :cond_5

    check-cast p1, LtI0;

    invoke-virtual {p1}, LtI0;->v0()Llk2;

    move-result-object p1

    instance-of v0, p1, LKU1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LKU1;

    invoke-static {v0}, LyI0;->b(LKU1;)LKU1;

    move-result-object v0

    goto :goto_1

    :cond_0
    instance-of v0, p1, LW80;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, LW80;

    iget-object v1, v0, LW80;->c:LKU1;

    iget-object v0, v0, LW80;->b:LKU1;

    invoke-static {v0}, LyI0;->b(LKU1;)LKU1;

    move-result-object v2

    invoke-static {v1}, LyI0;->b(LKU1;)LKU1;

    move-result-object v3

    if-ne v2, v0, :cond_2

    if-eq v3, v1, :cond_1

    goto :goto_0

    :cond_1
    move-object v0, p1

    goto :goto_1

    :cond_2
    :goto_0
    invoke-static {v2, v3}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v0

    :goto_1
    new-instance v1, LV;

    const/4 v7, 0x0

    const/16 v8, 0x8

    const/4 v2, 0x1

    const-class v4, LyI0;

    const-string v5, "prepareType"

    const-string v6, "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;"

    move-object v3, p0

    invoke-direct/range {v1 .. v8}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-static {p1}, Lgw2;->x(LtI0;)LtI0;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-virtual {v1, p1}, LV;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtI0;

    goto :goto_2

    :cond_3
    const/4 p1, 0x0

    :goto_2
    invoke-static {v0, p1}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object p1

    return-object p1

    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Failed requirement."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
