.class public final Lc7;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Lh11;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LXK;Ljava/lang/Long;ILbL;Lh11;I)V
    .locals 0

    const/4 p6, 0x1

    iput p6, p0, Lc7;->i:I

    .line 1
    iput-object p1, p0, Lc7;->l:Ljava/lang/Object;

    iput-object p2, p0, Lc7;->m:Ljava/lang/Object;

    iput p3, p0, Lc7;->j:I

    iput-object p4, p0, Lc7;->n:Ljava/lang/Object;

    iput-object p5, p0, Lc7;->k:Lh11;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lte0;Lh11;LCT;LwB;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lc7;->i:I

    .line 2
    iput-object p1, p0, Lc7;->l:Ljava/lang/Object;

    iput-object p2, p0, Lc7;->k:Lh11;

    iput-object p3, p0, Lc7;->m:Ljava/lang/Object;

    iput-object p4, p0, Lc7;->n:Ljava/lang/Object;

    iput p5, p0, Lc7;->j:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lc7;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lc7;->l:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LXK;

    iget-object p1, p0, Lc7;->m:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Ljava/lang/Long;

    iget-object p1, p0, Lc7;->n:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LbL;

    const/16 p1, 0x6c01

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget v3, p0, Lc7;->j:I

    iget-object v5, p0, Lc7;->k:Lh11;

    invoke-virtual/range {v1 .. v7}, LXK;->a(Ljava/lang/Long;ILbL;Lh11;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lc7;->l:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lte0;

    iget-object p1, p0, Lc7;->m:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LCT;

    iget-object p1, p0, Lc7;->n:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LwB;

    iget p1, p0, Lc7;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v1, p0, Lc7;->k:Lh11;

    invoke-static/range {v0 .. v5}, Ld7;->d(Lte0;Lh11;LCT;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
