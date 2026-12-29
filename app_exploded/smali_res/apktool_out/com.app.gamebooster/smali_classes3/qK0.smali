.class public final synthetic LqK0;
.super LHt1;
.source "SourceFile"

# interfaces
.implements LcF0;


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    iput p2, p0, LqK0;->b:I

    move-object p2, p4

    move-object p4, p5

    move-object p5, p6

    move p6, p1

    move-object p1, p0

    invoke-direct/range {p1 .. p6}, LHt1;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final computeReflected()LSD0;
    .locals 1

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->g(LqK0;)LcF0;

    move-result-object v0

    return-object v0
.end method

.method public final get()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LqK0;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Ld02;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Ld02;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Ld02;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Ld02;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final bridge synthetic getGetter()LaF0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LqK0;->getGetter()LbF0;

    move-result-object v0

    return-object v0
.end method

.method public final getGetter()LbF0;
    .locals 1

    .line 2
    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LcF0;

    invoke-interface {v0}, LcF0;->getGetter()LbF0;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/Object;
    .locals 1

    invoke-interface {p0}, LcF0;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
