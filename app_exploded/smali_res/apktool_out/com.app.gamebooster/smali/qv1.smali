.class public abstract Lqv1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LEo0;
.implements LFo0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqv1$a;
    }
.end annotation


# static fields
.field public static final synthetic d:I


# instance fields
.field public final a:Lnm0;

.field public final b:LpD;

.field public final c:Lci0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lqv1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lqv1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lnm0;LpD;Lci0;)V
    .locals 1

    const-string v0, "_deviceService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_upgradePrompt"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqv1;->a:Lnm0;

    iput-object p2, p0, Lqv1;->b:LpD;

    iput-object p3, p0, Lqv1;->c:Lci0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    new-instance p1, Ljava/lang/Exception;

    const-string v0, "Google has no callback mechanism for push registration!"

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b(LyF;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lqv1;->b:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->isInitializedWithRemote()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    new-instance p1, LDo0;

    sget-object v0, LK22;->FIREBASE_FCM_INIT_ERROR:LK22;

    invoke-direct {p1, v2, v0}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1

    :cond_0
    :try_start_0
    sget-object v1, Lcom/google/firebase/messaging/FirebaseMessaging;->INSTANCE_ID_SCOPE:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getGoogleProjectNumber()Ljava/lang/String;

    move-result-object v1

    :try_start_1
    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getGoogleProjectNumber()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, LAF;

    invoke-virtual {p0, v0, p1}, Lqv1;->e(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :catchall_0
    const-string p1, "Missing Google Project number!\nPlease enter a Google Project number / Sender ID on under App Settings > Android > Configuration on the OneSignal dashboard."

    invoke-static {p1, v2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, LDo0;

    sget-object v0, LK22;->INVALID_FCM_SENDER_ID:LK22;

    invoke-direct {p1, v2, v0}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    goto :goto_0

    :catch_0
    const-string p1, "The Firebase FCM library is missing! Please make sure to include it in your project."

    invoke-static {p1, v2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, LDo0;

    sget-object v0, LK22;->MISSING_FIREBASE_FCM_LIBRARY:LK22;

    invoke-direct {p1, v2, v0}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    :goto_0
    return-object p1
.end method

.method public final c(Ljava/lang/String;ILAF;)Ljava/lang/Object;
    .locals 6

    const-string v0, "Device registered, push token = "

    instance-of v1, p3, Lrv1;

    if-eqz v1, :cond_0

    move-object v1, p3

    check-cast v1, Lrv1;

    iget v2, v1, Lrv1;->j:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lrv1;->j:I

    goto :goto_0

    :cond_0
    new-instance v1, Lrv1;

    invoke-direct {v1, p0, p3}, Lrv1;-><init>(Lqv1;LyF;)V

    :goto_0
    iget-object p3, v1, Lrv1;->h:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lrv1;->j:I

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    iget p2, v1, Lrv1;->g:I

    iget-object p1, v1, Lrv1;->f:Lqv1;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_2

    :catch_0
    move-exception p3

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iput-object p0, v1, Lrv1;->f:Lqv1;

    iput p2, v1, Lrv1;->g:I

    iput v4, v1, Lrv1;->j:I

    invoke-virtual {p0, p1}, Lqv1;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p3, v2, :cond_3

    return-object v2

    :cond_3
    move-object p1, p0

    :goto_1
    :try_start_2
    check-cast p3, Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v5}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, LDo0;

    sget-object v1, LK22;->SUBSCRIBED:LK22;

    invoke-direct {v0, p3, v1}, LDo0;-><init>(Ljava/lang/String;LK22;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-object v0

    :catchall_1
    move-exception p2

    move-object p1, p0

    goto :goto_2

    :catch_1
    move-exception p3

    move-object p1, p0

    goto :goto_3

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "Unknown error getting FCM Token"

    invoke-static {p1, p2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, LDo0;

    sget-object p2, LK22;->FIREBASE_FCM_ERROR_MISC_EXCEPTION:LK22;

    invoke-direct {p1, v5, p2}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1

    :goto_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object p1, p3

    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eq v0, p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_4

    :cond_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    const-string v0, "SERVICE_NOT_AVAILABLE"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "AUTHENTICATION_FAILED"

    if-eqz v1, :cond_5

    sget-object p1, LK22;->FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE:LK22;

    goto :goto_5

    :cond_5
    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    sget-object p1, LK22;->FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED:LK22;

    goto :goto_5

    :cond_6
    sget-object p1, LK22;->FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER:LK22;

    :goto_5
    move-object v1, p3

    :goto_6
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v3

    if-eq v3, v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_6

    :cond_7
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    goto :goto_7

    :cond_8
    new-instance p2, Ljava/lang/Exception;

    invoke-direct {p2, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    const-string p3, "Error Getting FCM Token"

    invoke-static {p3, p2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p2, LDo0;

    invoke-direct {p2, v5, p1}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p2

    :cond_9
    :goto_7
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    const/4 p3, 0x4

    if-lt p2, p3, :cond_a

    const-string p1, "Retry count of 5 exceed! Could not get a FCM Token."

    invoke-static {p1, v0}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_8

    :cond_a
    new-instance p3, Ljava/lang/StringBuilder;

    const-string v2, "\'Google Play services\' returned "

    invoke-direct {p3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " error. Current retry count: "

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3, v0}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p3, 0x2

    if-ne p2, p3, :cond_b

    new-instance p2, LDo0;

    invoke-direct {p2, v5, p1}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p2

    :cond_b
    :goto_8
    return-object v5
.end method

.method public abstract d(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public final e(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, Lsv1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lsv1;

    iget v1, v0, Lsv1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lsv1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lsv1;

    invoke-direct {v0, p0, p2}, Lsv1;-><init>(Lqv1;LyF;)V

    :goto_0
    iget-object p2, v0, Lsv1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lsv1;->i:I

    const/4 v3, 0x1

    const/4 v4, 0x2

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v3, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Lsv1;->f:Lqv1;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception p2

    goto :goto_6

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lsv1;->f:Lqv1;

    :try_start_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    iget-object p2, p0, Lqv1;->a:Lnm0;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    check-cast p2, LgT;

    const-string v2, "com.google.android.gms"

    invoke-virtual {p2, v2}, LgT;->b(Ljava/lang/String;)Z

    move-result p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-eqz p2, :cond_5

    :try_start_4
    iput-object p0, v0, Lsv1;->f:Lqv1;

    iput v3, v0, Lsv1;->i:I

    invoke-virtual {p0, p1, v0}, Lqv1;->f(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-ne p2, v1, :cond_4

    goto :goto_3

    :cond_4
    move-object p1, p0

    :goto_1
    :try_start_5
    check-cast p2, LDo0;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    return-object p2

    :catchall_1
    move-exception p2

    :goto_2
    move-object p1, p0

    goto :goto_6

    :cond_5
    :try_start_6
    iget-object p1, p0, Lqv1;->c:Lci0;

    iput-object p0, v0, Lsv1;->f:Lqv1;

    iput v4, v0, Lsv1;->i:I

    invoke-virtual {p1, v0}, Lci0;->a(Lsv1;)Ljava/lang/Object;

    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-ne p1, v1, :cond_6

    :goto_3
    return-object v1

    :cond_6
    move-object p1, p0

    :goto_4
    :try_start_7
    const-string p2, "\'Google Play services\' app not installed or disabled on the device."

    invoke-static {p2, v5}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p2, LDo0;

    sget-object v0, LK22;->OUTDATED_GOOGLE_PLAY_SERVICES_APP:LK22;

    invoke-direct {p2, v5, v0}, LDo0;-><init>(Ljava/lang/String;LK22;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    return-object p2

    :goto_5
    move-object p2, p1

    goto :goto_2

    :catchall_2
    move-exception p1

    goto :goto_5

    :goto_6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "Could not register with FCM due to an issue with your AndroidManifest.xml or with \'Google Play services\'."

    invoke-static {p1, p2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, LDo0;

    sget-object p2, LK22;->FIREBASE_FCM_INIT_ERROR:LK22;

    invoke-direct {p1, v5, p2}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1
.end method

.method public final f(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p2, Ltv1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Ltv1;

    iget v1, v0, Ltv1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ltv1;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, Ltv1;

    invoke-direct {v0, p0, p2}, Ltv1;-><init>(Lqv1;LyF;)V

    :goto_0
    iget-object p2, v0, Ltv1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Ltv1;->k:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget p1, v0, Ltv1;->h:I

    iget-object v2, v0, Ltv1;->g:Ljava/lang/String;

    iget-object v5, v0, Ltv1;->f:Lqv1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget p1, v0, Ltv1;->h:I

    iget-object v2, v0, Ltv1;->g:Ljava/lang/String;

    iget-object v5, v0, Ltv1;->f:Lqv1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    const/4 p2, 0x0

    move-object v2, p0

    :goto_1
    const/4 v5, 0x5

    if-ge p2, v5, :cond_7

    iput-object v2, v0, Ltv1;->f:Lqv1;

    iput-object p1, v0, Ltv1;->g:Ljava/lang/String;

    iput p2, v0, Ltv1;->h:I

    iput v4, v0, Ltv1;->k:I

    invoke-virtual {v2, p1, p2, v0}, Lqv1;->c(Ljava/lang/String;ILAF;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_4

    goto :goto_3

    :cond_4
    move-object v8, v2

    move-object v2, p1

    move p1, p2

    move-object p2, v5

    move-object v5, v8

    :goto_2
    check-cast p2, LDo0;

    if-eqz p2, :cond_5

    return-object p2

    :cond_5
    add-int/lit8 p2, p1, 0x1

    mul-int/lit16 p2, p2, 0x2710

    int-to-long v6, p2

    iput-object v5, v0, Ltv1;->f:Lqv1;

    iput-object v2, v0, Ltv1;->g:Ljava/lang/String;

    iput p1, v0, Ltv1;->h:I

    iput v3, v0, Ltv1;->k:I

    invoke-static {v6, v7, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_6

    :goto_3
    return-object v1

    :cond_6
    :goto_4
    add-int/lit8 p2, p1, 0x1

    move-object p1, v2

    move-object v2, v5

    goto :goto_1

    :cond_7
    new-instance p1, LDo0;

    const/4 p2, 0x0

    sget-object v0, LK22;->FIREBASE_FCM_INIT_ERROR:LK22;

    invoke-direct {p1, p2, v0}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1
.end method
