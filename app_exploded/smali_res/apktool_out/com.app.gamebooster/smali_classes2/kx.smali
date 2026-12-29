.class public final Lkx;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LRc0;

.field public final b:LRc0;

.field public final c:Z


# direct methods
.method public constructor <init>(LRc0;LRc0;Z)V
    .locals 1

    const-string v0, "packageFqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "relativeClassName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkx;->a:LRc0;

    iput-object p2, p0, Lkx;->b:LRc0;

    iput-boolean p3, p0, Lkx;->c:Z

    .line 2
    iget-object p1, p2, LRc0;->a:LSc0;

    .line 3
    invoke-virtual {p1}, LSc0;->c()Z

    return-void
.end method

.method public constructor <init>(LRc0;Lo41;)V
    .locals 1

    const-string v0, "packageFqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "topLevelName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, LRc0;->c:LRc0;

    invoke-static {p2}, La61;->F0(Lo41;)LRc0;

    move-result-object p2

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Lkx;-><init>(LRc0;LRc0;Z)V

    return-void
.end method

.method public static final c(LRc0;)Ljava/lang/String;
    .locals 2

    iget-object p0, p0, LRc0;->a:LSc0;

    iget-object p0, p0, LSc0;->a:Ljava/lang/String;

    const/16 v0, 0x2f

    invoke-static {p0, v0}, Lx12;->z0(Ljava/lang/CharSequence;C)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "`"

    const/16 v1, 0x60

    invoke-static {v1, v0, p0}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :cond_0
    return-object p0
.end method


# virtual methods
.method public final a()LRc0;
    .locals 4

    iget-object v0, p0, Lkx;->a:LRc0;

    iget-object v1, v0, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->c()Z

    move-result v1

    iget-object v2, p0, Lkx;->b:LRc0;

    if-eqz v1, :cond_0

    return-object v2

    :cond_0
    new-instance v1, LRc0;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, v0, LRc0;->a:LSc0;

    iget-object v0, v0, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x2e

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v0, v2, LRc0;->a:LSc0;

    iget-object v0, v0, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, LRc0;-><init>(Ljava/lang/String;)V

    return-object v1
.end method

.method public final b()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lkx;->a:LRc0;

    iget-object v1, v0, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->c()Z

    move-result v1

    iget-object v2, p0, Lkx;->b:LRc0;

    if-eqz v1, :cond_0

    invoke-static {v2}, Lkx;->c(LRc0;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, v0, LRc0;->a:LSc0;

    iget-object v0, v0, LSc0;->a:Ljava/lang/String;

    const/16 v3, 0x2e

    const/16 v4, 0x2f

    invoke-static {v0, v3, v4}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "/"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, Lkx;->c(LRc0;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d(Lo41;)Lkx;
    .locals 3

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lkx;

    iget-object v1, p0, Lkx;->b:LRc0;

    invoke-virtual {v1, p1}, LRc0;->a(Lo41;)LRc0;

    move-result-object p1

    iget-boolean v1, p0, Lkx;->c:Z

    iget-object v2, p0, Lkx;->a:LRc0;

    invoke-direct {v0, v2, p1, v1}, Lkx;-><init>(LRc0;LRc0;Z)V

    return-object v0
.end method

.method public final e()Lkx;
    .locals 4

    iget-object v0, p0, Lkx;->b:LRc0;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v0

    iget-object v1, v0, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->c()Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, Lkx;

    iget-object v2, p0, Lkx;->a:LRc0;

    iget-boolean v3, p0, Lkx;->c:Z

    invoke-direct {v1, v2, v0, v3}, Lkx;-><init>(LRc0;LRc0;Z)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lkx;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lkx;

    iget-object v1, p0, Lkx;->a:LRc0;

    iget-object v3, p1, Lkx;->a:LRc0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lkx;->b:LRc0;

    iget-object v3, p1, Lkx;->b:LRc0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-boolean v1, p0, Lkx;->c:Z

    iget-boolean p1, p1, Lkx;->c:Z

    if-eq v1, p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final f()Lo41;
    .locals 1

    iget-object v0, p0, Lkx;->b:LRc0;

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v0

    return-object v0
.end method

.method public final g()Z
    .locals 1

    iget-object v0, p0, Lkx;->b:LRc0;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v0

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->c()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Lkx;->a:LRc0;

    invoke-virtual {v0}, LRc0;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lkx;->b:LRc0;

    invoke-virtual {v1}, LRc0;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-boolean v0, p0, Lkx;->c:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lkx;->a:LRc0;

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "/"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lkx;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lkx;->b()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
