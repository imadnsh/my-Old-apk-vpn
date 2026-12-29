.class public final Lcom/ironsource/f1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;LmN0;Lcom/ironsource/Y8;)Lcom/ironsource/d1;
    .locals 1

    const-string v0, "adUnitId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adFormat"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkConfigService"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    new-instance p1, Lcom/ironsource/d1$a;

    const-string p2, "adUnitId is empty"

    invoke-direct {p1, p2}, Lcom/ironsource/d1$a;-><init>(Ljava/lang/String;)V

    return-object p1

    :cond_0
    invoke-interface {p3}, Lcom/ironsource/Y8;->c()Z

    move-result v0

    if-nez v0, :cond_1

    new-instance p1, Lcom/ironsource/d1$a;

    const-string p2, "SDK is not initialized"

    invoke-direct {p1, p2}, Lcom/ironsource/d1$a;-><init>(Ljava/lang/String;)V

    return-object p1

    :cond_1
    invoke-interface {p3}, Lcom/ironsource/Y8;->a()Lcom/ironsource/mb;

    move-result-object p3

    if-eqz p3, :cond_2

    invoke-virtual {p3, p1, p2}, Lcom/ironsource/mb;->a(Ljava/lang/String;LmN0;)Z

    move-result p1

    const/4 p2, 0x1

    if-ne p1, p2, :cond_2

    sget-object p1, Lcom/ironsource/d1$b;->a:Lcom/ironsource/d1$b;

    return-object p1

    :cond_2
    new-instance p1, Lcom/ironsource/d1$a;

    const-string p2, "Invalid adUnitId"

    invoke-direct {p1, p2}, Lcom/ironsource/d1$a;-><init>(Ljava/lang/String;)V

    return-object p1
.end method
