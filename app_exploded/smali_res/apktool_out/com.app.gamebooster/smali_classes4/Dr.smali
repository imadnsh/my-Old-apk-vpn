.class public abstract LDr;
.super LdY1;
.source "SourceFile"


# static fields
.field public static final synthetic l:I


# direct methods
.method public static final a(LWe0;)LWe0;
    .locals 2

    const-string v0, "functionDescriptor"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p0

    check-cast v0, LmM;

    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v0

    const-string v1, "getName(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LDr;->b(Lo41;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    sget-object v0, LHd;->c:LHd;

    invoke-static {p0, v0}, LIR;->b(Lmt;Lkotlin/jvm/functions/Function1;)Lmt;

    move-result-object p0

    check-cast p0, LWe0;

    return-object p0
.end method

.method public static b(Lo41;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LdY1;->e:Ljava/util/Set;

    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method
