.class public final LHU1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz32;
.implements LdP1;
.implements Lcr0;
.implements LJI1;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LTh1;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, LyR0;

    const-string v0, "Type parameter upper bound erasure results"

    invoke-direct {p1, v0}, LyR0;-><init>(Ljava/lang/String;)V

    .line 4
    new-instance v0, LvM1;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, LvM1;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LHU1;->a:Ljava/lang/Object;

    .line 5
    new-instance v0, LJ72;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LJ72;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object p1

    iput-object p1, p0, LHU1;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LfC2;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, LHU1;->b:Ljava/lang/Object;

    iput-object p1, p0, LHU1;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/CharSequence;Laj;)V
    .locals 0

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, LHU1;->a:Ljava/lang/Object;

    .line 12
    iput-object p2, p0, LHU1;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "query"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, v0}, LHU1;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    const-string v0, "query"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LHU1;->a:Ljava/lang/Object;

    .line 8
    iput-object p2, p0, LHU1;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljn2;)V
    .locals 1

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, LHU1;->a:Ljava/lang/Object;

    .line 15
    new-instance p1, Lvc;

    .line 16
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 17
    iput v0, p1, Lvc;->a:I

    .line 18
    iput-object p1, p0, LHU1;->b:Ljava/lang/Object;

    return-void
.end method

.method public static safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public a(I)I
    .locals 3

    iget-object v0, p0, LHU1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    :cond_0
    iget-object v1, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v1, Laj;

    invoke-virtual {v1, p1}, Laj;->v(I)I

    move-result p1

    const/4 v1, -0x1

    if-eq p1, v1, :cond_2

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-ne p1, v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    invoke-static {v1}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v1

    if-nez v1, :cond_0

    return p1

    :cond_2
    :goto_0
    return v1
.end method

.method public b(I)I
    .locals 1

    :cond_0
    iget-object v0, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v0, Laj;

    invoke-virtual {v0, p1}, Laj;->w(I)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_1

    return v0

    :cond_1
    iget-object v0, p0, LHU1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v0

    if-nez v0, :cond_0

    return p1
.end method

