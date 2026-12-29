.class public final LDu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCu;


# instance fields
.field public final a:LIg2;

.field public b:LC81;


# direct methods
.method public constructor <init>(LIg2;)V
    .locals 1

    const-string v0, "projection"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDu;->a:LIg2;

    invoke-virtual {p1}, LIg2;->a()LRl2;

    sget-object p1, LRl2;->c:LRl2;

    return-void
.end method


# virtual methods
.method public final a()LIg2;
    .locals 1

    iget-object v0, p0, LDu;->a:LIg2;

    return-object v0
.end method

.method public final b()Ljava/util/Collection;
    .locals 3

    iget-object v0, p0, LDu;->a:LIg2;

    invoke-virtual {v0}, LIg2;->a()LRl2;

    move-result-object v1

    sget-object v2, LRl2;->e:LRl2;

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, LIg2;->b()LtI0;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LDu;->e()LhI0;

    move-result-object v0

    invoke-virtual {v0}, LhI0;->p()LKU1;

    move-result-object v0

    :goto_0
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    return-object v0
.end method

.method public final bridge synthetic c()Lzx;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final d()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final e()LhI0;
    .locals 2

    iget-object v0, p0, LDu;->a:LIg2;

    invoke-virtual {v0}, LIg2;->b()LtI0;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->e()LhI0;

    move-result-object v0

    const-string v1, "getBuiltIns(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getParameters()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "CapturedTypeConstructor("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LDu;->a:LIg2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
