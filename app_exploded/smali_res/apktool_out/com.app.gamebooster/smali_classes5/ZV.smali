.class public final synthetic LZV;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lte0;


# direct methods
.method public synthetic constructor <init>(Lte0;I)V
    .locals 0

    iput p2, p0, LZV;->a:I

    iput-object p1, p0, LZV;->b:Lte0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LZV;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LcR;

    iget-object p1, p0, LZV;->b:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lsd1;

    return-object p1

    :pswitch_0
    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LZV;->b:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, Lsd1;

    iget-object p1, p0, LZV;->b:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, Lsd1;

    iget-object p1, p0, LZV;->b:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    check-cast p1, Lsd1;

    iget-object p1, p0, LZV;->b:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    check-cast p1, LUp1;

    iget-object p1, p0, LZV;->b:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
