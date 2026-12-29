.class public Lcom/onesignal/rnonesignalandroid/RNOneSignal;
.super Lcom/onesignal/rnonesignalandroid/NativeOneSignalSpec;
.source "SourceFile"

# interfaces
.implements LHo0;
.implements Leo0;
.implements Lpp0;
.implements LEn0;


# static fields
.field private static final LOCATION_MODULE_NOT_AVAILABLE:Ljava/lang/String; = "OneSignal location module is not available. Add the location dependency to use OneSignal.Location."

.field public static final NAME:Ljava/lang/String; = "OneSignal"

.field private static currentInstance:Lcom/onesignal/rnonesignalandroid/RNOneSignal;


# instance fields
.field private hasAddedInAppMessageClickListener:Z

.field private hasAddedInAppMessageLifecycleListener:Z

.field private hasAddedNotificationClickListener:Z

.field private hasAddedNotificationForegroundListener:Z

.field private hasSetPermissionObserver:Z

.field private hasSetPushSubscriptionObserver:Z

.field private hasSetUserStateObserver:Z

.field private final notificationWillDisplayCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LTn0;",
            ">;"
        }
    .end annotation
.end field

.field private oneSignalInitDone:Z

.field private final rnInAppClickListener:LGm0;

.field private final rnInAppLifecycleListener:LHm0;

