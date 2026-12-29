.class public final LrD0;
.super LIK1;
.source "SourceFile"


# instance fields
.field public final f:Lzt1;

.field public final g:Lsu1;

.field public final h:LyD0;

.field public final i:Lq41;

.field public final j:LQU1;

.field public final k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lzt1;Lsu1;LyD0;Lq41;LQU1;)V
    .locals 2

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LrD0;->f:Lzt1;

    iput-object p2, p0, LrD0;->g:Lsu1;

    iput-object p3, p0, LrD0;->h:LyD0;

    iput-object p4, p0, LrD0;->i:Lq41;

    iput-object p5, p0, LrD0;->j:LQU1;

    invoke-virtual {p3}, LyD0;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p3, LyD0;->e:LwD0;

    iget p1, p1, LwD0;->c:I

    invoke-interface {p4, p1}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p3, LyD0;->e:LwD0;

    iget p2, p2, LwD0;->d:I

    invoke-interface {p4, p2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto/16 :goto_2

    :cond_0
    const/4 p3, 0x1

    invoke-static {p2, p4, p5, p3}, LFD0;->b(Lsu1;Lq41;LQU1;Z)LhD0;

    move-result-object p2

    if-eqz p2, :cond_4

    iget-object p3, p2, LhD0;->f:Ljava/lang/String;

    iget-object p2, p2, LhD0;->g:Ljava/lang/String;

    new-instance p5, Ljava/lang/StringBuilder;

    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p3}, LJC0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object p3

    const-string v0, "getContainingDeclaration(...)"

    invoke-static {p3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LQY0;->getVisibility()LJR;

    move-result-object v0

    sget-object v1, LKR;->d:LJR;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "$"

    if-eqz v0, :cond_2

    instance-of v0, p3, LXR;

    if-eqz v0, :cond_2

    check-cast p3, LXR;

    iget-object p1, p3, LXR;->e:LUt1;

    sget-object p3, LED0;->i:LRf0;

    const-string v0, "classModuleName"

    invoke-static {p3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, p3}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-interface {p4, p1}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_1
    const-string p1, "main"

    :goto_0
    sget-object p3, Lr41;->a:LcG1;

    const-string p4, "_"

    invoke-virtual {p3, p1, p4}, LcG1;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_2
    invoke-interface {p1}, LQY0;->getVisibility()LJR;

    move-result-object p4

    sget-object v0, LKR;->a:LJR;

    invoke-static {p4, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_3

    instance-of p3, p3, LUj1;

    if-eqz p3, :cond_3

    check-cast p1, LjS;

    iget-object p1, p1, LjS;->F:LZR;

    instance-of p3, p1, LlD0;

    if-eqz p3, :cond_3

    check-cast p1, LlD0;

    iget-object p3, p1, LlD0;->b:LYC0;

    if-eqz p3, :cond_3

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, LlD0;->a:LYC0;

    invoke-virtual {p1}, LYC0;->d()Ljava/lang/String;

    move-result-object p1

    const-string p4, "getInternalName(...)"

    invoke-static {p1, p4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p4, 0x2f

    invoke-static {p4, p1, p1}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p1

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_3
    const-string p1, ""

    :goto_1
    const-string p3, "()"

    invoke-static {p1, p3, p5, p2}, LGD0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_2
    iput-object p1, p0, LrD0;->k:Ljava/lang/String;

    return-void

    :cond_4
    new-instance p2, LpI0;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "No field signature for property: "

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, LpI0;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public final Q()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LrD0;->k:Ljava/lang/String;

    return-object v0
.end method
