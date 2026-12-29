.class public final synthetic LW8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lh11;


# direct methods
.method public synthetic constructor <init>(JLh11;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LW8;->a:J

    iput-object p3, p0, LW8;->b:Lh11;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_3

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget-wide v4, p0, LW8;->a:J

    cmp-long p2, v4, v0

    iget-object v6, p0, LW8;->b:Lh11;

    if-eqz p2, :cond_2

    const p2, -0x4a262578

    invoke-virtual {p1, p2}, LfC;->Y(I)V

    invoke-static {v4, v5}, LJV;->b(J)F

    move-result v7

    invoke-static {v4, v5}, LJV;->a(J)F

    move-result v8

    const/4 v10, 0x0

    const/16 v11, 0xc

    const/4 v9, 0x0

    invoke-static/range {v6 .. v11}, Landroidx/compose/foundation/layout/b;->j(Lh11;FFFFI)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->c:LDn;

    invoke-static {v3, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    iget-wide v4, p1, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {p1}, LfC;->c0()V

    iget-boolean v6, p1, LfC;->S:Z

    if-eqz v6, :cond_1

    invoke-virtual {p1, v5}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LfC;->m0()V

    :goto_1
    sget-object v5, LTB;->f:LAb;

    invoke-static {p1, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {p1, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LTB;->g:LAb;

    invoke-static {p1, v0, v1}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->h:Li3;

    invoke-static {p1, v0}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v0, LTB;->d:LAb;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 p2, 0x0

    invoke-static {p2, p1, v3, v2}, Lb9;->b(Lh11;LXB;II)V

    invoke-virtual {p1, v2}, LfC;->p(Z)V

    invoke-virtual {p1, v3}, LfC;->p(Z)V

    goto :goto_2

    :cond_2
    const p2, -0x4a2083ba

    invoke-virtual {p1, p2}, LfC;->Y(I)V

    invoke-static {v6, p1, v3, v3}, Lb9;->b(Lh11;LXB;II)V

    invoke-virtual {p1, v3}, LfC;->p(Z)V

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, LfC;->R()V

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
