.class public final Lcom/ironsource/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/s0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/t0$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;
    .locals 2

    if-nez p3, :cond_0

    .line 36
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    invoke-interface {p1, p2, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    return-object p1
.end method

.method private final a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;
    .locals 2

    .line 35
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    invoke-interface {p1, p2, v0, v1}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private final b(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 2

    const-string v0, "Mediation_Shared_Preferences"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string v0, "getSharedPreferences(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method


# virtual methods
.method public a(Landroid/content/Context;)Lcom/ironsource/p0;
    .locals 14

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/ironsource/t0;->b(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 2
    new-instance v0, Lcom/ironsource/p0;

    const/16 v12, 0x1ff

    const/4 v13, 0x0

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v0 .. v13}, Lcom/ironsource/p0;-><init>(Ljava/lang/Long;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    new-instance v1, Lcom/ironsource/p0;

    .line 4
    const-string v2, "asdt.tlr"

    invoke-direct {p0, p1, v2}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v2

    .line 5
    const-string v3, "asdt.nr"

    invoke-direct {p0, p1, v3}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/ironsource/p0;->q()J

    move-result-wide v3

    .line 6
    :goto_0
    const-string v5, "asdt.fg"

    invoke-direct {p0, p1, v5}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Lcom/ironsource/p0;->m()J

    move-result-wide v5

    .line 7
    :goto_1
    const-string v0, "asdt.ti"

    invoke-direct {p0, p1, v0}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v7

    .line 8
    const-string v0, "asdt.ni"

    invoke-direct {p0, p1, v0}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v8

    .line 9
    const-string v0, "asdt.fi"

    invoke-direct {p0, p1, v0}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v9

    .line 10
    const-string v0, "asdt.tip"

    invoke-direct {p0, p1, v0}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v10

    .line 11
    const-string v0, "asdt.nip"

    invoke-direct {p0, p1, v0}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v11

    .line 12
    const-string v0, "asdt.fip"

    invoke-direct {p0, p1, v0}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v12

    .line 13
    invoke-direct/range {v1 .. v12}, Lcom/ironsource/p0;-><init>(Ljava/lang/Long;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V

    return-object v1
.end method

.method public a(Landroid/content/Context;Lcom/ironsource/p0;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "state"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-direct {p0, p1}, Lcom/ironsource/t0;->b(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 15
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    const-string v0, "edit(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {p2}, Lcom/ironsource/p0;->k()Ljava/lang/Long;

    move-result-object v0

    const-string v1, "asdt.tlr"

    invoke-direct {p0, p1, v1, v0}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 17
    const-string v0, "putOrRemove(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-virtual {p2}, Lcom/ironsource/p0;->q()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "asdt.nr"

    invoke-direct {p0, p1, v2, v1}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 19
    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    invoke-virtual {p2}, Lcom/ironsource/p0;->m()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "asdt.fg"

    invoke-direct {p0, p1, v2, v1}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 21
    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    invoke-virtual {p2}, Lcom/ironsource/p0;->j()Ljava/lang/Long;

    move-result-object v1

    const-string v2, "asdt.ti"

    invoke-direct {p0, p1, v2, v1}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 23
    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-virtual {p2}, Lcom/ironsource/p0;->r()Ljava/lang/Long;

    move-result-object v1

    const-string v2, "asdt.ni"

    invoke-direct {p0, p1, v2, v1}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 25
    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-virtual {p2}, Lcom/ironsource/p0;->l()Ljava/lang/Long;

    move-result-object v1

    const-string v2, "asdt.fi"

    invoke-direct {p0, p1, v2, v1}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 27
    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    invoke-virtual {p2}, Lcom/ironsource/p0;->n()Ljava/lang/Long;

    move-result-object v1

    const-string v2, "asdt.tip"

    invoke-direct {p0, p1, v2, v1}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 29
    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    invoke-virtual {p2}, Lcom/ironsource/p0;->p()Ljava/lang/Long;

    move-result-object v1

    .line 31
    const-string v2, "asdt.nip"

    invoke-direct {p0, p1, v2, v1}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 32
    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    invoke-virtual {p2}, Lcom/ironsource/p0;->o()Ljava/lang/Long;

    move-result-object p2

    const-string v0, "asdt.fip"

    invoke-direct {p0, p1, v0, p2}, Lcom/ironsource/t0;->a(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 34
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method
