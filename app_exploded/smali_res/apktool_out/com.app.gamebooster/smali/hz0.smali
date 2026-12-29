.class public final Lhz0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LpX0;
.implements LTy0;


# instance fields
.field public final synthetic a:LTy0;

.field public final b:LbJ0;


# direct methods
.method public constructor <init>(LTy0;LbJ0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhz0;->a:LTy0;

    iput-object p2, p0, Lhz0;->b:LbJ0;

    return-void
.end method


# virtual methods
.method public final G(F)I
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1}, LcR;->G(F)I

    move-result p1

    return p1
.end method

.method public final I(J)F
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1, p2}, LcR;->I(J)F

    move-result p1

    return p1
.end method

.method public final X(I)F
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1}, LcR;->X(I)F

    move-result p1

    return p1
.end method

.method public final Y(F)F
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1}, LcR;->Y(F)F

    move-result p1

    return p1
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0}, LcR;->d0()F

    move-result v0

    return v0
.end method

.method public final f0(F)F
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1}, LcR;->f0(F)F

    move-result p1

    return p1
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    return v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, Lhz0;->b:LbJ0;

    return-object v0
.end method

.method public final h(F)J
    .locals 2

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1}, LcR;->h(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final i(J)J
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1, p2}, LcR;->i(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final j0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LoX0;
    .locals 1

    const/4 p5, 0x0

    if-gez p1, :cond_0

    move p1, p5

    :cond_0
    if-gez p2, :cond_1

    move p2, p5

    :cond_1
    const/high16 p5, -0x1000000

    and-int v0, p1, p5

    if-nez v0, :cond_2

    and-int/2addr p5, p2

    if-nez p5, :cond_2

    goto :goto_0

    :cond_2
    new-instance p5, Ljava/lang/StringBuilder;

    const-string v0, "Size("

    invoke-direct {p5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " x "

    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") is out of range. Each dimension must be between 0 and 16777215."

    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p5

    invoke-static {p5}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    new-instance p5, Lgz0;

    invoke-direct {p5, p1, p2, p3, p4}, Lgz0;-><init>(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)V

    return-object p5
.end method

.method public final m0(J)J
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1, p2}, LcR;->m0(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final n(J)F
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1, p2}, LcR;->n(J)F

    move-result p1

    return p1
.end method

.method public final u(F)J
    .locals 2

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0, p1}, LcR;->u(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final z()Z
    .locals 1

    iget-object v0, p0, Lhz0;->a:LTy0;

    invoke-interface {v0}, LTy0;->z()Z

    move-result v0

    return v0
.end method
