.class public final LCQ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAQ1;
.implements LWs;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LQF0;

.field public final c:I

.field public final d:Ljava/util/List;

.field public final e:Ljava/util/HashSet;

.field public final f:[Ljava/lang/String;

.field public final g:[LAQ1;

.field public final h:[Ljava/util/List;

.field public final i:[Z

.field public final j:Ljava/util/Map;

.field public final k:[LAQ1;

.field public final l:Lv42;


# direct methods
.method public constructor <init>(Ljava/lang/String;LQF0;ILjava/util/List;Lrx;)V
    .locals 2

    const-string v0, "serialName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCQ1;->a:Ljava/lang/String;

    iput-object p2, p0, LCQ1;->b:LQF0;

    iput p3, p0, LCQ1;->c:I

    iget-object p1, p5, Lrx;->b:Ljava/util/List;

    iput-object p1, p0, LCQ1;->d:Ljava/util/List;

    iget-object p1, p5, Lrx;->c:Ljava/util/ArrayList;

    const-string p2, "<this>"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p3, Ljava/util/HashSet;

    const/16 v0, 0xc

    invoke-static {p1, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, LgW0;->e0(I)I

    move-result v0

    invoke-direct {p3, v0}, Ljava/util/HashSet;-><init>(I)V

    invoke-static {p1, p3}, Ltz;->r1(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    iput-object p3, p0, LCQ1;->e:Ljava/util/HashSet;

    const/4 p3, 0x0

    new-array v0, p3, [Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    iput-object p1, p0, LCQ1;->f:[Ljava/lang/String;

    iget-object p1, p5, Lrx;->e:Ljava/util/ArrayList;

    invoke-static {p1}, LUv2;->r(Ljava/util/List;)[LAQ1;

    move-result-object p1

    iput-object p1, p0, LCQ1;->g:[LAQ1;

    iget-object p1, p5, Lrx;->f:Ljava/util/ArrayList;

    new-array v0, p3, [Ljava/util/List;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/util/List;

    iput-object p1, p0, LCQ1;->h:[Ljava/util/List;

    iget-object p1, p5, Lrx;->g:Ljava/util/ArrayList;

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p5

    new-array p5, p5, [Z

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    add-int/lit8 v1, p3, 0x1

    aput-boolean v0, p5, p3

    move p3, v1

    goto :goto_0

    :cond_0
    iput-object p5, p0, LCQ1;->i:[Z

    iget-object p1, p0, LCQ1;->f:[Ljava/lang/String;

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Lni;

    new-instance p3, LV7;

    const/16 p5, 0x13

    invoke-direct {p3, p1, p5}, LV7;-><init>(Ljava/lang/Object;I)V

    const/4 p1, 0x1

    invoke-direct {p2, p3, p1}, Lni;-><init>(Ljava/lang/Object;I)V

    new-instance p1, Ljava/util/ArrayList;

    const/16 p3, 0xa

    invoke-static {p2, p3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p3

    invoke-direct {p1, p3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p2}, Lni;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    move-object p3, p2

    check-cast p3, LFX;

    iget-object p5, p3, LFX;->b:Ljava/util/Iterator;

    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result p5

    if-eqz p5, :cond_1

    invoke-virtual {p3}, LFX;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LGu0;

    iget-object p5, p3, LGu0;->b:Ljava/lang/Object;

    iget p3, p3, LGu0;->a:I

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p5, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-static {p1}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, LCQ1;->j:Ljava/util/Map;

    invoke-static {p4}, LUv2;->r(Ljava/util/List;)[LAQ1;

    move-result-object p1

    iput-object p1, p0, LCQ1;->k:[LAQ1;

    new-instance p1, LKN1;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, LKN1;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LCQ1;->l:Lv42;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, LCQ1;->e:Ljava/util/HashSet;

    return-object v0
.end method

.method public final b()LQF0;
    .locals 1

    iget-object v0, p0, LCQ1;->b:LQF0;

    return-object v0
.end method

.method public final c()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final d(Ljava/lang/String;)I
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LCQ1;->j:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x3

    return p1
.end method

.method public final e()I
    .locals 1

    iget v0, p0, LCQ1;->c:I

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    if-ne p0, p1, :cond_0

    goto :goto_2

    :cond_0
    instance-of v0, p1, LCQ1;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, p1

    check-cast v0, LAQ1;

    invoke-interface {v0}, LAQ1;->i()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LCQ1;->a:Ljava/lang/String;

    invoke-static {v3, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_1

    :cond_2
    check-cast p1, LCQ1;

    iget-object v2, p0, LCQ1;->k:[LAQ1;

    iget-object p1, p1, LCQ1;->k:[LAQ1;

    invoke-static {v2, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {v0}, LAQ1;->e()I

    move-result p1

    iget v2, p0, LCQ1;->c:I

    if-eq v2, p1, :cond_4

    goto :goto_1

    :cond_4
    move p1, v1

    :goto_0
    if-ge p1, v2, :cond_7

    iget-object v3, p0, LCQ1;->g:[LAQ1;

    aget-object v4, v3, p1

    invoke-interface {v4}, LAQ1;->i()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, p1}, LAQ1;->h(I)LAQ1;

    move-result-object v5

    invoke-interface {v5}, LAQ1;->i()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    goto :goto_1

    :cond_5
    aget-object v3, v3, p1

    invoke-interface {v3}, LAQ1;->b()LQF0;

    move-result-object v3

    invoke-interface {v0, p1}, LAQ1;->h(I)LAQ1;

    move-result-object v4

    invoke-interface {v4}, LAQ1;->b()LQF0;

    move-result-object v4

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    :goto_1
    return v1

    :cond_6
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_7
    :goto_2
    const/4 p1, 0x1

    return p1
.end method

.method public final f(I)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LCQ1;->f:[Ljava/lang/String;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final g(I)Ljava/util/List;
    .locals 1

    iget-object v0, p0, LCQ1;->h:[Ljava/util/List;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LCQ1;->d:Ljava/util/List;

    return-object v0
.end method

.method public final h(I)LAQ1;
    .locals 1

    iget-object v0, p0, LCQ1;->g:[LAQ1;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LCQ1;->l:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    return v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LCQ1;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final isInline()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final j(I)Z
    .locals 1

    iget-object v0, p0, LCQ1;->i:[Z

    aget-boolean p1, v0, p1

    return p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 8

    const/4 v0, 0x0

    iget v1, p0, LCQ1;->c:I

    invoke-static {v0, v1}, Lfk0;->w0(II)LBx0;

    move-result-object v2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LCQ1;->a:Ljava/lang/String;

    const/16 v3, 0x28

    invoke-static {v0, v1, v3}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v4

    new-instance v6, LjV0;

    const/16 v0, 0x1c

    invoke-direct {v6, p0, v0}, LjV0;-><init>(Ljava/lang/Object;I)V

    const/16 v7, 0x18

    const-string v3, ", "

    const-string v5, ")"

    invoke-static/range {v2 .. v7}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
