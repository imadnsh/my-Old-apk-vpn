.class public final Lkv0;
.super LQ01;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkv0$a;
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lkv0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lkv0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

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
.method public final getIamLimit()I
    .locals 2

    const-string v0, "iamLimit"

    sget-object v1, Lkv0$b;->i:Lkv0$b;

    invoke-virtual {p0, v0, v1}, LQ01;->g(Ljava/lang/String;Lte0;)I

    move-result v0

    return v0
.end method

.method public final getIndirectIAMAttributionWindow()I
    .locals 2

    const-string v0, "indirectIAMAttributionWindow"

    sget-object v1, Lkv0$c;->i:Lkv0$c;

    invoke-virtual {p0, v0, v1}, LQ01;->g(Ljava/lang/String;Lte0;)I

    move-result v0

    return v0
.end method

.method public final getIndirectNotificationAttributionWindow()I
    .locals 2

    const-string v0, "indirectNotificationAttributionWindow"

    sget-object v1, Lkv0$d;->i:Lkv0$d;

    invoke-virtual {p0, v0, v1}, LQ01;->g(Ljava/lang/String;Lte0;)I

    move-result v0

    return v0
.end method

.method public final getNotificationLimit()I
    .locals 2

    const-string v0, "notificationLimit"

    sget-object v1, Lkv0$h;->i:Lkv0$h;

    invoke-virtual {p0, v0, v1}, LQ01;->g(Ljava/lang/String;Lte0;)I

    move-result v0

    return v0
.end method

.method public final isDirectEnabled()Z
    .locals 2

    const-string v0, "isDirectEnabled"

    sget-object v1, Lkv0$e;->i:Lkv0$e;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final isIndirectEnabled()Z
    .locals 2

    const-string v0, "isIndirectEnabled"

    sget-object v1, Lkv0$f;->i:Lkv0$f;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final isUnattributedEnabled()Z
    .locals 2

    const-string v0, "isUnattributedEnabled"

    sget-object v1, Lkv0$g;->i:Lkv0$g;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method
