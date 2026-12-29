.class public LbB1;
.super LHm;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getModule(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;
    .locals 1

    const-string v0, "OneSignal"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal;

    invoke-direct {p1, p2}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final getReactModuleInfoProvider()LyA1;
    .locals 1

    new-instance v0, LaB1;

    invoke-direct {v0, p0}, LaB1;-><init>(LbB1;)V

    return-object v0
.end method
