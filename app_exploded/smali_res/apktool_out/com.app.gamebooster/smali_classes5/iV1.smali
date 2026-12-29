.class public final LiV1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LuI0;
.implements LBh0;


# static fields
.field public static volatile e:LiV1;


# instance fields
.field public final synthetic a:I

.field public b:Z

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, LiV1;->a:I

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 14
    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, LiV1;->c:Ljava/lang/Object;

    .line 15
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LiV1;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LiV1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LIC0;LH;)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, LiV1;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LiV1;->c:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, LiV1;->d:Ljava/lang/Object;

    .line 6
    iget-boolean p1, p1, LIC0;->d:Z

    if-nez p1, :cond_1

    .line 7
    sget-object p1, LpA0;->a:LRc0;

    .line 8
    invoke-virtual {p2, p1}, LH;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LiH1;->b:LiH1;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    iput-boolean p1, p0, LiV1;->b:Z

    return-void
.end method

.method public constructor <init>(LST0;LHw0;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, LiV1;->a:I

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p1, p0, LiV1;->c:Ljava/lang/Object;

    .line 18
    iput-object p2, p0, LiV1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    const/4 v0, 0x0

    iput v0, p0, LiV1;->a:I

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LiV1;->d:Ljava/lang/Object;

    .line 33
    new-instance v0, Lqy0;

    invoke-direct {v0, p1}, Lqy0;-><init>(Landroid/content/Context;)V

    .line 34
    new-instance p1, Lvy2;

    invoke-direct {p1, v0}, Lvy2;-><init>(Ljava/lang/Object;)V

    .line 35
    new-instance v0, LhV1;

    invoke-direct {v0, p0}, LhV1;-><init>(LiV1;)V

    .line 36
    new-instance v1, Lne0;

    .line 37
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 38
    new-instance v2, LW4;

    const/4 v3, 0x2

    invoke-direct {v2, v1, v3}, LW4;-><init>(Ljava/lang/Object;I)V

    iput-object v2, v1, Lne0;->d:Ljava/lang/Object;

    .line 39
    iput-object p1, v1, Lne0;->c:Ljava/lang/Object;

    .line 40
    iput-object v0, v1, Lne0;->b:Ljava/lang/Object;

    .line 41
    iput-object v1, p0, LiV1;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/a;Ljava/util/ArrayList;Lsh0;)V
    .locals 0

    const/16 p3, 0x8

    iput p3, p0, LiV1;->a:I

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LiV1;->c:Ljava/lang/Object;

    iput-object p2, p0, LiV1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;LE11;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LiV1;->a:I

    const-string v0, "moduleRegistry"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, LiV1;->c:Ljava/lang/Object;

    .line 11
    iput-object p2, p0, LiV1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 1

    const/16 v0, 0xc

    iput v0, p0, LiV1;->a:I

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LiV1;->d:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, LiV1;->b:Z

    .line 26
    iput-object p1, p0, LiV1;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lio/sentry/S0;Z)V
    .locals 1

    const/16 v0, 0xd

    iput v0, p0, LiV1;->a:I

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    iput-object p1, p0, LiV1;->c:Ljava/lang/Object;

    .line 21
    iput-object p2, p0, LiV1;->d:Ljava/lang/Object;

    .line 22
    iput-boolean p3, p0, LiV1;->b:Z

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;ZLjava/util/List;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LiV1;->a:I

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    iput-object p1, p0, LiV1;->c:Ljava/lang/Object;

    .line 29
    iput-boolean p2, p0, LiV1;->b:Z

    .line 30
    iput-object p3, p0, LiV1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lq82;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, LiV1;->a:I

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    iput-object p1, p0, LiV1;->d:Ljava/lang/Object;

    const/4 p1, 0x1

    .line 45
    iput-boolean p1, p0, LiV1;->b:Z

    return-void
.end method

