.class public final Lor0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LCr0;Lfh0;ILCz;II)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lor0;->i:I

    .line 1
    iput-object p1, p0, Lor0;->n:Ljava/lang/Object;

    iput-object p2, p0, Lor0;->j:Ljava/lang/Object;

    iput p3, p0, Lor0;->k:I

    iput-object p4, p0, Lor0;->o:Ljava/lang/Object;

    iput p5, p0, Lor0;->l:I

    iput p6, p0, Lor0;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lh11;ILxb2;ILXa2;I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lor0;->i:I

    .line 2
    iput-object p1, p0, Lor0;->n:Ljava/lang/Object;

    iput p2, p0, Lor0;->k:I

    iput-object p3, p0, Lor0;->j:Ljava/lang/Object;

    iput p4, p0, Lor0;->l:I

    iput-object p5, p0, Lor0;->o:Ljava/lang/Object;

    iput p6, p0, Lor0;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lfh0;LE92;III)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lor0;->i:I

    .line 3
    iput-object p1, p0, Lor0;->n:Ljava/lang/Object;

    iput-object p2, p0, Lor0;->j:Ljava/lang/Object;

    iput-object p3, p0, Lor0;->o:Ljava/lang/Object;

    iput p4, p0, Lor0;->k:I

    iput p5, p0, Lor0;->l:I

    iput p6, p0, Lor0;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lor0;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lor0;->n:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lh11;

    iget-object p1, p0, Lor0;->j:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Lxb2;

    iget-object p1, p0, Lor0;->o:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LXa2;

    iget p1, p0, Lor0;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget v2, p0, Lor0;->k:I

    iget v4, p0, Lor0;->l:I

    invoke-static/range {v1 .. v7}, Lvb2;->o(Lh11;ILxb2;ILXa2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lor0;->n:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Ljava/lang/String;

    iget-object p1, p0, Lor0;->j:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lfh0;

    iget-object p1, p0, Lor0;->o:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LE92;

    iget p1, p0, Lor0;->l:I

    or-int/lit8 v5, p1, 0x1

    iget v6, p0, Lor0;->m:I

    iget v3, p0, Lor0;->k:I

    invoke-static/range {v0 .. v6}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lor0;->n:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, LCr0;

    iget-object p1, p0, Lor0;->j:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lfh0;

    iget-object p1, p0, Lor0;->o:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LCz;

    iget p1, p0, Lor0;->l:I

    or-int/lit8 v5, p1, 0x1

    iget v6, p0, Lor0;->m:I

    iget v2, p0, Lor0;->k:I

    invoke-static/range {v0 .. v6}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
