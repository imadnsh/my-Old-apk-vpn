.class public final synthetic LVw0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LM42;


# direct methods
.method public synthetic constructor <init>(LM42;I)V
    .locals 0

    iput p2, p0, LVw0;->a:I

    iput-object p1, p0, LVw0;->b:LM42;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LVw0;->a:I

    check-cast p1, Lze2;

    packed-switch v0, :pswitch_data_0

    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LM42;

    iget-object p1, p1, LM42;->b:Llt2;

    iget-object v0, p0, LVw0;->b:LM42;

    iput-object p1, v0, LM42;->a:Llt2;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :pswitch_0
    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LM42;

    iget-object v0, p0, LVw0;->b:LM42;

    iget-object v0, v0, LM42;->b:Llt2;

    iget-object v1, p1, LM42;->a:Llt2;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iput-object v0, p1, LM42;->a:Llt2;

    invoke-virtual {p1}, LM42;->r0()V

    :cond_0
    sget-object p1, Lye2;->b:Lye2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
