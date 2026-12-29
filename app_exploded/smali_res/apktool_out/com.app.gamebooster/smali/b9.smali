.class public abstract Lb9;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x19

    int-to-float v0, v0

    sput v0, Lb9;->a:F

    const/high16 v1, 0x40000000    # 2.0f

    mul-float/2addr v0, v1

    const v1, 0x401a827a

    div-float/2addr v0, v1

    sput v0, Lb9;->b:F

    return-void
.end method

.method public static final a(Lwd1;Lh11;JLXB;I)V
    .locals 9

    check-cast p4, LfC;

    const v0, 0x69deb1cb

    invoke-virtual {p4, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p4, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x4

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    invoke-virtual {p4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/16 v2, 0x20

    goto :goto_1

    :cond_1
    const/16 v2, 0x10

    :goto_1
    or-int/2addr v0, v2

    or-int/lit16 v0, v0, 0x80

    and-int/lit16 v2, v0, 0x93

    const/16 v3, 0x92

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v2, v3, :cond_2

    move v2, v5

    goto :goto_2

    :cond_2
    move v2, v4

    :goto_2
    and-int/lit8 v3, v0, 0x1

    invoke-virtual {p4, v3, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-virtual {p4}, LfC;->T()V

    and-int/lit8 v2, p5, 0x1

    if-eqz v2, :cond_4

    invoke-virtual {p4}, LfC;->y()Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p4}, LfC;->R()V

    and-int/lit16 v0, v0, -0x381

    goto :goto_4

    :cond_4
    :goto_3
    and-int/lit16 v0, v0, -0x381

    const-wide p2, 0x7fc000007fc00000L    # 2.247117487993712E307

    :goto_4
    invoke-virtual {p4}, LfC;->q()V

    and-int/lit8 v0, v0, 0xe

    if-eq v0, v1, :cond_5

    move v5, v4

    :cond_5
    invoke-virtual {p4}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v5, :cond_6

    sget-object v2, LWB;->a:LZ81;

    if-ne v1, v2, :cond_7

    :cond_6
    new-instance v1, Lk0;

    const/16 v2, 0x8

    invoke-direct {v1, p0, v2}, Lk0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p4, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {p1, v4, v1}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    sget-object v2, LyV0;->c:LDn;

    new-instance v3, LW8;

    invoke-direct {v3, p2, p3, v1}, LW8;-><init>(JLh11;)V

    const v1, -0x628ed1fe

    invoke-static {v1, v3, p4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v1

    or-int/lit16 v0, v0, 0x1b0

    invoke-static {p0, v2, v1, p4, v0}, LCg2;->c(Lwd1;Lp7;LwB;LXB;I)V

    :goto_5
    move-wide v6, p2

    goto :goto_6

    :cond_8
    invoke-virtual {p4}, LfC;->R()V

    goto :goto_5

    :goto_6
    invoke-virtual {p4}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_9

    new-instance v3, LX8;

    move-object v4, p0

    move-object v5, p1

    move v8, p5

    invoke-direct/range {v3 .. v8}, LX8;-><init>(Lwd1;Lh11;JI)V

    iput-object v3, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_9
    return-void
.end method

.method public static final b(Lh11;LXB;II)V
    .locals 5

    check-cast p1, LfC;

    const v0, 0x29616e63

    invoke-virtual {p1, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x1

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    or-int/lit8 v2, p2, 0x6

    goto :goto_1

    :cond_0
    invoke-virtual {p1, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_0

    :cond_1
    move v2, v1

    :goto_0
    or-int/2addr v2, p2

    :goto_1
    and-int/lit8 v3, v2, 0x3

    const/4 v4, 0x1

    if-eq v3, v1, :cond_2

    move v1, v4

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    and-int/2addr v2, v4

    invoke-virtual {p1, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_4

    if-eqz v0, :cond_3

    sget-object p0, Le11;->a:Le11;

    :cond_3
    sget v0, Lb9;->b:F

    sget v1, Lb9;->a:F

    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v0

    new-instance v1, LZ8;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LZ8;-><init>(I)V

    invoke-static {v0, v1}, Luh0;->m(Lh11;LHe0;)Lh11;

    move-result-object v0

    invoke-static {p1, v0}, LGz0;->q(LXB;Lh11;)V

    goto :goto_3

    :cond_4
    invoke-virtual {p1}, LfC;->R()V

    :goto_3
    invoke-virtual {p1}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_5

    new-instance v0, LY8;

    invoke-direct {v0, p0, p2, p3}, LY8;-><init>(Lh11;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method
