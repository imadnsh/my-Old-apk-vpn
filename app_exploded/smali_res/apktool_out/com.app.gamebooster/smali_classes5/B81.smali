.class public final LB81;
.super LKU1;
.source "SourceFile"

# interfaces
.implements LFu;


# instance fields
.field public final b:Lzu;

.field public final c:LC81;

.field public final d:Llk2;

.field public final e:Ldg2;

.field public final f:Z

.field public final g:Z


# direct methods
.method public constructor <init>(Lzu;LC81;Llk2;Ldg2;ZI)V
    .locals 7

    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_0

    .line 8
    sget-object p4, Ldg2;->b:LhJ1;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    sget-object p4, Ldg2;->c:Ldg2;

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x10

    if-eqz p4, :cond_1

    const/4 p5, 0x0

    :cond_1
    move v5, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    .line 10
    invoke-direct/range {v0 .. v6}, LB81;-><init>(Lzu;LC81;Llk2;Ldg2;ZZ)V

    return-void
.end method

.method public constructor <init>(Lzu;LC81;Llk2;Ldg2;ZZ)V
    .locals 1

    const-string v0, "captureStatus"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constructor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LB81;->b:Lzu;

    .line 3
    iput-object p2, p0, LB81;->c:LC81;

    .line 4
    iput-object p3, p0, LB81;->d:Llk2;

    .line 5
    iput-object p4, p0, LB81;->e:Ldg2;

    .line 6
    iput-boolean p5, p0, LB81;->f:Z

    .line 7
    iput-boolean p6, p0, LB81;->g:Z

    return-void
.end method


# virtual methods
.method public final A0(Ldg2;)LKU1;
    .locals 8

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LB81;

    iget-boolean v6, p0, LB81;->f:Z

    iget-boolean v7, p0, LB81;->g:Z

    iget-object v2, p0, LB81;->b:Lzu;

    iget-object v3, p0, LB81;->c:LC81;

    iget-object v4, p0, LB81;->d:Llk2;

    move-object v5, p1

    invoke-direct/range {v1 .. v7}, LB81;-><init>(Lzu;LC81;Llk2;Ldg2;ZZ)V

    return-object v1
.end method

.method public final B0(LzI0;)LB81;
    .locals 11

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LB81;->c:LC81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, LC81;->a:LIg2;

    invoke-virtual {v1, p1}, LIg2;->d(LzI0;)LIg2;

    move-result-object v1

    iget-object v2, v0, LC81;->b:Lte0;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    new-instance v2, Ln2;

    const/16 v4, 0x10

    invoke-direct {v2, v4, v0, p1}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    iget-object p1, v0, LC81;->c:LC81;

    if-nez p1, :cond_1

    move-object p1, v0

    :cond_1
    iget-object v0, v0, LC81;->d:LEg2;

    new-instance v6, LC81;

    invoke-direct {v6, v1, v2, p1, v0}, LC81;-><init>(LIg2;Lte0;LC81;LEg2;)V

    iget-object p1, p0, LB81;->d:Llk2;

    if-eqz p1, :cond_2

    move-object v7, p1

    goto :goto_1

    :cond_2
    move-object v7, v3

    :goto_1
    new-instance v4, LB81;

    iget-object v5, p0, LB81;->b:Lzu;

    iget-object v8, p0, LB81;->e:Ldg2;

    iget-boolean v9, p0, LB81;->f:Z

    const/16 v10, 0x20

    invoke-direct/range {v4 .. v10}, LB81;-><init>(Lzu;LC81;Llk2;Ldg2;ZI)V

    return-object v4
.end method

.method public final l0()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final o0()Ldg2;
    .locals 1

    iget-object v0, p0, LB81;->e:Ldg2;

    return-object v0
.end method

.method public final r0()Lig2;
    .locals 1

    iget-object v0, p0, LB81;->c:LC81;

    return-object v0
.end method

.method public final t0()Z
    .locals 1

    iget-boolean v0, p0, LB81;->f:Z

    return v0
.end method

.method public final bridge synthetic u0(LzI0;)LtI0;
    .locals 0

    invoke-virtual {p0, p1}, LB81;->B0(LzI0;)LB81;

    move-result-object p1

    return-object p1
.end method

.method public final w0(Z)Llk2;
    .locals 7

    new-instance v0, LB81;

    iget-object v4, p0, LB81;->e:Ldg2;

    const/16 v6, 0x20

    iget-object v1, p0, LB81;->b:Lzu;

    iget-object v2, p0, LB81;->c:LC81;

    iget-object v3, p0, LB81;->d:Llk2;

    move v5, p1

    invoke-direct/range {v0 .. v6}, LB81;-><init>(Lzu;LC81;Llk2;Ldg2;ZI)V

    return-object v0
.end method

.method public final bridge synthetic x0(LzI0;)Llk2;
    .locals 0

    invoke-virtual {p0, p1}, LB81;->B0(LzI0;)LB81;

    move-result-object p1

    return-object p1
.end method

.method public final y()LaZ0;
    .locals 3

    sget-object v0, LR10;->b:LR10;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x1

    invoke-static {v0, v2, v1}, LX10;->a(LR10;Z[Ljava/lang/String;)LQ10;

    move-result-object v0

    return-object v0
.end method

.method public final z0(Z)LKU1;
    .locals 7

    new-instance v0, LB81;

    iget-object v4, p0, LB81;->e:Ldg2;

    const/16 v6, 0x20

    iget-object v1, p0, LB81;->b:Lzu;

    iget-object v2, p0, LB81;->c:LC81;

    iget-object v3, p0, LB81;->d:Llk2;

    move v5, p1

    invoke-direct/range {v0 .. v6}, LB81;-><init>(Lzu;LC81;Llk2;Ldg2;ZI)V

    return-object v0
.end method
