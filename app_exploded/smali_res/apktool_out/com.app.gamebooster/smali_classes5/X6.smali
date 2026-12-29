.class public final LX6;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:LwB;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;LwB;I)V
    .locals 0

    iput p3, p0, LX6;->i:I

    iput-object p1, p0, LX6;->j:Lkotlin/jvm/functions/Function2;

    iput-object p2, p0, LX6;->k:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LX6;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    sget p2, LaL;->b:F

    sget v0, LaL;->c:F

    new-instance v1, LX6;

    iget-object v2, p0, LX6;->k:LwB;

    const/4 v3, 0x2

    iget-object v4, p0, LX6;->j:Lkotlin/jvm/functions/Function2;

    invoke-direct {v1, v4, v2, v3}, LX6;-><init>(Lkotlin/jvm/functions/Function2;LwB;I)V

    const v2, 0x4a02f473    # 2145564.8f

    invoke-static {v2, v1, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v1

    const/16 v2, 0x1b6

    invoke-static {p2, v0, v1, p1, v2}, Ld7;->b(FFLwB;LXB;I)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    and-int/lit8 p2, p2, 0x3

    const/4 v2, 0x2

    if-ne p2, v2, :cond_3

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_4

    :cond_3
    :goto_2
    check-cast p1, LfC;

    const p2, -0x2e760097

    invoke-virtual {p1, p2}, LfC;->Y(I)V

    iget-object p2, p0, LX6;->j:Lkotlin/jvm/functions/Function2;

    if-nez p2, :cond_4

    goto :goto_3

    :cond_4
    invoke-interface {p2, p1, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_3
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    iget-object p2, p0, LX6;->k:LwB;

    invoke-virtual {p2, p1, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_6

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_6

    :cond_6
    :goto_5
    sget p2, Ld7;->c:F

    sget v0, Ld7;->d:F

    new-instance v1, LX6;

    iget-object v2, p0, LX6;->k:LwB;

    const/4 v3, 0x0

    iget-object v4, p0, LX6;->j:Lkotlin/jvm/functions/Function2;

    invoke-direct {v1, v4, v2, v3}, LX6;-><init>(Lkotlin/jvm/functions/Function2;LwB;I)V

    const v2, 0x707b6565

    invoke-static {v2, v1, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v1

    const/16 v2, 0x1b6

    invoke-static {p2, v0, v1, p1, v2}, Ld7;->b(FFLwB;LXB;I)V

    :goto_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    and-int/lit8 p2, p2, 0x3

    const/4 v2, 0x2

    if-ne p2, v2, :cond_8

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_7

    :cond_7
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_9

    :cond_8
    :goto_7
    check-cast p1, LfC;

    const p2, 0x593b88c6

    invoke-virtual {p1, p2}, LfC;->Y(I)V

    iget-object p2, p0, LX6;->j:Lkotlin/jvm/functions/Function2;

    if-nez p2, :cond_9

    goto :goto_8

    :cond_9
    invoke-interface {p2, p1, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_8
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    iget-object p2, p0, LX6;->k:LwB;

    invoke-virtual {p2, p1, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_9
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
