.class public final LPc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lh11;

.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lde2;Lkotlin/jvm/functions/Function1;Lh11;Lo10;LP30;LwB;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LPc;->i:I

    .line 2
    iput-object p1, p0, LPc;->l:Ljava/lang/Object;

    iput-object p2, p0, LPc;->m:Ljava/lang/Object;

    iput-object p3, p0, LPc;->j:Lh11;

    iput-object p4, p0, LPc;->n:Ljava/lang/Object;

    iput-object p5, p0, LPc;->o:Ljava/lang/Object;

    iput-object p6, p0, LPc;->p:Ljava/lang/Object;

    iput p7, p0, LPc;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lh11;Lxb2;LXa2;LnX0;LSJ1;LSJ1;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LPc;->i:I

    .line 1
    iput-object p1, p0, LPc;->j:Lh11;

    iput-object p2, p0, LPc;->l:Ljava/lang/Object;

    iput-object p3, p0, LPc;->m:Ljava/lang/Object;

    iput-object p4, p0, LPc;->n:Ljava/lang/Object;

    iput-object p5, p0, LPc;->o:Ljava/lang/Object;

    iput-object p6, p0, LPc;->p:Ljava/lang/Object;

    iput p7, p0, LPc;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LPc;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, LPc;->l:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Lxb2;

    iget-object p1, p0, LPc;->m:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LXa2;

    iget-object p1, p0, LPc;->n:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LnX0;

    iget-object p1, p0, LPc;->o:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LSJ1;

    iget-object p1, p0, LPc;->p:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, LSJ1;

    iget p1, p0, LPc;->k:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v1, p0, LPc;->j:Lh11;

    invoke-static/range {v1 .. v8}, Lvb2;->f(Lh11;Lxb2;LXa2;LnX0;LSJ1;LSJ1;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, LPc;->l:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lde2;

    iget-object p1, p0, LPc;->m:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lkotlin/jvm/functions/Function1;

    iget-object p1, p0, LPc;->n:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Lo10;

    iget-object p1, p0, LPc;->o:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LP30;

    iget-object p1, p0, LPc;->p:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LwB;

    iget p1, p0, LPc;->k:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-object v2, p0, LPc;->j:Lh11;

    invoke-static/range {v0 .. v7}, Lsh0;->e(Lde2;Lkotlin/jvm/functions/Function1;Lh11;Lo10;LP30;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
