.class public final synthetic LqJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LAh0;


# direct methods
.method public synthetic constructor <init>(LAh0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LqJ;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LqJ;->b:LAh0;

    return-void
.end method

.method public synthetic constructor <init>(LAh0;II)V
    .locals 0

    .line 2
    iput p3, p0, LqJ;->a:I

    iput-object p1, p0, LqJ;->b:LAh0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LqJ;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LqJ;->b:LAh0;

    invoke-static {v0, p1, p2}, LHs2;->a(LAh0;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LqJ;->b:LAh0;

    invoke-static {v0, p1, p2}, LLD1;->e(LAh0;LXB;I)V

    goto :goto_0

    :pswitch_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LqJ;->b:LAh0;

    invoke-static {v0, p1, p2}, LrJ;->d(LAh0;LXB;I)V

    goto :goto_0

    :pswitch_2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_0

    move v0, v3

    goto :goto_1

    :cond_0
    move v0, v2

    :goto_1
    and-int/2addr p2, v3

    move-object v6, p1

    check-cast v6, LfC;

    invoke-virtual {v6, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Ldh0;->a:Ldh0;

    invoke-static {p1}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object p2

    const/16 v0, 0x10

    int-to-float v0, v0

    invoke-static {p2, v0}, Lqh2;->g0(Lfh0;F)Lfh0;

    move-result-object v3

    new-instance p2, LkJ;

    const/4 v1, 0x0

    iget-object v4, p0, LqJ;->b:LAh0;

    invoke-direct {p2, v4, v1}, LkJ;-><init>(LAh0;I)V

    const v1, -0x597b6ac6

    invoke-static {v1, p2, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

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

    int-to-float p2, v2

    new-instance v1, Lpk1;

    invoke-static {p2}, Lqh2;->r0(F)Llk1;

    move-result-object v2

    invoke-static {v0}, Lqh2;->r0(F)Llk1;

    move-result-object v3

    invoke-static {v0}, Lqh2;->r0(F)Llk1;

    move-result-object v0

    invoke-static {p2}, Lqh2;->r0(F)Llk1;

    move-result-object p2

    invoke-direct {v1, v2, v3, v0, p2}, Lpk1;-><init>(Llk1;Llk1;Llk1;Llk1;)V

    invoke-interface {p1, v1}, Lfh0;->b(Lfh0;)Lfh0;

    move-result-object v3

    sget-object v5, LGa2;->c:LwB;

    const/16 v7, 0x180

    const/4 v8, 0x0

    sget-object v4, Lo7;->e:Lo7;

    invoke-static/range {v3 .. v8}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_2

    :cond_1
    invoke-virtual {v6}, LfC;->R()V

    :goto_2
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
