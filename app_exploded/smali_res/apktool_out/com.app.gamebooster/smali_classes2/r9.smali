.class public final Lr9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lr9;->a:I

    iput-object p1, p0, Lr9;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(LYp1;LyF;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, Lr9;->a:I

    const/4 v1, 0x0

    iget-object v2, p0, Lr9;->b:Ljava/lang/Object;

    sget-object v3, LTi2;->a:LTi2;

    packed-switch v0, :pswitch_data_0

    check-cast v2, LB72;

    new-instance v0, LLT0;

    invoke-direct {v0, p1, v2, v1}, LLT0;-><init>(LYp1;LB72;LyF;)V

    invoke-static {v0, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v3

    :goto_0
    if-ne p1, p2, :cond_1

    move-object v3, p1

    :cond_1
    return-object v3

    :pswitch_0
    new-instance v4, LV;

    move-object v6, v2

    check-cast v6, Lh72;

    const/4 v10, 0x0

    const/16 v11, 0xe

    const/4 v5, 0x1

    const-class v7, Lh72;

    const-string v8, "tryShowContextMenu"

    const-string v9, "tryShowContextMenu-k-4lQ0M(J)V"

    invoke-direct/range {v4 .. v11}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    new-instance v0, LZI1;

    invoke-direct {v0, v4, v1}, LZI1;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {p1, v0, p2}, LU51;->n(LYp1;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_2

    goto :goto_1

    :cond_2
    move-object p1, v3

    :goto_1
    if-ne p1, p2, :cond_3

    move-object v3, p1

    :cond_3
    return-object v3

    :pswitch_1
    new-instance v0, LN12;

    check-cast v2, LO12;

    invoke-direct {v0, v2, v1}, LN12;-><init>(LO12;LyF;)V

    invoke-static {p1, v0, p2}, LU51;->n(LYp1;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_4

    move-object v3, p1

    :cond_4
    return-object v3

    :pswitch_2
    new-instance v0, LzP1;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-direct {v0, v2, v1}, LzP1;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    check-cast p1, LZ32;

    invoke-virtual {p1, v0, p2}, LZ32;->r0(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_5

    move-object v3, p1

    :cond_5
    return-object v3

    :pswitch_3
    new-instance v0, LNL0;

    check-cast v2, LXk1;

    invoke-direct {v0, p1, v2, v1}, LNL0;-><init>(LYp1;LXk1;LyF;)V

    invoke-static {v0, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_6

    move-object v3, p1

    :cond_6
    return-object v3

    :pswitch_4
    check-cast v2, Lq82;

    iget-object v0, v2, Lq82;->A:LiV1;

    iget-object v1, v2, Lq82;->z:Lo82;

    invoke-static {p1, v0, v1, p2}, Lje0;->h(LYp1;LiV1;LB72;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_7

    move-object v3, p1

    :cond_7
    return-object v3

    :pswitch_5
    check-cast v2, LtA;

    new-instance v6, LsA;

    const/4 v7, 0x0

    invoke-direct {v6, v2, v7}, LsA;-><init>(LtA;LyF;)V

    new-instance v9, Lk0;

    const/16 v0, 0xf

    invoke-direct {v9, v2, v0}, Lk0;-><init>(Ljava/lang/Object;I)V

    sget-object v0, Lc62;->a:LuW;

    new-instance v4, LX52;

    const/4 v10, 0x0

    move-object v8, v7

    move-object v5, p1

    invoke-direct/range {v4 .. v10}, LX52;-><init>(LYp1;LHe0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v4, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_8

    goto :goto_2

    :cond_8
    move-object p1, v3

    :goto_2
    if-ne p1, p2, :cond_9

    move-object v3, p1

    :cond_9
    return-object v3

    :pswitch_6
    move-object v5, p1

    new-instance p1, Lq9;

    check-cast v2, Ls9;

    invoke-direct {p1, v2, v1}, Lq9;-><init>(Ls9;LyF;)V

    invoke-static {v5, p1, p2}, LU51;->n(LYp1;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_a

    move-object v3, p1

    :cond_a
    return-object v3

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
