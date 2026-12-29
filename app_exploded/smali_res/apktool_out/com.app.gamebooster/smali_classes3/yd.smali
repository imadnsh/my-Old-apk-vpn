.class public final synthetic Lyd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LEL0;ILjava/lang/Object;II)V
    .locals 0

    .line 1
    iput p5, p0, Lyd;->a:I

    iput-object p1, p0, Lyd;->c:Ljava/lang/Object;

    iput p2, p0, Lyd;->b:I

    iput-object p3, p0, Lyd;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lyd;->a:I

    iput-object p1, p0, Lyd;->c:Ljava/lang/Object;

    iput p2, p0, Lyd;->b:I

    iput-object p3, p0, Lyd;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 3
    iput p4, p0, Lyd;->a:I

    iput-object p1, p0, Lyd;->c:Ljava/lang/Object;

    iput-object p2, p0, Lyd;->d:Ljava/lang/Object;

    iput p3, p0, Lyd;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, Lyd;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, Lde2;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, Lyd;->b:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v1, p0, Lyd;->d:Ljava/lang/Object;

    invoke-virtual {v0, v1, p1, p2}, Lde2;->a(Ljava/lang/Object;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, LIk1;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget v1, p0, Lyd;->b:I

    iget-object v2, p0, Lyd;->d:Ljava/lang/Object;

    invoke-virtual {v0, v1, v2, p1, p2}, LIk1;->b(ILjava/lang/Object;LXB;I)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, LkM0;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget v1, p0, Lyd;->b:I

    iget-object v2, p0, Lyd;->d:Ljava/lang/Object;

    invoke-virtual {v0, v1, v2, p1, p2}, LkM0;->b(ILjava/lang/Object;LXB;I)V

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, LEL0;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_0

    move v1, v4

    goto :goto_1

    :cond_0
    move v1, v3

    :goto_1
    and-int/2addr p2, v4

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v1}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_1

    iget p2, p0, Lyd;->b:I

    iget-object v1, p0, Lyd;->d:Ljava/lang/Object;

    invoke-interface {v0, p2, v1, p1, v3}, LEL0;->b(ILjava/lang/Object;LXB;I)V

    goto :goto_2

    :cond_1
    invoke-virtual {p1}, LfC;->R()V

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, LpK0;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget v1, p0, Lyd;->b:I

    iget-object v2, p0, Lyd;->d:Ljava/lang/Object;

    invoke-virtual {v0, v1, v2, p1, p2}, LpK0;->b(ILjava/lang/Object;LXB;I)V

    goto :goto_0

    :pswitch_4
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, LAh0;

    iget-object v1, p0, Lyd;->d:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v2, p2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eq v2, v3, :cond_2

    move v2, v4

    goto :goto_3

    :cond_2
    const/4 v2, 0x0

    :goto_3
    and-int/2addr p2, v4

    move-object v6, p1

    check-cast v6, LfC;

    invoke-virtual {v6, p2, v2}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, Ldh0;->a:Ldh0;

    invoke-static {p1}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object p2

    const/16 v2, 0x10

    int-to-float v2, v2

    invoke-static {p2, v2}, Lqh2;->g0(Lfh0;F)Lfh0;

    move-result-object v3

    new-instance p2, LlJ;

    iget v4, p0, Lyd;->b:I

    invoke-direct {p2, v0, v4, v1}, LlJ;-><init>(LAh0;ILandroid/graphics/Bitmap;)V

    const v0, 0x4f01050e

    invoke-static {v0, p2, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p2

    const/16 v8, 0xc00

    const/4 v9, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x1

    move-object v7, v6

    move-object v6, p2

    invoke-static/range {v3 .. v9}, LLV1;->c(Lfh0;IILwB;LXB;II)V

    move-object v6, v7

    invoke-static {p1}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object p1

    invoke-static {p1, v2}, Lqh2;->g0(Lfh0;F)Lfh0;

    move-result-object v3

    sget-object v5, LGa2;->a:LwB;

    const/16 v7, 0x180

    const/4 v8, 0x0

    sget-object v4, Lo7;->d:Lo7;

    invoke-static/range {v3 .. v8}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_4

    :cond_3
    invoke-virtual {v6}, LfC;->R()V

    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_5
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, [Lfv1;

    iget-object v1, p0, Lyd;->d:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function2;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, Lyd;->b:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, p1, p2}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto/16 :goto_0

    :pswitch_6
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, Lfv1;

    iget-object v1, p0, Lyd;->d:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function2;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, Lyd;->b:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, p1, p2}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto/16 :goto_0

    :pswitch_7
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, LwB;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, Lyd;->b:I

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    or-int/lit8 p2, p2, 0x1

    iget-object v1, p0, Lyd;->d:Ljava/lang/Object;

    invoke-virtual {v0, v1, p1, p2}, LwB;->b(Ljava/lang/Object;LXB;I)Ljava/lang/Object;

    goto/16 :goto_0

    :pswitch_8
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, Lh11;

    iget-object v1, p0, Lyd;->d:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, Lyd;->b:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v1, v0, p1, p2}, LYI;->a(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    goto/16 :goto_0

    :pswitch_9
    iget-object v0, p0, Lyd;->c:Ljava/lang/Object;

    check-cast v0, Lwd;

    iget-object v1, p0, Lyd;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, Lyd;->b:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    invoke-static {v0, v1, p1, p2}, LAd;->a(Lwd;Ljava/util/List;LXB;I)V

    goto/16 :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
