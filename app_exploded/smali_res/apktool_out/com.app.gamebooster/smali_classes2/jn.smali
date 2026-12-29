.class public final synthetic Ljn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lk92;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lk92;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    iput p3, p0, Ljn;->a:I

    iput-object p1, p0, Ljn;->b:Lk92;

    iput-object p2, p0, Ljn;->c:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Ljn;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LPU;

    iget-object p1, p0, Ljn;->b:Lk92;

    iget-object v0, p1, Lk92;->c:LlX1;

    iget-object v1, p0, Ljn;->c:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1}, LlX1;->add(Ljava/lang/Object;)Z

    new-instance v0, LM8;

    const/4 v2, 0x5

    invoke-direct {v0, v2, p1, v1}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :pswitch_0
    check-cast p1, Le92;

    iget-object v0, p0, Ljn;->b:Lk92;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lk92;->a:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_0
    iget-object v0, p0, Ljn;->c:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
