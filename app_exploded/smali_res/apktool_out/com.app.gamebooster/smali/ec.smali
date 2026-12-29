.class public final Lec;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lde2;

.field public final synthetic k:Lh11;

.field public final synthetic l:Lkotlin/jvm/functions/Function1;

.field public final synthetic m:LwB;

.field public final synthetic n:I

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lde2;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LwB;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lec;->i:I

    .line 2
    iput-object p1, p0, Lec;->j:Lde2;

    iput-object p2, p0, Lec;->k:Lh11;

    iput-object p3, p0, Lec;->l:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lec;->o:Ljava/lang/Object;

    iput-object p5, p0, Lec;->m:LwB;

    iput p6, p0, Lec;->n:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lde2;Lh11;Llf2;Lkotlin/jvm/functions/Function1;LwB;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lec;->i:I

    .line 1
    iput-object p1, p0, Lec;->j:Lde2;

    iput-object p2, p0, Lec;->k:Lh11;

    iput-object p3, p0, Lec;->o:Ljava/lang/Object;

    iput-object p4, p0, Lec;->l:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, Lec;->m:LwB;

    iput p6, p0, Lec;->n:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lec;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lec;->o:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Llf2;

    iget p1, p0, Lec;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-object v1, p0, Lec;->j:Lde2;

    iget-object v2, p0, Lec;->k:Lh11;

    iget-object v4, p0, Lec;->l:Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, Lec;->m:LwB;

    invoke-static/range {v1 .. v7}, LC90;->b(Lde2;Lh11;Llf2;Lkotlin/jvm/functions/Function1;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lec;->o:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Lkotlin/jvm/functions/Function1;

    iget p1, p0, Lec;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-object v0, p0, Lec;->j:Lde2;

    iget-object v1, p0, Lec;->k:Lh11;

    iget-object v2, p0, Lec;->l:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, Lec;->m:LwB;

    invoke-static/range {v0 .. v6}, Lfc;->a(Lde2;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
