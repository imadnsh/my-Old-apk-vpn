.class public final synthetic LHy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/sdk/controller/l$b;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LHy2;->a:I

    iput-object p1, p0, LHy2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/gc;)V
    .locals 1

    iget v0, p0, LHy2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LHy2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/oc;

    invoke-static {v0, p1}, Lcom/ironsource/oc;->b(Lcom/ironsource/oc;Lcom/ironsource/gc;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LHy2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/sdk/controller/e;

    invoke-static {v0, p1}, Lcom/ironsource/sdk/controller/e;->c(Lcom/ironsource/sdk/controller/e;Lcom/ironsource/gc;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
