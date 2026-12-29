.class public final LAu;
.super LKU1;
.source "SourceFile"

# interfaces
.implements LFu;


# instance fields
.field public final b:LIg2;

.field public final c:LDu;

.field public final d:Z

.field public final e:Ldg2;


# direct methods
.method public constructor <init>(LIg2;LDu;ZLdg2;)V
    .locals 1

    const-string v0, "typeProjection"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAu;->b:LIg2;

    iput-object p2, p0, LAu;->c:LDu;

    iput-boolean p3, p0, LAu;->d:Z

    iput-object p4, p0, LAu;->e:Ldg2;

    return-void
.end method


# virtual methods
.method public final A0(Ldg2;)LKU1;
    .locals 4

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LAu;

    iget-object v1, p0, LAu;->c:LDu;

    iget-boolean v2, p0, LAu;->d:Z

    iget-object v3, p0, LAu;->b:LIg2;

    invoke-direct {v0, v3, v1, v2, p1}, LAu;-><init>(LIg2;LDu;ZLdg2;)V

    return-object v0
.end method

.method public final l0()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final o0()Ldg2;
    .locals 1

    iget-object v0, p0, LAu;->e:Ldg2;

    return-object v0
.end method

.method public final r0()Lig2;
    .locals 1

    iget-object v0, p0, LAu;->c:LDu;

    return-object v0
.end method

.method public final t0()Z
    .locals 1

    iget-boolean v0, p0, LAu;->d:Z

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Captured("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LAu;->b:LIg2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LAu;->d:Z

    if-eqz v1, :cond_0

    const-string v1, "?"

    goto :goto_0

    :cond_0
    const-string v1, ""

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u0(LzI0;)LtI0;
    .locals 4

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LAu;

    iget-object v1, p0, LAu;->b:LIg2;

    invoke-virtual {v1, p1}, LIg2;->d(LzI0;)LIg2;

    move-result-object p1

    iget-boolean v1, p0, LAu;->d:Z

    iget-object v2, p0, LAu;->e:Ldg2;

    iget-object v3, p0, LAu;->c:LDu;

    invoke-direct {v0, p1, v3, v1, v2}, LAu;-><init>(LIg2;LDu;ZLdg2;)V

    return-object v0
.end method

.method public final w0(Z)Llk2;
    .locals 4

    iget-boolean v0, p0, LAu;->d:Z

    if-ne p1, v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LAu;

    iget-object v1, p0, LAu;->c:LDu;

    iget-object v2, p0, LAu;->e:Ldg2;

    iget-object v3, p0, LAu;->b:LIg2;

    invoke-direct {v0, v3, v1, p1, v2}, LAu;-><init>(LIg2;LDu;ZLdg2;)V

    return-object v0
.end method

.method public final x0(LzI0;)Llk2;
    .locals 4

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LAu;

    iget-object v1, p0, LAu;->b:LIg2;

    invoke-virtual {v1, p1}, LIg2;->d(LzI0;)LIg2;

    move-result-object p1

    iget-boolean v1, p0, LAu;->d:Z

    iget-object v2, p0, LAu;->e:Ldg2;

    iget-object v3, p0, LAu;->c:LDu;

    invoke-direct {v0, p1, v3, v1, v2}, LAu;-><init>(LIg2;LDu;ZLdg2;)V

    return-object v0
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
    .locals 4

    iget-boolean v0, p0, LAu;->d:Z

    if-ne p1, v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LAu;

    iget-object v1, p0, LAu;->c:LDu;

    iget-object v2, p0, LAu;->e:Ldg2;

    iget-object v3, p0, LAu;->b:LIg2;

    invoke-direct {v0, v3, v1, p1, v2}, LAu;-><init>(LIg2;LDu;ZLdg2;)V

    return-object v0
.end method
