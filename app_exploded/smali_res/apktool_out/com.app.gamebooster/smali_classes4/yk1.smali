.class public final Lyk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LwL0;


# instance fields
.field public final a:LXk1;

.field public final b:I


# direct methods
.method public constructor <init>(LXk1;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lyk1;->a:LXk1;

    iput p2, p0, Lyk1;->b:I

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, Lyk1;->a:LXk1;

    invoke-virtual {v0}, LXk1;->m()I

    move-result v0

    return v0
.end method

.method public final b()I
    .locals 3

    iget-object v0, p0, Lyk1;->a:LXk1;

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v1

    iget-object v1, v1, LKk1;->a:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v1

    invoke-static {v1}, LUv2;->I(LKk1;)I

    move-result v1

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v2

    iget v2, v2, LKk1;->b:I

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v0

    iget v0, v0, LKk1;->c:I

    add-int/2addr v2, v0

    const/4 v0, 0x1

    if-nez v2, :cond_1

    return v0

    :cond_1
    div-int/2addr v1, v2

    if-ge v1, v0, :cond_2

    return v0

    :cond_2
    return v1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, Lyk1;->a:LXk1;

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v0

    iget-object v0, v0, LKk1;->a:Ljava/util/List;

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final d()I
    .locals 2

    iget-object v0, p0, Lyk1;->a:LXk1;

    iget v0, v0, LXk1;->e:I

    iget v1, p0, Lyk1;->b:I

    sub-int/2addr v0, v1

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    return v0
.end method

.method public final e()I
    .locals 3

    iget-object v0, p0, Lyk1;->a:LXk1;

    invoke-virtual {v0}, LXk1;->m()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v0

    iget-object v0, v0, LKk1;->a:Ljava/util/List;

    invoke-static {v0}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LqX0;

    iget v0, v0, LqX0;->a:I

    iget v2, p0, Lyk1;->b:I

    add-int/2addr v0, v2

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    return v0
.end method
