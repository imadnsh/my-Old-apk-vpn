.class public final LHy0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lig2;
.implements Ljg2;


# instance fields
.field public a:LtI0;

.field public final b:Ljava/util/LinkedHashSet;

.field public final c:I


# direct methods
.method public constructor <init>(Ljava/util/AbstractCollection;)V
    .locals 1

    const-string v0, "typesToIntersect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0, p1}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LHy0;->b:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result p1

    iput p1, p0, LHy0;->c:I

    return-void
.end method


# virtual methods
.method public final b()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, LHy0;->b:Ljava/util/LinkedHashSet;

    return-object v0
.end method

.method public final c()Lzx;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final d()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final e()LhI0;
    .locals 2

    iget-object v0, p0, LHy0;->b:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LtI0;

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->e()LhI0;

    move-result-object v0

    const-string v1, "getBuiltIns(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, LHy0;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, LHy0;

    iget-object p1, p1, LHy0;->b:Ljava/util/LinkedHashSet;

    iget-object v0, p0, LHy0;->b:Ljava/util/LinkedHashSet;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final f()LKU1;
    .locals 7

    sget-object v0, Ldg2;->b:LhJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Ldg2;->c:Ldg2;

    const-string v0, "member scope for intersection type"

    iget-object v2, p0, LHy0;->b:Ljava/util/LinkedHashSet;

    invoke-static {v0, v2}, LH02;->r(Ljava/lang/String;Ljava/util/Collection;)LaZ0;

    move-result-object v5

    new-instance v6, LH;

    const/16 v0, 0xe

    invoke-direct {v6, p0, v0}, LH;-><init>(Ljava/lang/Object;I)V

    sget-object v3, Ls00;->a:Ls00;

    const/4 v4, 0x0

    move-object v2, p0

    invoke-static/range {v1 .. v6}, Lje0;->S(Ldg2;Lig2;Ljava/util/List;ZLaZ0;Lkotlin/jvm/functions/Function1;)LKU1;

    move-result-object v0

    return-object v0
.end method

.method public final g(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;
    .locals 7

    const-string v0, "getProperTypeRelatedToStringify"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LW70;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LW70;-><init>(Ljava/lang/Object;I)V

    iget-object v1, p0, LHy0;->b:Ljava/util/LinkedHashSet;

    invoke-static {v0, v1}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    new-instance v5, LIh0;

    const/4 v0, 0x1

    invoke-direct {v5, p1, v0}, LIh0;-><init>(Lkotlin/jvm/functions/Function1;I)V

    const/16 v6, 0x18

    const-string v2, " & "

    const-string v3, "{"

    const-string v4, "}"

    invoke-static/range {v1 .. v6}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final getParameters()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget v0, p0, LHy0;->c:I

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    sget-object v0, LC10;->f:LC10;

    invoke-virtual {p0, v0}, LHy0;->g(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
