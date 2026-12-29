.class public final Lcom/onesignal/notifications/services/ADMMessageHandler;
.super Lcom/amazon/device/messaging/ADMMessageHandlerBase;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u000c\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/onesignal/notifications/services/ADMMessageHandler;",
        "Lcom/amazon/device/messaging/ADMMessageHandlerBase;",
        "<init>",
        "()V",
        "Landroid/content/Intent;",
        "intent",
        "LTi2;",
        "onMessage",
        "(Landroid/content/Intent;)V",
        "",
        "newRegistrationId",
        "onRegistered",
        "(Ljava/lang/String;)V",
        "error",
        "onRegistrationError",
        "info",
        "onUnregistered",
        "com.onesignal.notifications"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "ADMMessageHandler"

    invoke-direct {p0, v0}, Lcom/amazon/device/messaging/ADMMessageHandlerBase;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public onMessage(Landroid/content/Intent;)V
    .locals 3

    const-string v0, "intent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/onesignal/notifications/services/ADMMessageHandler;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    sget-object v1, LAe1;->a:LAe1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LAe1;->d()V

    new-instance v1, Lcom/onesignal/notifications/services/ADMMessageHandler$a;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, Lcom/onesignal/notifications/services/ADMMessageHandler$a;-><init>(Landroid/content/Context;Landroid/os/Bundle;LyF;)V

    const/4 p1, 0x1

    invoke-static {v1, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public onRegistered(Ljava/lang/String;)V
    .locals 2

    const-string v0, "newRegistrationId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "ADM registration ID: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, LAe1;->a:LAe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LAe1;->d()V

    new-instance v0, Lcom/onesignal/notifications/services/ADMMessageHandler$b;

    invoke-direct {v0, p1, v1}, Lcom/onesignal/notifications/services/ADMMessageHandler$b;-><init>(Ljava/lang/String;LyF;)V

    const/4 p1, 0x1

    invoke-static {v0, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public onRegistrationError(Ljava/lang/String;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "ADM:onRegistrationError: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string v0, "INVALID_SENDER"

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias."

    invoke-static {p1, v1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    sget-object p1, LAe1;->a:LAe1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LAe1;->d()V

    new-instance p1, Lcom/onesignal/notifications/services/ADMMessageHandler$c;

    invoke-direct {p1, v1}, Lcom/onesignal/notifications/services/ADMMessageHandler$c;-><init>(LyF;)V

    const/4 v0, 0x1

    invoke-static {p1, v0}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public onUnregistered(Ljava/lang/String;)V
    .locals 1

    const-string v0, "info"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "ADM:onUnregistered: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
