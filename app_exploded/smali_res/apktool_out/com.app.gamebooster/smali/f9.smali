.class public final Lf9;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:LGe0;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:LGe0;


# direct methods
.method public synthetic constructor <init>(LGe0;Ljava/lang/Object;LGe0;III)V
    .locals 0

    iput p6, p0, Lf9;->i:I

    iput-object p1, p0, Lf9;->l:LGe0;

    iput-object p2, p0, Lf9;->m:Ljava/lang/Object;

    iput-object p3, p0, Lf9;->n:LGe0;

    iput p4, p0, Lf9;->j:I

    iput p5, p0, Lf9;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lf9;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lf9;->l:LGe0;

    move-object v1, p1

    check-cast v1, Lkotlin/jvm/functions/Function1;

    iget-object p1, p0, Lf9;->m:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Lh11;

    iget-object p1, p0, Lf9;->n:LGe0;

    move-object v3, p1

    check-cast v3, Lkotlin/jvm/functions/Function1;

    iget p1, p0, Lf9;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget v6, p0, Lf9;->k:I

    invoke-static/range {v1 .. v6}, Lpe0;->b(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v3, p1

    check-cast v3, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lf9;->l:LGe0;

    move-object v0, p1

    check-cast v0, Lte0;

    iget-object p1, p0, Lf9;->m:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LCT;

    iget-object p1, p0, Lf9;->n:LGe0;

    move-object v2, p1

    check-cast v2, LwB;

    iget p1, p0, Lf9;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v4

    iget v5, p0, Lf9;->k:I

    invoke-static/range {v0 .. v5}, LU51;->b(Lte0;LCT;LwB;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
