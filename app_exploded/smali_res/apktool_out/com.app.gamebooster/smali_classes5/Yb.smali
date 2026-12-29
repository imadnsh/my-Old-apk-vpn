.class public abstract LYb;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LMY1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x7

    const/4 v2, 0x0

    invoke-static {v2, v1, v0}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v0

    sput-object v0, LYb;->a:LMY1;

    sget-object v0, LOp2;->a:Ljava/lang/Object;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    return-void
.end method

.method public static final a(FLaY;Ljava/lang/String;LXB;I)Ld02;
    .locals 8

    const p4, 0x3c23d70a    # 0.01f

    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    sget-object v0, LYb;->a:LMY1;

    const/4 v1, 0x0

    if-ne p1, v0, :cond_2

    move-object p1, p3

    check-cast p1, LfC;

    const v0, 0x44316d7f

    invoke-virtual {p1, v0}, LfC;->Y(I)V

    invoke-virtual {p1, p4}, LfC;->c(F)Z

    move-result p4

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p4, :cond_0

    sget-object p4, LWB;->a:LZ81;

    if-ne v0, p4, :cond_1

    :cond_0
    const/4 p4, 0x0

    const/4 v0, 0x3

    invoke-static {p4, v0, v3}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v0

    invoke-virtual {p1, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    move-object p4, v0

    check-cast p4, LMY1;

    invoke-virtual {p1, v1}, LfC;->p(Z)V

    move-object v2, p4

    goto :goto_0

    :cond_2
    move-object p4, p3

    check-cast p4, LfC;

    const v0, 0x44331ae5

    invoke-virtual {p4, v0}, LfC;->Y(I)V

    invoke-virtual {p4, v1}, LfC;->p(Z)V

    move-object v2, p1

    :goto_0
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    sget-object v1, Lsh0;->b:Lnf2;

    const/16 v6, 0x6000

    const/4 v7, 0x0

    move-object v4, p2

    move-object v5, p3

    invoke-static/range {v0 .. v7}, LYb;->b(Ljava/lang/Object;Lmf2;Lid;Ljava/lang/Float;Ljava/lang/String;LXB;II)Ld02;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Ljava/lang/Object;Lmf2;Lid;Ljava/lang/Float;Ljava/lang/String;LXB;II)Ld02;
    .locals 7

    and-int/lit8 p4, p7, 0x8

    const/4 p6, 0x0

    if-eqz p4, :cond_0

    move-object p3, p6

    :cond_0
    check-cast p5, LfC;

    invoke-virtual {p5}, LfC;->L()Ljava/lang/Object;

    move-result-object p4

    sget-object p7, LWB;->a:LZ81;

    if-ne p4, p7, :cond_1

    invoke-static {p6}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p4

    invoke-virtual {p5, p4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast p4, LV31;

    invoke-virtual {p5}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, p7, :cond_2

    new-instance v0, LMb;

    invoke-direct {v0, p0, p1, p3}, LMb;-><init>(Ljava/lang/Object;Lmf2;Ljava/lang/Object;)V

    invoke-virtual {p5, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2
    move-object v3, v0

    check-cast v3, LMb;

    invoke-static {p6, p5}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v5

    if-eqz p3, :cond_3

    instance-of p1, p2, LMY1;

    if-eqz p1, :cond_3

    move-object p1, p2

    check-cast p1, LMY1;

    iget-object v0, p1, LMY1;->c:Ljava/lang/Object;

    invoke-static {v0, p3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iget p2, p1, LMY1;->a:F

    iget p1, p1, LMY1;->b:F

    new-instance v0, LMY1;

    invoke-direct {v0, p2, p1, p3}, LMY1;-><init>(FFLjava/lang/Object;)V

    move-object p2, v0

    :cond_3
    invoke-static {p2, p5}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v4

    invoke-virtual {p5}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, p7, :cond_4

    const/4 p1, -0x1

    const/4 p2, 0x6

    invoke-static {p1, p2, p6}, Luh0;->a(IILcr;)Ljr;

    move-result-object p1

    invoke-virtual {p5, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    move-object v2, p1

    check-cast v2, Ltv;

    invoke-virtual {p5, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p5, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    or-int/2addr p1, p2

    invoke-virtual {p5}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p1, :cond_5

    if-ne p2, p7, :cond_6

    :cond_5
    new-instance p2, LV9;

    const/4 p1, 0x2

    invoke-direct {p2, p1, v2, p0}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p5, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    check-cast p2, Lte0;

    invoke-static {p2, p5}, LGz0;->p(Lte0;LXB;)V

    invoke-virtual {p5, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p5, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p5, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p5, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p5}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_7

    if-ne p1, p7, :cond_8

    :cond_7
    new-instance v1, LXb;

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, LXb;-><init>(Ltv;LMb;LV31;LV31;LyF;)V

    invoke-virtual {p5, v1}, LfC;->j0(Ljava/lang/Object;)V

    move-object p1, v1

    :cond_8
    check-cast p1, Lkotlin/jvm/functions/Function2;

    invoke-static {p5, v2, p1}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {p4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ld02;

    if-nez p0, :cond_9

    iget-object p0, v3, LMb;->c:Ljd;

    :cond_9
    return-object p0
.end method
