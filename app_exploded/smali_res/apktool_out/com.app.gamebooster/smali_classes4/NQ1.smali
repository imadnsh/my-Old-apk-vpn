.class public final synthetic LNQ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LNQ1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LNQ1;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroid/view/View;

    check-cast p2, Landroid/view/View;

    sget-object v0, Lcom/facebook/react/uimanager/ViewGroupManager;->Companion:LHn2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LHn2;->a(Landroid/view/View;)Ljava/lang/Integer;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    invoke-static {p2}, LHn2;->a(Landroid/view/View;)Ljava/lang/Integer;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v0

    :cond_1
    sub-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Laa2;

    check-cast p2, LFG;

    return-object p1

    :pswitch_1
    check-cast p1, LU92;

    check-cast p2, LFG;

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    instance-of p1, p2, LU92;

    if-eqz p1, :cond_3

    move-object p1, p2

    check-cast p1, LU92;

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    :goto_1
    return-object p1

    :pswitch_2
    check-cast p2, LFG;

    instance-of v0, p2, LU92;

    if-eqz v0, :cond_7

    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_4

    check-cast p1, Ljava/lang/Integer;

    goto :goto_2

    :cond_4
    const/4 p1, 0x0

    :goto_2
    const/4 v0, 0x1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_3

    :cond_5
    move p1, v0

    :goto_3
    if-nez p1, :cond_6

    move-object p1, p2

    goto :goto_4

    :cond_6
    add-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    :cond_7
    :goto_4
    return-object p1

    :pswitch_3
    check-cast p1, LLL1;

    check-cast p2, LB82;

    iget-object v0, p2, LB82;->a:Lwd;

    sget-object v1, LPL1;->a:LPH1;

    invoke-static {v0, v1, p1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    iget-wide v1, p2, LB82;->b:J

    new-instance p2, Lv92;

    invoke-direct {p2, v1, v2}, Lv92;-><init>(J)V

    sget-object v1, LPL1;->p:LPH1;

    invoke-static {p2, v1, p1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object p1

    filled-new-array {v0, p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p1

    return-object p1

    :pswitch_4
    check-cast p1, LLL1;

    check-cast p2, Le82;

    iget-object p1, p2, Le82;->a:LKl1;

    invoke-virtual {p1}, LKl1;->h()F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iget-object p2, p2, Le82;->f:LOl1;

    invoke-virtual {p2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LFg1;

    sget-object v0, LFg1;->a:LFg1;

    if-ne p2, v0, :cond_8

    const/4 p2, 0x1

    goto :goto_5

    :cond_8
    const/4 p2, 0x0

    :goto_5
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_5
    check-cast p1, LXD0;

    check-cast p2, Ljava/util/List;

    const-string v0, "clazz"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "types"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LpY0;->d:Lyj1;

    const/4 v1, 0x1

    invoke-static {v0, p2, v1}, LpY0;->H(Lyj1;Ljava/util/List;Z)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, LoP;

    const/4 v2, 0x2

    invoke-direct {v1, p2, v2}, LoP;-><init>(Ljava/util/List;I)V

    invoke-static {p1, v0, v1}, LpY0;->z(LXD0;Ljava/util/ArrayList;Lte0;)LyF0;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-static {p1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object p1

    goto :goto_6

    :cond_9
    const/4 p1, 0x0

    :goto_6
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
