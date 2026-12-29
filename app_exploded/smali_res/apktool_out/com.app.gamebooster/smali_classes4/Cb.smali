.class public final LCb;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;LdC;LtL1;ILandroid/view/View;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LCb;->i:I

    .line 1
    iput-object p1, p0, LCb;->k:Ljava/lang/Object;

    iput-object p2, p0, LCb;->l:Ljava/lang/Object;

    iput-object p3, p0, LCb;->m:Ljava/lang/Object;

    iput-object p4, p0, LCb;->n:Ljava/lang/Object;

    iput p5, p0, LCb;->j:I

    iput-object p6, p0, LCb;->o:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Long;Ljava/lang/Long;LBx0;ILjP1;Ljava/util/Locale;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LCb;->i:I

    .line 2
    iput-object p1, p0, LCb;->k:Ljava/lang/Object;

    iput-object p2, p0, LCb;->l:Ljava/lang/Object;

    iput-object p3, p0, LCb;->m:Ljava/lang/Object;

    iput p4, p0, LCb;->j:I

    iput-object p5, p0, LCb;->n:Ljava/lang/Object;

    iput-object p6, p0, LCb;->o:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    iget v0, p0, LCb;->i:I

    packed-switch v0, :pswitch_data_0

    new-instance v1, LQL;

    iget-object v0, p0, LCb;->k:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/Long;

    iget-object v0, p0, LCb;->l:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/Long;

    iget-object v0, p0, LCb;->m:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LBx0;

    iget-object v0, p0, LCb;->n:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, LjP1;

    iget-object v0, p0, LCb;->o:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, Ljava/util/Locale;

    iget v5, p0, LCb;->j:I

    invoke-direct/range {v1 .. v7}, LQL;-><init>(Ljava/lang/Long;Ljava/lang/Long;LBx0;ILjP1;Ljava/util/Locale;)V

    return-object v1

    :pswitch_0
    new-instance v2, LEn2;

    iget-object v0, p0, LCb;->k:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Landroid/content/Context;

    iget-object v0, p0, LCb;->l:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, LCb;->m:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LdC;

    iget-object v0, p0, LCb;->n:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, LtL1;

    iget-object v0, p0, LCb;->o:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.node.Owner"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v8, v0

    check-cast v8, LJj1;

    iget v7, p0, LCb;->j:I

    invoke-direct/range {v2 .. v8}, LEn2;-><init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;LdC;LtL1;ILJj1;)V

    invoke-virtual {v2}, Lyb;->getLayoutNode()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
