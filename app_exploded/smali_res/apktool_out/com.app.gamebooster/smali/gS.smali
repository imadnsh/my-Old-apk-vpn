.class public final LgS;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic j:[LqF0;


# instance fields
.field public final a:Ljava/util/LinkedHashMap;

.field public final b:Ljava/util/LinkedHashMap;

.field public final c:Ljava/util/LinkedHashMap;

.field public final d:LsR0;

.field public final e:LsR0;

.field public final f:LwR0;

.field public final g:LvR0;

.field public final h:LvR0;

.field public final synthetic i:LhS;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LFt1;

    const-class v1, LgS;

    const-string v2, "functionNames"

    const-string v3, "getFunctionNames()Ljava/util/Set;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "variableNames"

    const-string v5, "getVariableNames()Ljava/util/Set;"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v1, v2, v0

    sput-object v2, LgS;->j:[LqF0;

    return-void
.end method

.method public constructor <init>(LhS;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "functionList"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "propertyList"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeAliasList"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LgS;->i:LhS;

    check-cast p2, Ljava/util/Collection;

    check-cast p2, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LD1;

    iget-object v3, p1, LhS;->b:LBL0;

    iget-object v3, v3, LBL0;->b:Ljava/lang/Object;

    check-cast v3, Lq41;

    check-cast v2, Lku1;

    iget v2, v2, Lku1;->f:I

    invoke-static {v3, v2}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v3, Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {v0}, LgS;->c(Ljava/util/LinkedHashMap;)Ljava/util/LinkedHashMap;

    move-result-object p1

    iput-object p1, p0, LgS;->a:Ljava/util/LinkedHashMap;

    check-cast p3, Ljava/util/Collection;

    check-cast p3, Ljava/lang/Iterable;

    iget-object p1, p0, LgS;->i:LhS;

    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LD1;

    iget-object v2, p1, LhS;->b:LBL0;

    iget-object v2, v2, LBL0;->b:Ljava/lang/Object;

    check-cast v2, Lq41;

    check-cast v1, Lsu1;

    iget v1, v1, Lsu1;->f:I

    invoke-static {v2, v1}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_2

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    check-cast v2, Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-static {p2}, LgS;->c(Ljava/util/LinkedHashMap;)Ljava/util/LinkedHashMap;

    move-result-object p1

    iput-object p1, p0, LgS;->b:Ljava/util/LinkedHashMap;

    iget-object p1, p0, LgS;->i:LhS;

    iget-object p1, p1, LhS;->b:LBL0;

    iget-object p1, p1, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iget-object p1, p1, LMR;->c:Ljava/lang/Object;

    check-cast p1, LTA1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p4, Ljava/util/Collection;

    check-cast p4, Ljava/lang/Iterable;

    iget-object p1, p0, LgS;->i:LhS;

    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_2
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_5

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    move-object v0, p4

    check-cast v0, LD1;

    iget-object v1, p1, LhS;->b:LBL0;

    iget-object v1, v1, LBL0;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    check-cast v0, LEu1;

    iget v0, v0, LEu1;->e:I

    invoke-static {v1, v0}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_4

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    check-cast v1, Ljava/util/List;

    invoke-interface {v1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    invoke-static {p2}, LgS;->c(Ljava/util/LinkedHashMap;)Ljava/util/LinkedHashMap;

    move-result-object p1

    iput-object p1, p0, LgS;->c:Ljava/util/LinkedHashMap;

    iget-object p1, p0, LgS;->i:LhS;

    iget-object p1, p1, LhS;->b:LBL0;

    iget-object p1, p1, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iget-object p1, p1, LMR;->a:Ljava/lang/Object;

    check-cast p1, LyR0;

    new-instance p2, LeS;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, LeS;-><init>(LgS;I)V

    invoke-virtual {p1, p2}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object p1

    iput-object p1, p0, LgS;->d:LsR0;

    iget-object p1, p0, LgS;->i:LhS;

    iget-object p1, p1, LhS;->b:LBL0;

    iget-object p1, p1, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iget-object p1, p1, LMR;->a:Ljava/lang/Object;

    check-cast p1, LyR0;

    new-instance p2, LeS;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, LeS;-><init>(LgS;I)V

    invoke-virtual {p1, p2}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object p1

    iput-object p1, p0, LgS;->e:LsR0;

    iget-object p1, p0, LgS;->i:LhS;

    iget-object p1, p1, LhS;->b:LBL0;

    iget-object p1, p1, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iget-object p1, p1, LMR;->a:Ljava/lang/Object;

    check-cast p1, LyR0;

    new-instance p2, LeS;

    const/4 p3, 0x2

    invoke-direct {p2, p0, p3}, LeS;-><init>(LgS;I)V

    invoke-virtual {p1, p2}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, LgS;->f:LwR0;

    iget-object p1, p0, LgS;->i:LhS;

    iget-object p2, p1, LhS;->b:LBL0;

    iget-object p2, p2, LBL0;->a:Ljava/lang/Object;

    check-cast p2, LMR;

    iget-object p2, p2, LMR;->a:Ljava/lang/Object;

    check-cast p2, LyR0;

    new-instance p3, LfS;

    const/4 p4, 0x0

    invoke-direct {p3, p0, p1, p4}, LfS;-><init>(LgS;LhS;I)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LvR0;

    invoke-direct {p1, p2, p3}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p1, p0, LgS;->g:LvR0;

    iget-object p1, p0, LgS;->i:LhS;

    iget-object p2, p1, LhS;->b:LBL0;

    iget-object p2, p2, LBL0;->a:Ljava/lang/Object;

    check-cast p2, LMR;

    iget-object p2, p2, LMR;->a:Ljava/lang/Object;

    check-cast p2, LyR0;

    new-instance p3, LfS;

    const/4 p4, 0x1

    invoke-direct {p3, p0, p1, p4}, LfS;-><init>(LgS;LhS;I)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LvR0;

    invoke-direct {p1, p2, p3}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p1, p0, LgS;->h:LvR0;

    return-void
.end method

.method public static c(Ljava/util/LinkedHashMap;)Ljava/util/LinkedHashMap;
    .locals 9

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-interface {p0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-static {v1}, LgW0;->e0(I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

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

    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v1, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD1;

    invoke-virtual {v5}, LD1;->a()I

    move-result v6

    invoke-static {v6}, Laj;->j(I)I

    move-result v7

    add-int/2addr v7, v6

    const/16 v8, 0x1000

    if-le v7, v8, :cond_0

    move v7, v8

    :cond_0
    invoke-static {v3, v7}, Laj;->u(Ljava/io/OutputStream;I)Laj;

    move-result-object v7

    invoke-virtual {v7, v6}, Laj;->J(I)V

    invoke-virtual {v5, v7}, LD1;->d(Laj;)V

    invoke-virtual {v7}, Laj;->m()V

    sget-object v5, LTi2;->a:LTi2;

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v1

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    return-object v0
.end method


# virtual methods
.method public final a(Lo41;LfU0;)Ljava/util/Collection;
    .locals 1

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LgS;->j:[LqF0;

    const/4 v0, 0x0

    aget-object p2, p2, v0

    iget-object v0, p0, LgS;->g:LvR0;

    invoke-static {v0, p2}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Set;

    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_0
    iget-object p2, p0, LgS;->d:LsR0;

    invoke-virtual {p2, p1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public final b(Lo41;LfU0;)Ljava/util/Collection;
    .locals 1

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LgS;->j:[LqF0;

    const/4 v0, 0x1

    aget-object p2, p2, v0

    iget-object v0, p0, LgS;->h:LvR0;

    invoke-static {v0, p2}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Set;

    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_0
    iget-object p2, p0, LgS;->e:LsR0;

    invoke-virtual {p2, p1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method
