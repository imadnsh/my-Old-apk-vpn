.class public final LX12;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LY12;


# direct methods
.method public synthetic constructor <init>(LY12;I)V
    .locals 0

    iput p2, p0, LX12;->i:I

    iput-object p1, p0, LX12;->j:LY12;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LX12;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    check-cast p2, LY12;

    iget-object p2, p0, LX12;->j:LY12;

    iget-object v0, p2, LY12;->a:Lb22;

    iget-object v1, p1, Landroidx/compose/ui/node/LayoutNode;->I:LHJ0;

    if-nez v1, :cond_0

    new-instance v1, LHJ0;

    invoke-direct {v1, p1, v0}, LHJ0;-><init>(Landroidx/compose/ui/node/LayoutNode;Lb22;)V

    iput-object v1, p1, Landroidx/compose/ui/node/LayoutNode;->I:LHJ0;

    :cond_0
    iput-object v1, p2, LY12;->b:LHJ0;

    invoke-virtual {p2}, LY12;->a()LHJ0;

    move-result-object p1

    invoke-virtual {p1}, LHJ0;->h()V

    invoke-virtual {p2}, LY12;->a()LHJ0;

    move-result-object p1

    iget-object p2, p1, LHJ0;->c:Lb22;

    if-eq p2, v0, :cond_1

    iput-object v0, p1, LHJ0;->c:Lb22;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LHJ0;->i(Z)V

    iget-object p1, p1, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v0, 0x7

    invoke-static {p1, p2, v0}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    check-cast p2, Lkotlin/jvm/functions/Function2;

    iget-object v0, p0, LX12;->j:LY12;

    invoke-virtual {v0}, LY12;->a()LHJ0;

    move-result-object v0

    iget-object v1, v0, LHJ0;->p:Ljava/lang/String;

    new-instance v2, LEJ0;

    invoke-direct {v2, v0, p2, v1}, LEJ0;-><init>(LHJ0;Lkotlin/jvm/functions/Function2;Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Landroidx/compose/ui/node/LayoutNode;->f0(LnX0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    check-cast p2, LFC;

    iget-object p1, p0, LX12;->j:LY12;

    invoke-virtual {p1}, LY12;->a()LHJ0;

    move-result-object p1

    iput-object p2, p1, LHJ0;->b:LFC;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
