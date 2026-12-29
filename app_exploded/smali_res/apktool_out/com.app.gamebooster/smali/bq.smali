.class public abstract Lbq;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LO31;

.field public static final b:LO31;

.field public static final c:Li9;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x1

    invoke-static {v0}, Lbq;->c(Z)LO31;

    move-result-object v0

    sput-object v0, Lbq;->a:LO31;

    const/4 v0, 0x0

    invoke-static {v0}, Lbq;->c(Z)LO31;

    move-result-object v0

    sput-object v0, Lbq;->b:LO31;

    sget-object v0, Li9;->e:Li9;

    sput-object v0, Lbq;->c:Li9;

    return-void
.end method

.method public static final a(Lh11;LXB;I)V
    .locals 6

    check-cast p1, LfC;

    const v0, -0xc96ce69

    invoke-virtual {p1, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p2, 0x6

    const/4 v1, 0x2

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p2

    goto :goto_1

    :cond_1
    move v0, p2

    :goto_1
    and-int/lit8 v2, v0, 0x3

    const/4 v3, 0x1

    if-eq v2, v1, :cond_2

    move v1, v3

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    and-int/2addr v0, v3

    invoke-virtual {p1, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-wide v0, p1, LfC;->T:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    invoke-static {p1, p0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v2

    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LTB;->b:LQC;

    invoke-virtual {p1}, LfC;->c0()V

    iget-boolean v5, p1, LfC;->S:Z

    if-eqz v5, :cond_3

    invoke-virtual {p1, v4}, LfC;->k(Lte0;)V

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, LfC;->m0()V

    :goto_3
    sget-object v4, LTB;->f:LAb;

    sget-object v5, Lbq;->c:Li9;

    invoke-static {p1, v5, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {p1, v2, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->h:Li3;

    invoke-static {p1, v2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v2, LTB;->d:LAb;

    invoke-static {p1, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LTB;->g:LAb;

    invoke-static {p1, v0, v1}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p1, v3}, LfC;->p(Z)V

    goto :goto_4

    :cond_4
    invoke-virtual {p1}, LfC;->R()V

    :goto_4
    invoke-virtual {p1}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_5

    new-instance v0, LY8;

    invoke-direct {v0, p0, p2}, LY8;-><init>(Lh11;I)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method

.method public static final b(Ldo1;Leo1;LiX0;LbJ0;IILp7;)V
    .locals 7

    invoke-interface {p2}, LSy0;->t()Ljava/lang/Object;

    move-result-object p2

    instance-of v0, p2, LYp;

    if-eqz v0, :cond_0

    check-cast p2, LYp;

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_2

    iget-object p2, p2, LYp;->a:Lp7;

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, p2

    goto :goto_2

    :cond_2
    :goto_1
    move-object v0, p6

    :goto_2
    iget p2, p1, Leo1;->a:I

    iget p6, p1, Leo1;->b:I

    int-to-long v1, p2

    const/16 p2, 0x20

    shl-long/2addr v1, p2

    int-to-long v3, p6

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    or-long/2addr v1, v3

    int-to-long v3, p4

    shl-long/2addr v3, p2

    int-to-long p4, p5

    and-long/2addr p4, v5

    or-long/2addr v3, p4

    move-object v5, p3

    invoke-interface/range {v0 .. v5}, Lp7;->a(JJLbJ0;)J

    move-result-wide p2

    invoke-static {p0, p1, p2, p3}, Ldo1;->o(Ldo1;Leo1;J)V

    return-void
.end method

.method public static final c(Z)LO31;
    .locals 3

    new-instance v0, LO31;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LO31;-><init>(I)V

    sget-object v1, LyV0;->b:LDn;

    new-instance v2, Leq;

    invoke-direct {v2, p0, v1}, Leq;-><init>(ZLp7;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LyV0;->c:LDn;

    new-instance v2, Leq;

    invoke-direct {v2, p0, v1}, Leq;-><init>(ZLp7;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LyV0;->d:LDn;

    new-instance v2, Leq;

    invoke-direct {v2, p0, v1}, Leq;-><init>(ZLp7;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LyV0;->e:LDn;

    new-instance v2, Leq;

    invoke-direct {v2, p0, v1}, Leq;-><init>(ZLp7;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LyV0;->f:LDn;

    new-instance v2, Leq;

    invoke-direct {v2, p0, v1}, Leq;-><init>(ZLp7;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LyV0;->g:LDn;

    new-instance v2, Leq;

    invoke-direct {v2, p0, v1}, Leq;-><init>(ZLp7;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LyV0;->h:LDn;

    new-instance v2, Leq;

    invoke-direct {v2, p0, v1}, Leq;-><init>(ZLp7;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LyV0;->i:LDn;

    new-instance v2, Leq;

    invoke-direct {v2, p0, v1}, Leq;-><init>(ZLp7;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LyV0;->j:LDn;

    new-instance v2, Leq;

    invoke-direct {v2, p0, v1}, Leq;-><init>(ZLp7;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final d(ZLp7;)LnX0;
    .locals 1

    if-eqz p0, :cond_0

    sget-object v0, Lbq;->a:LO31;

    goto :goto_0

    :cond_0
    sget-object v0, Lbq;->b:LO31;

    :goto_0
    invoke-virtual {v0, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LnX0;

    if-nez v0, :cond_1

    new-instance v0, Leq;

    invoke-direct {v0, p0, p1}, Leq;-><init>(ZLp7;)V

    :cond_1
    return-object v0
.end method
