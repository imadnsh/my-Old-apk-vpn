.class public final LVK;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LXK;ILh11;I)V
    .locals 0

    const/4 p4, 0x0

    iput p4, p0, LVK;->i:I

    .line 1
    iput-object p1, p0, LVK;->l:Ljava/lang/Object;

    iput p2, p0, LVK;->k:I

    iput-object p3, p0, LVK;->j:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lh11;ILkotlin/jvm/functions/Function1;I)V
    .locals 0

    const/4 p4, 0x1

    iput p4, p0, LVK;->i:I

    .line 2
    iput-object p1, p0, LVK;->j:Ljava/lang/Object;

    iput p2, p0, LVK;->k:I

    iput-object p3, p0, LVK;->l:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 3
    iput p4, p0, LVK;->i:I

    iput-object p1, p0, LVK;->l:Ljava/lang/Object;

    iput-object p2, p0, LVK;->j:Ljava/lang/Object;

    iput p3, p0, LVK;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LVK;->i:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    packed-switch v0, :pswitch_data_0

    iget-object p2, p0, LVK;->l:Ljava/lang/Object;

    check-cast p2, LF92;

    iget-object v0, p0, LVK;->j:Ljava/lang/Object;

    check-cast v0, LwB;

    iget v1, p0, LVK;->k:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v1

    invoke-static {p2, v0, p1, v1}, LV82;->a(LF92;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object p2, p0, LVK;->l:Ljava/lang/Object;

    check-cast p2, LTK;

    iget-object v0, p0, LVK;->j:Ljava/lang/Object;

    check-cast v0, Lgt;

    iget v1, p0, LVK;->k:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v1

    invoke-static {p2, v0, p1, v1}, LNL;->i(LTK;Lgt;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    iget-object p2, p0, LVK;->j:Ljava/lang/Object;

    check-cast p2, Lh11;

    iget-object v0, p0, LVK;->l:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    const/4 v1, 0x7

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v1

    iget v2, p0, LVK;->k:I

    invoke-static {p2, v2, v0, p1, v1}, LNL;->e(Lh11;ILkotlin/jvm/functions/Function1;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    iget-object p2, p0, LVK;->l:Ljava/lang/Object;

    check-cast p2, LXK;

    iget-object v0, p0, LVK;->j:Ljava/lang/Object;

    check-cast v0, Lh11;

    const/16 v1, 0x1b1

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v1

    iget v2, p0, LVK;->k:I

    invoke-virtual {p2, v0, p1, v2, v1}, LXK;->b(Lh11;LXB;II)V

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
