.class public final LZt0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYs0;


# direct methods
.method public constructor <init>(LYs0;)V
    .locals 0

    iput-object p1, p0, LZt0;->i:LYs0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LHm0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ldt0;

    iget-object v1, p0, LZt0;->i:LYs0;

    invoke-direct {v0, v1}, Ldt0;-><init>(LFm0;)V

    check-cast p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal$b;

    iget-object p1, p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal$b;->a:Lcom/onesignal/rnonesignalandroid/RNOneSignal;

    :try_start_0
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const-string v2, "message"

    iget-object v0, v0, Ldt0;->a:LFm0;

    invoke-static {v0}, LTx1;->c(LFm0;)Ljava/util/HashMap;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v1}, LTx1;->a(Ljava/util/HashMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/onesignal/rnonesignalandroid/NativeOneSignalSpec;->emitOnInAppMessageWillDisplay(Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "onInAppMessageWillDisplay"

    invoke-static {p1, v1, v0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->b(Lcom/onesignal/rnonesignalandroid/RNOneSignal;Ljava/lang/String;Lorg/json/JSONException;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
