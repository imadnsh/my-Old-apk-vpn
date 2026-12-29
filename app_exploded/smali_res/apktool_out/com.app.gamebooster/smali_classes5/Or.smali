.class public final LOr;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:J

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:LGe0;


# direct methods
.method public synthetic constructor <init>(JLjava/lang/Object;LGe0;I)V
    .locals 0

    iput p5, p0, LOr;->i:I

    iput-wide p1, p0, LOr;->j:J

    iput-object p3, p0, LOr;->k:Ljava/lang/Object;

    iput-object p4, p0, LOr;->l:LGe0;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LOr;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_1

    move-object p1, v5

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object p1, p0, LOr;->k:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LF92;

    iget-object p1, p0, LOr;->l:LGe0;

    move-object v4, p1

    check-cast v4, Lkotlin/jvm/functions/Function2;

    const/4 v6, 0x0

    iget-wide v1, p0, LOr;->j:J

    invoke-static/range {v1 .. v6}, LS72;->b(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_3

    move-object p1, v4

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, LfC;->R()V

    goto :goto_3

    :cond_3
    :goto_2
    sget-object p1, Lsh2;->a:LD02;

    move-object p2, v4

    check-cast p2, LfC;

    invoke-virtual {p2, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lrh2;

    iget-object v2, p1, Lrh2;->m:LF92;

    new-instance p1, Lb7;

    iget-object p2, p0, LOr;->k:Ljava/lang/Object;

    check-cast p2, Lrk1;

    iget-object v0, p0, LOr;->l:LGe0;

    check-cast v0, LHe0;

    const/4 v1, 0x3

    invoke-direct {p1, v1, p2, v0}, Lb7;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const p2, 0x4f204156

    invoke-static {p2, p1, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0x180

    iget-wide v0, p0, LOr;->j:J

    invoke-static/range {v0 .. v5}, Lrh0;->e(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
