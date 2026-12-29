.class public final Lbx;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LsM;


# instance fields
.field public final a:LnF1;

.field public final b:Lkotlin/jvm/functions/Function1;

.field public final c:LH;

.field public final d:Ljava/util/LinkedHashMap;

.field public final e:Ljava/util/LinkedHashMap;

.field public final f:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(LnF1;Lkotlin/jvm/functions/Function1;)V
    .locals 3

    const-string v0, "jClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbx;->a:LnF1;

    iput-object p2, p0, Lbx;->b:Lkotlin/jvm/functions/Function1;

    new-instance p2, LH;

    const/16 v0, 0x8

    invoke-direct {p2, p0, v0}, LH;-><init>(Ljava/lang/Object;I)V

    iput-object p2, p0, Lbx;->c:LH;

    invoke-virtual {p1}, LnF1;->d()Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object p1

    invoke-static {p1, p2}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object p1

    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v0, LMX;

    invoke-direct {v0, p1}, LMX;-><init>(LU70;)V

    :goto_0
    invoke-virtual {v0}, LMX;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {v0}, LMX;->next()Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, LwF1;

    invoke-virtual {v1}, LvF1;->c()Lo41;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v2, Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iput-object p2, p0, Lbx;->d:Ljava/util/LinkedHashMap;

    iget-object p1, p0, Lbx;->a:LnF1;

    invoke-virtual {p1}, LnF1;->b()Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object p1

    iget-object p2, p0, Lbx;->b:Lkotlin/jvm/functions/Function1;

    invoke-static {p1, p2}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object p1

    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v0, LMX;

    invoke-direct {v0, p1}, LMX;-><init>(LU70;)V

    :goto_1
    invoke-virtual {v0}, LMX;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {v0}, LMX;->next()Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, LtF1;

    invoke-virtual {v1}, LvF1;->c()Lo41;

    move-result-object v1

    invoke-interface {p2, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    iput-object p2, p0, Lbx;->e:Ljava/util/LinkedHashMap;

    iget-object p1, p0, Lbx;->a:LnF1;

    invoke-virtual {p1}, LnF1;->f()Ljava/util/ArrayList;

    move-result-object p1

    iget-object p2, p0, Lbx;->b:Lkotlin/jvm/functions/Function1;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_3
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    const/16 p1, 0xa

    invoke-static {v0, p1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p1

    invoke-static {p1}, LgW0;->e0(I)I

    move-result p1

    const/16 p2, 0x10

    if-ge p1, p2, :cond_5

    move p1, p2

    :cond_5
    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2, p1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LzF1;

    invoke-virtual {v1}, LvF1;->c()Lo41;

    move-result-object v1

    invoke-interface {p2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_6
    iput-object p2, p0, Lbx;->f:Ljava/util/LinkedHashMap;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 3

    iget-object v0, p0, Lbx;->a:LnF1;

    invoke-virtual {v0}, LnF1;->d()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    iget-object v1, p0, Lbx;->c:LH;

    invoke-static {v0, v1}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v2, LMX;

    invoke-direct {v2, v0}, LMX;-><init>(LU70;)V

    :goto_0
    invoke-virtual {v2}, LMX;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v2}, LMX;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LwF1;

    invoke-virtual {v0}, LvF1;->c()Lo41;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public final b(Lo41;)LtF1;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lbx;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtF1;

    return-object p1
.end method

.method public final c()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, Lbx;->f:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final d()Ljava/util/Set;
    .locals 3

    iget-object v0, p0, Lbx;->a:LnF1;

    invoke-virtual {v0}, LnF1;->b()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    iget-object v1, p0, Lbx;->b:Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v1}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v2, LMX;

    invoke-direct {v2, v0}, LMX;-><init>(LU70;)V

    :goto_0
    invoke-virtual {v2}, LMX;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v2}, LMX;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LtF1;

    invoke-virtual {v0}, LvF1;->c()Lo41;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public final e(Lo41;)LzF1;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lbx;->f:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LzF1;

    return-object p1
.end method

.method public final f(Lo41;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lbx;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_0

    check-cast p1, Ljava/util/Collection;

    return-object p1

    :cond_0
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method
