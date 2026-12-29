.class public final Lbb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lxb2;

.field public final synthetic k:LXa2;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lxb2;LXa2;II)V
    .locals 0

    iput p4, p0, Lbb2;->i:I

    iput-object p1, p0, Lbb2;->j:Lxb2;

    iput-object p2, p0, Lbb2;->k:LXa2;

    iput p3, p0, Lbb2;->l:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lbb2;->i:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    packed-switch v0, :pswitch_data_0

    iget p2, p0, Lbb2;->l:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, Lbb2;->j:Lxb2;

    iget-object v1, p0, Lbb2;->k:LXa2;

    invoke-static {v0, v1, p1, p2}, Lvb2;->i(Lxb2;LXa2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget p2, p0, Lbb2;->l:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, Lbb2;->j:Lxb2;

    iget-object v1, p0, Lbb2;->k:LXa2;

    invoke-static {v0, v1, p1, p2}, Lvb2;->c(Lxb2;LXa2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    iget p2, p0, Lbb2;->l:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, Lbb2;->j:Lxb2;

    iget-object v1, p0, Lbb2;->k:LXa2;

    invoke-static {v0, v1, p1, p2}, Lvb2;->a(Lxb2;LXa2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
