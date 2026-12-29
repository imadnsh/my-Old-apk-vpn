.class public final synthetic Lcb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LV31;


# direct methods
.method public synthetic constructor <init>(LV31;I)V
    .locals 0

    iput p2, p0, Lcb;->a:I

    iput-object p1, p0, Lcb;->b:LV31;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lcb;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lsd1;

    iget-object v0, p0, Lcb;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lcb;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, Lcb;->b:LV31;

    check-cast p1, LYI0;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, LYI0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LYI0;->o()J

    move-result-wide v0

    new-instance p1, LGx0;

    invoke-direct {p1, v0, v1}, LGx0;-><init>(J)V

    iget-object v0, p0, Lcb;->b:LV31;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    check-cast p1, Ljava/util/List;

    iget-object v0, p0, Lcb;->b:LV31;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    check-cast p1, LN62;

    iget-boolean v0, p1, LN62;->c:Z

    if-eqz v0, :cond_1

    iget-object p1, p1, LN62;->b:Lwd;

    goto :goto_0

    :cond_1
    iget-object p1, p1, LN62;->a:Lwd;

    :goto_0
    iget-object v0, p0, Lcb;->b:LV31;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_5
    iget-object v0, p0, Lcb;->b:LV31;

    check-cast p1, LYI0;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_6
    iget-object v0, p0, Lcb;->b:LV31;

    check-cast p1, LYI0;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
