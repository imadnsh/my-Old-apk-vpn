.class public final LyR1;
.super LQ01;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, LQ01;-><init>(LQ01;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method


# virtual methods
.method public final getActiveDuration()J
    .locals 2

    const-string v0, "activeDuration"

    sget-object v1, LyR1$a;->i:LyR1$a;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getFocusTime()J
    .locals 2

    const-string v0, "focusTime"

    sget-object v1, LyR1$b;->i:LyR1$b;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getSessionId()Ljava/lang/String;
    .locals 2

    const-string v0, "sessionId"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getStartTime()J
    .locals 2

    const-string v0, "startTime"

    sget-object v1, LyR1$d;->i:LyR1$d;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final isValid()Z
    .locals 2

    const-string v0, "isValid"

    sget-object v1, LyR1$c;->i:LyR1$c;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method
