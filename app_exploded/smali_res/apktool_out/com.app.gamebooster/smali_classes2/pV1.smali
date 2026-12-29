.class public final LpV1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:J

.field public final synthetic l:LxV1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;JLxV1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LpV1;->i:I

    .line 2
    iput-object p1, p0, LpV1;->j:Lkotlin/jvm/functions/Function2;

    iput-wide p2, p0, LpV1;->k:J

    iput-object p4, p0, LpV1;->l:LxV1;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LxV1;JLkotlin/jvm/functions/Function2;I)V
    .locals 0

    const/4 p5, 0x0

    iput p5, p0, LpV1;->i:I

    .line 1
    iput-object p1, p0, LpV1;->l:LxV1;

    iput-wide p2, p0, LpV1;->k:J

    iput-object p4, p0, LpV1;->j:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LpV1;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_2

    :cond_1
    :goto_0
    sget-object p2, LrV1;->b:LrV1;

    check-cast p1, LfC;

    const v0, 0x227c4e56

    invoke-virtual {p1, v0}, LfC;->Z(I)V

    const v0, -0x20ad3f64

    invoke-virtual {p1, v0}, LfC;->Z(I)V

    iget-object v0, p1, LfC;->a:LG;

    instance-of v0, v0, Lxh;

    if-eqz v0, :cond_3

    invoke-virtual {p1}, LfC;->W()V

    iget-boolean v0, p1, LfC;->S:Z

    if-eqz v0, :cond_2

    invoke-virtual {p1, p2}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, LfC;->m0()V

    :goto_1
    new-instance p2, LJV;

    iget-wide v0, p0, LpV1;->k:J

    invoke-direct {p2, v0, v1}, LJV;-><init>(J)V

    sget-object v0, LgK1;->G:LgK1;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LgK1;->H:LgK1;

    iget-object v0, p0, LpV1;->l:LxV1;

    invoke-static {p1, v0, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 p2, 0x0

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, LpV1;->j:Lkotlin/jvm/functions/Function2;

    invoke-interface {v1, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    invoke-virtual {p1, p2}, LfC;->p(Z)V

    invoke-virtual {p1, p2}, LfC;->p(Z)V

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_3
    invoke-static {}, Lrh0;->B()V

    const/4 p1, 0x0

    throw p1

    :pswitch_0
    move-object v3, p1

    check-cast v3, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object v5, p0, LpV1;->j:Lkotlin/jvm/functions/Function2;

    const/4 v0, 0x1

    iget-wide v1, p0, LpV1;->k:J

    iget-object v4, p0, LpV1;->l:LxV1;

    invoke-static/range {v0 .. v5}, Lgw2;->b(IJLXB;LxV1;Lkotlin/jvm/functions/Function2;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
