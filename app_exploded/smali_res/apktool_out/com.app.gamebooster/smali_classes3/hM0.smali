.class public final LhM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LwL0;


# instance fields
.field public final a:LxM0;


# direct methods
.method public constructor <init>(LxM0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LhM0;->a:LxM0;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, LhM0;->a:LxM0;

    invoke-virtual {v0}, LxM0;->h()LoM0;

    move-result-object v0

    iget v0, v0, LoM0;->n:I

    return v0
.end method

.method public final b()I
    .locals 3

    iget-object v0, p0, LhM0;->a:LxM0;

    invoke-virtual {v0}, LxM0;->h()LoM0;

    move-result-object v1

    iget-object v1, v1, LoM0;->k:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {v0}, LxM0;->h()LoM0;

    move-result-object v1

    invoke-static {v1}, LyB2;->C(LoM0;)I

    move-result v1

    invoke-virtual {v0}, LxM0;->h()LoM0;

    move-result-object v0

    invoke-static {v0}, Lgw2;->g0(LoM0;)I

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    div-int/2addr v1, v0

    if-ge v1, v2, :cond_2

    :goto_0
    return v2

    :cond_2
    return v1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LhM0;->a:LxM0;

    invoke-virtual {v0}, LxM0;->h()LoM0;

    move-result-object v0

    iget-object v0, v0, LoM0;->k:Ljava/lang/Object;

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final d()I
    .locals 2

    iget-object v0, p0, LhM0;->a:LxM0;

    iget-object v0, v0, LxM0;->e:LzK0;

    iget-object v0, v0, LzK0;->b:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    return v0
.end method

.method public final e()I
    .locals 2

    invoke-virtual {p0}, LhM0;->a()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    iget-object v1, p0, LhM0;->a:LxM0;

    invoke-virtual {v1}, LxM0;->h()LoM0;

    move-result-object v1

    iget-object v1, v1, LoM0;->k:Ljava/lang/Object;

    invoke-static {v1}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LpM0;

    iget v1, v1, LpM0;->a:I

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    return v0
.end method
