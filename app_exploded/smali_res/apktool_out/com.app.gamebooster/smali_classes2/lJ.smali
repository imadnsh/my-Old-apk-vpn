.class public final synthetic LlJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILAh0;LJs2;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LlJ;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LlJ;->b:I

    iput-object p2, p0, LlJ;->c:Ljava/lang/Object;

    iput-object p3, p0, LlJ;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/util/ArrayList;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LlJ;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LlJ;->c:Ljava/lang/Object;

    iput-object p3, p0, LlJ;->d:Ljava/lang/Object;

    iput p1, p0, LlJ;->b:I

    return-void
.end method

.method public synthetic constructor <init>(LAh0;ILandroid/graphics/Bitmap;)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    iput v0, p0, LlJ;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlJ;->c:Ljava/lang/Object;

    iput p2, p0, LlJ;->b:I

    iput-object p3, p0, LlJ;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LlJ;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LlJ;->c:Ljava/lang/Object;

    check-cast v0, LAh0;

    iget-object v1, p0, LlJ;->d:Ljava/lang/Object;

    check-cast v1, LJs2;

    check-cast p1, LlK1;

    move-object v6, p2

    check-cast v6, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "$this$Row"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LlK1;->a()Lfh0;

    move-result-object p1

    new-instance p2, LUj0;

    sget-object p3, LLT;->a:LLT;

    invoke-direct {p2, p3}, LUj0;-><init>(LNT;)V

    invoke-interface {p1, p2}, Lfh0;->b(Lfh0;)Lfh0;

    move-result-object v2

    new-instance p1, LqF;

    const/4 p2, 0x2

    invoke-direct {p1, p2, v0, v1}, LqF;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const p2, 0x2e2c971

    invoke-static {p2, p1, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    const/16 v7, 0xc00

    const/4 v8, 0x6

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v2 .. v8}, LLV1;->c(Lfh0;IILwB;LXB;II)V

    new-instance v2, LCa;

    iget p1, p0, LlJ;->b:I

    invoke-direct {v2, p1}, LCa;-><init>(I)V

    const/16 p1, 0x56

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v3

    const/16 v7, 0x30

    const/16 v8, 0x18

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LlJ;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    iget-object v0, p0, LlJ;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    check-cast p1, LcA;

    move-object v5, p2

    check-cast v5, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "$this$Column"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, LE92;

    iget p1, p0, LlJ;->b:I

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LVL;

    sget-object p3, LrJ;->a:Lu80;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_0

    const/4 v2, 0x1

    if-eq p2, v2, :cond_2

    const/4 v2, 0x2

    if-ne p2, v2, :cond_1

    :cond_0
    :goto_1
    move-object v7, p3

    goto :goto_2

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    sget-object p3, LrJ;->c:Lu80;

    goto :goto_1

    :goto_2
    const/16 p2, 0xb

    invoke-static {p2}, LyB2;->E(I)J

    move-result-wide p2

    new-instance v8, LM92;

    invoke-direct {v8, p2, p3}, LM92;-><init>(J)V

    new-instance v9, Lnc0;

    const/16 p2, 0x1f4

    invoke-direct {v9, p2}, Lnc0;-><init>(I)V

    const/4 v10, 0x0

    const/16 v11, 0x78

    move-object v6, v3

    invoke-direct/range {v6 .. v11}, LE92;-><init>(LIz;LM92;Lnc0;LI62;I)V

    const/4 v6, 0x0

    const/16 v7, 0xa

    const/4 v2, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v7}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    const/4 p2, 0x4

    int-to-float p2, p2

    invoke-static {p2}, LsC2;->U(F)Lfh0;

    move-result-object p2

    const/4 p3, 0x0

    invoke-static {p2, v5, p3}, Lbz0;->d(Lfh0;LXB;I)V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVL;

    invoke-static {p1, v5, p3}, LrJ;->b(LVL;LXB;I)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, LlJ;->c:Ljava/lang/Object;

    check-cast v0, LAh0;

    iget-object v1, p0, LlJ;->d:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    check-cast p1, LcA;

    move-object v5, p2

    check-cast v5, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "$this$Column"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p1, 0x50

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v2

    new-instance p1, LmJ;

    iget p2, p0, LlJ;->b:I

    invoke-direct {p1, p2, v1}, LmJ;-><init>(ILandroid/graphics/Bitmap;)V

    const p2, 0x2dfd3070

    invoke-static {p2, p1, v5}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v4

    const/16 v6, 0x180

    const/4 v7, 0x0

    sget-object v3, Lo7;->g:Lo7;

    invoke-static/range {v2 .. v7}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    iget-object p1, v0, LAh0;->a:Ljava/util/Map;

    const-string p2, "ggDays"

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_3

    const-string p1, "GG Days"

    :cond_3
    move-object v2, p1

    sget-object p1, LrJ;->a:Lu80;

    const/4 p2, 0x4

    invoke-static {p1, p2}, LHs2;->c(LIz;I)LE92;

    move-result-object v4

    const/4 v7, 0x0

    const/16 v8, 0xa

    const/4 v3, 0x0

    move-object v6, v5

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    goto/16 :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
