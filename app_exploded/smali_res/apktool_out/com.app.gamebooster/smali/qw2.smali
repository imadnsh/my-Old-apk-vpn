.class public final Lqw2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/telephony/TelephonyManager;

.field public final synthetic c:[Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Landroid/telephony/TelephonyManager;[Ljava/lang/Integer;I)V
    .locals 0

    iput p3, p0, Lqw2;->a:I

    iput-object p1, p0, Lqw2;->b:Landroid/telephony/TelephonyManager;

    iput-object p2, p0, Lqw2;->c:[Ljava/lang/Integer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Lqw2;->a:I

    packed-switch v0, :pswitch_data_0

    :try_start_0
    invoke-static {}, Landroid/os/Looper;->prepare()V

    iget-object v0, p0, Lqw2;->b:Landroid/telephony/TelephonyManager;

    new-instance v1, LSj1;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, LSj1;-><init>(Ljava/lang/Object;I)V

    const/16 v2, 0x40

    invoke-virtual {v0, v1, v2}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {}, Landroid/os/Looper;->loop()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_0
    return-void

    :pswitch_0
    :try_start_1
    invoke-static {}, Landroid/os/Looper;->prepare()V

    iget-object v0, p0, Lqw2;->b:Landroid/telephony/TelephonyManager;

    new-instance v1, LSj1;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LSj1;-><init>(Ljava/lang/Object;I)V

    const/high16 v2, 0x100000

    invoke-virtual {v0, v1, v2}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {}, Landroid/os/Looper;->loop()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
