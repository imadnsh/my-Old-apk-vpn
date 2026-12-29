.class public LQ10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LaZ0;


# instance fields
.field public final b:Ljava/lang/String;


# direct methods
.method public varargs constructor <init>(LR10;[Ljava/lang/String;)V
    .locals 1

    const-string v0, "formatParams"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object p1, p1, LR10;->a:Ljava/lang/String;

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LQ10;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Ljava/util/Set;
    .locals 1

    sget-object v0, Ly00;->a:Ly00;

    return-object v0
.end method

.method public bridge synthetic b(Lo41;LT81;)Ljava/util/Collection;
    .locals 0

    invoke-virtual {p0, p1, p2}, LQ10;->i(Lo41;LT81;)Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public bridge synthetic c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 0

    check-cast p2, LT81;

    invoke-virtual {p0, p1, p2}, LQ10;->h(Lo41;LT81;)Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 0

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public e(Lo41;LfU0;)Lzx;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "location"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, LF10;

    sget-object v0, LG10;->a:[LG10;

    const/4 v0, 0x1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    const-string v0, "<Error class: %s>"

    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lo41;->g(Ljava/lang/String;)Lo41;

    move-result-object p1

    invoke-direct {p2, p1}, LF10;-><init>(Lo41;)V

    return-object p2
.end method

.method public f()Ljava/util/Set;
    .locals 1

    sget-object v0, Ly00;->a:Ly00;

    return-object v0
.end method

.method public g()Ljava/util/Set;
    .locals 1

    sget-object v0, Ly00;->a:Ly00;

    return-object v0
.end method

.method public h(Lo41;LT81;)Ljava/util/Set;
    .locals 9

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LH10;

    sget-object v1, LX10;->c:LF10;

    const-string p1, "containingDeclaration"

    invoke-static {v1, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LW81;->c:LTd;

    sget-object p1, LG10;->a:[LG10;

    const-string p1, "<Error function>"

    invoke-static {p1}, Lo41;->g(Ljava/lang/String;)Lo41;

    move-result-object v4

    const/4 v5, 0x1

    sget-object v6, LIX1;->j9:Ltd1;

    const/4 v2, 0x0

    invoke-direct/range {v0 .. v6}, LAU1;-><init>(LlM;LAU1;LUd;Lo41;ILIX1;)V

    sget-object p1, LW10;->e:LW10;

    const/4 p2, 0x0

    new-array p2, p2, [Ljava/lang/String;

    invoke-static {p1, p2}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v6

    sget-object v7, LN01;->d:LN01;

    sget-object v8, LKR;->e:LJR;

    const/4 v1, 0x0

    sget-object v3, Ls00;->a:Ls00;

    move-object v4, v3

    move-object v5, v3

    invoke-virtual/range {v0 .. v8}, LAU1;->U0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;)LAU1;

    invoke-static {v0}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method

.method public i(Lo41;LT81;)Ljava/util/Set;
    .locals 0

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LX10;->f:Ljava/util/Set;

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ErrorScope{"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LQ10;->b:Ljava/lang/String;

    const/16 v2, 0x7d

    invoke-static {v0, v1, v2}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
