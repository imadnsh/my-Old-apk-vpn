.class public abstract LW20;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LSf1;Ljava/lang/String;LQD0;LQq0;)LCz0;
    .locals 3

    const-string v0, "op"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onesignalId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3}, LQq0;->b()Z

    move-result v0

    const-string v1, "onesignal_id"

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p3}, LQq0;->a()Z

    move-result p3

    if-nez p3, :cond_0

    sget-object p0, LCz0;->d:LCz0$a;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p0, LCz0;

    invoke-direct {p0, v1, p1, v2}, LCz0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object p0

    :cond_0
    invoke-virtual {p0}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    const-string p0, "IV active but op has null externalId; falling back to onesignal_id"

    invoke-static {p0, v2}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p0, LCz0;->d:LCz0$a;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p0, LCz0;

    invoke-direct {p0, v1, p1, v2}, LCz0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object p0

    :cond_1
    new-instance p1, LCz0;

    const-string p3, "external_id"

    invoke-virtual {p2, p0}, LQD0;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p3, p0, p2}, LCz0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object p1

    :cond_2
    sget-object p0, LCz0;->d:LCz0$a;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p0, LCz0;

    invoke-direct {p0, v1, p1, v2}, LCz0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final b(LSf1;LQD0;LQq0;)Ljava/lang/String;
    .locals 1

    const-string v0, "op"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, LQq0;->b()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p2}, LQq0;->a()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p1, p0}, LQD0;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method
