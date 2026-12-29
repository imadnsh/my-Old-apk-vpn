.class public final LTE0;
.super LrE0;
.source "SourceFile"


# static fields
.field public static final synthetic d:I


# instance fields
.field public final b:Ljava/lang/Class;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 2

    const-string v0, "jClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTE0;->b:Ljava/lang/Class;

    sget-object p1, LOM0;->b:LOM0;

    new-instance v0, LPE0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LPE0;-><init>(LTE0;I)V

    invoke-static {p1, v0}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LTE0;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Class;
    .locals 1

    iget-object v0, p0, LTE0;->b:Ljava/lang/Class;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LTE0;

    if-eqz v0, :cond_0

    check-cast p1, LTE0;

    iget-object p1, p1, LTE0;->b:Ljava/lang/Class;

    iget-object v0, p0, LTE0;->b:Ljava/lang/Class;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LTE0;->b:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final o()Ljava/util/Collection;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final p(Lo41;)Ljava/util/Collection;
    .locals 3

    iget-object v0, p0, LTE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSE0;

    iget-object v0, v0, LSE0;->d:LHF1;

    sget-object v1, LSE0;->g:[LqF0;

    const/4 v2, 0x1

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LaZ0;

    sget-object v1, LT81;->b:LT81;

    invoke-interface {v0, p1, v1}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final q(I)Lzt1;
    .locals 8

    iget-object v0, p0, LTE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSE0;

    iget-object v0, v0, LSE0;->f:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUe2;

    if-eqz v0, :cond_0

    iget-object v1, v0, LUe2;->a:Ljava/lang/Object;

    move-object v4, v1

    check-cast v4, LkD0;

    iget-object v1, v0, LUe2;->b:Ljava/lang/Object;

    check-cast v1, Lou1;

    iget-object v0, v0, LUe2;->c:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lo01;

    sget-object v0, LED0;->n:LRf0;

    const-string v2, "packageLocalVariable"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v0, p1}, LC90;->M(LOf0;LRf0;I)Ljava/lang/Object;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Lsu1;

    if-eqz v3, :cond_0

    new-instance v5, LQU1;

    iget-object p1, v1, Lou1;->g:LIu1;

    const-string v0, "getTypeTable(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v5, p1}, LQU1;-><init>(LIu1;)V

    sget-object v7, LI;->f:LI;

    iget-object v2, p0, LTE0;->b:Ljava/lang/Class;

    invoke-static/range {v2 .. v7}, Lil2;->f(Ljava/lang/Class;LOf0;Lq41;LQU1;LRn;Lkotlin/jvm/functions/Function2;)Lkt;

    move-result-object p1

    check-cast p1, Lzt1;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final s()Ljava/lang/Class;
    .locals 1

    iget-object v0, p0, LTE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSE0;

    iget-object v0, v0, LSE0;->e:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Class;

    if-nez v0, :cond_0

    iget-object v0, p0, LTE0;->b:Ljava/lang/Class;

    :cond_0
    return-object v0
.end method

.method public final t(Lo41;)Ljava/util/Collection;
    .locals 3

    iget-object v0, p0, LTE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSE0;

    iget-object v0, v0, LSE0;->d:LHF1;

    sget-object v1, LSE0;->g:[LqF0;

    const/4 v2, 0x1

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LaZ0;

    sget-object v1, LT81;->b:LT81;

    invoke-interface {v0, p1, v1}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "file class "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LTE0;->b:Ljava/lang/Class;

    invoke-static {v1}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v1

    invoke-virtual {v1}, Lkx;->a()LRc0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