.method public synthetic constructor <init>(ZLjava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LiV1;->a:I

    iput-boolean p1, p0, LiV1;->b:Z

    iput-object p2, p0, LiV1;->c:Ljava/lang/Object;

    iput-object p3, p0, LiV1;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static e(Ljava/lang/Class;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Class;->getModifiers()I

    move-result v0

    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isInterface(I)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    const-string v0, "Interfaces can\'t be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Abstract classes can\'t be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\nSee "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "r8-abstract-class"

    const-string v1, "https://github.com/google/gson/blob/main/Troubleshooting.md#"

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static i(Landroid/content/Context;)LiV1;
    .locals 2

    sget-object v0, LiV1;->e:LiV1;

    if-nez v0, :cond_1

    const-class v0, LiV1;

    monitor-enter v0

    :try_start_0
    sget-object v1, LiV1;->e:LiV1;

    if-nez v1, :cond_0

    new-instance v1, LiV1;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-direct {v1, p0}, LiV1;-><init>(Landroid/content/Context;)V

    sput-object v1, LiV1;->e:LiV1;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_2
    sget-object p0, LiV1;->e:LiV1;

    return-object p0
.end method

.method public static p(Ljava/io/BufferedInputStream;J)V
    .locals 4

    :goto_0
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-lez v2, :cond_2

    invoke-virtual {p0, p1, p2}, Ljava/io/InputStream;->skip(J)J

    move-result-wide v2

    cmp-long v0, v2, v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const-wide/16 v0, 0x1

    sub-long/2addr p1, v0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/io/EOFException;

    const-string p1, "Unexpected end of stream while skipping bytes"

    invoke-direct {p0, p1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    sub-long/2addr p1, v2

    goto :goto_0

    :cond_2
    return-void
.end method


# virtual methods
.method public a(Lig2;Lig2;)Z
    .locals 6

    iget-boolean v0, p0, LiV1;->b:Z

    iget-object v1, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v1, Lkt;

    iget-object v2, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v2, Lkt;

    const-string v3, "c1"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "c2"

    invoke-static {p2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object p1

    invoke-interface {p2}, Lig2;->c()Lzx;

    move-result-object p2

    instance-of v3, p1, LEg2;

    if-eqz v3, :cond_2

    instance-of v3, p2, LEg2;

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    sget-object v3, LY81;->d:LY81;

    check-cast p1, LEg2;

    check-cast p2, LEg2;

    new-instance v4, LBs;

    const/4 v5, 0x1

    invoke-direct {v4, v5, v1, v2}, LBs;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, p1, p2, v0, v4}, LY81;->k(LEg2;LEg2;ZLkotlin/jvm/functions/Function2;)Z

    move-result p1

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public b(J)Z
    .locals 7

    iget-object v0, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v0, LHw0;

    iget-object v0, v0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LWp1;

    iget-wide v5, v5, LWp1;->a:J

    invoke-static {v5, v6, p1, p2}, LY51;->w(JJ)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    const/4 v4, 0x0

    :goto_1
    check-cast v4, LWp1;

    if-eqz v4, :cond_2

    iget-boolean p1, v4, LWp1;->h:Z

    return p1

    :cond_2
    return v2
.end method

.method public c()V
    .locals 3

    iget-object v0, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0}, LHS;->A(Landroid/content/ContextWrapper;)LHS;

    move-result-object v0

    const/16 v1, 0xf

    invoke-virtual {v0, v1}, LHS;->p(I)I

    move-result v0

    const/4 v2, -0x2

    if-eq v0, v2, :cond_4

    const/4 v2, -0x1

    if-eq v0, v2, :cond_3

    const/4 v2, 0x1

    if-eq v0, v2, :cond_2

    if-eq v0, v1, :cond_1

    const/16 v1, 0xb

    if-eq v0, v1, :cond_0

    const/16 v1, 0xc

    if-eq v0, v1, :cond_2

    return-void

    :cond_0
    new-instance v0, Lexpo/modules/securestore/AuthenticationException;

    const-string v1, "No biometrics are currently enrolled"

    invoke-direct {v0, v1}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Lexpo/modules/securestore/AuthenticationException;

    const-string v1, "An update is required before the biometrics can be used"

    invoke-direct {v0, v1}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    new-instance v0, Lexpo/modules/securestore/AuthenticationException;

    const-string v1, "No hardware available for biometric authentication. Use expo-local-authentication to check if the device supports it"

    invoke-direct {v0, v1}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    new-instance v0, Lexpo/modules/securestore/AuthenticationException;

    const-string v1, "Biometric authentication status is unknown"

    invoke-direct {v0, v1}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    new-instance v0, Lexpo/modules/securestore/AuthenticationException;

    const-string v1, "Biometric authentication is unsupported"

    invoke-direct {v0, v1}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public d(Ljavax/crypto/Cipher;ZLjava/lang/String;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p4, Lik;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lik;

    iget v1, v0, Lik;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lik;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lik;

    invoke-direct {v0, p0, p4}, Lik;-><init>(LiV1;LAF;)V

    :goto_0
    iget-object p4, v0, Lik;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lik;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    if-eqz p2, :cond_5

    iput v3, v0, Lik;->h:I

    invoke-virtual {p0, p1, p3, v0}, LiV1;->n(Ljavax/crypto/Cipher;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p4, Ljo;

    iget-object p1, p4, Ljo;->a:LTs;

    if-eqz p1, :cond_4

    iget-object p1, p1, LTs;->c:Ljava/lang/Object;

    check-cast p1, Ljavax/crypto/Cipher;

    if-eqz p1, :cond_4

    return-object p1

    :cond_4
    new-instance p1, Lexpo/modules/securestore/AuthenticationException;

    const-string p2, "Couldn\'t get cipher from authentication result"

    invoke-direct {p1, p2}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    return-object p1
.end method

.method public f(LjH1;)Z
    .locals 3

    const/4 v0, 0x1

    if-nez p1, :cond_0

    return v0

    :cond_0
    iget-object v1, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Set;

    invoke-interface {v1, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result v1

    iget-object v2, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashSet;

    invoke-virtual {v2, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :cond_2
    :goto_0
    if-eqz v0, :cond_3

    invoke-interface {p1}, LjH1;->clear()V

    :cond_3
    return v0
.end method

.method public g(Ljava/io/BufferedInputStream;ILjava/io/File;)Lio/sentry/android/core/j0;
    .locals 10

    iget-object v0, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    const/4 v1, 0x0

    :try_start_0
    new-instance v2, Lio/sentry/android/core/i0;

    invoke-direct {v2, p1, p2}, Lio/sentry/android/core/i0;-><init>(Ljava/io/BufferedInputStream;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    new-instance p1, Ljava/io/InputStreamReader;

    sget-object p2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {p1, v2, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    new-instance p2, Lio/sentry/L0;

    invoke-direct {p2, p1}, Lio/sentry/L0;-><init>(Ljava/io/Reader;)V

    iget-object v3, p2, Lio/sentry/L0;->a:Lio/sentry/vendor/gson/stream/a;

    invoke-virtual {p2}, Lio/sentry/L0;->beginObject()V

    move-object v4, v1

    move-object v5, v4

    :cond_0
    invoke-virtual {v3}, Lio/sentry/vendor/gson/stream/a;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v6

    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v6, v7, :cond_6

    invoke-virtual {v3}, Lio/sentry/vendor/gson/stream/a;->nextName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    move-result v7

    const v8, 0x3492916

    const/4 v9, 0x1

    if-eq v7, v8, :cond_2

    const v8, 0x6fbd6873

    if-eq v7, v8, :cond_1

    goto :goto_0

    :cond_1
    const-string v7, "platform"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    const/4 v6, 0x0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_2
    const-string v7, "timestamp"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    move v6, v9

    goto :goto_1

    :cond_3
    :goto_0
    const/4 v6, -0x1

    :goto_1
    if-eqz v6, :cond_5

    if-eq v6, v9, :cond_4

    invoke-virtual {p2}, Lio/sentry/L0;->skipValue()V

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    invoke-virtual {p2, v5}, Lio/sentry/L0;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v5

    goto :goto_2

    :cond_5
    invoke-virtual {p2}, Lio/sentry/L0;->O()Ljava/lang/String;

    move-result-object v4

    :goto_2
    if-eqz v4, :cond_0

    if-eqz v5, :cond_0

    :cond_6
    const-string p2, "native"

    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_7

    if-eqz v5, :cond_7

    new-instance p2, Lio/sentry/android/core/j0;

    invoke-virtual {v5}, Ljava/util/Date;->getTime()J

    move-result-wide v3

    invoke-direct {p2, p3, v3, v4}, Lio/sentry/android/core/j0;-><init>(Ljava/io/File;J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v1, p2

    :cond_7
    :try_start_3
    invoke-virtual {p1}, Ljava/io/Reader;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    invoke-virtual {v2}, Lio/sentry/android/core/i0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    return-object v1

    :catchall_1
    move-exception p1

    goto :goto_7

    :catchall_2
    move-exception p1

    goto :goto_5

    :goto_3
    :try_start_5
    invoke-virtual {p1}, Ljava/io/Reader;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_4

    :catchall_3
    move-exception p1

    :try_start_6
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_4
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :goto_5
    :try_start_7
    invoke-virtual {v2}, Lio/sentry/android/core/i0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    goto :goto_6

    :catchall_4
    move-exception p2

    :try_start_8
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_6
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :goto_7
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {p3}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p3

    filled-new-array {p3}, [Ljava/lang/Object;

    move-result-object p3

    const-string v2, "Error parsing event JSON from: %s"

    invoke-interface {p2, v0, p1, v2, p3}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1
.end method

.method public get()Ljava/lang/Object;
    .locals 3

    iget-boolean v0, p0, LiV1;->b:Z

    if-nez v0, :cond_0

    const-string v0, "Glide registry"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LiV1;->b:Z

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/bumptech/glide/a;

    iget-object v2, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-static {v1, v2}, LHP;->t(Lcom/bumptech/glide/a;Ljava/util/ArrayList;)LfG1;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v0, p0, LiV1;->b:Z

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v1

    :catchall_0
    move-exception v1

    iput-boolean v0, p0, LiV1;->b:Z

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v1

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you\'re using the provided Registry rather calling glide.getRegistry()!"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public h(LRg2;)LPc1;
    .locals 6

    invoke-virtual {p1}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-virtual {p1}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object p1

    iget-object v1, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_14

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_13

    const-class v1, Ljava/util/EnumSet;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    const/16 v2, 0xa

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    new-instance v1, LxZ1;

    invoke-direct {v1, v0, v2}, LxZ1;-><init>(Ljava/lang/Object;I)V

    goto :goto_0

    :cond_0
    const-class v1, Ljava/util/EnumMap;

    if-ne p1, v1, :cond_1

    new-instance v1, Lsr2;

    invoke-direct {v1, v0, v2}, Lsr2;-><init>(Ljava/lang/Object;I)V

    goto :goto_0

    :cond_1
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_2

    return-object v1

    :cond_2
    iget-object v1, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-static {v1}, LZI;->x(Ljava/util/List;)V

    invoke-virtual {p1}, Ljava/lang/Class;->getModifiers()I

    move-result v1

    invoke-static {v1}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    move-result v1

    if-eqz v1, :cond_3

    :catch_0
    move-object v1, v3

    goto :goto_2

    :cond_3
    :try_start_0
    invoke-virtual {p1, v3}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    sget-object v2, LNF1;->a:LeM;

    const/4 v2, 0x1

    :try_start_1
    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    move-object v2, v3

    goto :goto_1

    :catch_1
    move-exception v2

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Failed making constructor \'"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, LNF1;->b(Ljava/lang/reflect/Constructor;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, LNF1;->e(Ljava/lang/Exception;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    :goto_1
    if-eqz v2, :cond_4

    new-instance v1, LOw2;

    invoke-direct {v1, v2}, LOw2;-><init>(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    new-instance v2, Lty2;

    invoke-direct {v2, v1}, Lty2;-><init>(Ljava/lang/Object;)V

    move-object v1, v2

    :goto_2
    if-eqz v1, :cond_5

    return-object v1

    :cond_5
    const-class v1, Ljava/util/Collection;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    const/4 v2, 0x0

    const/16 v4, 0x10

    if-eqz v1, :cond_9

    const-class v0, Ljava/util/SortedSet;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v3, LwN;

    invoke-direct {v3, v4}, LwN;-><init>(I)V

    goto/16 :goto_3

    :cond_6
    const-class v0, Ljava/util/Set;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v3, LeZ;

    invoke-direct {v3, v4}, LeZ;-><init>(I)V

    goto/16 :goto_3

    :cond_7
    const-class v0, Ljava/util/Queue;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v3, LyV0;

    invoke-direct {v3, v4}, LyV0;-><init>(I)V

    goto :goto_3

    :cond_8
    new-instance v3, LU81;

    invoke-direct {v3, v4}, LU81;-><init>(I)V

    goto :goto_3

    :cond_9
    const-class v1, Ljava/util/Map;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_e

    const-class v1, Ljava/util/concurrent/ConcurrentNavigableMap;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_a

    new-instance v3, LV81;

    invoke-direct {v3, v4}, LV81;-><init>(I)V

    goto :goto_3

    :cond_a
    const-class v1, Ljava/util/concurrent/ConcurrentMap;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_b

    new-instance v3, LW81;

    invoke-direct {v3, v4}, LW81;-><init>(I)V

    goto :goto_3

    :cond_b
    const-class v1, Ljava/util/SortedMap;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_c

    new-instance v3, LX81;

    invoke-direct {v3, v4}, LX81;-><init>(I)V

    goto :goto_3

    :cond_c
    instance-of v1, v0, Ljava/lang/reflect/ParameterizedType;

    if-eqz v1, :cond_d

    check-cast v0, Ljava/lang/reflect/ParameterizedType;

    invoke-interface {v0}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v0

    aget-object v0, v0, v2

    invoke-static {v0}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object v0

    invoke-virtual {v0}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object v0

    const-class v1, Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-nez v0, :cond_d

    new-instance v3, LY81;

    invoke-direct {v3, v4}, LY81;-><init>(I)V

    goto :goto_3

    :cond_d
    new-instance v3, LZ81;

    invoke-direct {v3, v4}, LZ81;-><init>(I)V

    :cond_e
    :goto_3
    if-eqz v3, :cond_f

    return-object v3

    :cond_f
    invoke-static {p1}, LiV1;->e(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_10

    new-instance p1, LyE;

    invoke-direct {p1, v0, v2}, LyE;-><init>(Ljava/lang/String;I)V

    return-object p1

    :cond_10
    iget-boolean v0, p0, LiV1;->b:Z

    if-eqz v0, :cond_11

    new-instance v0, LT41;

    const/16 v1, 0x9

    invoke-direct {v0, p1, v1}, LT41;-><init>(Ljava/lang/Object;I)V

    goto :goto_4

    :cond_11
    const-string v0, "Unable to create instance of "

    const-string v1, "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem."

    invoke-static {v0, v1, p1}, LMm1;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object p1

    array-length p1, p1

    if-nez p1, :cond_12

    const-string p1, " Or adjust your R8 configuration to keep the no-args constructor of the class."

    invoke-static {v0, p1}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_12
    new-instance p1, LxE;

    invoke-direct {p1, v0}, LxE;-><init>(Ljava/lang/String;)V

    move-object v0, p1

    :goto_4
    return-object v0

    :cond_13
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_14
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method

.method public j()LyH;
    .locals 2

    iget-object v0, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v0, LOw;

    iget v1, v0, LOw;->b:I

    iget v0, v0, LOw;->c:I

    if-ge v1, v0, :cond_0

    sget-object v0, LyH;->b:LyH;

    return-object v0

    :cond_0
    if-le v1, v0, :cond_1

    sget-object v0, LyH;->a:LyH;

    return-object v0

    :cond_1
    sget-object v0, LyH;->c:LyH;

    return-object v0
.end method

.method public k()Ljava/util/Properties;
    .locals 6

    iget-object v0, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v0, Lio/sentry/S0;

    iget-object v1, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const/4 v2, 0x0

    :try_start_0
    new-instance v3, Ljava/io/File;

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v3}, Ljava/io/File;->canRead()Z

    move-result v4

    if-eqz v4, :cond_0

    new-instance v4, Ljava/io/BufferedInputStream;

    new-instance v5, Ljava/io/FileInputStream;

    invoke-direct {v5, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-direct {v4, v5}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v3, Ljava/util/Properties;

    invoke-direct {v3}, Ljava/util/Properties;-><init>()V

    invoke-virtual {v3, v4}, Ljava/util/Properties;->load(Ljava/io/InputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-object v3

    :catchall_0
    move-exception v3

    goto :goto_1

    :catchall_1
    move-exception v3

    :try_start_3
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v4

    :try_start_4
    invoke-virtual {v3, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v3

    :cond_0
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v4

    if-nez v4, :cond_1

    iget-boolean v3, p0, LiV1;->b:Z

    if-eqz v3, :cond_2

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Failed to load Sentry configuration since it is not a file or does not exist: %s"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v3, v4, v5}, Lio/sentry/S0;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v2

    :cond_1
    invoke-virtual {v3}, Ljava/io/File;->canRead()Z

    move-result v3

    if-nez v3, :cond_2

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Failed to load Sentry configuration since it is not readable: %s"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v3, v4, v5}, Lio/sentry/S0;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_2
    return-object v2

    :goto_1
    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "Failed to load Sentry configuration from file: %s"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v4, v3, v5, v1}, Lio/sentry/S0;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v2
.end method

.method public l()V
    .locals 5

    iget-boolean v0, p0, LiV1;->b:Z

    if-nez v0, :cond_3

    iget-object v0, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v0, Lne0;

    iget-object v1, v0, Lne0;->c:Ljava/lang/Object;

    check-cast v1, Lvy2;

    invoke-virtual {v1}, Lvy2;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/net/ConnectivityManager;

    invoke-virtual {v2}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_1

    move v2, v4

    goto :goto_0

    :cond_1
    move v2, v3

    :goto_0
    iput-boolean v2, v0, Lne0;->a:Z

    :try_start_0
    invoke-virtual {v1}, Lvy2;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/ConnectivityManager;

    iget-object v0, v0, Lne0;->d:Ljava/lang/Object;

    check-cast v0, LW4;

    invoke-virtual {v1, v0}, Landroid/net/ConnectivityManager;->registerDefaultNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    move v3, v4

    goto :goto_1

    :catch_0
    move-exception v0

    const/4 v1, 0x5

    const-string v2, "ConnectivityMonitor"

    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_2

    const-string v1, "Failed to register callback"

    invoke-static {v2, v1, v0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_2
    :goto_1
    iput-boolean v3, p0, LiV1;->b:Z

    :cond_3
    :goto_2
    return-void
.end method

.method public m()V
    .locals 2

    iget-boolean v0, p0, LiV1;->b:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v0, Lq82;

    iget-object v1, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v1, Lv92;

    invoke-static {v0, v1}, Lq82;->b(Lq82;Lv92;)V

    :cond_0
    return-void
.end method

.method public n(Ljavax/crypto/Cipher;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p3, Ljk;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Ljk;

    iget v1, v0, Ljk;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ljk;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Ljk;

    invoke-direct {v0, p0, p3}, Ljk;-><init>(LiV1;LAF;)V

    :goto_0
    iget-object p3, v0, Ljk;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Ljk;->h:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p3, p0, LiV1;->b:Z

    if-nez p3, :cond_6

    iput-boolean v4, p0, LiV1;->b:Z

    :try_start_1
    invoke-virtual {p0}, LiV1;->c()V

    iget-object p3, p0, LiV1;->d:Ljava/lang/Object;

    check-cast p3, LE11;

    const-class v2, LKh2;

    iget-object p3, p3, LE11;->a:Ljava/util/HashMap;

    invoke-virtual {p3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    const-string v2, "getModule(...)"

    invoke-static {p3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, LKh2;

    iget-object p3, p3, LKh2;->a:Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p3}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p3

    instance-of v2, p3, Landroidx/fragment/app/FragmentActivity;

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    check-cast p3, Landroidx/fragment/app/FragmentActivity;

    goto :goto_1

    :cond_3
    move-object p3, v5

    :goto_1
    if-eqz p3, :cond_5

    new-instance v2, LHS;

    iget-object v6, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v6, Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {v2, p3, v6, p2}, LHS;-><init>(Landroidx/fragment/app/FragmentActivity;Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V

    sget-object p2, LJU;->a:LAP;

    sget-object p2, LlV0;->a:Lqj0;

    iget-object p2, p2, Lqj0;->e:Lqj0;

    new-instance p3, Lkk;

    invoke-direct {p3, v2, p1, v5}, Lkk;-><init>(LHS;Ljavax/crypto/Cipher;LyF;)V

    iput v4, v0, Ljk;->h:I

    invoke-static {p2, p3, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p3, v1, :cond_4

    return-object v1

    :cond_4
    :goto_2
    iput-boolean v3, p0, LiV1;->b:Z

    return-object p3

    :cond_5
    :try_start_2
    new-instance p1, Lexpo/modules/securestore/AuthenticationException;

    const-string p2, "Cannot display biometric prompt when the app is not in the foreground"

    invoke-direct {p1, p2}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_3
    iput-boolean v3, p0, LiV1;->b:Z

    throw p1

    :cond_6
    new-instance p1, Lexpo/modules/securestore/AuthenticationException;

    const-string p2, "Authentication is already in progress"

    invoke-direct {p1, p2}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public o(Ljava/lang/String;)LFr;
    .locals 11

    const/4 v0, 0x0

    const/4 v1, 0x0

    :try_start_0
    new-instance v2, Ljava/io/InputStreamReader;

    new-instance v3, Ljava/io/ByteArrayInputStream;

    sget-object v4, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    invoke-direct {v3, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    invoke-direct {v2, v3, v4}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    new-instance p1, Lio/sentry/L0;

    invoke-direct {p1, v2}, Lio/sentry/L0;-><init>(Ljava/io/Reader;)V

    iget-object v3, p1, Lio/sentry/L0;->a:Lio/sentry/vendor/gson/stream/a;

    invoke-virtual {p1}, Lio/sentry/L0;->beginObject()V

    const/4 v4, -0x1

    move-object v5, v1

    move v6, v4

    :cond_0
    invoke-virtual {v3}, Lio/sentry/vendor/gson/stream/a;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v7

    sget-object v8, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v7, v8, :cond_6

    invoke-virtual {v3}, Lio/sentry/vendor/gson/stream/a;->nextName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v8

    const v9, -0x41f1c51a

    const/4 v10, 0x1

    if-eq v8, v9, :cond_2

    const v9, 0x368f3a

    if-eq v8, v9, :cond_1

    goto :goto_0

    :cond_1
    const-string v8, "type"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    move v7, v0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    const-string v8, "length"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    move v7, v10

    goto :goto_1

    :cond_3
    :goto_0
    move v7, v4

    :goto_1
    if-eqz v7, :cond_5

    if-eq v7, v10, :cond_4

    invoke-virtual {p1}, Lio/sentry/L0;->skipValue()V

    goto :goto_2

    :cond_4
    invoke-virtual {p1}, Lio/sentry/L0;->nextInt()I

    move-result v6

    goto :goto_2

    :cond_5
    invoke-virtual {p1}, Lio/sentry/L0;->O()Ljava/lang/String;

    move-result-object v5

    :goto_2
    if-eqz v5, :cond_0

    if-ltz v6, :cond_0

    :cond_6
    if-ltz v6, :cond_7

    new-instance p1, LFr;

    invoke-direct {p1, v5, v6}, LFr;-><init>(Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v2}, Ljava/io/Reader;->close()V

    return-object p1

    :catchall_1
    move-exception p1

    goto :goto_5

    :cond_7
    invoke-virtual {v2}, Ljava/io/Reader;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    return-object v1

    :goto_3
    :try_start_3
    invoke-virtual {v2}, Ljava/io/Reader;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v2

    :try_start_4
    invoke-virtual {p1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_5
    iget-object v2, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "Error parsing item header"

    new-array v0, v0, [Ljava/lang/Object;

    invoke-interface {v2, v3, p1, v4, v0}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1
.end method

.method public q(LB82;JZLqP1;)J
    .locals 9

    iget-object v0, p0, LiV1;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lq82;

    const/4 v6, 0x0

    const/4 v8, 0x0

    move-object v2, p1

    move-wide v3, p2

    move v5, p4

    move-object v7, p5

    invoke-static/range {v1 .. v8}, Lq82;->c(Lq82;LB82;JZZLqP1;Z)J

    move-result-wide p1

    iget-object p3, p0, LiV1;->c:Ljava/lang/Object;

    check-cast p3, Lv92;

    invoke-static {p1, p2, p3}, Lv92;->a(JLjava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_0

    const/4 p3, 0x0

    iput-boolean p3, p0, LiV1;->b:Z

    :cond_0
    invoke-static {p1, p2}, Lv92;->c(J)Z

    move-result p3

    if-eqz p3, :cond_1

    sget-object p3, Loj0;->c:Loj0;

    goto :goto_0

    :cond_1
    sget-object p3, Loj0;->b:Loj0;

    :goto_0
    invoke-virtual {v1, p3}, Lq82;->q(Loj0;)V

    return-wide p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, LiV1;->a:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SingleSelectionLayout(isStartHandle="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v1, p0, LiV1;->b:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", crossed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LiV1;->j()LyH;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", info=\n\t"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v1, LOw;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v1, "{numRequests="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", isPaused="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LiV1;->b:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string/jumbo v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "JavaTypeEnhancementState(jsr305="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v1, LIC0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", getReportLevelForAnnotation="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LiV1;->d:Ljava/lang/Object;

    check-cast v1, LH;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_3
    iget-object v0, p0, LiV1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_3
        0x7 -> :sswitch_2
        0x9 -> :sswitch_1
        0xa -> :sswitch_0
    .end sparse-switch
.end method
