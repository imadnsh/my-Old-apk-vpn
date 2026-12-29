.class public abstract Ll2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lig2;


# instance fields
.field public a:I

.field public final b:LrR0;


# direct methods
.method public constructor <init>(LV02;)V
    .locals 3

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Li2;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Li2;-><init>(Ljava/lang/Object;I)V

    new-instance v1, LH;

    const/4 v2, 0x5

    invoke-direct {v1, p0, v2}, LH;-><init>(Ljava/lang/Object;I)V

    check-cast p1, LyR0;

    new-instance v2, LrR0;

    invoke-direct {v2, p1, v0, v1}, LrR0;-><init>(LyR0;Li2;LH;)V

    iput-object v2, p0, Ll2;->b:LrR0;

    return-void
.end method


# virtual methods
.method public final bridge synthetic b()Ljava/util/Collection;
    .locals 1

    invoke-virtual {p0}, Ll2;->i()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, Lig2;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-virtual {p0}, Ll2;->hashCode()I

    move-result v2

    if-eq v0, v2, :cond_2

    goto :goto_0

    :cond_2
    check-cast p1, Lig2;

    invoke-interface {p1}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p0}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-eq v0, v2, :cond_3

    goto :goto_0

    :cond_3
    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object v0

    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object p1

    if-nez p1, :cond_4

    :goto_0
    return v1

    :cond_4
    invoke-static {v0}, LX10;->f(LlM;)Z

    move-result v2

    if-nez v2, :cond_5

    invoke-static {v0}, LGR;->n(LlM;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p1}, LX10;->f(LlM;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p1}, LGR;->n(LlM;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {p0, p1}, Ll2;->j(Lzx;)Z

    move-result p1

    return p1

    :cond_5
    return v1
.end method

.method public abstract f()Ljava/util/Collection;
.end method

.method public abstract g()LtI0;
.end method

.method public abstract h()LV81;
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, Ll2;->a:I

    if-eqz v0, :cond_0

    return v0

    :cond_0
    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object v0

    invoke-static {v0}, LX10;->f(LlM;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {v0}, LGR;->n(LlM;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {v0}, LGR;->g(LlM;)LSc0;

    move-result-object v0

    iget-object v0, v0, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    goto :goto_0

    :cond_1
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    :goto_0
    iput v0, p0, Ll2;->a:I

    return v0
.end method

.method public final i()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Ll2;->b:LrR0;

    invoke-virtual {v0}, LrR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk2;

    iget-object v0, v0, Lk2;->b:Ljava/util/List;

    return-object v0
.end method

.method public abstract j(Lzx;)Z
.end method

.method public k(Ljava/util/List;)Ljava/util/List;
    .locals 0

    return-object p1
.end method
