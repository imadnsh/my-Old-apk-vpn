.class public final LqL0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzF0;


# instance fields
.field public final a:LXD0;

.field public final b:Z

.field public final c:Lte0;

.field public d:LzF0;


# direct methods
.method public constructor <init>(LXD0;ZLte0;)V
    .locals 1

    const-string v0, "classifier"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kTypeProvider"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LqL0;->a:LXD0;

    iput-boolean p2, p0, LqL0;->b:Z

    iput-object p3, p0, LqL0;->c:Lte0;

    return-void
.end method


# virtual methods
.method public final a()LzF0;
    .locals 1

    iget-object v0, p0, LqL0;->d:LzF0;

    if-nez v0, :cond_0

    iget-object v0, p0, LqL0;->c:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LzF0;

    iput-object v0, p0, LqL0;->d:LzF0;

    :cond_0
    iget-object v0, p0, LqL0;->d:LzF0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final c()Z
    .locals 1

    iget-boolean v0, p0, LqL0;->b:Z

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, LqL0;

    if-nez v0, :cond_1

    invoke-virtual {p0}, LqL0;->a()LzF0;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_1
    check-cast p1, LqL0;

    iget-object v0, p1, LqL0;->a:LXD0;

    iget-object v1, p0, LqL0;->a:LXD0;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, LqL0;->b:Z

    iget-boolean p1, p1, LqL0;->b:Z

    if-ne v0, p1, :cond_2

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public final f()LkE0;
    .locals 1

    iget-object v0, p0, LqL0;->a:LXD0;

    return-object v0
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, LqL0;->a()LzF0;

    move-result-object v0

    invoke-interface {v0}, LRD0;->getAnnotations()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LqL0;->a:LXD0;

    invoke-interface {v0}, LXD0;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, LqL0;->b:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final j()Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, LqL0;->a()LzF0;

    move-result-object v0

    invoke-interface {v0}, LzF0;->j()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LqL0;->a()LzF0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