.method public c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHU1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public d(LF00;ILMv1;Lar0;)LVy;
    .locals 0

    const-string p2, "encodedImage"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "options"

    invoke-static {p4, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p2, 0x0

    :try_start_0
    iget-object p1, p1, LF00;->k:Ljava/lang/String;

    if-eqz p1, :cond_1

    invoke-virtual {p0, p1}, LHU1;->k(Ljava/lang/String;)I

    move-result p1

    iget-object p3, p0, LHU1;->a:Ljava/lang/Object;

    check-cast p3, Landroid/content/res/Resources;

    sget-object p4, LcI1;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {p3, p1, p2}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance p3, LCN;

    invoke-direct {p3}, Lim;-><init>()V

    iput-object p1, p3, LCN;->d:Landroid/graphics/drawable/Drawable;

    return-object p3

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    return-object p2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p3, "No source in encoded image"

    invoke-direct {p1, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    const-string p3, "XmlFormatDecoder"

    const-string p4, "Cannot decode xml"

    invoke-static {p3, p4, p1}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object p2
.end method

.method public e(I)I
    .locals 2

    :cond_0
    iget-object v0, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v0, Laj;

    invoke-virtual {v0, p1}, Laj;->v(I)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_1

    return v0

    :cond_1
    iget-object v0, p0, LHU1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    add-int/lit8 v1, p1, -0x1

    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v0

    if-nez v0, :cond_0

    return p1
.end method

.method public f(I)I
    .locals 2

    :cond_0
    iget-object v0, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v0, Laj;

    invoke-virtual {v0, p1}, Laj;->w(I)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_1

    if-eqz p1, :cond_1

    iget-object v0, p0, LHU1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    add-int/lit8 v1, p1, -0x1

    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v0

    if-nez v0, :cond_0

    return p1

    :cond_1
    return v0
.end method

.method public g(Ly32;)V
    .locals 1

    iget-object v0, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    invoke-static {p1, v0}, Lbv2;->k(Ly32;[Ljava/lang/Object;)V

    return-void
.end method

.method public h(IIII)Landroid/view/View;
    .locals 9

    iget-object v0, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v0, Lvc;

    iget-object v1, p0, LHU1;->a:Ljava/lang/Object;

    check-cast v1, Ljn2;

    invoke-interface {v1}, Ljn2;->j()I

    move-result v2

    invoke-interface {v1}, Ljn2;->H()I

    move-result v3

    if-le p2, p1, :cond_0

    const/4 v4, 0x1

    goto :goto_0

    :cond_0
    const/4 v4, -0x1

    :goto_0
    const/4 v5, 0x0

    :goto_1
    if-eq p1, p2, :cond_3

    invoke-interface {v1, p1}, Ljn2;->L(I)Landroid/view/View;

    move-result-object v6

    invoke-interface {v1, v6}, Ljn2;->g(Landroid/view/View;)I

    move-result v7

    invoke-interface {v1, v6}, Ljn2;->M(Landroid/view/View;)I

    move-result v8

    iput v2, v0, Lvc;->b:I

    iput v3, v0, Lvc;->c:I

    iput v7, v0, Lvc;->d:I

    iput v8, v0, Lvc;->e:I

    if-eqz p3, :cond_1

    iput p3, v0, Lvc;->a:I

    invoke-virtual {v0}, Lvc;->a()Z

    move-result v7

    if-eqz v7, :cond_1

    return-object v6

    :cond_1
    if-eqz p4, :cond_2

    iput p4, v0, Lvc;->a:I

    invoke-virtual {v0}, Lvc;->a()Z

    move-result v7

    if-eqz v7, :cond_2

    move-object v5, v6

    :cond_2
    add-int/2addr p1, v4

    goto :goto_1

    :cond_3
    return-object v5
.end method

.method public i(LOA0;)Llk2;
    .locals 0

    iget-object p1, p1, LOA0;->f:LKU1;

    if-eqz p1, :cond_1

    invoke-static {p1}, LUv2;->e0(LtI0;)Llk2;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    return-object p1

    :cond_1
    :goto_0
    iget-object p1, p0, LHU1;->a:Ljava/lang/Object;

    check-cast p1, Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LT10;

    return-object p1
.end method

.method public j(LEg2;LOA0;)LtI0;
    .locals 2

    const-string v0, "typeParameter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeAttr"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v0, LsR0;

    new-instance v1, LHg2;

    invoke-direct {v1, p1, p2}, LHg2;-><init>(LEg2;LOA0;)V

    invoke-virtual {v0, v1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtI0;

    return-object p1
.end method

.method public k(Ljava/lang/String;)I
    .locals 4

    iget-object v0, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_3

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    const-string v2, "parse(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "res"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-static {v1}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "android.resource"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported uri "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-virtual {v1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    move-result-object v2

    const-string v3, "getPathSegments(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_2

    invoke-static {v2}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v0, p1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v1, v2

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unable to read resource ID from "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_1
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result p1

    return p1
.end method

.method public l(Landroid/view/View;)Z
    .locals 5

    iget-object v0, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v0, Lvc;

    iget-object v1, p0, LHU1;->a:Ljava/lang/Object;

    check-cast v1, Ljn2;

    invoke-interface {v1}, Ljn2;->j()I

    move-result v2

    invoke-interface {v1}, Ljn2;->H()I

    move-result v3

    invoke-interface {v1, p1}, Ljn2;->g(Landroid/view/View;)I

    move-result v4

    invoke-interface {v1, p1}, Ljn2;->M(Landroid/view/View;)I

    move-result p1

    iput v2, v0, Lvc;->b:I

    iput v3, v0, Lvc;->c:I

    iput v4, v0, Lvc;->d:I

    iput p1, v0, Lvc;->e:I

    const/16 p1, 0x6003

    iput p1, v0, Lvc;->a:I

    invoke-virtual {v0}, Lvc;->a()Z

    move-result p1

    return p1
.end method

.method public m(Landroid/app/Activity;LII1;)Lcom/google/android/gms/tasks/Task;
    .locals 3

    check-cast p2, LjB2;

    iget-boolean v0, p2, LjB2;->b:Z

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    invoke-static {p1}, Lcom/google/android/gms/tasks/Tasks;->forResult(Ljava/lang/Object;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/google/android/play/core/common/PlayCoreDialogWrapperActivity;

    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p2, LjB2;->a:Landroid/app/PendingIntent;

    const-string v1, "confirmation_intent"

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/View;->getWindowSystemUiVisibility()I

    move-result p2

    const-string v1, "window_flags"

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    new-instance p2, Lcom/google/android/gms/tasks/TaskCompletionSource;

    invoke-direct {p2}, Lcom/google/android/gms/tasks/TaskCompletionSource;-><init>()V

    iget-object v1, p0, LHU1;->b:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    new-instance v2, LJB2;

    invoke-direct {v2, v1, p2}, LJB2;-><init>(Landroid/os/Handler;Lcom/google/android/gms/tasks/TaskCompletionSource;)V

    const-string v1, "result_receiver"

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    invoke-static {p1, v0}, LHU1;->safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V

    invoke-virtual {p2}, Lcom/google/android/gms/tasks/TaskCompletionSource;->getTask()Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method public n()Lcom/google/android/gms/tasks/Task;
    .locals 9

    iget-object v0, p0, LHU1;->a:Ljava/lang/Object;

    check-cast v0, LfC2;

    iget-object v1, v0, LfC2;->b:Ljava/lang/String;

    sget-object v2, LfC2;->c:LpB0;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v3, "requestInAppReview (%s)"

    invoke-virtual {v2, v3, v1}, LpB0;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v1, v0, LfC2;->a:LuC2;

    if-nez v1, :cond_2

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x6

    const-string v3, "PlayCore"

    invoke-static {v3, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v2, LpB0;->a:Ljava/lang/String;

    const-string v2, "Play Store app is either not installed or not the official version"

    invoke-static {v1, v2, v0}, LpB0;->e(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    new-instance v0, Lcom/google/android/play/core/review/ReviewException;

    new-instance v1, Lcom/google/android/gms/common/api/Status;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    const/4 v3, -0x1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v5, LkB2;->a:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1

    const-string v5, ""

    goto :goto_0

    :cond_1
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    sget-object v7, LkB2;->b:Ljava/util/HashMap;

    invoke-virtual {v7, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    const-string v7, " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#"

    const-string v8, ")"

    invoke-static {v5, v7, v6, v8}, Lt92;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    :goto_0
    filled-new-array {v4, v5}, [Ljava/lang/Object;

    move-result-object v4

    const-string v5, "Review Error(%d): %s"

    invoke-static {v2, v5, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v3, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/google/android/gms/common/api/ApiException;-><init>(Lcom/google/android/gms/common/api/Status;)V

    invoke-static {v0}, Lcom/google/android/gms/tasks/Tasks;->forException(Ljava/lang/Exception;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    return-object v0

    :cond_2
    new-instance v2, Lcom/google/android/gms/tasks/TaskCompletionSource;

    invoke-direct {v2}, Lcom/google/android/gms/tasks/TaskCompletionSource;-><init>()V

    new-instance v3, LVB2;

    invoke-direct {v3, v0, v2, v2}, LVB2;-><init>(LfC2;Lcom/google/android/gms/tasks/TaskCompletionSource;Lcom/google/android/gms/tasks/TaskCompletionSource;)V

    new-instance v0, LjC2;

    invoke-direct {v0, v1, v2, v2, v3}, LjC2;-><init>(LuC2;Lcom/google/android/gms/tasks/TaskCompletionSource;Lcom/google/android/gms/tasks/TaskCompletionSource;LVB2;)V

    invoke-virtual {v1}, LuC2;->a()Landroid/os/Handler;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    invoke-virtual {v2}, Lcom/google/android/gms/tasks/TaskCompletionSource;->getTask()Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    return-object v0
.end method

.method public o(LQg2;Ljava/util/List;LOA0;)LaS1;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p3

    new-instance v3, LaS1;

    invoke-direct {v3}, LaS1;-><init>()V

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_16

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LtI0;

    invoke-virtual {v4}, LtI0;->r0()Lig2;

    move-result-object v5

    invoke-interface {v5}, Lig2;->c()Lzx;

    move-result-object v5

    instance-of v6, v5, Ldx;

    if-eqz v6, :cond_14

    iget-object v2, v2, LOA0;->e:Ljava/util/Set;

    invoke-virtual {v4}, LtI0;->v0()Llk2;

    move-result-object v5

    instance-of v6, v5, LW80;

    const-string v9, "getType(...)"

    const/16 v11, 0xa

    const-string v12, "getParameters(...)"

    if-eqz v6, :cond_c

    move-object v6, v5

    check-cast v6, LW80;

    iget-object v14, v6, LW80;->b:LKU1;

    invoke-virtual {v14}, LtI0;->r0()Lig2;

    move-result-object v15

    invoke-interface {v15}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v15

    invoke-interface {v15}, Ljava/util/List;->isEmpty()Z

    move-result v15

    if-nez v15, :cond_5

    invoke-virtual {v14}, LtI0;->r0()Lig2;

    move-result-object v15

    invoke-interface {v15}, Lig2;->c()Lzx;

    move-result-object v15

    if-nez v15, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {v14}, LtI0;->r0()Lig2;

    move-result-object v15

    invoke-interface {v15}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v15

    invoke-static {v15, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v15, Ljava/lang/Iterable;

    new-instance v10, Ljava/util/ArrayList;

    invoke-static {v15, v11}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v10, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_4

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LEg2;

    invoke-virtual {v4}, LtI0;->l0()Ljava/util/List;

    move-result-object v11

    invoke-interface {v15}, LEg2;->getIndex()I

    move-result v8

    invoke-static {v8, v11}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LIg2;

    if-eqz v2, :cond_1

    invoke-interface {v2, v15}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1

    const/4 v11, 0x1

    goto :goto_1

    :cond_1
    const/4 v11, 0x0

    :goto_1
    if-eqz v8, :cond_2

    if-nez v11, :cond_2

    invoke-virtual {v1}, LQg2;->f()LOg2;

    move-result-object v11

    invoke-virtual {v8}, LIg2;->b()LtI0;

    move-result-object v13

    invoke-static {v13, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v11, v13}, LOg2;->d(LtI0;)LIg2;

    move-result-object v11

    if-nez v11, :cond_3

    :cond_2
    new-instance v8, LIZ1;

    invoke-direct {v8, v15}, LIZ1;-><init>(LEg2;)V

    :cond_3
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/16 v11, 0xa

    goto :goto_0

    :cond_4
    const/4 v8, 0x2

    const/4 v11, 0x0

    invoke-static {v14, v10, v11, v8}, Lqh2;->k0(LKU1;Ljava/util/List;Ldg2;I)LKU1;

    move-result-object v14

    :cond_5
    :goto_2
    iget-object v6, v6, LW80;->c:LKU1;

    invoke-virtual {v6}, LtI0;->r0()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_b

    invoke-virtual {v6}, LtI0;->r0()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->c()Lzx;

    move-result-object v7

    if-nez v7, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual {v6}, LtI0;->r0()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v7

    invoke-static {v7, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/Iterable;

    new-instance v8, Ljava/util/ArrayList;

    const/16 v10, 0xa

    invoke-static {v7, v10}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v8, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_a

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LEg2;

    invoke-virtual {v4}, LtI0;->l0()Ljava/util/List;

    move-result-object v11

    invoke-interface {v10}, LEg2;->getIndex()I

    move-result v12

    invoke-static {v12, v11}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LIg2;

    if-eqz v2, :cond_7

    invoke-interface {v2, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_7

    const/4 v12, 0x1

    goto :goto_4

    :cond_7
    const/4 v12, 0x0

    :goto_4
    if-eqz v11, :cond_8

    if-nez v12, :cond_8

    invoke-virtual {v1}, LQg2;->f()LOg2;

    move-result-object v12

    invoke-virtual {v11}, LIg2;->b()LtI0;

    move-result-object v13

    invoke-static {v13, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v12, v13}, LOg2;->d(LtI0;)LIg2;

    move-result-object v12

    if-nez v12, :cond_9

    :cond_8
    new-instance v11, LIZ1;

    invoke-direct {v11, v10}, LIZ1;-><init>(LEg2;)V

    :cond_9
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_a
    const/4 v10, 0x2

    const/4 v11, 0x0

    invoke-static {v6, v8, v11, v10}, Lqh2;->k0(LKU1;Ljava/util/List;Ldg2;I)LKU1;

    move-result-object v6

    :cond_b
    :goto_5
    invoke-static {v14, v6}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v2

    goto/16 :goto_9

    :cond_c
    instance-of v6, v5, LKU1;

    if-eqz v6, :cond_13

    move-object v6, v5

    check-cast v6, LKU1;

    invoke-virtual {v6}, LtI0;->r0()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_12

    invoke-virtual {v6}, LtI0;->r0()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->c()Lzx;

    move-result-object v7

    if-nez v7, :cond_d

    goto :goto_8

    :cond_d
    invoke-virtual {v6}, LtI0;->r0()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v7

    invoke-static {v7, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/Iterable;

    new-instance v8, Ljava/util/ArrayList;

    const/16 v10, 0xa

    invoke-static {v7, v10}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v8, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_11

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LEg2;

    invoke-virtual {v4}, LtI0;->l0()Ljava/util/List;

    move-result-object v11

    invoke-interface {v10}, LEg2;->getIndex()I

    move-result v12

    invoke-static {v12, v11}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LIg2;

    if-eqz v2, :cond_e

    invoke-interface {v2, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_e

    const/4 v12, 0x1

    goto :goto_7

    :cond_e
    const/4 v12, 0x0

    :goto_7
    if-eqz v11, :cond_f

    if-nez v12, :cond_f

    invoke-virtual {v1}, LQg2;->f()LOg2;

    move-result-object v12

    invoke-virtual {v11}, LIg2;->b()LtI0;

    move-result-object v13

    invoke-static {v13, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v12, v13}, LOg2;->d(LtI0;)LIg2;

    move-result-object v12

    if-nez v12, :cond_10

    :cond_f
    new-instance v11, LIZ1;

    invoke-direct {v11, v10}, LIZ1;-><init>(LEg2;)V

    :cond_10
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_11
    const/4 v10, 0x2

    const/4 v11, 0x0

    invoke-static {v6, v8, v11, v10}, Lqh2;->k0(LKU1;Ljava/util/List;Ldg2;I)LKU1;

    move-result-object v2

    goto :goto_9

    :cond_12
    :goto_8
    move-object v2, v6

    :goto_9
    invoke-static {v2, v5}, Lgw2;->H(Llk2;LtI0;)Llk2;

    move-result-object v2

    sget-object v4, LRl2;->e:LRl2;

    invoke-virtual {v1, v2, v4}, LQg2;->g(LtI0;LRl2;)LtI0;

    move-result-object v1

    invoke-virtual {v3, v1}, LaS1;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_13
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_14
    instance-of v4, v5, LEg2;

    if-eqz v4, :cond_16

    iget-object v4, v2, LOA0;->e:Ljava/util/Set;

    if-eqz v4, :cond_15

    invoke-interface {v4, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    const/4 v6, 0x1

    if-ne v4, v6, :cond_15

    invoke-virtual {v0, v2}, LHU1;->i(LOA0;)Llk2;

    move-result-object v1

    invoke-virtual {v3, v1}, LaS1;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_15
    check-cast v5, LEg2;

    invoke-interface {v5}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v4

    const-string v5, "getUpperBounds(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1, v4, v2}, LHU1;->o(LQg2;Ljava/util/List;LOA0;)LaS1;

    move-result-object v1

    invoke-virtual {v3, v1}, LaS1;->addAll(Ljava/util/Collection;)Z

    :cond_16
    :goto_a
    invoke-static {v3}, Ls81;->k(LaS1;)LaS1;

    move-result-object v1

    return-object v1
.end method
