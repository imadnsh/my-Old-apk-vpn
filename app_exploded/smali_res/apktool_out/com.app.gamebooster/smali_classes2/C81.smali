.class public final LC81;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCu;


# instance fields
.field public final a:LIg2;

.field public b:Lte0;

.field public final c:LC81;

.field public final d:LEg2;

.field public final e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LIg2;LRR;LEg2;I)V
    .locals 2

    and-int/lit8 v0, p4, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object p2, v1

    :cond_0
    and-int/lit8 p4, p4, 0x8

    if-eqz p4, :cond_1

    move-object p3, v1

    .line 1
    :cond_1
    invoke-direct {p0, p1, p2, v1, p3}, LC81;-><init>(LIg2;Lte0;LC81;LEg2;)V

    return-void
.end method

.method public constructor <init>(LIg2;Lte0;LC81;LEg2;)V
    .locals 1

    const-string v0, "projection"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LC81;->a:LIg2;

    .line 4
    iput-object p2, p0, LC81;->b:Lte0;

    .line 5
    iput-object p3, p0, LC81;->c:LC81;

    .line 6
    iput-object p4, p0, LC81;->d:LEg2;

    .line 7
    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, Li2;

    const/16 p3, 0x1c

    invoke-direct {p2, p0, p3}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LC81;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()LIg2;
    .locals 1

    iget-object v0, p0, LC81;->a:LIg2;

    return-object v0
.end method

.method public final b()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, LC81;->e:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_0

    sget-object v0, Ls00;->a:Ls00;

    :cond_0
    check-cast v0, Ljava/util/Collection;

    return-object v0
.end method

.method public final c()Lzx;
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

    iget-object v0, p0, LC81;->a:LIg2;

    invoke-virtual {v0}, LIg2;->b()LtI0;

    move-result-object v0

    const-string v1, "getType(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LUv2;->E(LtI0;)LhI0;

    move-result-object v0

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    const-class v2, LC81;

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    return v2

    :cond_2
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, p1

    check-cast v1, LC81;

    iget-object v3, p0, LC81;->c:LC81;

    if-nez v3, :cond_3

    move-object v3, p0

    :cond_3
    iget-object v1, v1, LC81;->c:LC81;

    if-nez v1, :cond_4

    goto :goto_1

    :cond_4
    move-object p1, v1

    :goto_1
    if-ne v3, p1, :cond_5

    return v0

    :cond_5
    return v2
.end method

.method public final getParameters()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LC81;->c:LC81;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LC81;->hashCode()I

    move-result v0

    return v0

    :cond_0
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "CapturedType("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LC81;->a:LIg2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
