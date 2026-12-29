.class public final Ldx2;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:[Z


# direct methods
.method public synthetic constructor <init>([ZI)V
    .locals 0

    iput p2, p0, Ldx2;->a:I

    iput-object p1, p0, Ldx2;->b:[Z

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    iget p1, p0, Ldx2;->a:I

    packed-switch p1, :pswitch_data_0

    const-string p1, "resultsUpdated"

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p1

    iget-object p2, p0, Ldx2;->b:[Z

    aput-boolean p1, p2, v0

    return-void

    :pswitch_0
    const-string p1, "resultsUpdated"

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p1

    iget-object p2, p0, Ldx2;->b:[Z

    aput-boolean p1, p2, v0

    return-void

    :pswitch_1
    const/4 p1, 0x0

    const/4 p2, 0x1

    iget-object v0, p0, Ldx2;->b:[Z

    aput-boolean p2, v0, p1

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
