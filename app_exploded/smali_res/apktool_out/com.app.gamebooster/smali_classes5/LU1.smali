.class public final LLU1;
.super LKU1;
.source "SourceFile"


# instance fields
.field public final b:Lig2;

.field public final c:Ljava/util/List;

.field public final d:Z

.field public final e:LaZ0;

.field public final f:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lig2;Ljava/util/List;ZLaZ0;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const-string v0, "constructor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "memberScope"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LLU1;->b:Lig2;

    iput-object p2, p0, LLU1;->c:Ljava/util/List;

    iput-boolean p3, p0, LLU1;->d:Z

    iput-object p4, p0, LLU1;->e:LaZ0;

    iput-object p5, p0, LLU1;->f:Lkotlin/jvm/functions/Function1;

    instance-of p2, p4, LQ10;

    if-eqz p2, :cond_1

    instance-of p2, p4, Lta2;

    if-eqz p2, :cond_0

    return-void

    :cond_0
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p5, "SimpleTypeImpl should not be created for error type: "

    invoke-direct {p3, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p4, 0xa

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    return-void
.end method


# virtual methods
.method public final A0(Ldg2;)LKU1;
    .locals 1

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lej;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LNU1;

    invoke-direct {v0, p0, p1}, LNU1;-><init>(LKU1;Ldg2;)V

    return-object v0
.end method

.method public final l0()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LLU1;->c:Ljava/util/List;

    return-object v0
.end method

.method public final o0()Ldg2;
    .locals 1

    sget-object v0, Ldg2;->b:LhJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Ldg2;->c:Ldg2;

    return-object v0
.end method

.method public final r0()Lig2;
    .locals 1

    iget-object v0, p0, LLU1;->b:Lig2;

    return-object v0
.end method

.method public final t0()Z
    .locals 1

    iget-boolean v0, p0, LLU1;->d:Z

    return v0
.end method

.method public final u0(LzI0;)LtI0;
    .locals 1

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LLU1;->f:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LKU1;

    if-nez p1, :cond_0

    return-object p0

    :cond_0
    return-object p1
.end method

.method public final x0(LzI0;)Llk2;
    .locals 1

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LLU1;->f:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LKU1;

    if-nez p1, :cond_0

    return-object p0

    :cond_0
    return-object p1
.end method

.method public final y()LaZ0;
    .locals 1

    iget-object v0, p0, LLU1;->e:LaZ0;

    return-object v0
.end method

.method public final z0(Z)LKU1;
    .locals 1

    iget-boolean v0, p0, LLU1;->d:Z

    if-ne p1, v0, :cond_0

    return-object p0

    :cond_0
    if-eqz p1, :cond_1

    new-instance p1, LC91;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LC91;-><init>(LKU1;I)V

    return-object p1

    :cond_1
    new-instance p1, LC91;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LC91;-><init>(LKU1;I)V

    return-object p1
.end method
