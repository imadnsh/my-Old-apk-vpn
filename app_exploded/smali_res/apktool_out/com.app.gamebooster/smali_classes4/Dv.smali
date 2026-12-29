.class public abstract LDv;
.super Lwv;
.source "SourceFile"


# instance fields
.field public final d:Ly90;


# direct methods
.method public constructor <init>(ILcr;LHG;Ly90;)V
    .locals 0

    invoke-direct {p0, p3, p1, p2}, Lwv;-><init>(LHG;ILcr;)V

    iput-object p4, p0, LDv;->d:Ly90;

    return-void
.end method


# virtual methods
.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lwv;->b:I

    const/4 v1, -0x3

    if-ne v0, v1, :cond_4

    invoke-interface {p2}, LyF;->getContext()LHG;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, LEg;

    const/16 v3, 0x1d

    invoke-direct {v2, v3}, LEg;-><init>(I)V

    iget-object v3, p0, Lwv;->a:LHG;

    invoke-interface {v3, v1, v2}, LHG;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {v0, v3}, LHG;->plus(LHG;)LHG;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-static {v0, v3, v1}, LK8;->D(LHG;LHG;Z)LHG;

    move-result-object v1

    :goto_0
    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p0, p1, p2}, LDv;->i(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_5

    return-object p1

    :cond_1
    sget-object v2, LV81;->e:LV81;

    invoke-interface {v1, v2}, LHG;->get(LGG;)LFG;

    move-result-object v3

    invoke-interface {v0, v2}, LHG;->get(LGG;)LFG;

    move-result-object v0

    invoke-static {v3, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p2}, LyF;->getContext()LHG;

    move-result-object v0

    instance-of v2, p1, LiQ1;

    if-nez v2, :cond_3

    instance-of v2, p1, Lv91;

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    new-instance v2, LKc;

    invoke-direct {v2, p1, v0}, LKc;-><init>(LA90;LHG;)V

    move-object p1, v2

    :cond_3
    :goto_1
    new-instance v0, LCv;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, LCv;-><init>(LDv;LyF;)V

    invoke-static {v1}, LHP;->S(LHG;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, p1, v2, v0, p2}, Lth0;->d0(LHG;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_5

    return-object p1

    :cond_4
    invoke-super {p0, p1, p2}, Lwv;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_5

    return-object p1

    :cond_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final e(Lzs1;LyF;)Ljava/lang/Object;
    .locals 1

    new-instance v0, LiQ1;

    invoke-direct {v0, p1}, LiQ1;-><init>(Lzs1;)V

    invoke-virtual {p0, v0, p2}, LDv;->i(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public abstract i(LA90;LyF;)Ljava/lang/Object;
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LDv;->d:Ly90;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-super {p0}, Lwv;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
