.class public final LZ80;
.super LW80;
.source "SourceFile"

# interfaces
.implements LXg2;


# instance fields
.field public final d:LW80;

.field public final e:LtI0;


# direct methods
.method public constructor <init>(LW80;LtI0;)V
    .locals 2

    const-string v0, "origin"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "enhancement"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LW80;->b:LKU1;

    iget-object v1, p1, LW80;->c:LKU1;

    invoke-direct {p0, v0, v1}, LW80;-><init>(LKU1;LKU1;)V

    iput-object p1, p0, LZ80;->d:LW80;

    iput-object p2, p0, LZ80;->e:LtI0;

    return-void
.end method


# virtual methods
.method public final A0(LBR;LBR;)Ljava/lang/String;
    .locals 4

    iget-object v0, p2, LBR;->a:LER;

    iget-object v1, v0, LER;->m:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0xb

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p2, p0, LZ80;->e:LtI0;

    invoke-virtual {p1, p2}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, LZ80;->d:LW80;

    invoke-virtual {v0, p1, p2}, LW80;->A0(LBR;LBR;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final G()LtI0;
    .locals 1

    iget-object v0, p0, LZ80;->e:LtI0;

    return-object v0
.end method

.method public final Y()Llk2;
    .locals 1

    iget-object v0, p0, LZ80;->d:LW80;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[@EnhancedForWarnings("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LZ80;->e:LtI0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")] "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LZ80;->d:LW80;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u0(LzI0;)LtI0;
    .locals 3

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LZ80;

    iget-object v0, p0, LZ80;->d:LW80;

    const-string v1, "type"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LZ80;->e:LtI0;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, v0, v2}, LZ80;-><init>(LW80;LtI0;)V

    return-object p1
.end method

.method public final w0(Z)Llk2;
    .locals 2

    iget-object v0, p0, LZ80;->d:LW80;

    invoke-virtual {v0, p1}, Llk2;->w0(Z)Llk2;

    move-result-object v0

    iget-object v1, p0, LZ80;->e:LtI0;

    invoke-virtual {v1}, LtI0;->v0()Llk2;

    move-result-object v1

    invoke-virtual {v1, p1}, Llk2;->w0(Z)Llk2;

    move-result-object p1

    invoke-static {v0, p1}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final x0(LzI0;)Llk2;
    .locals 3

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LZ80;

    iget-object v0, p0, LZ80;->d:LW80;

    const-string v1, "type"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LZ80;->e:LtI0;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, v0, v2}, LZ80;-><init>(LW80;LtI0;)V

    return-object p1
.end method

.method public final y0(Ldg2;)Llk2;
    .locals 1

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LZ80;->d:LW80;

    invoke-virtual {v0, p1}, Llk2;->y0(Ldg2;)Llk2;

    move-result-object p1

    iget-object v0, p0, LZ80;->e:LtI0;

    invoke-static {p1, v0}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final z0()LKU1;
    .locals 1

    iget-object v0, p0, LZ80;->d:LW80;

    invoke-virtual {v0}, LW80;->z0()LKU1;

    move-result-object v0

    return-object v0
.end method
