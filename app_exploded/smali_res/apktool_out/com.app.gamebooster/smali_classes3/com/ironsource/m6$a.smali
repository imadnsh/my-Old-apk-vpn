.class Lcom/ironsource/m6$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/kd;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/m6;->a(Lcom/ironsource/P8;Ljava/lang/String;IILcom/ironsource/kd;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/kd;

.field final synthetic b:Lcom/ironsource/m6;


# direct methods
.method public constructor <init>(Lcom/ironsource/m6;Lcom/ironsource/kd;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ironsource/m6$a;->b:Lcom/ironsource/m6;

    iput-object p2, p0, Lcom/ironsource/m6$a;->a:Lcom/ironsource/kd;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/P8;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ironsource/m6$a;->a:Lcom/ironsource/kd;

    invoke-interface {v0, p1}, Lcom/ironsource/kd;->a(Lcom/ironsource/P8;)V

    .line 2
    :try_start_0
    invoke-static {p0}, Lcom/ironsource/SafeIronSourceIronsourceBridge;->com_ironsource_m6$a$a_jsonObjectInit(Lcom/ironsource/m6$a;)Lcom/ironsource/m6$a$a;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/ironsource/m6$a;->b:Lcom/ironsource/m6;

    invoke-static {v1}, Lcom/ironsource/m6;->a(Lcom/ironsource/m6;)Lcom/ironsource/ic;

    move-result-object v1

    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1, v0}, Lcom/ironsource/ic;->a(Ljava/lang/String;Lorg/json/JSONObject;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 4
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 5
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/P8;Lcom/ironsource/G8;)V
    .locals 1

    .line 6
    iget-object v0, p0, Lcom/ironsource/m6$a;->a:Lcom/ironsource/kd;

    invoke-interface {v0, p1, p2}, Lcom/ironsource/kd;->a(Lcom/ironsource/P8;Lcom/ironsource/G8;)V

    return-void
.end method
