.class public final Lt50;
.super LQ01;
.source "SourceFile"


# direct methods
.method public constructor <init>(LQ01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "parentModel"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentProperty"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, LQ01;-><init>(LQ01;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final getApiKey()Ljava/lang/String;
    .locals 2

    const-string v0, "apiKey"

    sget-object v1, Lt50$a;->i:Lt50$a;

    invoke-virtual {p0, v0, v1}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getAppId()Ljava/lang/String;
    .locals 2

    const-string v0, "appId"

    sget-object v1, Lt50$b;->i:Lt50$b;

    invoke-virtual {p0, v0, v1}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getProjectId()Ljava/lang/String;
    .locals 2

    const-string v0, "projectId"

    sget-object v1, Lt50$c;->i:Lt50$c;

    invoke-virtual {p0, v0, v1}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method
