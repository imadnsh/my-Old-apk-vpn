.class public final Lwc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# instance fields
.field public final a:LRc;

.field public b:Z


# direct methods
.method public constructor <init>(LRc;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lwc;->a:LRc;

    return-void
.end method


# virtual methods
.method public final maxIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 3

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    return v0

    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSy0;

    invoke-interface {p1, p3}, LSy0;->c(I)I

    move-result p1

    invoke-static {p2}, LUv2;->H(Ljava/util/List;)I

    move-result v0

    const/4 v1, 0x1

    if-gt v1, v0, :cond_2

    :goto_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSy0;

    invoke-interface {v2, p3}, LSy0;->c(I)I

    move-result v2

    if-le v2, p1, :cond_1

    move p1, v2

    :cond_1
    if-eq v1, v0, :cond_2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 3

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    return v0

    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSy0;

    invoke-interface {p1, p3}, LSy0;->N(I)I

    move-result p1

    invoke-static {p2}, LUv2;->H(Ljava/util/List;)I

    move-result v0

    const/4 v1, 0x1

    if-gt v1, v0, :cond_2

    :goto_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSy0;

    invoke-interface {v2, p3}, LSy0;->N(I)I

    move-result v2

    if-le v2, p1, :cond_1

    move p1, v2

    :cond_1
    if-eq v1, v0, :cond_2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return p1
.end method

.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 7

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    move-object v1, p2

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_0
    if-ge v2, v1, :cond_0

    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LiX0;

    invoke-interface {v5, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object v5

    iget v6, v5, Leo1;->a:I

    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    move-result v3

    iget v6, v5, Leo1;->b:I

    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-interface {p1}, LTy0;->z()Z

    move-result p2

    const-wide p3, 0xffffffffL

    const/16 v1, 0x20

    iget-object v2, p0, Lwc;->a:LRc;

    if-eqz p2, :cond_1

    const/4 p2, 0x1

    iput-boolean p2, p0, Lwc;->b:Z

    iget-object p2, v2, LRc;->a:LOl1;

    int-to-long v5, v3

    shl-long v1, v5, v1

    int-to-long v5, v4

    and-long/2addr p3, v5

    or-long/2addr p3, v1

    new-instance v1, LGx0;

    invoke-direct {v1, p3, p4}, LGx0;-><init>(J)V

    invoke-virtual {p2, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-boolean p2, p0, Lwc;->b:Z

    if-nez p2, :cond_2

    iget-object p2, v2, LRc;->a:LOl1;

    int-to-long v5, v3

    shl-long v1, v5, v1

    int-to-long v5, v4

    and-long/2addr p3, v5

    or-long/2addr p3, v1

    new-instance v1, LGx0;

    invoke-direct {v1, p3, p4}, LGx0;-><init>(J)V

    invoke-virtual {p2, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_2
    :goto_1
    new-instance p2, Lh9;

    const/4 p3, 0x2

    invoke-direct {p2, p3, v0}, Lh9;-><init>(ILjava/util/ArrayList;)V

    sget-object p3, Lt00;->a:Lt00;

    invoke-interface {p1, v3, v4, p3, p2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final minIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 3

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    return v0

    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSy0;

    invoke-interface {p1, p3}, LSy0;->E(I)I

    move-result p1

    invoke-static {p2}, LUv2;->H(Ljava/util/List;)I

    move-result v0

    const/4 v1, 0x1

    if-gt v1, v0, :cond_2

    :goto_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSy0;

    invoke-interface {v2, p3}, LSy0;->E(I)I

    move-result v2

    if-le v2, p1, :cond_1

    move p1, v2

    :cond_1
    if-eq v1, v0, :cond_2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return p1
.end method

.method public final minIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 3

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    return v0

    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSy0;

    invoke-interface {p1, p3}, LSy0;->L(I)I

    move-result p1

    invoke-static {p2}, LUv2;->H(Ljava/util/List;)I

    move-result v0

    const/4 v1, 0x1

    if-gt v1, v0, :cond_2

    :goto_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSy0;

    invoke-interface {v2, p3}, LSy0;->L(I)I

    move-result v2

    if-le v2, p1, :cond_1

    move p1, v2

    :cond_1
    if-eq v1, v0, :cond_2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return p1
.end method
