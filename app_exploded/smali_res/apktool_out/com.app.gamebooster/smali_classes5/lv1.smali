.class public final Llv1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/adjust/sdk/PurchaseVerificationHandler;


# direct methods
.method public synthetic constructor <init>(Lcom/adjust/sdk/PurchaseVerificationHandler;I)V
    .locals 0

    iput p2, p0, Llv1;->a:I

    iput-object p1, p0, Llv1;->b:Lcom/adjust/sdk/PurchaseVerificationHandler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, Llv1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Llv1;->b:Lcom/adjust/sdk/PurchaseVerificationHandler;

    invoke-static {v0}, Lcom/adjust/sdk/PurchaseVerificationHandler;->a(Lcom/adjust/sdk/PurchaseVerificationHandler;)V

    invoke-static {v0}, Lcom/adjust/sdk/PurchaseVerificationHandler;->b(Lcom/adjust/sdk/PurchaseVerificationHandler;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Llv1;->b:Lcom/adjust/sdk/PurchaseVerificationHandler;

    invoke-static {v0}, Lcom/adjust/sdk/PurchaseVerificationHandler;->c(Lcom/adjust/sdk/PurchaseVerificationHandler;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
