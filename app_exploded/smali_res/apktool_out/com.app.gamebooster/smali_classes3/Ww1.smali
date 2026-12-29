.class public final LWw1;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Lcom/reactnativegooglesignin/RNGoogleSigninModule;I)V
    .locals 0

    iput p2, p0, LWw1;->a:I

    packed-switch p2, :pswitch_data_0

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, LWw1;->b:Ljava/lang/ref/WeakReference;

    return-void

    :pswitch_0
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, LWw1;->b:Ljava/lang/ref/WeakReference;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public static a(Lcom/reactnativegooglesignin/RNGoogleSigninModule;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 5

    const-string v0, "user"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v0

    const-string v1, "email"

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->access$000(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    new-instance v1, Landroid/accounts/Account;

    const-string v2, "com.google"

    invoke-direct {v1, v0, v2}, Landroid/accounts/Account;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "scopes"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "oauth2:"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v3, 0x0

    :goto_0
    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    if-ge v3, v4, :cond_0

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v1, v0}, Lcom/google/android/gms/auth/GoogleAuthUtil;->getToken(Landroid/content/Context;Landroid/accounts/Account;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "accessToken"

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method


# virtual methods
.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LWw1;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, [Ljava/lang/String;

    iget-object v0, p0, LWw1;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->getTokenClearingPromiseWrapper()Lmt1;

    move-result-object v2

    :try_start_0
    invoke-static {v0}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->access$200(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const/4 v3, 0x0

    aget-object p1, p1, v3

    invoke-static {v0, p1}, Lcom/google/android/gms/auth/GoogleAuthUtil;->clearToken(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Lmt1;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {v2, p1}, Lmt1;->a(Ljava/lang/Exception;)V

    :goto_0
    return-object v1

    :pswitch_0
    check-cast p1, [Lcom/facebook/react/bridge/WritableMap;

    const/4 v0, 0x0

    aget-object v0, p1, v0

    iget-object v1, p0, LWw1;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    goto/16 :goto_2

    :cond_1
    :try_start_1
    invoke-static {v1, v0}, LWw1;->a(Lcom/reactnativegooglesignin/RNGoogleSigninModule;Lcom/facebook/react/bridge/WritableMap;)V

    invoke-virtual {v1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->getTokenRetrievalPromiseWrapper()Lmt1;

    move-result-object v3

    invoke-virtual {v3, v0}, Lmt1;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_2

    :catch_1
    move-exception v3

    array-length v4, p1

    const/4 v5, 0x2

    if-lt v4, v5, :cond_2

    const/4 v4, 0x1

    aget-object p1, p1, v4

    goto :goto_1

    :cond_2
    move-object p1, v2

    :goto_1
    instance-of v4, v3, Lcom/google/android/gms/auth/UserRecoverableAuthException;

    if-eqz v4, :cond_6

    if-eqz p1, :cond_5

    const-string v4, "SHOULD_RECOVER"

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-static {v1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->access$100(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)Landroid/app/Activity;

    move-result-object p1

    if-nez p1, :cond_4

    invoke-static {v1, v2}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->h(Lcom/reactnativegooglesignin/RNGoogleSigninModule;LVm1;)V

    invoke-virtual {v1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->getTokenRetrievalPromiseWrapper()Lmt1;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot attempt recovery auth because app is not in foreground. "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p1, Lmt1;->b:Ljava/lang/String;

    iget-object v3, p1, Lmt1;->a:Lcom/facebook/react/bridge/Promise;

    if-nez v3, :cond_3

    const-string p1, "RNGoogleSignin"

    const-string v0, "cannot reject promise because it\'s null"

    invoke-static {p1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    :cond_3
    iput-object v2, p1, Lmt1;->b:Ljava/lang/String;

    iput-object v2, p1, Lmt1;->a:Lcom/facebook/react/bridge/Promise;

    invoke-interface {v3, v1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_4
    new-instance v4, LVm1;

    invoke-direct {v4, v0}, LVm1;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    invoke-static {v1, v4}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->h(Lcom/reactnativegooglesignin/RNGoogleSigninModule;LVm1;)V

    check-cast v3, Lcom/google/android/gms/auth/UserRecoverableAuthException;

    invoke-virtual {v3}, Lcom/google/android/gms/auth/UserRecoverableAuthException;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const v1, 0xd02e

    invoke-static {p1, v0, v1}, LWw1;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V

    goto :goto_2

    :cond_5
    invoke-virtual {v1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->getTokenRetrievalPromiseWrapper()Lmt1;

    move-result-object p1

    invoke-virtual {p1, v3}, Lmt1;->a(Ljava/lang/Exception;)V

    goto :goto_2

    :cond_6
    invoke-virtual {v1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->getTokenRetrievalPromiseWrapper()Lmt1;

    move-result-object p1

    invoke-virtual {p1, v3}, Lmt1;->a(Ljava/lang/Exception;)V

    :goto_2
    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
