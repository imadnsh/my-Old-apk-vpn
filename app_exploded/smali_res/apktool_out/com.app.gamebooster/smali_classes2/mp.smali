.class public final Lmp;
.super LIi;
.source "SourceFile"


# instance fields
.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    .line 1
    iput p4, p0, Lmp;->j:I

    invoke-direct {p0, p1, p2, p3}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V
    .locals 0

    .line 2
    iput p5, p0, Lmp;->j:I

    invoke-direct {p0, p1, p2, p3}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method


# virtual methods
.method public final g([Ljava/lang/Object;Lkt1;Lhg;)V
    .locals 2

    iget v0, p0, Lmp;->j:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LIi;->i:LGe0;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-static {p0, p1, p3}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-interface {p2, p1}, Lkt1;->resolve(Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LIi;->i:LGe0;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-static {p0, p1, p3}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-interface {p2, p1}, Lkt1;->b(I)V

    return-void

    :pswitch_1
    iget-object v0, p0, LIi;->i:LGe0;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-static {p0, p1, p3}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-interface {p2, p1}, Lkt1;->d(F)V

    return-void

    :pswitch_2
    iget-object v0, p0, LIi;->i:LGe0;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-static {p0, p1, p3}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-interface {p2, v0, v1}, Lkt1;->c(D)V

    return-void

    :pswitch_3
    iget-object v0, p0, LIi;->i:LGe0;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-static {p0, p1, p3}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-interface {p2, p1}, Lkt1;->a(Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
