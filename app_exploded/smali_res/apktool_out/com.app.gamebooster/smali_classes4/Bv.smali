.class public final LBv;
.super Lwv;
.source "SourceFile"


# instance fields
.field public final d:LW90;

.field public final e:I


# direct methods
.method public constructor <init>(LW90;ILHG;ILcr;)V
    .locals 0

    invoke-direct {p0, p3, p4, p5}, Lwv;-><init>(LHG;ILcr;)V

    iput-object p1, p0, LBv;->d:LW90;

    iput p2, p0, LBv;->e:I

    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "concurrency="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LBv;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final e(Lzs1;LyF;)Ljava/lang/Object;
    .locals 7

    sget v0, LfQ1;->a:I

    new-instance v3, LeQ1;

    iget v0, p0, LBv;->e:I

    invoke-direct {v3, v0}, LdQ1;-><init>(I)V

    new-instance v5, LiQ1;

    invoke-direct {v5, p1}, LiQ1;-><init>(Lzs1;)V

    invoke-interface {p2}, LyF;->getContext()LHG;

    move-result-object v0

    sget-object v1, LV81;->h:LV81;

    invoke-interface {v0, v1}, LHG;->get(LGG;)LFG;

    move-result-object v0

    move-object v2, v0

    check-cast v2, LZA0;

    new-instance v1, LAv;

    const/4 v6, 0x0

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, LAv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object p1, p0, LBv;->d:LW90;

    invoke-virtual {p1, v1, p2}, LW90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final f(LHG;ILcr;)Lwv;
    .locals 6

    new-instance v0, LBv;

    iget-object v1, p0, LBv;->d:LW90;

    iget v2, p0, LBv;->e:I

    move-object v3, p1

    move v4, p2

    move-object v5, p3

    invoke-direct/range {v0 .. v5}, LBv;-><init>(LW90;ILHG;ILcr;)V

    return-object v0
.end method

.method public final h(LSG;)Lws1;
    .locals 5

    new-instance v0, Lvv;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lvv;-><init>(Lwv;LyF;)V

    sget-object v1, Lcr;->a:Lcr;

    sget-object v2, LVG;->a:LVG;

    const/4 v3, 0x4

    iget v4, p0, Lwv;->b:I

    invoke-static {v4, v3, v1}, Luh0;->a(IILcr;)Ljr;

    move-result-object v1

    iget-object v3, p0, Lwv;->a:LHG;

    invoke-static {p1, v3}, LK8;->T(LSG;LHG;)LHG;

    move-result-object p1

    new-instance v3, Lws1;

    invoke-direct {v3, p1, v1}, Lws1;-><init>(LHG;Ljr;)V

    invoke-virtual {v3, v2, v3, v0}, Lq0;->i0(LVG;Lq0;Lkotlin/jvm/functions/Function2;)V

    return-object v3
.end method
