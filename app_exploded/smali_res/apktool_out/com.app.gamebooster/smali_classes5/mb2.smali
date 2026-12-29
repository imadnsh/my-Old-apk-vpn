.class public final Lmb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lxb2;

.field public final synthetic k:Lh11;

.field public final synthetic l:LXa2;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lh11;Lxb2;LXa2;II)V
    .locals 0

    .line 1
    iput p5, p0, Lmb2;->i:I

    iput-object p1, p0, Lmb2;->k:Lh11;

    iput-object p2, p0, Lmb2;->j:Lxb2;

    iput-object p3, p0, Lmb2;->l:LXa2;

    iput p4, p0, Lmb2;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lxb2;Lh11;LXa2;II)V
    .locals 0

    const/4 p5, 0x1

    iput p5, p0, Lmb2;->i:I

    .line 2
    iput-object p1, p0, Lmb2;->j:Lxb2;

    iput-object p2, p0, Lmb2;->k:Lh11;

    iput-object p3, p0, Lmb2;->l:LXa2;

    iput p4, p0, Lmb2;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lmb2;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, Lmb2;->m:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, Lmb2;->k:Lh11;

    iget-object v1, p0, Lmb2;->j:Lxb2;

    iget-object v2, p0, Lmb2;->l:LXa2;

    invoke-static {v0, v1, v2, p1, p2}, Lvb2;->j(Lh11;Lxb2;LXa2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    const/16 p1, 0x9

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v0, p0, Lmb2;->j:Lxb2;

    iget-object v1, p0, Lmb2;->k:Lh11;

    iget-object v2, p0, Lmb2;->l:LXa2;

    iget v3, p0, Lmb2;->m:I

    invoke-static/range {v0 .. v5}, Lvb2;->g(Lxb2;Lh11;LXa2;ILXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, Lmb2;->m:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, Lmb2;->k:Lh11;

    iget-object v1, p0, Lmb2;->j:Lxb2;

    iget-object v2, p0, Lmb2;->l:LXa2;

    invoke-static {v0, v1, v2, p1, p2}, Lvb2;->d(Lh11;Lxb2;LXa2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
