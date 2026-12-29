.class public final Lwa1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LN91;


# direct methods
.method public constructor <init>(LN91;)V
    .locals 0

    iput-object p1, p0, Lwa1;->i:LN91;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lzn0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lwa1;->i:LN91;

    check-cast p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal$c;

    iget-object p1, p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal$c;->a:Lcom/onesignal/rnonesignalandroid/RNOneSignal;

    :try_start_0
    invoke-static {v0}, LTx1;->g(LN91;)Ljava/util/HashMap;

    move-result-object v0

    invoke-static {v0}, LTx1;->a(Ljava/util/HashMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/onesignal/rnonesignalandroid/NativeOneSignalSpec;->emitOnNotificationClicked(Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "onNotificationClicked"

    invoke-static {p1, v1, v0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->b(Lcom/onesignal/rnonesignalandroid/RNOneSignal;Ljava/lang/String;Lorg/json/JSONException;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
