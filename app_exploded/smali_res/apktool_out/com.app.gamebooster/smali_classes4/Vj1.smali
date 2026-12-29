.class public abstract LVj1;
.super LoM;
.source "SourceFile"

# interfaces
.implements LUj1;


# instance fields
.field public final f:LRc0;

.field public final g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ls11;LRc0;)V
    .locals 3

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fqName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LW81;->c:LTd;

    iget-object v1, p2, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->c()Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v1, LSc0;->e:Lo41;

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LSc0;->f()Lo41;

    move-result-object v1

    :goto_0
    sget-object v2, LIX1;->j9:Ltd1;

    invoke-direct {p0, p1, v0, v1, v2}, LoM;-><init>(LlM;LUd;Lo41;LIX1;)V

    iput-object p2, p0, LVj1;->f:LRc0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "package "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " of "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LVj1;->g:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final H0()Ls11;
    .locals 2

    invoke-super {p0}, LoM;->f()LlM;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ls11;

    return-object v0
.end method

.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p1, p0, p2}, LpM;->t(LVj1;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic f()LlM;
    .locals 1

    invoke-virtual {p0}, LVj1;->H0()Ls11;

    move-result-object v0

    return-object v0
.end method

.method public getSource()LIX1;
    .locals 1

    sget-object v0, LIX1;->j9:Ltd1;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LVj1;->g:Ljava/lang/String;

    return-object v0
.end method
