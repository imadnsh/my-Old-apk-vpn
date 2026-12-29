.class public final synthetic LKa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LEL0;Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .line 2
    const/4 p5, 0x6

    iput p5, p0, LKa;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKa;->d:Ljava/lang/Object;

    iput-object p2, p0, LKa;->e:Ljava/lang/Object;

    iput p3, p0, LKa;->c:I

    iput-object p4, p0, LKa;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lh11;LnF;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    .line 3
    const/4 p4, 0x3

    iput p4, p0, LKa;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKa;->d:Ljava/lang/Object;

    iput-object p2, p0, LKa;->e:Ljava/lang/Object;

    iput-object p3, p0, LKa;->b:Ljava/lang/Object;

    iput p5, p0, LKa;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V
    .locals 0

    .line 4
    iput p5, p0, LKa;->a:I

    iput-object p1, p0, LKa;->d:Ljava/lang/Object;

    iput-object p2, p0, LKa;->e:Ljava/lang/Object;

    iput-object p3, p0, LKa;->b:Ljava/lang/Object;

    iput p4, p0, LKa;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LwB;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LKa;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKa;->b:Ljava/lang/Object;

    iput-object p2, p0, LKa;->d:Ljava/lang/Object;

    iput-object p3, p0, LKa;->e:Ljava/lang/Object;

    iput p4, p0, LKa;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LKa;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    check-cast v0, Lk92;

    iget-object v1, p0, LKa;->e:Ljava/lang/Object;

    check-cast v1, [Ljava/lang/Object;

    iget-object v2, p0, LKa;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, LKa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-virtual {v0, v1, v2, p1, p2}, Lk92;->b([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    check-cast v0, LrL1;

    iget-object v1, p0, LKa;->b:Ljava/lang/Object;

    check-cast v1, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LKa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v2, p0, LKa;->e:Ljava/lang/Object;

    invoke-virtual {v0, v2, v1, p1, p2}, LrL1;->b(Ljava/lang/Object;LwB;LXB;I)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    check-cast v0, LlK1;

    iget-object v1, p0, LKa;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LKa;->b:Ljava/lang/Object;

    check-cast v2, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LKa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LLD1;->c(LlK1;Ljava/lang/String;LwB;LXB;I)V

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    check-cast v0, LXN0;

    iget-object v1, p0, LKa;->e:Ljava/lang/Object;

    check-cast v1, LfO0;

    iget-object v2, p0, LKa;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, LKa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LHP;->f(LXN0;LfO0;Lkotlin/jvm/functions/Function1;LXB;I)V

    goto :goto_0

    :pswitch_3
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    check-cast v0, LCM0;

    iget-object v1, p0, LKa;->b:Ljava/lang/Object;

    check-cast v1, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LKa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v2, p0, LKa;->e:Ljava/lang/Object;

    invoke-virtual {v0, v2, v1, p1, p2}, LCM0;->b(Ljava/lang/Object;LwB;LXB;I)V

    goto :goto_0

    :pswitch_4
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LEL0;

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-object v2, p0, LKa;->e:Ljava/lang/Object;

    iget v3, p0, LKa;->c:I

    iget-object v4, p0, LKa;->b:Ljava/lang/Object;

    invoke-static/range {v1 .. v6}, LIK1;->I(LEL0;Ljava/lang/Object;ILjava/lang/Object;LXB;I)V

    goto/16 :goto_0

    :pswitch_5
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    check-cast v0, Lq72;

    iget-object v1, p0, LKa;->e:Ljava/lang/Object;

    check-cast v1, Lc72;

    iget-object v2, p0, LKa;->b:Ljava/lang/Object;

    check-cast v2, Lte0;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, LKa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LWP;->c(Lq72;Lc72;Lte0;LXB;I)V

    goto/16 :goto_0

    :pswitch_6
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    check-cast v0, LnF;

    iget-object v1, p0, LKa;->e:Ljava/lang/Object;

    check-cast v1, Lh11;

    iget-object v2, p0, LKa;->b:Ljava/lang/Object;

    check-cast v2, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LKa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LtF;->a(LnF;Lh11;LwB;LXB;I)V

    goto/16 :goto_0

    :pswitch_7
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh11;

    iget-object v0, p0, LKa;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LnF;

    iget-object v0, p0, LKa;->b:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lkotlin/jvm/functions/Function1;

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget v6, p0, LKa;->c:I

    invoke-static/range {v1 .. v6}, LtF;->b(Lh11;LnF;Lkotlin/jvm/functions/Function1;LXB;II)V

    goto/16 :goto_0

    :pswitch_8
    iget-object v0, p0, LKa;->b:Ljava/lang/Object;

    check-cast v0, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, LKa;->c:I

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    or-int/lit8 p2, p2, 0x1

    iget-object v1, p0, LKa;->d:Ljava/lang/Object;

    iget-object v2, p0, LKa;->e:Ljava/lang/Object;

    invoke-virtual {v0, v1, v2, p1, p2}, LwB;->d(Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;

    goto/16 :goto_0

    :pswitch_9
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    check-cast v0, Lh11;

    iget-object v1, p0, LKa;->e:Ljava/lang/Object;

    check-cast v1, Ldv1;

    iget-object v2, p0, LKa;->b:Ljava/lang/Object;

    check-cast v2, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LKa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, Lbv2;->b(Lh11;Ldv1;LwB;LXB;I)V

    goto/16 :goto_0

    :pswitch_a
    iget-object v0, p0, LKa;->d:Ljava/lang/Object;

    check-cast v0, Lwd1;

    iget-object v1, p0, LKa;->e:Ljava/lang/Object;

    check-cast v1, Lp7;

    iget-object v2, p0, LKa;->b:Ljava/lang/Object;

    check-cast v2, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LKa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LCg2;->c(Lwd1;Lp7;LwB;LXB;I)V

    goto/16 :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
