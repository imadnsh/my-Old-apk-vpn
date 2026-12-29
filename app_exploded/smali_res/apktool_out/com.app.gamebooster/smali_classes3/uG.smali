.class public final LuG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, LuG;->a:I

    iput-object p2, p0, LuG;->b:Ljava/lang/Object;

    iput-object p3, p0, LuG;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(LYp1;LyF;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LuG;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LuG;->b:Ljava/lang/Object;

    check-cast v0, Lte0;

    new-instance v2, LZV;

    const/4 v1, 0x1

    invoke-direct {v2, v0, v1}, LZV;-><init>(Lte0;I)V

    iget-object v0, p0, LuG;->c:Ljava/lang/Object;

    check-cast v0, Lte0;

    new-instance v4, LZV;

    const/4 v1, 0x2

    invoke-direct {v4, v0, v1}, LZV;-><init>(Lte0;I)V

    const/4 v6, 0x5

    const/4 v3, 0x0

    move-object v1, p1

    move-object v5, p2

    invoke-static/range {v1 .. v6}, Lc62;->d(LYp1;Lkotlin/jvm/functions/Function1;LHe0;Lkotlin/jvm/functions/Function1;LyF;I)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    :goto_0
    return-object p1

    :pswitch_0
    move-object v1, p1

    move-object v5, p2

    new-instance p1, LtG;

    iget-object p2, p0, LuG;->b:Ljava/lang/Object;

    check-cast p2, LB72;

    iget-object v0, p0, LuG;->c:Ljava/lang/Object;

    check-cast v0, Lq82;

    const/4 v2, 0x0

    invoke-direct {p1, v1, p2, v0, v2}, LtG;-><init>(LYp1;LB72;Lq82;LyF;)V

    invoke-static {p1, v5}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    :goto_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
