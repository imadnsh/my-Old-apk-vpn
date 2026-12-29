.class public final Lbc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lbc;->i:I

    iput-object p1, p0, Lbc;->j:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lbc;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXd2;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    check-cast p2, LfC;

    const p1, 0x38f969d6

    invoke-virtual {p2, p1}, LfC;->Y(I)V

    iget-object p1, p0, Lbc;->j:Ljava/lang/Object;

    check-cast p1, Llf2;

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object p1

    :pswitch_0
    check-cast p1, LpX0;

    check-cast p2, LiX0;

    check-cast p3, LqE;

    iget-wide v0, p3, LqE;->a:J

    invoke-interface {p2, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    iget v0, p2, Leo1;->b:I

    new-instance v1, Le3;

    iget-object v2, p0, Lbc;->j:Ljava/lang/Object;

    check-cast v2, LfF;

    const/16 v3, 0x9

    invoke-direct {v1, v3, p2, v2}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, v0, p2, v1}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
