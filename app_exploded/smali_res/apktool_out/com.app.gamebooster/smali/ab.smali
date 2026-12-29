.class public final synthetic Lab;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LV31;


# direct methods
.method public synthetic constructor <init>(LV31;I)V
    .locals 0

    iput p2, p0, Lab;->a:I

    iput-object p1, p0, Lab;->b:LV31;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lab;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lab;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcJ1;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lab;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYI0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "Required value was null."

    invoke-static {v0}, Lvw0;->d(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0

    :pswitch_1
    iget-object v0, p0, Lab;->b:LV31;

    sget-object v1, Ls40;->c:Ls40;

    invoke-interface {v0, v1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    iget-object v0, p0, Lab;->b:LV31;

    sget-object v1, Ls40;->a:Ls40;

    invoke-interface {v0, v1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_3
    new-instance v0, LjM0;

    iget-object v1, p0, Lab;->b:LV31;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {v0, v1}, LjM0;-><init>(Lkotlin/jvm/functions/Function1;)V

    return-object v0

    :pswitch_4
    iget-object v0, p0, Lab;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEL0;

    return-object v0

    :pswitch_5
    new-instance v0, LoK0;

    iget-object v1, p0, Lab;->b:LV31;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {v0, v1}, LoK0;-><init>(Lkotlin/jvm/functions/Function1;)V

    return-object v0

    :pswitch_6
    iget-object v0, p0, Lab;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_7
    iget-object v0, p0, Lab;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_8
    iget-object v0, p0, Lab;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_9
    iget-object v0, p0, Lab;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    return-object v0

    :pswitch_a
    iget-object v0, p0, Lab;->b:LV31;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return-object v0

    :pswitch_b
    iget-object v0, p0, Lab;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYI0;

    if-eqz v0, :cond_2

    return-object v0

    :cond_2
    const-string v0, "Required value was null."

    invoke-static {v0}, Lvw0;->d(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0

    :pswitch_c
    iget-object v0, p0, Lab;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYI0;

    if-eqz v0, :cond_3

    return-object v0

    :cond_3
    const-string v0, "Required value was null."

    invoke-static {v0}, Lvw0;->d(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
