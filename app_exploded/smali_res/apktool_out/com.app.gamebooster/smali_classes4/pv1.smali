.class public final Lpv1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LEo0;
.implements LFo0;


# instance fields
.field public final a:LWl0;

.field public b:LUq2;


# direct methods
.method public constructor <init>(LWl0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lpv1;->a:LWl0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lpv1;->b:LUq2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LUq2;->a(Ljava/lang/Object;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final b(LyF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, Lnv1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lnv1;

    iget v1, v0, Lnv1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lnv1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lnv1;

    invoke-direct {v0, p0, p1}, Lnv1;-><init>(Lpv1;LyF;)V

    :goto_0
    iget-object p1, v0, Lnv1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lnv1;->i:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lnv1;->f:LYE1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LUq2;

    invoke-direct {p1}, LUq2;-><init>()V

    iput-object p1, p0, Lpv1;->b:LUq2;

    new-instance p1, Lcom/amazon/device/messaging/ADM;

    iget-object v2, p0, Lpv1;->a:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v2, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p1, v2}, Lcom/amazon/device/messaging/ADM;-><init>(Landroid/content/Context;)V

    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Lcom/amazon/device/messaging/ADM;->getRegistrationId()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v2, LYE1;->a:Ljava/lang/Object;

    if-eqz v5, :cond_3

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "ADM Already registered with ID:"

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v2, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, LDo0;

    iget-object v0, v2, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    sget-object v1, LK22;->SUBSCRIBED:LK22;

    invoke-direct {p1, v0, v1}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1

    :cond_3
    invoke-virtual {p1}, Lcom/amazon/device/messaging/ADM;->startRegister()V

    new-instance p1, Lov1;

    invoke-direct {p1, v2, p0, v4}, Lov1;-><init>(LYE1;Lpv1;LyF;)V

    iput-object v2, v0, Lnv1;->f:LYE1;

    iput v3, v0, Lnv1;->i:I

    const-wide/16 v5, 0x7530

    invoke-static {v5, v6, p1, v0}, LC90;->l0(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v0, v2

    :goto_1
    iget-object p1, v0, LYE1;->a:Ljava/lang/Object;

    if-eqz p1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "ADM registered with ID:"

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, LDo0;

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    sget-object v1, LK22;->SUBSCRIBED:LK22;

    invoke-direct {p1, v0, v1}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1

    :cond_5
    const-string p1, "com.onesignal.ADMMessageHandler timed out, please check that your have the receiver, service, and your package name matches(NOTE: Case Sensitive) per the OneSignal instructions."

    invoke-static {p1, v4}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, LDo0;

    sget-object v0, LK22;->ERROR:LK22;

    invoke-direct {p1, v4, v0}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1
.end method
