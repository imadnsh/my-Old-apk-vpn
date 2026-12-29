.class public final Lcom/adapty/ui/internal/ui/LoadingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lh11;",
        "modifier",
        "LTi2;",
        "Loading",
        "(Lh11;LXB;II)V",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final Loading(Lh11;LXB;II)V
    .locals 9

    move-object v7, p1

    check-cast v7, LfC;

    const p1, 0x9cec23e

    invoke-virtual {v7, p1}, LfC;->a0(I)LfC;

    and-int/lit8 p1, p3, 0x1

    const/4 v0, 0x2

    if-eqz p1, :cond_0

    or-int/lit8 v1, p2, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v1, p2, 0xe

    if-nez v1, :cond_2

    invoke-virtual {v7, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x4

    goto :goto_0

    :cond_1
    move v1, v0

    :goto_0
    or-int/2addr v1, p2

    goto :goto_1

    :cond_2
    move v1, p2

    :goto_1
    and-int/lit8 v1, v1, 0xb

    if-ne v1, v0, :cond_4

    invoke-virtual {v7}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v7}, LfC;->R()V

    goto/16 :goto_7

    :cond_4
    :goto_2
    sget-object v0, Le11;->a:Le11;

    if-eqz p1, :cond_5

    move-object p0, v0

    :cond_5
    sget-object p1, LyV0;->f:LDn;

    sget-object v1, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-interface {p0, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    sget-object v2, Lcom/adapty/ui/internal/ui/LoadingKt$Loading$1;->INSTANCE:Lcom/adapty/ui/internal/ui/LoadingKt$Loading$1;

    const/4 v3, 0x6

    invoke-static {v1, v2, v3}, Ls81;->q(Lh11;Lte0;I)Lh11;

    move-result-object v1

    const-wide v2, 0x80000000L

    invoke-static {v2, v3}, LyB2;->f(J)J

    move-result-wide v2

    sget-object v4, LeM;->d:Lcl0;

    invoke-static {v1, v2, v3, v4}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v2, p1}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p1

    iget-wide v2, v7, LfC;->T:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v3

    invoke-static {v7, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LTB;->b:LQC;

    invoke-virtual {v7}, LfC;->c0()V

    iget-boolean v5, v7, LfC;->S:Z

    if-eqz v5, :cond_6

    invoke-virtual {v7, v4}, LfC;->k(Lte0;)V

    goto :goto_3

    :cond_6
    invoke-virtual {v7}, LfC;->m0()V

    :goto_3
    sget-object v4, LTB;->f:LAb;

    invoke-static {v7, p1, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p1, LTB;->e:LAb;

    invoke-static {v7, v3, p1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p1, LTB;->g:LAb;

    iget-boolean v3, v7, LfC;->S:Z

    if-nez v3, :cond_7

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    :cond_7
    invoke-static {v2, v7, v2, p1}, LLz;->s(ILfC;ILAb;)V

    :cond_8
    sget-object p1, LTB;->d:LAb;

    invoke-static {v7, v1, p1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p1, LP8;->b:LD02;

    invoke-virtual {v7, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LWB;->a:LZ81;

    if-ne v1, v2, :cond_a

    invoke-static {p1}, Lcom/adapty/ui/internal/utils/UtilsKt;->getProgressCustomColorOrNull(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-static {p1}, LyB2;->e(I)J

    move-result-wide v1

    new-instance p1, Lzz;

    invoke-direct {p1, v1, v2}, Lzz;-><init>(J)V

    :goto_4
    move-object v1, p1

    goto :goto_5

    :cond_9
    const/4 p1, 0x0

    goto :goto_4

    :goto_5
    invoke-virtual {v7, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    check-cast v1, Lzz;

    const/16 p1, 0x40

    int-to-float p1, p1

    invoke-static {v0, p1}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v0

    if-eqz v1, :cond_b

    iget-wide v1, v1, Lzz;->a:J

    goto :goto_6

    :cond_b
    sget p1, LKs1;->a:F

    sget p1, LOs1;->a:F

    const/16 p1, 0x1a

    invoke-static {v7, p1}, LMz;->c(LXB;I)J

    move-result-wide v1

    :goto_6
    const/4 v6, 0x0

    const/4 v8, 0x6

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    invoke-static/range {v0 .. v8}, LNs1;->a(Lh11;JFJILXB;I)V

    const/4 p1, 0x1

    invoke-virtual {v7, p1}, LfC;->p(Z)V

    :goto_7
    invoke-virtual {v7}, LfC;->r()LND1;

    move-result-object p1

    if-nez p1, :cond_c

    return-void

    :cond_c
    new-instance v0, Lcom/adapty/ui/internal/ui/LoadingKt$Loading$3;

    invoke-direct {v0, p0, p2, p3}, Lcom/adapty/ui/internal/ui/LoadingKt$Loading$3;-><init>(Lh11;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method
