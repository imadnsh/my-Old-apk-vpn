.class public final synthetic LRA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LRA2;->a:I

    iput-object p1, p0, LRA2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LRA2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LRA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/yc;

    invoke-static {v0}, Lcom/ironsource/yc;->Q(Lcom/ironsource/yc;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LRA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/x2;

    invoke-static {v0}, Lcom/vungle/ads/internal/x2;->a(Lcom/vungle/ads/internal/x2;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LRA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/ui/x;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lcom/vungle/ads/internal/ui/x;->a(ZLcom/vungle/ads/internal/ui/x;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
