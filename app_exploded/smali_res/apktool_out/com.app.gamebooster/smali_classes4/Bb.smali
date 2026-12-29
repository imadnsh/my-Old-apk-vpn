.class public final LBb;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lfh0;Lo7;LwB;II)V
    .locals 0

    const/4 p4, 0x1

    iput p4, p0, LBb;->i:I

    .line 1
    iput-object p1, p0, LBb;->k:Ljava/lang/Object;

    iput-object p2, p0, LBb;->l:Ljava/lang/Object;

    iput-object p3, p0, LBb;->m:Ljava/lang/Object;

    iput p5, p0, LBb;->j:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lh11;LGe0;II)V
    .locals 0

    .line 2
    iput p5, p0, LBb;->i:I

    iput-object p1, p0, LBb;->k:Ljava/lang/Object;

    iput-object p2, p0, LBb;->m:Ljava/lang/Object;

    iput-object p3, p0, LBb;->l:Ljava/lang/Object;

    iput p4, p0, LBb;->j:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LBb;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p2, p0, LBb;->k:Ljava/lang/Object;

    check-cast p2, LY12;

    iget-object v0, p0, LBb;->m:Ljava/lang/Object;

    check-cast v0, Lh11;

    iget-object v1, p0, LBb;->l:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function2;

    iget v2, p0, LBb;->j:I

    or-int/lit8 v2, v2, 0x1

    invoke-static {v2}, LCg2;->r0(I)I

    move-result v2

    invoke-static {p2, v0, v1, p1, v2}, Lbv2;->f(LY12;Lh11;Lkotlin/jvm/functions/Function2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v3, p1

    check-cast v3, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, LBb;->k:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lfh0;

    iget-object p1, p0, LBb;->l:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lo7;

    iget-object p1, p0, LBb;->m:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LwB;

    const/16 v4, 0x181

    iget v5, p0, LBb;->j:I

    invoke-static/range {v0 .. v5}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p2, p0, LBb;->k:Ljava/lang/Object;

    check-cast p2, Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, LBb;->m:Ljava/lang/Object;

    check-cast v0, Lh11;

    iget-object v1, p0, LBb;->l:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    iget v2, p0, LBb;->j:I

    or-int/lit8 v2, v2, 0x1

    invoke-static {v2}, LCg2;->r0(I)I

    move-result v2

    invoke-static {p2, v0, v1, p1, v2}, Lpe0;->a(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
