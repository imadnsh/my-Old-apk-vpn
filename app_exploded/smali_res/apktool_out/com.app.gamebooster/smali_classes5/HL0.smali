.class public final LHL0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LpX0;


# instance fields
.field public final a:LDL0;

.field public final b:LZ12;

.field public final c:LEL0;

.field public final d:Lp31;


# direct methods
.method public constructor <init>(LDL0;LZ12;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHL0;->a:LDL0;

    iput-object p2, p0, LHL0;->b:LZ12;

    iget-object p1, p1, LDL0;->b:Lab;

    invoke-virtual {p1}, Lab;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LEL0;

    iput-object p1, p0, LHL0;->c:LEL0;

    invoke-static {}, Lxx0;->a()Lp31;

    new-instance p1, Lp31;

    invoke-direct {p1}, Lp31;-><init>()V

    iput-object p1, p0, LHL0;->d:Lp31;

    return-void
.end method


# virtual methods
.method public final G(F)I
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1}, LcR;->G(F)I

    move-result p1

    return p1
.end method

.method public final I(J)F
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1, p2}, LcR;->I(J)F

    move-result p1

    return p1
.end method

.method public final R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1, p2, p3, p4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final X(I)F
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1}, LcR;->X(I)F

    move-result p1

    return p1
.end method

.method public final Y(F)F
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1}, LcR;->Y(F)F

    move-result p1

    return p1
.end method

.method public final a(I)Ljava/util/List;
    .locals 4

    iget-object v0, p0, LHL0;->d:Lp31;

    invoke-virtual {v0, p1}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    iget-object v1, p0, LHL0;->c:LEL0;

    invoke-interface {v1, p1}, LEL0;->e(I)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, p1}, LEL0;->c(I)Ljava/lang/Object;

    move-result-object v1

    iget-object v3, p0, LHL0;->a:LDL0;

    invoke-virtual {v3, p1, v2, v1}, LDL0;->a(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;

    move-result-object v1

    iget-object v3, p0, LHL0;->b:LZ12;

    invoke-interface {v3, v2, v1}, LZ12;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lp31;->i(ILjava/lang/Object;)V

    return-object v1
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0}, LcR;->d0()F

    move-result v0

    return v0
.end method

.method public final f0(F)F
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1}, LcR;->f0(F)F

    move-result p1

    return p1
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    return v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v0

    return-object v0
.end method

.method public final h(F)J
    .locals 2

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1}, LcR;->h(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final i(J)J
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1, p2}, LcR;->i(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final j0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LoX0;
    .locals 6

    iget-object v0, p0, LHL0;->b:LZ12;

    move v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-interface/range {v0 .. v5}, LpX0;->j0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final m0(J)J
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1, p2}, LcR;->m0(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final n(J)F
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1, p2}, LcR;->n(J)F

    move-result p1

    return p1
.end method

.method public final u(F)J
    .locals 2

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0, p1}, LcR;->u(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final z()Z
    .locals 1

    iget-object v0, p0, LHL0;->b:LZ12;

    invoke-interface {v0}, LTy0;->z()Z

    move-result v0

    return v0
.end method
