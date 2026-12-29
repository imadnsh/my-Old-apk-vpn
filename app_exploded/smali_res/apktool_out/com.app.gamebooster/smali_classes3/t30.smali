.class public final synthetic Lt30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:F


# direct methods
.method public synthetic constructor <init>(F)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lt30;->a:F

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, LbW1;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p1, p3, 0x11

    const/16 v0, 0x10

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq p1, v0, :cond_0

    move p1, v2

    goto :goto_0

    :cond_0
    move p1, v1

    :goto_0
    and-int/2addr p3, v2

    check-cast p2, LfC;

    invoke-virtual {p2, p3, p1}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_2

    const/high16 p1, 0x3f800000    # 1.0f

    sget-object p3, Le11;->a:Le11;

    invoke-static {p3, p1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p1

    const/4 v0, 0x6

    int-to-float v0, v0

    invoke-static {p1, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object p1

    const/16 v3, 0x63

    int-to-float v3, v3

    invoke-static {v3}, LTJ1;->a(F)LSJ1;

    move-result-object v4

    invoke-static {p1, v4}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object p1

    const v4, 0x1affffff

    invoke-static {v4}, LyB2;->e(I)J

    move-result-wide v4

    sget-object v6, LeM;->d:Lcl0;

    invoke-static {p1, v4, v5, v6}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object p1

    sget-object v4, LyV0;->b:LDn;

    invoke-static {v1, v4}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v4

    iget-wide v5, p2, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {p2}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {p2, p1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p1

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {p2}, LfC;->c0()V

    iget-boolean v8, p2, LfC;->S:Z

    if-eqz v8, :cond_1

    invoke-virtual {p2, v7}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, LfC;->m0()V

    :goto_1
    sget-object v7, LTB;->f:LAb;

    invoke-static {p2, v4, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {p2, v6, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v5, LTB;->g:LAb;

    invoke-static {p2, v4, v5}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->h:Li3;

    invoke-static {p2, v4}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v4, LTB;->d:LAb;

    invoke-static {p2, p1, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget p1, p0, Lt30;->a:F

    invoke-static {p3, p1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p1

    invoke-static {p1, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object p1

    sget-object p3, LRq;->Companion:LPq;

    const-wide v4, 0xffffc672L

    invoke-static {v4, v5}, LyB2;->f(J)J

    move-result-wide v4

    new-instance v0, Lzz;

    invoke-direct {v0, v4, v5}, Lzz;-><init>(J)V

    const-wide v4, 0xffff003dL

    invoke-static {v4, v5}, LyB2;->f(J)J

    move-result-wide v4

    new-instance v6, Lzz;

    invoke-direct {v6, v4, v5}, Lzz;-><init>(J)V

    filled-new-array {v0, v6}, [Lzz;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/4 v4, 0x0

    const/16 v5, 0xe

    invoke-static {p3, v0, v4, v5}, LPq;->a(LPq;Ljava/util/List;FI)LxO0;

    move-result-object p3

    invoke-static {v3}, LTJ1;->a(F)LSJ1;

    move-result-object v0

    const/4 v3, 0x4

    invoke-static {p1, p3, v0, v3}, LGz0;->y(Lh11;LRq;LAS1;I)Lh11;

    move-result-object p1

    invoke-static {p1, p2, v1}, Lbq;->a(Lh11;LXB;I)V

    invoke-virtual {p2, v2}, LfC;->p(Z)V

    goto :goto_2

    :cond_2
    invoke-virtual {p2}, LfC;->R()V

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
