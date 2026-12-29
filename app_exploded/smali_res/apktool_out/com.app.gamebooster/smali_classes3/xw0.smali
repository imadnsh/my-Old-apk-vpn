.class public abstract Lxw0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LRc0;

    const-string v1, "kotlin.jvm.JvmInline"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, LRc0;->b()LRc0;

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v0

    sget-object v1, LRc0;->c:LRc0;

    invoke-static {v0}, La61;->F0(Lo41;)LRc0;

    move-result-object v0

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->c()Z

    new-instance v0, LRc0;

    const-string v1, "kotlin.jvm.JvmName"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public static final a(Lmt;)Z
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LCt1;

    if-eqz v0, :cond_1

    check-cast p0, LCt1;

    check-cast p0, Lut1;

    invoke-virtual {p0}, Lut1;->H0()Lzt1;

    move-result-object p0

    const-string v0, "getCorrespondingProperty(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Lkt;->I()LhK0;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v0

    instance-of v1, v0, Ldx;

    if-eqz v1, :cond_0

    check-cast v0, Ldx;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-interface {v0}, Ldx;->N()LAl2;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, LlM;->getName()Lo41;

    move-result-object p0

    const-string v1, "getName(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p0}, LAl2;->a(Lo41;)Z

    move-result p0

    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    return v0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static final b(LlM;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Ldx;

    if-eqz v0, :cond_0

    check-cast p0, Ldx;

    invoke-interface {p0}, Ldx;->N()LAl2;

    move-result-object p0

    instance-of p0, p0, Lww0;

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final c(LtI0;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0}, Lxw0;->b(LlM;)Z

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final d(LlM;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Ldx;

    if-eqz v0, :cond_0

    check-cast p0, Ldx;

    invoke-interface {p0}, Ldx;->N()LAl2;

    move-result-object p0

    instance-of p0, p0, LI21;

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final e(LPl2;)Z
    .locals 3

    invoke-interface {p0}, Lkt;->I()LhK0;

    move-result-object v0

    if-nez v0, :cond_3

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v0

    instance-of v1, v0, Ldx;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Ldx;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_2

    sget v1, LIR;->a:I

    invoke-interface {v0}, Ldx;->N()LAl2;

    move-result-object v0

    instance-of v1, v0, Lww0;

    if-eqz v1, :cond_1

    check-cast v0, Lww0;

    goto :goto_1

    :cond_1
    move-object v0, v2

    :goto_1
    if-eqz v0, :cond_2

    iget-object v2, v0, Lww0;->a:Lo41;

    :cond_2
    invoke-interface {p0}, LlM;->getName()Lo41;

    move-result-object p0

    invoke-static {v2, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    const/4 p0, 0x1

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method

.method public static final f(LlM;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lxw0;->b(LlM;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0}, Lxw0;->d(LlM;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static final g(LtI0;)Z
    .locals 0

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0}, Lxw0;->f(LlM;)Z

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final h(LtI0;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lxw0;->d(LlM;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LUg2;->e(LtI0;)Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final i(LtI0;)LKU1;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    instance-of v0, p0, Ldx;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p0, Ldx;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-eqz p0, :cond_2

    sget v0, LIR;->a:I

    invoke-interface {p0}, Ldx;->N()LAl2;

    move-result-object p0

    instance-of v0, p0, Lww0;

    if-eqz v0, :cond_1

    check-cast p0, Lww0;

    goto :goto_1

    :cond_1
    move-object p0, v1

    :goto_1
    if-eqz p0, :cond_2

    iget-object p0, p0, Lww0;->b:LaJ1;

    check-cast p0, LKU1;

    return-object p0

    :cond_2
    return-object v1
.end method
