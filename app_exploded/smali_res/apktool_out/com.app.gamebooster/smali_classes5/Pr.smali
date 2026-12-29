.class public final LPr;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lh11;

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;

.field public final synthetic q:LHe0;


# direct methods
.method public constructor <init>(LbW1;Lh11;ZLPV1;Ls31;LwB;LwB;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LPr;->i:I

    .line 2
    iput-object p1, p0, LPr;->m:Ljava/lang/Object;

    iput-object p2, p0, LPr;->j:Lh11;

    iput-boolean p3, p0, LPr;->k:Z

    iput-object p4, p0, LPr;->n:Ljava/lang/Object;

    iput-object p5, p0, LPr;->o:Ljava/lang/Object;

    iput-object p6, p0, LPr;->p:Ljava/lang/Object;

    iput-object p7, p0, LPr;->q:LHe0;

    iput p8, p0, LPr;->l:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lte0;Lh11;ZLAS1;LKr;LpY0;Lrk1;LHe0;I)V
    .locals 0

    const/4 p6, 0x0

    iput p6, p0, LPr;->i:I

    .line 1
    iput-object p1, p0, LPr;->m:Ljava/lang/Object;

    iput-object p2, p0, LPr;->j:Lh11;

    iput-boolean p3, p0, LPr;->k:Z

    iput-object p4, p0, LPr;->n:Ljava/lang/Object;

    iput-object p5, p0, LPr;->o:Ljava/lang/Object;

    iput-object p7, p0, LPr;->p:Ljava/lang/Object;

    iput-object p8, p0, LPr;->q:LHe0;

    iput p9, p0, LPr;->l:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LPr;->i:I

    move-object v8, p1

    check-cast v8, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p0, LPr;->m:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LbW1;

    iget-object p1, p0, LPr;->n:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LPV1;

    iget-object p1, p0, LPr;->o:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, Ls31;

    iget-object p1, p0, LPr;->p:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, LwB;

    iget-object p1, p0, LPr;->q:LHe0;

    move-object v7, p1

    check-cast v7, LwB;

    iget p1, p0, LPr;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v9

    iget-object v2, p0, LPr;->j:Lh11;

    iget-boolean v3, p0, LPr;->k:Z

    invoke-static/range {v1 .. v9}, LYV1;->b(LbW1;Lh11;ZLPV1;Ls31;LwB;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object p1, p0, LPr;->m:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lte0;

    iget-object p1, p0, LPr;->n:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LAS1;

    iget-object p1, p0, LPr;->o:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LKr;

    iget-object p1, p0, LPr;->p:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, Lrk1;

    iget p1, p0, LPr;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v9

    iget-object v1, p0, LPr;->j:Lh11;

    iget-boolean v2, p0, LPr;->k:Z

    const/4 v5, 0x0

    iget-object v7, p0, LPr;->q:LHe0;

    invoke-static/range {v0 .. v9}, LU51;->a(Lte0;Lh11;ZLAS1;LKr;LpY0;Lrk1;LHe0;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
