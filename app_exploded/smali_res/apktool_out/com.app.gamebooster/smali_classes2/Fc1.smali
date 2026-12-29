.class public final LFc1;
.super LcS0;
.source "SourceFile"


# virtual methods
.method public final a(LxS0;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    const-string v0, "message"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-boolean v0, LGc1;->a:Z

    if-nez v0, :cond_0

    iget-object p1, p1, LxS0;->a:Ljava/lang/String;

    const-string v0, "["

    const-string v1, "] ExpoModulesCore\t"

    invoke-static {v0, p1, v1, p2}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    if-eqz p3, :cond_1

    invoke-static {p3}, La61;->p0(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3}, LC90;->d0(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p2

    const-string p3, "\n"

    invoke-static {p1, p3, p2}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    return-void

    :cond_0
    sget-object v0, LxS0;->b:Lbz2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lbz2;->F(LxS0;)I

    move-result p1

    const/4 v0, 0x3

    const-string v1, "ExpoModulesCore"

    if-eq p1, v0, :cond_6

    const/4 v0, 0x4

    if-eq p1, v0, :cond_5

    const/4 v0, 0x5

    if-eq p1, v0, :cond_4

    const/4 v0, 0x6

    if-eq p1, v0, :cond_3

    const/4 v0, 0x7

    if-eq p1, v0, :cond_2

    :cond_1
    return-void

    :cond_2
    invoke-static {v1, p2, p3}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void

    :cond_3
    invoke-static {v1, p2, p3}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void

    :cond_4
    invoke-static {v1, p2, p3}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void

    :cond_5
    invoke-static {v1, p2, p3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void

    :cond_6
    invoke-static {v1, p2, p3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method
