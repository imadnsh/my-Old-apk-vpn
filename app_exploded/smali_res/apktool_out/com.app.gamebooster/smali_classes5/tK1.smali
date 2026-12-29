.class public abstract LtK1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lkx;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LRc0;

    const-string v1, "java.lang.Void"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v1, Lkx;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v2

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lkx;-><init>(LRc0;Lo41;)V

    sput-object v1, LtK1;->a:Lkx;

    return-void
.end method

.method public static a(LWe0;)LgD0;
    .locals 4

    new-instance v0, LgD0;

    new-instance v1, LiD0;

    invoke-static {p0}, LpY0;->o(LWe0;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_2

    instance-of v2, p0, LCt1;

    const-string v3, "asString(...)"

    if-eqz v2, :cond_0

    invoke-static {p0}, LIR;->k(Lmt;)Lmt;

    move-result-object v2

    invoke-interface {v2}, LlM;->getName()Lo41;

    move-result-object v2

    invoke-virtual {v2}, Lo41;->b()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LJC0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_0
    instance-of v2, p0, LIt1;

    if-eqz v2, :cond_1

    invoke-static {p0}, LIR;->k(Lmt;)Lmt;

    move-result-object v2

    invoke-interface {v2}, LlM;->getName()Lo41;

    move-result-object v2

    invoke-virtual {v2}, Lo41;->b()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LJC0;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_1
    move-object v2, p0

    check-cast v2, LmM;

    invoke-virtual {v2}, LmM;->getName()Lo41;

    move-result-object v2

    invoke-virtual {v2}, Lo41;->b()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_2
    :goto_0
    const/4 v3, 0x1

    invoke-static {p0, v3}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, v2, p0}, LiD0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v0, v1}, LgD0;-><init>(LiD0;)V

    return-object v0
.end method

