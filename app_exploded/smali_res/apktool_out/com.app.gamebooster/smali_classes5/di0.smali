.class public final synthetic Ldi0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Ldi0;->a:I

    iput-object p1, p0, Ldi0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    iget v0, p0, Ldi0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ldi0;->b:Ljava/lang/Object;

    check-cast v0, Landroid/net/Uri;

    invoke-static {v0, p1, p2}, Lcom/applovin/impl/v0;->d(Landroid/net/Uri;Landroid/content/DialogInterface;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Ldi0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/t3;

    invoke-static {v0, p1, p2}, Lcom/applovin/impl/t3;->e(Lcom/applovin/impl/t3;Landroid/content/DialogInterface;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, Ldi0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/presenter/b0;

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/presenter/b0;->a(Lcom/vungle/ads/internal/presenter/b0;Landroid/content/DialogInterface;I)V

    return-void

    :pswitch_2
    iget-object p1, p0, Ldi0;->b:Ljava/lang/Object;

    check-cast p1, Lci0;

    iget-object p1, p1, Lci0;->c:LpD;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, LoD;

    const-string p2, "userRejectedGMSUpdate"

    const/16 v0, 0xc

    const/4 v1, 0x1

    invoke-static {p1, p2, v1, v0}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
