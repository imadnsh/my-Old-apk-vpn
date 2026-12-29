.class public final Lt10;
.super LGp1;
.source "SourceFile"


# instance fields
.field public final l:LFQ1;

.field public final m:Lv42;


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0, p2}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    sget-object v0, LFQ1;->g:LFQ1;

    iput-object v0, p0, Lt10;->l:LFQ1;

    new-instance v0, Ls10;

    invoke-direct {v0, p2, p1, p0}, Ls10;-><init>(ILjava/lang/String;Lt10;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lt10;->m:Lv42;

    return-void
.end method


# virtual methods
.method public final b()LQF0;
    .locals 1

    iget-object v0, p0, Lt10;->l:LFQ1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    instance-of v0, p1, LAQ1;

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    check-cast p1, LAQ1;

    invoke-interface {p1}, LAQ1;->b()LQF0;

    move-result-object v0

    sget-object v1, LFQ1;->g:LFQ1;

    if-eq v0, v1, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, p0, LGp1;->a:Ljava/lang/String;

    invoke-interface {p1}, LAQ1;->i()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    invoke-static {p0}, LUv2;->o(LAQ1;)Ljava/util/Set;

    move-result-object v0

    invoke-static {p1}, LUv2;->o(LAQ1;)Ljava/util/Set;

    move-result-object p1

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_5
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final h(I)LAQ1;
    .locals 1

    iget-object v0, p0, Lt10;->m:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LAQ1;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, LGp1;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    new-instance v1, Li1;

    invoke-direct {v1, p0}, Li1;-><init>(Lt10;)V

    const/4 v2, 0x1

    :goto_0
    invoke-virtual {v1}, Li1;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v1}, Li1;->next()Ljava/lang/Object;

    move-result-object v3

    mul-int/lit8 v2, v2, 0x1f

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_1

    :cond_0
    const/4 v3, 0x0

    :goto_1
    add-int/2addr v2, v3

    goto :goto_0

    :cond_1
    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v2

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    new-instance v0, Lni;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lni;-><init>(Ljava/lang/Object;I)V

    iget-object v1, p0, LGp1;->a:Ljava/lang/String;

    const-string v2, "("

    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x0

    const/16 v5, 0x38

    const-string v1, ", "

    const-string v3, ")"

    invoke-static/range {v0 .. v5}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
