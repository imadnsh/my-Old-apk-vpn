.class public final LLt0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lat0;


# direct methods
.method public constructor <init>(Lat0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lat0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LLt0;->g:Lat0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LLt0;

    iget-object v1, p0, LLt0;->g:Lat0;

    invoke-direct {v0, v1, p2}, LLt0;-><init>(Lat0;LyF;)V

    iput-object p1, v0, LLt0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LGm0;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LLt0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LLt0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LLt0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LLt0;->f:Ljava/lang/Object;

    check-cast p1, LGm0;

    iget-object v0, p0, LLt0;->g:Lat0;

    check-cast p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal$a;

    iget-object p1, p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal$a;->a:Lcom/onesignal/rnonesignalandroid/RNOneSignal;

    :try_start_0
    invoke-static {v0}, LTx1;->b(Lat0;)Ljava/util/HashMap;

    move-result-object v0

    invoke-static {v0}, LTx1;->a(Ljava/util/HashMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/onesignal/rnonesignalandroid/NativeOneSignalSpec;->emitOnInAppMessageClicked(Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "onInAppMessageClicked"

    invoke-static {p1, v1, v0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->b(Lcom/onesignal/rnonesignalandroid/RNOneSignal;Ljava/lang/String;Lorg/json/JSONException;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
