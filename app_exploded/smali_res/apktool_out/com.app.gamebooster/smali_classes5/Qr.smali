.class public final LQr;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lh11;

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;

.field public final synthetic q:Ljava/lang/Object;

.field public final synthetic r:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LPL;Lh11;LbL;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLTK;II)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LQr;->i:I

    .line 1
    iput-object p1, p0, LQr;->n:Ljava/lang/Object;

    iput-object p2, p0, LQr;->j:Lh11;

    iput-object p3, p0, LQr;->o:Ljava/lang/Object;

    iput-object p4, p0, LQr;->p:Ljava/lang/Object;

    iput-object p5, p0, LQr;->q:Ljava/lang/Object;

    iput-boolean p6, p0, LQr;->k:Z

    iput-object p7, p0, LQr;->r:Ljava/lang/Object;

    iput p8, p0, LQr;->l:I

    iput p9, p0, LQr;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;II)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LQr;->i:I

    .line 2
    iput-object p1, p0, LQr;->n:Ljava/lang/Object;

    iput-object p2, p0, LQr;->j:Lh11;

    iput-boolean p3, p0, LQr;->k:Z

    iput-object p4, p0, LQr;->o:Ljava/lang/Object;

    iput-object p5, p0, LQr;->p:Ljava/lang/Object;

    iput-object p6, p0, LQr;->q:Ljava/lang/Object;

    iput-object p7, p0, LQr;->r:Ljava/lang/Object;

    iput p8, p0, LQr;->l:I

    iput p9, p0, LQr;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget v0, p0, LQr;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v8, p1

    check-cast v8, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, LQr;->n:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LPL;

    iget-object p1, p0, LQr;->o:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LbL;

    iget-object p1, p0, LQr;->p:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Lkotlin/jvm/functions/Function2;

    iget-object p1, p0, LQr;->q:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, Lkotlin/jvm/functions/Function2;

    iget-object p1, p0, LQr;->r:Ljava/lang/Object;

    move-object v7, p1

    check-cast v7, LTK;

    iget p1, p0, LQr;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v9

    iget v10, p0, LQr;->m:I

    iget-object v2, p0, LQr;->j:Lh11;

    iget-boolean v6, p0, LQr;->k:Z

    invoke-static/range {v1 .. v10}, LNL;->b(LPL;Lh11;LbL;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLTK;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, LQr;->n:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lte0;

    iget-object p1, p0, LQr;->o:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LAS1;

    iget-object p1, p0, LQr;->p:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LKr;

    iget-object p1, p0, LQr;->q:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, Lrk1;

    iget-object p1, p0, LQr;->r:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, LHe0;

    iget p1, p0, LQr;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget v9, p0, LQr;->m:I

    iget-object v1, p0, LQr;->j:Lh11;

    iget-boolean v2, p0, LQr;->k:Z

    invoke-static/range {v0 .. v9}, LU51;->f(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
