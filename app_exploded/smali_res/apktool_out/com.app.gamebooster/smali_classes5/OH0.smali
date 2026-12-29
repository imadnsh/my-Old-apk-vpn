.class public final LOH0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic l:[LqF0;


# instance fields
.field public a:I

.field public final b:LPH0;

.field public final c:LPH0;

.field public final d:Ljava/util/ArrayList;

.field public final e:Ljava/util/ArrayList;

.field public final f:Ljava/util/ArrayList;

.field public final g:Ljava/util/ArrayList;

.field public final h:Ljava/util/ArrayList;

.field public final i:Ljava/util/ArrayList;

.field public final j:Ljava/util/ArrayList;

.field public final k:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LL31;

    const-class v1, LOH0;

    const-string v2, "_hasSetter"

    const-string v3, "get_hasSetter()Z"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->f(LL31;)LIE0;

    move-result-object v0

    const-string v3, "_hasGetter"

    const-string v5, "get_hasGetter()Z"

    invoke-static {v1, v3, v5, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v1, v2, v0

    sput-object v2, LOH0;->l:[LqF0;

    return-void
.end method

.method public constructor <init>(IIILjava/lang/String;)V
    .locals 8

    const-string v0, "name"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LOH0;->a:I

    new-instance p1, Lw2;

    sget-object p4, LT80;->A:LQ80;

    const-string v0, "HAS_SETTER"

    invoke-static {p4, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p4}, Lw2;-><init>(LQ80;)V

    iget p4, p1, Lw2;->a:I

    iget v0, p1, Lw2;->c:I

    sget-object v1, LM80;->b:LM80;

    iget v2, p1, Lw2;->b:I

    const-string v3, " was passed"

    const-string v4, "BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but "

    const/4 v5, 0x1

    if-ne v2, v5, :cond_4

    if-ne v0, v5, :cond_4

    new-instance p1, Lw2;

    sget-object v6, LT80;->z:LQ80;

    const-string v7, "HAS_GETTER"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, v6}, Lw2;-><init>(LQ80;)V

    iget v6, p1, Lw2;->b:I

    if-ne v6, v5, :cond_3

    iget v6, p1, Lw2;->c:I

    if-ne v6, v5, :cond_3

    iget p1, p1, Lw2;->a:I

    shl-int p1, v5, p1

    new-instance v3, LPH0;

    invoke-direct {v3, p2}, LPH0;-><init>(I)V

    sget-object p2, LOH0;->l:[LqF0;

    aget-object v4, p2, v5

    const-string v6, "property"

    invoke-static {v4, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, p0}, LhF0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    or-int/2addr p1, v4

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v1, p0, p1}, LIE0;->e(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v3, p0, LOH0;->b:LPH0;

    const/4 p1, 0x0

    aget-object p2, p2, p1

    invoke-static {p2, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, p0}, LhF0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    ushr-int/2addr p2, p4

    shl-int p4, v5, v2

    sub-int/2addr p4, v5

    and-int/2addr p2, p4

    if-ne p2, v0, :cond_0

    goto :goto_0

    :cond_0
    move v5, p1

    :goto_0
    if-eqz v5, :cond_1

    new-instance p2, LPH0;

    invoke-direct {p2, p3}, LPH0;-><init>(I)V

    goto :goto_1

    :cond_1
    const/4 p2, 0x0

    :goto_1
    iput-object p2, p0, LOH0;->c:LPH0;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p2, p0, LOH0;->d:Ljava/util/ArrayList;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p2, p0, LOH0;->e:Ljava/util/ArrayList;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p2, p0, LOH0;->f:Ljava/util/ArrayList;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p2, p0, LOH0;->g:Ljava/util/ArrayList;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p2, p0, LOH0;->h:Ljava/util/ArrayList;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p2, p0, LOH0;->i:Ljava/util/ArrayList;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p2, p0, LOH0;->j:Ljava/util/ArrayList;

    sget-object p1, Lg01;->a:Lf01;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf01;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance p2, Ljava/util/ArrayList;

    const/16 p3, 0xa

    invoke-static {p1, p3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p3

    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lg01;

    check-cast p3, LjD0;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p3, LoD0;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    iput-object p2, p0, LOH0;->k:Ljava/util/ArrayList;

    return-void

    :cond_3
    invoke-static {v4, p1, v3}, LLz;->i(Ljava/lang/String;Lw2;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_4
    invoke-static {v4, p1, v3}, LLz;->i(Ljava/lang/String;Lw2;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
