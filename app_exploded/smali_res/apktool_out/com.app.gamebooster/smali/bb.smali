.class public final synthetic Lbb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lbb;->a:I

    iput-object p3, p0, Lbb;->b:Ljava/lang/Object;

    iput-object p4, p0, Lbb;->d:Ljava/lang/Object;

    iput-object p5, p0, Lbb;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lbb;->a:I

    iput-object p1, p0, Lbb;->b:Ljava/lang/Object;

    iput-object p2, p0, Lbb;->d:Ljava/lang/Object;

    iput-object p3, p0, Lbb;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lbb;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lbb;->b:Ljava/lang/Object;

    check-cast v0, LVE1;

    iget-object v1, p0, Lbb;->d:Ljava/lang/Object;

    check-cast v1, LlO1;

    iget-object v2, p0, Lbb;->c:Ljava/lang/Object;

    check-cast v2, LiO1;

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, v0, LVE1;->a:F

    sub-float/2addr p1, p2

    invoke-virtual {v1, p1}, LlO1;->d(F)F

    move-result p1

    invoke-virtual {v1, p1}, LlO1;->h(F)J

    move-result-wide p1

    iget-object v2, v2, LiO1;->a:LlO1;

    iget-object v3, v2, LlO1;->k:LFN1;

    const/4 v4, 0x1

    invoke-virtual {v2, v3, p1, p2, v4}, LlO1;->c(LFN1;JI)J

    move-result-wide p1

    invoke-virtual {v1, p1, p2}, LlO1;->g(J)F

    move-result p1

    invoke-virtual {v1, p1}, LlO1;->d(F)F

    move-result p1

    iget p2, v0, LVE1;->a:F

    add-float/2addr p2, p1

    iput p2, v0, LVE1;->a:F

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lbb;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Lbb;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lbb;->c:Ljava/lang/Object;

    check-cast v2, Lte0;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LR81;->c(Ljava/lang/String;Ljava/lang/String;Lte0;LXB;I)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, Lbb;->b:Ljava/lang/Object;

    check-cast v0, LJs2;

    iget-object v1, p0, Lbb;->d:Ljava/lang/Object;

    check-cast v1, LAh0;

    iget-object v2, p0, Lbb;->c:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Bitmap;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LrJ;->g(LJs2;LAh0;Landroid/graphics/Bitmap;LXB;I)V

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, Lbb;->b:Ljava/lang/Object;

    check-cast v0, Lh11;

    iget-object v1, p0, Lbb;->d:Ljava/lang/Object;

    check-cast v1, Lq82;

    iget-object v2, p0, Lbb;->c:Ljava/lang/Object;

    check-cast v2, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p2, 0x181

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LCg2;->b(Lh11;Lq82;LwB;LXB;I)V

    goto :goto_0

    :pswitch_3
    iget-object v0, p0, Lbb;->b:Ljava/lang/Object;

    check-cast v0, Lh11;

    iget-object v1, p0, Lbb;->d:Ljava/lang/Object;

    check-cast v1, LV31;

    iget-object v2, p0, Lbb;->c:Ljava/lang/Object;

    check-cast v2, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v3, p2, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eq v3, v4, :cond_0

    move v3, v6

    goto :goto_1

    :cond_0
    move v3, v5

    :goto_1
    and-int/2addr p2, v6

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v3}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    sget-object v3, LWB;->a:LZ81;

    if-ne p2, v3, :cond_1

    new-instance p2, Lcb;

    const/4 v3, 0x0

    invoke-direct {p2, v1, v3}, Lcb;-><init>(LV31;I)V

    invoke-virtual {p1, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast p2, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, p2}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->b:LDn;

    invoke-static {v6, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    iget-wide v3, p1, LfC;->T:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v3

    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LTB;->b:LQC;

    invoke-virtual {p1}, LfC;->c0()V

    iget-boolean v7, p1, LfC;->S:Z

    if-eqz v7, :cond_2

    invoke-virtual {p1, v4}, LfC;->k(Lte0;)V

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, LfC;->m0()V

    :goto_2
    sget-object v4, LTB;->f:LAb;

    invoke-static {p1, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {p1, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LTB;->g:LAb;

    invoke-static {p1, v0, v1}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->h:Li3;

    invoke-static {p1, v0}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v0, LTB;->d:LAb;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v2, p1, p2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v6}, LfC;->p(Z)V

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
