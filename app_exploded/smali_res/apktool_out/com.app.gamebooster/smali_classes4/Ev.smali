.class public final LEv;
.super LDv;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ly90;LHG;ILcr;I)V
    .locals 1

    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_0

    sget-object p2, Lp00;->a:Lp00;

    :cond_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    const/4 p3, -0x3

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    sget-object p4, Lcr;->a:Lcr;

    :cond_2
    invoke-direct {p0, p3, p4, p2, p1}, LDv;-><init>(ILcr;LHG;Ly90;)V

    return-void
.end method


# virtual methods
.method public final f(LHG;ILcr;)Lwv;
    .locals 2

    new-instance v0, LEv;

    iget-object v1, p0, LDv;->d:Ly90;

    invoke-direct {v0, p2, p3, p1, v1}, LDv;-><init>(ILcr;LHG;Ly90;)V

    return-object v0
.end method

.method public final g()Ly90;
    .locals 1

    iget-object v0, p0, LDv;->d:Ly90;

    return-object v0
.end method

.method public final i(LA90;LyF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LDv;->d:Ly90;

    invoke-interface {v0, p1, p2}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
