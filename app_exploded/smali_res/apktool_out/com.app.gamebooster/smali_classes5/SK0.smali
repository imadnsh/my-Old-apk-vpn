.class public final LSK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUd;


# instance fields
.field public final a:LTs;

.field public final b:LbA0;

.field public final c:Z

.field public final d:LwR0;


# direct methods
.method public constructor <init>(LTs;LbA0;Z)V
    .locals 1

    const-string v0, "c"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationOwner"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSK0;->a:LTs;

    iput-object p2, p0, LSK0;->b:LbA0;

    iput-boolean p3, p0, LSK0;->c:Z

    iget-object p1, p1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object p1, p1, LsA0;->a:LV02;

    new-instance p2, LH;

    const/16 p3, 0x11

    invoke-direct {p2, p0, p3}, LH;-><init>(Ljava/lang/Object;I)V

    check-cast p1, LyR0;

    invoke-virtual {p1, p2}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, LSK0;->d:LwR0;

    return-void
.end method


# virtual methods
.method public final M(LRc0;)Z
    .locals 0

    invoke-static {p0, p1}, LeM;->T(LUd;LRc0;)Z

    move-result p1

    return p1
.end method

.method public final Q(LRc0;)LId;
    .locals 3

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LSK0;->b:LbA0;

    invoke-interface {v0, p1}, LbA0;->a(LRc0;)LdF1;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v2, p0, LSK0;->d:LwR0;

    invoke-virtual {v2, v1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LId;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    return-object v1

    :cond_1
    :goto_0
    sget-object v1, LaA0;->a:Lo41;

    iget-object v1, p0, LSK0;->a:LTs;

    invoke-static {p1, v0, v1}, LaA0;->a(LRc0;LbA0;LTs;)LCq1;

    move-result-object p1

    return-object p1
.end method

.method public final isEmpty()Z
    .locals 1

    iget-object v0, p0, LSK0;->b:LbA0;

    invoke-interface {v0}, LbA0;->getAnnotations()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 4

    iget-object v0, p0, LSK0;->b:LbA0;

    invoke-interface {v0}, LbA0;->getAnnotations()Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v1

    iget-object v2, p0, LSK0;->d:LwR0;

    invoke-static {v1, v2}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object v1

    sget-object v2, LaA0;->a:Lo41;

    sget-object v2, LFZ1;->m:LRc0;

    iget-object v3, p0, LSK0;->a:LTs;

    invoke-static {v2, v0, v3}, LaA0;->a(LRc0;LbA0;LTs;)LCq1;

    move-result-object v0

    new-instance v2, Loi;

    const/4 v3, 0x5

    invoke-direct {v2, v0, v3}, Loi;-><init>(Ljava/lang/Object;I)V

    const/4 v0, 0x2

    new-array v0, v0, [LpQ1;

    const/4 v3, 0x0

    aput-object v1, v0, v3

    const/4 v1, 0x1

    aput-object v2, v0, v1

    invoke-static {v0}, Lli;->b0([Ljava/lang/Object;)LpQ1;

    move-result-object v0

    invoke-static {v0}, LuQ1;->k0(LpQ1;)LU80;

    move-result-object v0

    new-instance v1, LNL1;

    const/16 v2, 0x12

    invoke-direct {v1, v2}, LNL1;-><init>(I)V

    new-instance v2, LU70;

    invoke-direct {v2, v0, v3, v1}, LU70;-><init>(LpQ1;ZLkotlin/jvm/functions/Function1;)V

    new-instance v0, LMX;

    invoke-direct {v0, v2}, LMX;-><init>(LU70;)V

    return-object v0
.end method
