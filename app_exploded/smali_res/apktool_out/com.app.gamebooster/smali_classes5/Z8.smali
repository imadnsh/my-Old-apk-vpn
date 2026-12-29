.class public final synthetic LZ8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LZ8;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LZ8;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LmN0;

    check-cast p2, Ljava/lang/Integer;

    check-cast p3, Ljava/lang/String;

    invoke-static {p1, p2, p3}, Lcom/ironsource/mediationsdk/s;->b(LmN0;Ljava/lang/Integer;Ljava/lang/String;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_0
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

    if-eqz p1, :cond_1

    const/16 p1, 0x12

    int-to-float p1, p1

    sget-object p3, Le11;->a:Le11;

    invoke-static {p3, p1}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object p1

    sget-wide v2, Li30;->g:J

    sget-object p3, LTJ1;->a:LSJ1;

    invoke-static {p1, v2, v3, p3}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object p1

    invoke-static {p1, p2, v1}, Lbq;->a(Lh11;LXB;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LnF;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_3

    move-object v0, p2

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x4

    goto :goto_2

    :cond_2
    const/4 v0, 0x2

    :goto_2
    or-int/2addr p3, v0

    :cond_3
    and-int/lit8 v0, p3, 0x13

    const/16 v1, 0x12

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_4

    move v0, v3

    goto :goto_3

    :cond_4
    move v0, v2

    :goto_3
    and-int/2addr p3, v3

    check-cast p2, LfC;

    invoke-virtual {p2, p3, v0}, LfC;->O(IZ)Z

    move-result p3

    if-eqz p3, :cond_5

    sget-object p3, Le11;->a:Le11;

    sget v0, LpF;->l:F

    const/4 v1, 0x0

    invoke-static {p3, v1, v0, v3}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object p3

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {p3, v0}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p3

    sget v0, LpF;->k:F

    invoke-static {p3, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object p3

    iget-wide v0, p1, LnF;->c:J

    sget-object p1, LeM;->d:Lcl0;

    invoke-static {p3, v0, v1, p1}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object p1

    invoke-static {p1, p2, v2}, Lbq;->a(Lh11;LXB;I)V

    goto :goto_4

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, Lh11;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, LfC;

    const p3, -0x7ec5e7f9

    invoke-virtual {p2, p3}, LfC;->Y(I)V

    sget-object p3, LA92;->a:LYC;

    invoke-virtual {p2, p3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lz92;

    iget-wide v0, p3, Lz92;->a:J

    invoke-virtual {p2, v0, v1}, LfC;->e(J)Z

    move-result p3

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p3, :cond_6

    sget-object p3, LWB;->a:LZ81;

    if-ne v2, p3, :cond_7

    :cond_6
    new-instance v2, La9;

    const/4 p3, 0x0

    invoke-direct {v2, v0, v1, p3}, La9;-><init>(JI)V

    invoke-virtual {p2, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v2, Lkotlin/jvm/functions/Function1;

    sget-object p3, Le11;->a:Le11;

    invoke-static {p3, v2}, Luh0;->s(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p3

    invoke-interface {p1, p3}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
