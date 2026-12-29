.class public final Lj62;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSc;


# instance fields
.field public final a:Lmm2;

.field public final b:Lmf2;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Lpd;

.field public final f:Lpd;

.field public final g:Lpd;

.field public h:J

.field public i:Lpd;


# direct methods
.method public constructor <init>(Lid;Lmf2;Ljava/lang/Object;Ljava/lang/Object;Lpd;)V
    .locals 0

    invoke-interface {p1, p2}, Lid;->a(Lmf2;)Lmm2;

    move-result-object p1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj62;->a:Lmm2;

    iput-object p2, p0, Lj62;->b:Lmf2;

    iput-object p4, p0, Lj62;->c:Ljava/lang/Object;

    iput-object p3, p0, Lj62;->d:Ljava/lang/Object;

    check-cast p2, Lnf2;

    iget-object p1, p2, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lpd;

    iput-object p1, p0, Lj62;->e:Lpd;

    iget-object p1, p2, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lpd;

    iput-object p2, p0, Lj62;->f:Lpd;

    if-eqz p5, :cond_0

    invoke-static {p5}, LYI;->f(Lpd;)Lpd;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-interface {p1, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lpd;

    invoke-virtual {p1}, Lpd;->c()Lpd;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lj62;->g:Lpd;

    const-wide/16 p1, -0x1

    iput-wide p1, p0, Lj62;->h:J

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lj62;->a:Lmm2;

    invoke-interface {v0}, Lmm2;->a()Z

    move-result v0

    return v0
.end method

.method public final b(J)Lpd;
    .locals 7

    invoke-interface {p0, p1, p2}, LSc;->c(J)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v5, p0, Lj62;->f:Lpd;

    iget-object v6, p0, Lj62;->g:Lpd;

    iget-object v1, p0, Lj62;->a:Lmm2;

    iget-object v4, p0, Lj62;->e:Lpd;

    move-wide v2, p1

    invoke-interface/range {v1 .. v6}, Lmm2;->q(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object p1, p0, Lj62;->i:Lpd;

    if-nez p1, :cond_1

    iget-object p1, p0, Lj62;->f:Lpd;

    iget-object p2, p0, Lj62;->g:Lpd;

    iget-object v0, p0, Lj62;->a:Lmm2;

    iget-object v1, p0, Lj62;->e:Lpd;

    invoke-interface {v0, v1, p1, p2}, Lmm2;->l(Lpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    iput-object p1, p0, Lj62;->i:Lpd;

    :cond_1
    return-object p1
.end method

.method public final d()J
    .locals 4

    iget-wide v0, p0, Lj62;->h:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-gez v0, :cond_0

    iget-object v0, p0, Lj62;->f:Lpd;

    iget-object v1, p0, Lj62;->g:Lpd;

    iget-object v2, p0, Lj62;->a:Lmm2;

    iget-object v3, p0, Lj62;->e:Lpd;

    invoke-interface {v2, v3, v0, v1}, Lmm2;->b(Lpd;Lpd;Lpd;)J

    move-result-wide v0

    iput-wide v0, p0, Lj62;->h:J

    :cond_0
    iget-wide v0, p0, Lj62;->h:J

    return-wide v0
.end method

.method public final e()Lmf2;
    .locals 1

    iget-object v0, p0, Lj62;->b:Lmf2;

    return-object v0
.end method

.method public final f(J)Ljava/lang/Object;
    .locals 7

    invoke-interface {p0, p1, p2}, LSc;->c(J)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v5, p0, Lj62;->f:Lpd;

    iget-object v6, p0, Lj62;->g:Lpd;

    iget-object v1, p0, Lj62;->a:Lmm2;

    iget-object v4, p0, Lj62;->e:Lpd;

    move-wide v2, p1

    invoke-interface/range {v1 .. v6}, Lmm2;->t(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    invoke-virtual {p1}, Lpd;->b()I

    move-result p2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p2, :cond_1

    invoke-virtual {p1, v0}, Lpd;->a(I)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "AnimationVector cannot contain a NaN. "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ". Animation: "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ", playTimeNanos: "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LKq1;->b(Ljava/lang/String;)V

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iget-object p2, p0, Lj62;->b:Lmf2;

    check-cast p2, Lnf2;

    iget-object p2, p2, Lnf2;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_2
    iget-object p1, p0, Lj62;->c:Ljava/lang/Object;

    return-object p1
.end method

.method public final g()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lj62;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "TargetBasedAnimation: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lj62;->d:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lj62;->c:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ",initial velocity: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lj62;->g:Lpd;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", duration: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p0}, LSc;->d()J

    move-result-wide v1

    const-wide/32 v3, 0xf4240

    div-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, " ms,animationSpec: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lj62;->a:Lmm2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