.field private final rnNotificationClickListener:Lzn0;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    invoke-direct {p0, p1}, Lcom/onesignal/rnonesignalandroid/NativeOneSignalSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPermissionObserver:Z

    iput-boolean p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPushSubscriptionObserver:Z

    iput-boolean p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetUserStateObserver:Z

    invoke-static {}, LxM;->m()Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->notificationWillDisplayCache:Ljava/util/Map;

    iput-boolean p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationForegroundListener:Z

    iput-boolean p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageLifecycleListener:Z

    iput-boolean p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationClickListener:Z

    iput-boolean p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageClickListener:Z

    new-instance p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal$a;

    invoke-direct {p1, p0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal$a;-><init>(Lcom/onesignal/rnonesignalandroid/RNOneSignal;)V

    iput-object p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->rnInAppClickListener:LGm0;

    new-instance p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal$b;

    invoke-direct {p1, p0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal$b;-><init>(Lcom/onesignal/rnonesignalandroid/RNOneSignal;)V

    iput-object p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->rnInAppLifecycleListener:LHm0;

    new-instance p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal$c;

    invoke-direct {p1, p0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal$c;-><init>(Lcom/onesignal/rnonesignalandroid/RNOneSignal;)V

    iput-object p1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->rnNotificationClickListener:Lzn0;

    sget-object p1, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->currentInstance:Lcom/onesignal/rnonesignalandroid/RNOneSignal;

    if-eqz p1, :cond_0

    if-eq p1, p0, :cond_0

    invoke-direct {p1}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->removeObservers()V

    :cond_0
    sput-object p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->currentInstance:Lcom/onesignal/rnonesignalandroid/RNOneSignal;

    return-void
.end method

.method public static synthetic a(Lcom/facebook/react/bridge/Promise;LGF;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->lambda$requestNotificationPermission$0(Lcom/facebook/react/bridge/Promise;LGF;)V

    return-void
.end method

.method public static bridge synthetic b(Lcom/onesignal/rnonesignalandroid/RNOneSignal;Ljava/lang/String;Lorg/json/JSONException;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->logJSONException(Ljava/lang/String;Lorg/json/JSONException;)V

    return-void
.end method

.method private static lambda$requestNotificationPermission$0(Lcom/facebook/react/bridge/Promise;LGF;)V
    .locals 1

    iget-boolean v0, p1, LGF;->a:Z

    if-eqz v0, :cond_0

    iget-object p1, p1, LGF;->b:Ljava/lang/Object;

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    iget-object p1, p1, LGF;->c:Ljava/lang/Throwable;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;)V

    return-void
.end method

.method private logJSONException(Ljava/lang/String;Lorg/json/JSONException;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Failed to serialize payload for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p2}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private logLocationModuleNotAvailable(Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "OneSignal location module is not available. Add the location dependency to use OneSignal.Location."

    invoke-static {v0, p1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private removeObservers()V
    .locals 3

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->oneSignalInitDone:Z

    if-nez v0, :cond_0

    const-string v0, "OneSignal React-Native SDK not initialized yet. Could not remove observers."

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->removePermissionObserver()V

    invoke-direct {p0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->removePushSubscriptionObserver()V

    invoke-direct {p0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->removeUserStateObserver()V

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageClickListener:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    iget-object v2, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->rnInAppClickListener:LGm0;

    invoke-interface {v0, v2}, LJm0;->d(LGm0;)V

    iput-boolean v1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageClickListener:Z

    :cond_1
    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageLifecycleListener:Z

    if-eqz v0, :cond_2

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    iget-object v2, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->rnInAppLifecycleListener:LHm0;

    invoke-interface {v0, v2}, LJm0;->b(LHm0;)V

    iput-boolean v1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageLifecycleListener:Z

    :cond_2
    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationClickListener:Z

    if-eqz v0, :cond_3

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    iget-object v2, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->rnNotificationClickListener:Lzn0;

    invoke-interface {v0, v2}, LUn0;->a(Lzn0;)V

    iput-boolean v1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationClickListener:Z

    :cond_3
    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationForegroundListener:Z

    if-eqz v0, :cond_4

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0, p0}, LUn0;->b(Lcom/onesignal/rnonesignalandroid/RNOneSignal;)V

    iput-boolean v1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationForegroundListener:Z

    :cond_4
    return-void
.end method

.method private removePermissionObserver()V
    .locals 1

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPermissionObserver:Z

    if-eqz v0, :cond_0

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0, p0}, LUn0;->i(Lcom/onesignal/rnonesignalandroid/RNOneSignal;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPermissionObserver:Z

    :cond_0
    return-void
.end method

.method private removePushSubscriptionObserver()V
    .locals 1

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPushSubscriptionObserver:Z

    if-eqz v0, :cond_0

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    invoke-virtual {v0}, LOk2;->b()LGo0;

    move-result-object v0

    check-cast v0, LAv1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LAv1;->b:LF20;

    invoke-virtual {v0, p0}, LF20;->e(Ljava/lang/Object;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPushSubscriptionObserver:Z

    :cond_0
    return-void
.end method

.method private removeUserStateObserver()V
    .locals 1

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetUserStateObserver:Z

    if-eqz v0, :cond_0

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    iget-object v0, v0, LOk2;->f:LF20;

    invoke-virtual {v0, p0}, LF20;->e(Ljava/lang/Object;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetUserStateObserver:Z

    :cond_0
    return-void
.end method


# virtual methods
.method public addAlias(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    const-string v1, "label"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "id"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "setAlias(label: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ", id: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string p2, "Cannot add empty alias"

    invoke-static {p1, p2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_0
    const-string v1, "onesignal_id"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string p2, "Cannot add \'onesignal_id\' alias"

    invoke-static {p1, p2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-virtual {v0}, LOk2;->d()LKq0;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, LYV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public addAliases(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    invoke-static {p1}, LTx1;->k(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;

    move-result-object p1

    check-cast v0, LOk2;

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "addAliases(aliases: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-nez v3, :cond_1

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string v0, "Cannot add empty alias"

    invoke-static {p1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    const-string v3, "onesignal_id"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string v0, "Cannot add \'onesignal_id\' alias"

    invoke-static {p1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_2
    invoke-virtual {p1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-virtual {v0}, LOk2;->d()LKq0;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v2, v3, v1}, LYV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    return-void
.end method

.method public addEmail(Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    const-string v1, "email"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "addEmail(email: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    sget-object v1, Laf1;->a:Laf1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Laf1;->b(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v0, LfS0;->ERROR:LfS0;

    const-string v1, "Cannot add invalid email address as subscription: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, v0, LOk2;->a:Lip0;

    check-cast v0, Lw22;

    sget-object v1, LL22;->EMAIL:LL22;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Lw22;->a(LL22;Ljava/lang/String;LK22;)V

    return-void
.end method

.method public addInAppMessageClickListener()V
    .locals 2

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageClickListener:Z

    if-nez v0, :cond_0

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    iget-object v1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->rnInAppClickListener:LGm0;

    invoke-interface {v0, v1}, LJm0;->t(LGm0;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageClickListener:Z

    :cond_0
    return-void
.end method

.method public addInAppMessagesLifecycleListener()V
    .locals 2

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageLifecycleListener:Z

    if-nez v0, :cond_0

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    iget-object v1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->rnInAppLifecycleListener:LHm0;

    invoke-interface {v0, v1}, LJm0;->s(LHm0;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedInAppMessageLifecycleListener:Z

    :cond_0
    return-void
.end method

.method public addNotificationClickListener()V
    .locals 2

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationClickListener:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    iget-object v1, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->rnNotificationClickListener:Lzn0;

    invoke-interface {v0, v1}, LUn0;->e(Lzn0;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationClickListener:Z

    return-void
.end method

.method public addNotificationForegroundLifecycleListener()V
    .locals 1

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationForegroundListener:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0, p0}, LUn0;->d(Lcom/onesignal/rnonesignalandroid/RNOneSignal;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationForegroundListener:Z

    return-void
.end method

.method public addOutcome(Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lre1;->f()Lap0;

    move-result-object v0

    check-cast v0, LqR1;

    const-string v1, "name"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "sendOutcome(name: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    new-instance v1, LnR1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, LnR1;-><init>(LqR1;Ljava/lang/String;LyF;)V

    const/4 p1, 0x1

    invoke-static {v1, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public addOutcomeWithValue(Ljava/lang/String;D)V
    .locals 3

    invoke-static {}, Lre1;->f()Lap0;

    move-result-object v0

    double-to-float p2, p2

    check-cast v0, LqR1;

    const-string p3, "name"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p3, LfS0;->DEBUG:LfS0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "sendOutcomeWithValue(name: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", value: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const/16 v2, 0x29

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p3, v1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    new-instance p3, LoR1;

    const/4 v1, 0x0

    invoke-direct {p3, v0, p1, p2, v1}, LoR1;-><init>(LqR1;Ljava/lang/String;FLyF;)V

    const/4 p1, 0x1

    invoke-static {p3, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public addPermissionObserver()V
    .locals 1

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPermissionObserver:Z

    if-nez v0, :cond_0

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0, p0}, LUn0;->h(Leo0;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPermissionObserver:Z

    :cond_0
    return-void
.end method

.method public addPushSubscriptionObserver()V
    .locals 1

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPushSubscriptionObserver:Z

    if-nez v0, :cond_0

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    invoke-virtual {v0}, LOk2;->b()LGo0;

    move-result-object v0

    check-cast v0, LAv1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LAv1;->b:LF20;

    invoke-virtual {v0, p0}, LF20;->i(Ljava/lang/Object;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetPushSubscriptionObserver:Z

    :cond_0
    return-void
.end method

.method public addSms(Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    const-string v1, "sms"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "addSms(sms: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    sget-object v1, Laf1;->a:Laf1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Laf1;->c(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v0, LfS0;->ERROR:LfS0;

    const-string v1, "Cannot add invalid sms number as subscription: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, v0, LOk2;->a:Lip0;

    check-cast v0, Lw22;

    sget-object v1, LL22;->SMS:LL22;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Lw22;->a(LL22;Ljava/lang/String;LK22;)V

    return-void
.end method

.method public addTag(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    const-string v1, "key"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "value"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "setTag(key: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ", value: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string p2, "Cannot add tag with empty key"

    invoke-static {p1, p2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, v0, LOk2;->c:Lqt1;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, Lpt1;

    invoke-virtual {v0}, Lpt1;->getTags()LYV0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public addTags(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    invoke-static {p1}, LTx1;->k(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;

    move-result-object p1

    check-cast v0, LOk2;

    invoke-virtual {v0, p1}, LOk2;->a(Ljava/util/HashMap;)V

    return-void
.end method

.method public addTrigger(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, LJm0;->i(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public addTriggers(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    invoke-static {p1}, LTx1;->k(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;

    move-result-object p1

    invoke-interface {v0, p1}, LJm0;->j(Ljava/util/HashMap;)V

    return-void
.end method

.method public addUniqueOutcome(Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lre1;->f()Lap0;

    move-result-object v0

    check-cast v0, LqR1;

    const-string v1, "name"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "sendUniqueOutcome(name: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    new-instance v1, LpR1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, LpR1;-><init>(LqR1;Ljava/lang/String;LyF;)V

    const/4 p1, 0x1

    invoke-static {v1, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public addUserStateObserver()V
    .locals 1

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetUserStateObserver:Z

    if-nez v0, :cond_0

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    iget-object v0, v0, LOk2;->f:LF20;

    invoke-virtual {v0, p0}, LF20;->i(Ljava/lang/Object;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasSetUserStateObserver:Z

    :cond_0
    return-void
.end method

.method public canRequestNotificationPermission(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0}, LUn0;->m()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public clearAllNotifications()V
    .locals 1

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0}, LUn0;->c()V

    return-void
.end method

.method public clearTriggers()V
    .locals 1

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    invoke-interface {v0}, LJm0;->m()V

    return-void
.end method

.method public displayNotification(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->notificationWillDisplayCache:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTn0;

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Could not find onWillDisplayNotification event for notification with id: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    check-cast v0, Lfc1;

    iget-object p1, v0, Lfc1;->a:LH91;

    iget-object p1, p1, LH91;->a:LUq2;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, LUq2;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public enterLiveActivity(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 0

    return-void
.end method

.method public exitLiveActivity(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 0

    return-void
.end method

.method public getExternalId(Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    invoke-virtual {v0}, LOk2;->d()LKq0;

    move-result-object v0

    invoke-virtual {v0}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_1
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "OneSignal"

    return-object v0
.end method

.method public getOnesignalId(Lcom/facebook/react/bridge/Promise;)V
    .locals 3

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    sget-object v1, Ljm0;->a:Ljm0;

    invoke-virtual {v0}, LOk2;->d()LKq0;

    move-result-object v2

    invoke-virtual {v2}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v0, ""

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LOk2;->d()LKq0;

    move-result-object v0

    invoke-virtual {v0}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_2
    :goto_1
    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getOptedIn(Lcom/facebook/react/bridge/Promise;)V
    .locals 3

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    invoke-virtual {v0}, LOk2;->b()LGo0;

    move-result-object v0

    check-cast v0, LAv1;

    iget-object v0, v0, Li22;->a:Lx22;

    invoke-virtual {v0}, Lx22;->getOptedIn()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lx22;->getStatus()LK22;

    move-result-object v1

    sget-object v2, LK22;->NO_PERMISSION:LK22;

    if-eq v1, v2, :cond_0

    invoke-virtual {v0}, Lx22;->getRemoteDisabledReason()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getPaused(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    invoke-interface {v0}, LJm0;->u()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getPushSubscriptionId(Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    invoke-virtual {v0}, LOk2;->b()LGo0;

    move-result-object v0

    check-cast v0, Li22;

    invoke-virtual {v0}, Li22;->a()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getPushSubscriptionToken(Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    invoke-virtual {v0}, LOk2;->b()LGo0;

    move-result-object v0

    check-cast v0, LAv1;

    iget-object v0, v0, Li22;->a:Lx22;

    invoke-virtual {v0}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getTags(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    iget-object v0, v0, LOk2;->c:Lqt1;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, Lpt1;

    invoke-virtual {v0}, Lpt1;->getTags()LYV0;

    move-result-object v0

    invoke-static {v0}, LfW0;->u0(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public hasNotificationPermission(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0}, LUn0;->j()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public initialize(Ljava/lang/String;)V
    .locals 9

    const-string v0, "reactnative"

    sput-object v0, Lbf1;->a:Ljava/lang/String;

    const-string v0, "050514"

    sput-object v0, Lbf1;->b:Ljava/lang/String;

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->oneSignalInitDone:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const-string p1, "Already initialized the OneSignal React-Native SDK"

    invoke-static {p1, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v2

    if-nez v2, :cond_1

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v3, "OneSignal initialize using context: "

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lre1;->a:Lre1;

    const-string v0, "appId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LfS0;->DEBUG:LfS0;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Calling deprecated initWithContext(context: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ", appId: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v5, 0x29

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, LPS0;->d(LfS0;Ljava/lang/String;)V

    sget-object v4, LAe1;->a:LAe1;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LAe1;->d()V

    iget-object v4, v0, LJe1;->r:Ljava/lang/Object;

    monitor-enter v4

    :try_start_0
    iget-object v5, v0, LJe1;->b:Lsv0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lsv0;->IN_PROGRESS:Lsv0;

    const/4 v7, 0x1

    if-eq v5, v6, :cond_3

    sget-object v8, Lsv0;->SUCCESS:Lsv0;

    if-ne v5, v8, :cond_2

    goto :goto_0

    :cond_2
    const/4 v5, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    move v5, v7

    :goto_1
    if-eqz v5, :cond_4

    const-string p1, "initWithContext: SDK already initialized or in progress"

    invoke-static {v3, p1}, LPS0;->d(LfS0;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v4

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_4
    :try_start_1
    new-instance v3, Ljava/lang/IllegalStateException;

    const-string v5, "OneSignal initWithContext failed."

    invoke-direct {v3, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iput-object v3, v0, LJe1;->c:Ljava/lang/IllegalStateException;

    iput-object v6, v0, LJe1;->b:Lsv0;

    invoke-static {}, LC90;->a()LQA;

    move-result-object v3

    iput-object v3, v0, LJe1;->a:LQA;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v4

    :try_start_2
    invoke-virtual {v0, v2}, LJe1;->e(Landroid/content/Context;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    new-instance v3, LMe1;

    invoke-direct {v3, v0, v2, p1, v1}, LMe1;-><init>(LJe1;Landroid/content/Context;Ljava/lang/String;LyF;)V

    invoke-static {v3, v7}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :goto_2
    iput-boolean v7, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->oneSignalInitDone:Z

    return-void

    :catch_0
    move-exception p1

    iget-object v1, v0, LJe1;->c:Ljava/lang/IllegalStateException;

    if-eqz v1, :cond_5

    invoke-static {v1, p1}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_5
    sget-object v1, Lsv0;->FAILED:Lsv0;

    invoke-virtual {v0, v1}, LJe1;->d(Lsv0;)V

    throw p1

    :goto_3
    monitor-exit v4

    throw p1
.end method

.method public invalidate()V
    .locals 1

    invoke-direct {p0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->removeObservers()V

    iget-object v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->notificationWillDisplayCache:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    sget-object v0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->currentInstance:Lcom/onesignal/rnonesignalandroid/RNOneSignal;

    if-ne v0, p0, :cond_0

    const/4 v0, 0x0

    sput-object v0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->currentInstance:Lcom/onesignal/rnonesignalandroid/RNOneSignal;

    :cond_0
    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public isLocationShared(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    :try_start_0
    invoke-static {}, Lre1;->b()Lbn0;

    move-result-object v0

    invoke-interface {v0}, Lbn0;->c()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    invoke-direct {p0, v0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->logLocationModuleNotAvailable(Ljava/lang/Throwable;)V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public login(Ljava/lang/String;)V
    .locals 10

    sget-object v0, Lre1;->a:Lre1;

    const-string v0, "externalId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Calling deprecated login(externalId: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ", jwtBearerToken: ...null)"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    const-string v1, "login"

    invoke-virtual {v0, v1}, LJe1;->h(Ljava/lang/String;)V

    iget-object v1, v0, LJe1;->w:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LeT0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, LeT0;->e:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, v1, LeT0;->a:LLq0;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LKq0;

    invoke-virtual {v3}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v1, LeT0;->a:LLq0;

    invoke-virtual {v4}, LmV1;->a()LQ01;

    move-result-object v4

    check-cast v4, LKq0;

    invoke-virtual {v4}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v5, :cond_0

    monitor-exit v2

    move-object v3, v7

    goto :goto_1

    :cond_0
    :try_start_1
    iget-object v5, v1, LeT0;->b:LRk2;

    new-instance v8, LgT0;

    invoke-direct {v8, p1}, LgT0;-><init>(Ljava/lang/String;)V

    const/4 v9, 0x0

    invoke-static {v5, v9, v8, v6}, LRk2;->a(LRk2;ZLgT0;I)V

    iget-object v5, v1, LeT0;->a:LLq0;

    invoke-virtual {v5}, LmV1;->a()LQ01;

    move-result-object v5

    check-cast v5, LKq0;

    invoke-virtual {v5}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v5

    iget-object v8, v1, LeT0;->d:LoD;

    invoke-virtual {v8}, LoD;->getUseIdentityVerification$com_onesignal_core()LND0;

    move-result-object v8

    sget-object v9, LND0;->REQUIRED:LND0;

    if-ne v8, v9, :cond_2

    :cond_1
    move-object v4, v7

    goto :goto_0

    :cond_2
    if-nez v3, :cond_1

    :goto_0
    new-instance v3, LeT0$a;

    iget-object v1, v1, LeT0;->d:LoD;

    invoke-virtual {v1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1, v5, p1, v4}, LeT0$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v2

    :goto_1
    if-nez v3, :cond_3

    return-void

    :cond_3
    new-instance p1, LPe1;

    invoke-direct {p1, v0, v3, v7}, LPe1;-><init>(LJe1;LeT0$a;LyF;)V

    invoke-static {p1, v6}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1
.end method

.method public logout()V
    .locals 9

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LfS0;->DEBUG:LfS0;

    const-string v2, "Calling deprecated logout()"

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    const-string v1, "logout"

    invoke-virtual {v0, v1}, LJe1;->h(Ljava/lang/String;)V

    iget-object v1, v0, LJe1;->x:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LtT0;

    iget-object v2, v1, LtT0;->g:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, v1, LtT0;->a:LLq0;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LKq0;

    invoke-virtual {v3}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-nez v3, :cond_0

    monitor-exit v2

    :goto_0
    move-object v3, v5

    goto :goto_2

    :cond_0
    :try_start_1
    iget-object v3, v1, LtT0;->f:LQq0;

    invoke-virtual {v3}, LQq0;->b()Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v3, v1, LtT0;->b:LRk2;

    iget-object v6, v1, LtT0;->e:Ly22;

    iget-object v7, v1, LtT0;->d:LoD;

    iget-object v8, v1, LtT0;->f:LQq0;

    invoke-virtual {v8}, LQq0;->a()Z

    move-result v8

    if-nez v8, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v7}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v6, v1}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v1

    check-cast v1, Lx22;

    if-eqz v1, :cond_2

    const-string v6, "isDisabledInternally"

    const/16 v7, 0xc

    invoke-static {v1, v6, v4, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_2
    const/4 v1, 0x2

    invoke-static {v3, v4, v5, v1}, LRk2;->a(LRk2;ZLgT0;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v2

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_3
    :goto_1
    :try_start_2
    iget-object v3, v1, LtT0;->b:LRk2;

    const/4 v6, 0x3

    const/4 v7, 0x0

    invoke-static {v3, v7, v5, v6}, LRk2;->a(LRk2;ZLgT0;I)V

    new-instance v3, LtT0$a;

    iget-object v6, v1, LtT0;->d:LoD;

    invoke-virtual {v6}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v6

    iget-object v1, v1, LtT0;->a:LLq0;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LKq0;

    invoke-virtual {v1}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v6, v1}, LtT0$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v2

    :goto_2
    if-nez v3, :cond_4

    return-void

    :cond_4
    new-instance v1, LQe1;

    invoke-direct {v1, v0, v3, v5}, LQe1;-><init>(LJe1;LtT0$a;LyF;)V

    invoke-static {v1, v4}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void

    :goto_3
    monitor-exit v2

    throw v0
.end method

.method public onNotificationPermissionChange(Z)V
    .locals 2

    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "permission"

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, LTx1;->a(Ljava/util/HashMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/onesignal/rnonesignalandroid/NativeOneSignalSpec;->emitOnPermissionChanged(Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "Sending permission change event"

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "onPermissionChanged"

    invoke-direct {p0, v0, p1}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->logJSONException(Ljava/lang/String;Lorg/json/JSONException;)V

    return-void
.end method

.method public onPushSubscriptionChange(LBv1;)V
    .locals 3

    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "current"

    iget-object v2, p1, LBv1;->b:LCv1;

    invoke-static {v2}, LTx1;->i(LCv1;)Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "previous"

    iget-object p1, p1, LBv1;->a:LCv1;

    invoke-static {p1}, LTx1;->i(LCv1;)Ljava/util/HashMap;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, LTx1;->a(Ljava/util/HashMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/onesignal/rnonesignalandroid/NativeOneSignalSpec;->emitOnSubscriptionChanged(Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "Sending subscription change event"

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "onSubscriptionChanged"

    invoke-direct {p0, v0, p1}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->logJSONException(Ljava/lang/String;Lorg/json/JSONException;)V

    return-void
.end method

.method public onUserStateChange(LKk2;)V
    .locals 1

    :try_start_0
    invoke-static {p1}, LTx1;->l(LKk2;)Ljava/util/HashMap;

    move-result-object p1

    invoke-static {p1}, LTx1;->a(Ljava/util/HashMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/onesignal/rnonesignalandroid/NativeOneSignalSpec;->emitOnUserStateChanged(Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "Sending user state change event"

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "onUserStateChanged"

    invoke-direct {p0, v0, p1}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->logJSONException(Ljava/lang/String;Lorg/json/JSONException;)V

    return-void
.end method

.method public onWillDisplay(LTn0;)V
    .locals 4

    iget-boolean v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->hasAddedNotificationForegroundListener:Z

    if-nez v0, :cond_0

    check-cast p1, Lfc1;

    iget-object p1, p1, Lfc1;->a:LH91;

    iget-object p1, p1, LH91;->a:LUq2;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, LUq2;->a(Ljava/lang/Object;)V

    return-void

    :cond_0
    move-object v0, p1

    check-cast v0, Lfc1;

    iget-object v1, v0, Lfc1;->a:LH91;

    iget-object v2, v1, LH91;->d:Ljava/lang/String;

    iget-object v3, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->notificationWillDisplayCache:Ljava/util/Map;

    invoke-interface {v3, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "NotificationWillDisplayEvent.preventDefault(false)"

    const/4 v2, 0x0

    invoke-static {p1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x1

    iput-boolean p1, v0, Lfc1;->b:Z

    :try_start_0
    invoke-static {v1}, LTx1;->h(Ltn0;)Ljava/util/HashMap;

    move-result-object p1

    invoke-static {p1}, LTx1;->a(Ljava/util/HashMap;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/onesignal/rnonesignalandroid/NativeOneSignalSpec;->emitOnNotificationWillDisplay(Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "onNotificationWillDisplay"

    invoke-direct {p0, v0, p1}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->logJSONException(Ljava/lang/String;Lorg/json/JSONException;)V

    return-void
.end method

.method public optIn()V
    .locals 7

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    invoke-virtual {v0}, LOk2;->b()LGo0;

    move-result-object v0

    check-cast v0, LAv1;

    iget-object v1, v0, Li22;->a:Lx22;

    const/4 v2, 0x1

    iput-boolean v2, v1, Lx22;->e:Z

    iget-object v1, v0, Li22;->a:Lx22;

    invoke-virtual {v1}, Lx22;->getRemoteDisabledReason()I

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, Li22;->a:Lx22;

    const/4 v3, 0x0

    const/16 v4, 0xc

    const-string v5, "remoteDisabledReason"

    const/4 v6, 0x0

    invoke-static {v1, v5, v6, v3, v4}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    :cond_0
    iget-object v0, v0, Li22;->a:Lx22;

    const-string v1, "optedIn"

    const/4 v3, 0x4

    invoke-static {v0, v1, v2, v3}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    return-void
.end method

.method public optOut()V
    .locals 2

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    invoke-virtual {v0}, LOk2;->b()LGo0;

    move-result-object v0

    check-cast v0, LAv1;

    iget-object v0, v0, Li22;->a:Lx22;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lx22;->P(Z)V

    return-void
.end method

.method public paused(Z)V
    .locals 1

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    invoke-interface {v0, p1}, LJm0;->k(Z)V

    return-void
.end method

.method public permissionNative(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0}, LUn0;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public preventDefault(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->notificationWillDisplayCache:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTn0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Could not find onWillDisplayNotification event for notification with id: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    check-cast v0, Lfc1;

    const-string p1, "NotificationWillDisplayEvent.preventDefault(false)"

    invoke-static {p1, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x1

    iput-boolean p1, v0, Lfc1;->b:Z

    return-void
.end method

.method public registerForProvisionalAuthorization(Lcom/facebook/react/bridge/Callback;)V
    .locals 0

    return-void
.end method

.method public removeAlias(Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    const-string v1, "label"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "removeAlias(label: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string v0, "Cannot remove empty alias"

    invoke-static {p1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_0
    const-string v1, "onesignal_id"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string v0, "Cannot remove \'onesignal_id\' alias"

    invoke-static {p1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-virtual {v0}, LOk2;->d()LKq0;

    move-result-object v0

    invoke-virtual {v0, p1}, LYV0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public removeAliases(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    invoke-static {p1}, LTx1;->j(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/ArrayList;

    move-result-object p1

    check-cast v0, LOk2;

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "removeAliases(labels: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_1

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string v0, "Cannot remove empty alias"

    invoke-static {p1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_1
    const-string v3, "onesignal_id"

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string v0, "Cannot remove \'onesignal_id\' alias"

    invoke-static {p1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_2
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0}, LOk2;->d()LKq0;

    move-result-object v2

    invoke-virtual {v2, v1}, LYV0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    return-void
.end method

.method public removeEmail(Ljava/lang/String;)V
    .locals 6

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    const-string v1, "email"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "removeEmail(email: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    sget-object v1, Laf1;->a:Laf1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Laf1;->b(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v0, LfS0;->ERROR:LfS0;

    const-string v1, "Cannot remove invalid email address as subscription: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, v0, LOk2;->a:Lip0;

    check-cast v0, Lw22;

    sget-object v1, LRj1;->a:LRj1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LRj1;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, Lw22;->e:Lq22;

    iget-object v2, v2, Lq22;->a:Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, LvZ;

    if-eqz v5, :cond_1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LvZ;

    if-eqz v4, :cond_3

    iget-object v4, v4, Li22;->a:Lx22;

    invoke-virtual {v4}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    invoke-virtual {v4}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    goto :goto_1

    :cond_4
    const/4 v3, 0x0

    :cond_5
    :goto_1
    check-cast v3, LvZ;

    if-eqz v3, :cond_6

    invoke-virtual {v0, v3}, Lw22;->k(Li22;)V

    :cond_6
    return-void
.end method

.method public removeGroupedNotifications(Ljava/lang/String;)V
    .locals 1

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0, p1}, LUn0;->k(Ljava/lang/String;)V

    return-void
.end method

.method public removeNotification(D)V
    .locals 1

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    double-to-int p1, p1

    invoke-interface {v0, p1}, LUn0;->l(I)V

    return-void
.end method

.method public removePushToStartToken(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public removeSms(Ljava/lang/String;)V
    .locals 6

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    const-string v1, "sms"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "removeSms(sms: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    sget-object v1, Laf1;->a:Laf1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Laf1;->c(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v0, LfS0;->ERROR:LfS0;

    const-string v1, "Cannot remove invalid sms number as subscription: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, v0, LOk2;->a:Lip0;

    check-cast v0, Lw22;

    sget-object v1, LRj1;->a:LRj1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LRj1;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, Lw22;->e:Lq22;

    iget-object v2, v2, Lq22;->a:Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, LzW1;

    if-eqz v5, :cond_1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LzW1;

    if-eqz v4, :cond_3

    iget-object v4, v4, Li22;->a:Lx22;

    invoke-virtual {v4}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    invoke-virtual {v4}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    goto :goto_1

    :cond_4
    const/4 v3, 0x0

    :cond_5
    :goto_1
    check-cast v3, LzW1;

    if-eqz v3, :cond_6

    invoke-virtual {v0, v3}, Lw22;->k(Li22;)V

    :cond_6
    return-void
.end method

.method public removeTag(Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    const-string v1, "key"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "removeTag(key: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string v0, "Cannot remove tag with empty key"

    invoke-static {p1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, v0, LOk2;->c:Lqt1;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, Lpt1;

    invoke-virtual {v0}, Lpt1;->getTags()LYV0;

    move-result-object v0

    invoke-virtual {v0, p1}, LYV0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public removeTags(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    invoke-static {p1}, LTx1;->j(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/ArrayList;

    move-result-object p1

    check-cast v0, LOk2;

    invoke-virtual {v0, p1}, LOk2;->e(Ljava/util/AbstractCollection;)V

    return-void
.end method

.method public removeTrigger(Ljava/lang/String;)V
    .locals 1

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    invoke-interface {v0, p1}, LJm0;->r(Ljava/lang/String;)V

    return-void
.end method

.method public removeTriggers(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    invoke-static {}, Lre1;->a()LJm0;

    move-result-object v0

    invoke-static {p1}, LTx1;->j(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-interface {v0, p1}, LJm0;->a(Ljava/util/ArrayList;)V

    return-void
.end method

.method public requestLocationPermission()V
    .locals 2

    :try_start_0
    invoke-static {}, Lre1;->b()Lbn0;

    move-result-object v0

    sget v1, LFF;->a:I

    new-instance v1, LDF;

    invoke-direct {v1}, LDF;-><init>()V

    invoke-interface {v0, v1}, Lbn0;->b(LyF;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    invoke-direct {p0, v0}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->logLocationModuleNotAvailable(Ljava/lang/Throwable;)V

    return-void
.end method

.method public requestNotificationPermission(ZLcom/facebook/react/bridge/Promise;)V
    .locals 3

    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    invoke-interface {v0}, LUn0;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {}, Lre1;->c()LUn0;

    move-result-object v0

    new-instance v1, LXw1;

    const/4 v2, 0x0

    invoke-direct {v1, p2, v2}, LXw1;-><init>(Ljava/lang/Object;I)V

    sget p2, LFF;->a:I

    sget-object p2, LJU;->a:LAP;

    sget-object p2, LlV0;->a:Lqj0;

    const-string v2, "context"

    invoke-static {p2, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LEF;

    invoke-direct {v2, p2, v1}, LEF;-><init>(LHG;Ljava/util/function/Consumer;)V

    invoke-interface {v0, p1, v2}, LUn0;->f(ZLyF;)Ljava/lang/Object;

    return-void
.end method

.method public setAlertLevel(D)V
    .locals 1

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    iget-object v0, v0, LJe1;->e:LcM;

    double-to-int p1, p1

    sget-object p2, LfS0;->Companion:LfS0$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LfS0;->values()[LfS0;

    move-result-object p2

    aget-object p1, p2, p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "value"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object p1, LPS0;->h:LfS0;

    return-void
.end method

.method public setLanguage(Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    check-cast v0, LOk2;

    const-string v1, "value"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LOk2;->e:LYm0;

    check-cast v0, LGI0;

    iget-object v1, v0, LGI0;->a:Lqt1;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, Lpt1;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_0

    iget-object p1, v0, LGI0;->b:LHI0;

    invoke-virtual {p1}, LHI0;->a()Ljava/lang/String;

    move-result-object p1

    :cond_0
    const/4 v0, 0x0

    const/16 v2, 0xc

    const-string v3, "language"

    invoke-static {v1, v3, p1, v0, v2}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public setLocationShared(Z)V
    .locals 1

    :try_start_0
    invoke-static {}, Lre1;->b()Lbn0;

    move-result-object v0

    invoke-interface {v0, p1}, Lbn0;->a(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-direct {p0, p1}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->logLocationModuleNotAvailable(Ljava/lang/Throwable;)V

    return-void
.end method

.method public setLogLevel(D)V
    .locals 1

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    iget-object v0, v0, LJe1;->e:LcM;

    double-to-int p1, p1

    sget-object p2, LfS0;->Companion:LfS0$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LfS0;->values()[LfS0;

    move-result-object p2

    aget-object p1, p2, p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "value"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object p1, LPS0;->g:LfS0;

    return-void
.end method

.method public setPrivacyConsentGiven(Z)V
    .locals 5

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    iget-object v1, v0, LJe1;->q:Ljava/lang/Boolean;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, LJe1;->q:Ljava/lang/Boolean;

    iget-object v2, v0, LJe1;->b:Lsv0;

    sget-object v3, Lsv0;->SUCCESS:Lsv0;

    if-ne v2, v3, :cond_0

    invoke-virtual {v0}, LJe1;->f()LoD;

    move-result-object v2

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "consentGiven"

    invoke-static {v2, v4, v3}, LQ01;->G(LQ01;Ljava/lang/String;Ljava/lang/Boolean;)V

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    if-eqz p1, :cond_0

    iget-object p1, v0, LJe1;->f:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LYn0;

    check-cast p1, LVf1;

    invoke-virtual {p1}, LVf1;->g()V

    :cond_0
    return-void
.end method

.method public setPrivacyConsentRequired(Z)V
    .locals 3

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, v0, LJe1;->p:Ljava/lang/Boolean;

    iget-object v1, v0, LJe1;->b:Lsv0;

    sget-object v2, Lsv0;->SUCCESS:Lsv0;

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, LJe1;->f()LoD;

    move-result-object v0

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "consentRequired"

    invoke-static {v0, v1, p1}, LQ01;->G(LQ01;Ljava/lang/String;Ljava/lang/Boolean;)V

    :cond_0
    return-void
.end method

.method public setPushToStartToken(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public setupDefaultLiveActivity(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    return-void
.end method

.method public startDefaultLiveActivity(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    return-void
.end method

.method public trackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 10

    invoke-static {}, Lre1;->g()Lop0;

    move-result-object v0

    if-eqz p2, :cond_0

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMap;->toHashMap()Ljava/util/HashMap;

    move-result-object p2

    goto :goto_0

    :cond_0
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    :goto_0
    check-cast v0, LOk2;

    const-string v1, "name"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LNz0;->a:LNz0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LNz0;->c(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    sget-object p1, LfS0;->ERROR:LfS0;

    const-string p2, "Custom event properties are not JSON-serializable"

    invoke-static {p1, p2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object v0, v0, LOk2;->d:Lem0;

    check-cast v0, LnI;

    iget-object v1, v0, LnI;->b:LpD;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v3

    iget-object v1, v0, LnI;->a:LLq0;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v2

    check-cast v2, LKq0;

    invoke-virtual {v2}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LKq0;

    invoke-virtual {v1}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    if-eqz p2, :cond_2

    invoke-static {p2}, LNz0;->d(Ljava/util/HashMap;)Lorg/json/JSONObject;

    move-result-object p2

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    :goto_1
    move-object v9, p2

    goto :goto_2

    :cond_2
    const/4 p2, 0x0

    goto :goto_1

    :goto_2
    new-instance v2, LQc2;

    move-object v8, p1

    invoke-direct/range {v2 .. v9}, LQc2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, LnI;->c:LYn0;

    invoke-static {p1, v2}, LH02;->u(LYn0;LSf1;)V

    return-void
.end method