.method public static b(Lzt1;)LIK1;
    .locals 6

    const-string v0, "possiblyOverriddenProperty"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGR;->s(Lmt;)Lmt;

    move-result-object p0

    check-cast p0, Lzt1;

    invoke-interface {p0}, Lzt1;->a()Lzt1;

    move-result-object v1

    const-string p0, "getOriginal(...)"

    invoke-static {v1, p0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p0, v1, LjS;

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    move-object p0, v1

    check-cast p0, LjS;

    iget-object v2, p0, LjS;->B:Lsu1;

    sget-object v3, LED0;->d:LRf0;

    const-string v4, "propertySignature"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LyD0;

    if-eqz v3, :cond_a

    new-instance v0, LrD0;

    iget-object v4, p0, LjS;->C:Lq41;

    iget-object v5, p0, LjS;->D:LQU1;

    invoke-direct/range {v0 .. v5}, LrD0;-><init>(Lzt1;Lsu1;LyD0;Lq41;LQU1;)V

    return-object v0

    :cond_0
    instance-of p0, v1, LrA0;

    if-eqz p0, :cond_a

    move-object p0, v1

    check-cast p0, LrA0;

    invoke-virtual {p0}, LoM;->getSource()LIX1;

    move-result-object v2

    instance-of v3, v2, LsK1;

    if-eqz v3, :cond_1

    check-cast v2, LsK1;

    goto :goto_0

    :cond_1
    move-object v2, v0

    :goto_0
    if-eqz v2, :cond_2

    iget-object v2, v2, LsK1;->a:LrF1;

    goto :goto_1

    :cond_2
    move-object v2, v0

    :goto_1
    instance-of v3, v2, LtF1;

    if-eqz v3, :cond_3

    new-instance p0, LpD0;

    check-cast v2, LtF1;

    iget-object v0, v2, LtF1;->a:Ljava/lang/reflect/Field;

    invoke-direct {p0, v0}, LpD0;-><init>(Ljava/lang/reflect/Field;)V

    return-object p0

    :cond_3
    instance-of v3, v2, LwF1;

    if-eqz v3, :cond_9

    new-instance v1, LqD0;

    check-cast v2, LwF1;

    iget-object v2, v2, LwF1;->a:Ljava/lang/reflect/Method;

    iget-object p0, p0, LBt1;->y:LIt1;

    if-eqz p0, :cond_4

    check-cast p0, LoM;

    invoke-virtual {p0}, LoM;->getSource()LIX1;

    move-result-object p0

    goto :goto_2

    :cond_4
    move-object p0, v0

    :goto_2
    instance-of v3, p0, LsK1;

    if-eqz v3, :cond_5

    check-cast p0, LsK1;

    goto :goto_3

    :cond_5
    move-object p0, v0

    :goto_3
    if-eqz p0, :cond_6

    iget-object p0, p0, LsK1;->a:LrF1;

    goto :goto_4

    :cond_6
    move-object p0, v0

    :goto_4
    instance-of v3, p0, LwF1;

    if-eqz v3, :cond_7

    check-cast p0, LwF1;

    goto :goto_5

    :cond_7
    move-object p0, v0

    :goto_5
    if-eqz p0, :cond_8

    iget-object v0, p0, LwF1;->a:Ljava/lang/reflect/Method;

    :cond_8
    invoke-direct {v1, v2, v0}, LqD0;-><init>(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    return-object v1

    :cond_9
    new-instance p0, LpI0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Incorrect resolution sequence for Java field "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " (source = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_a
    invoke-interface {v1}, Lzt1;->getGetter()LCt1;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p0}, LtK1;->a(LWe0;)LgD0;

    move-result-object p0

    invoke-interface {v1}, Lzt1;->getSetter()LIt1;

    move-result-object v1

    if-eqz v1, :cond_b

    invoke-static {v1}, LtK1;->a(LWe0;)LgD0;

    move-result-object v0

    :cond_b
    new-instance v1, LsD0;

    invoke-direct {v1, p0, v0}, LsD0;-><init>(LgD0;LgD0;)V

    return-object v1
.end method

.method public static c(LWe0;)LR81;
    .locals 8

    const-string v0, "possiblySubstitutedFunction"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGR;->s(Lmt;)Lmt;

    move-result-object v0

    check-cast v0, LWe0;

    invoke-interface {v0}, LWe0;->a()LWe0;

    move-result-object v0

    const-string v1, "getOriginal(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, v0, LOR;

    if-eqz v1, :cond_9

    move-object v1, v0

    check-cast v1, LcS;

    invoke-interface {v1}, LcS;->W()LD1;

    move-result-object v2

    instance-of v3, v2, Lku1;

    if-eqz v3, :cond_0

    sget-object v3, LFD0;->a:LX40;

    move-object v3, v2

    check-cast v3, Lku1;

    invoke-interface {v1}, LcS;->A()Lq41;

    move-result-object v4

    invoke-interface {v1}, LcS;->w()LQU1;

    move-result-object v5

    invoke-static {v3, v4, v5}, LFD0;->c(Lku1;Lq41;LQU1;)LiD0;

    move-result-object v3

    if-eqz v3, :cond_0

    new-instance p0, LgD0;

    invoke-direct {p0, v3}, LgD0;-><init>(LiD0;)V

    return-object p0

    :cond_0
    instance-of v3, v2, LXt1;

    if-eqz v3, :cond_8

    sget-object v3, LFD0;->a:LX40;

    check-cast v2, LXt1;

    invoke-interface {v1}, LcS;->A()Lq41;

    move-result-object v3

    invoke-interface {v1}, LcS;->w()LQU1;

    move-result-object v1

    invoke-static {v2, v3, v1}, LFD0;->a(LXt1;Lq41;LQU1;)LiD0;

    move-result-object v1

    if-eqz v1, :cond_8

    iget-object v0, v1, LiD0;->f:Ljava/lang/String;

    iget-object v2, v1, LiD0;->g:Ljava/lang/String;

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v3

    const-string v4, "getContainingDeclaration(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Lxw0;->b(LlM;)Z

    move-result v3

    if-eqz v3, :cond_1

    new-instance p0, LgD0;

    invoke-direct {p0, v1}, LgD0;-><init>(LiD0;)V

    return-object p0

    :cond_1
    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v3

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Lxw0;->d(LlM;)Z

    move-result v3

    if-eqz v3, :cond_7

    check-cast p0, LzE;

    invoke-interface {p0}, LzE;->T()Z

    move-result v3

    const/4 v4, 0x0

    const-string v5, ")V"

    const-string v6, "constructor-impl"

    const-string v7, "Invalid signature: "

    if-eqz v3, :cond_3

    invoke-static {v0, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    invoke-static {v2, v5, v4}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p0

    if-eqz p0, :cond_2

    goto :goto_0

    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    invoke-static {v0, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {p0}, LzE;->U()Ldx;

    move-result-object p0

    const-string v3, "getConstructedClass(...)"

    invoke-static {p0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LIR;->f(Lzx;)Lkx;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lkx;->b()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lox;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, v5, v4}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_4

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "V"

    invoke-static {v2, v3}, Lx12;->S0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v1, "name"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "desc"

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LiD0;

    invoke-direct {v1, v0, p0}, LiD0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_4
    invoke-static {v2, p0, v4}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p0

    if-eqz p0, :cond_5

    :goto_0
    new-instance p0, LgD0;

    invoke-direct {p0, v1}, LgD0;-><init>(LiD0;)V

    return-object p0

    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance p0, LfD0;

    invoke-direct {p0, v1}, LfD0;-><init>(LiD0;)V

    return-object p0

    :cond_8
    invoke-static {v0}, LtK1;->a(LWe0;)LgD0;

    move-result-object p0

    return-object p0

    :cond_9
    instance-of p0, v0, LoA0;

    const/4 v1, 0x0

    if-eqz p0, :cond_e

    move-object p0, v0

    check-cast p0, LoA0;

    invoke-virtual {p0}, LoM;->getSource()LIX1;

    move-result-object p0

    instance-of v2, p0, LsK1;

    if-eqz v2, :cond_a

    check-cast p0, LsK1;

    goto :goto_1

    :cond_a
    move-object p0, v1

    :goto_1
    if-eqz p0, :cond_b

    iget-object p0, p0, LsK1;->a:LrF1;

    goto :goto_2

    :cond_b
    move-object p0, v1

    :goto_2
    instance-of v2, p0, LwF1;

    if-eqz v2, :cond_c

    move-object v1, p0

    check-cast v1, LwF1;

    :cond_c
    if-eqz v1, :cond_d

    iget-object p0, v1, LwF1;->a:Ljava/lang/reflect/Method;

    if-eqz p0, :cond_d

    new-instance v0, LeD0;

    invoke-direct {v0, p0}, LeD0;-><init>(Ljava/lang/reflect/Method;)V

    return-object v0

    :cond_d
    new-instance p0, LpI0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Incorrect resolution sequence for Java method "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_e
    instance-of p0, v0, LeA0;

    const/16 v2, 0x29

    const-string v3, " ("

    if-eqz p0, :cond_13

    move-object p0, v0

    check-cast p0, LeA0;

    invoke-virtual {p0}, LoM;->getSource()LIX1;

    move-result-object p0

    instance-of v4, p0, LsK1;

    if-eqz v4, :cond_f

    check-cast p0, LsK1;

    goto :goto_3

    :cond_f
    move-object p0, v1

    :goto_3
    if-eqz p0, :cond_10

    iget-object v1, p0, LsK1;->a:LrF1;

    :cond_10
    instance-of p0, v1, LqF1;

    if-eqz p0, :cond_11

    new-instance p0, LdD0;

    check-cast v1, LqF1;

    iget-object v0, v1, LqF1;->a:Ljava/lang/reflect/Constructor;

    invoke-direct {p0, v0}, LdD0;-><init>(Ljava/lang/reflect/Constructor;)V

    return-object p0

    :cond_11
    instance-of p0, v1, LnF1;

    if-eqz p0, :cond_12

    move-object p0, v1

    check-cast p0, LnF1;

    iget-object v4, p0, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v4}, Ljava/lang/Class;->isAnnotation()Z

    move-result v4

    if-eqz v4, :cond_12

    new-instance v0, LcD0;

    iget-object p0, p0, LnF1;->a:Ljava/lang/Class;

    invoke-direct {v0, p0}, LcD0;-><init>(Ljava/lang/Class;)V

    return-object v0

    :cond_12
    new-instance p0, LpI0;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Incorrect resolution sequence for Java constructor "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_13
    move-object p0, v0

    check-cast p0, LmM;

    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object v1

    sget-object v4, LGZ1;->c:Lo41;

    invoke-virtual {v1, v4}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_14

    invoke-static {v0}, Lqh2;->X(LWe0;)Z

    move-result v1

    if-eqz v1, :cond_14

    goto :goto_4

    :cond_14
    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object v1

    sget-object v4, LGZ1;->a:Lo41;

    invoke-virtual {v1, v4}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_15

    invoke-static {v0}, Lqh2;->X(LWe0;)Z

    move-result v1

    if-eqz v1, :cond_15

    goto :goto_4

    :cond_15
    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object p0

    sget-object v1, LPy;->e:Lo41;

    invoke-static {p0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_16

    invoke-interface {v0}, Lkt;->z()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_16

    :goto_4
    invoke-static {v0}, LtK1;->a(LWe0;)LgD0;

    move-result-object p0

    return-object p0

    :cond_16
    new-instance p0, LpI0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Unknown origin of "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p0
.end method
