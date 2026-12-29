.class public final Lr00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzF0;


# instance fields
.field public final a:LXD0;

.field public final b:Z


# direct methods
.method public constructor <init>(LXD0;Z)V
    .locals 1

    const-string v0, "classifier"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr00;->a:LXD0;

    iput-boolean p2, p0, Lr00;->b:Z

    return-void
.end method


# virtual methods
.method public final c()Z
    .locals 1

    iget-boolean v0, p0, Lr00;->b:Z

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, Lr00;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, Lr00;

    iget-object v0, p1, Lr00;->a:LXD0;

    iget-object v1, p0, Lr00;->a:LXD0;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lr00;->b:Z

    iget-boolean p1, p1, Lr00;->b:Z

    if-ne v0, p1, :cond_2

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final f()LkE0;
    .locals 1

    iget-object v0, p0, Lr00;->a:LXD0;

    return-object v0
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Lr00;->a:LXD0;

    invoke-interface {v0}, LXD0;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lr00;->b:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final j()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method
