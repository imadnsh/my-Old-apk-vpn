.class public final Lcom/adapty/utils/TimeInterval$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/utils/TimeInterval;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0007J\u0017\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u0007J\u001b\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000c\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/utils/TimeInterval$Companion;",
        "",
        "<init>",
        "()V",
        "",
        "days",
        "Lcom/adapty/utils/TimeInterval;",
        "(I)Lcom/adapty/utils/TimeInterval;",
        "hours",
        "minutes",
        "seconds",
        "millis",
        "LZX;",
        "duration",
        "from-LRDsOJo",
        "(J)Lcom/adapty/utils/TimeInterval;",
        "from",
        "INFINITE",
        "Lcom/adapty/utils/TimeInterval;",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/utils/TimeInterval$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final days(I)Lcom/adapty/utils/TimeInterval;
    .locals 3

    const v0, 0x7fffffff

    if-ge p1, v0, :cond_0

    new-instance v0, Lcom/adapty/utils/TimeInterval;

    sget-object v1, LZX;->b:LYX;

    sget-object v1, LdY;->h:LdY;

    invoke-static {p1, v1}, LY51;->T(ILdY;)J

    move-result-wide v1

    const/4 p1, 0x0

    invoke-direct {v0, v1, v2, p1}, Lcom/adapty/utils/TimeInterval;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    :cond_0
    sget-object p1, Lcom/adapty/utils/TimeInterval;->INFINITE:Lcom/adapty/utils/TimeInterval;

    return-object p1
.end method

.method public final synthetic from-LRDsOJo(J)Lcom/adapty/utils/TimeInterval;
    .locals 2

    new-instance v0, Lcom/adapty/utils/TimeInterval;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p2, v1}, Lcom/adapty/utils/TimeInterval;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public final hours(I)Lcom/adapty/utils/TimeInterval;
    .locals 3

    const v0, 0x7fffffff

    if-ge p1, v0, :cond_0

    new-instance v0, Lcom/adapty/utils/TimeInterval;

    sget-object v1, LZX;->b:LYX;

    sget-object v1, LdY;->g:LdY;

    invoke-static {p1, v1}, LY51;->T(ILdY;)J

    move-result-wide v1

    const/4 p1, 0x0

    invoke-direct {v0, v1, v2, p1}, Lcom/adapty/utils/TimeInterval;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    :cond_0
    sget-object p1, Lcom/adapty/utils/TimeInterval;->INFINITE:Lcom/adapty/utils/TimeInterval;

    return-object p1
.end method

.method public final millis(I)Lcom/adapty/utils/TimeInterval;
    .locals 3

    const v0, 0x7fffffff

    if-ge p1, v0, :cond_0

    new-instance v0, Lcom/adapty/utils/TimeInterval;

    sget-object v1, LZX;->b:LYX;

    sget-object v1, LdY;->d:LdY;

    invoke-static {p1, v1}, LY51;->T(ILdY;)J

    move-result-wide v1

    const/4 p1, 0x0

    invoke-direct {v0, v1, v2, p1}, Lcom/adapty/utils/TimeInterval;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    :cond_0
    sget-object p1, Lcom/adapty/utils/TimeInterval;->INFINITE:Lcom/adapty/utils/TimeInterval;

    return-object p1
.end method

.method public final minutes(I)Lcom/adapty/utils/TimeInterval;
    .locals 3

    const v0, 0x7fffffff

    if-ge p1, v0, :cond_0

    new-instance v0, Lcom/adapty/utils/TimeInterval;

    sget-object v1, LZX;->b:LYX;

    sget-object v1, LdY;->f:LdY;

    invoke-static {p1, v1}, LY51;->T(ILdY;)J

    move-result-wide v1

    const/4 p1, 0x0

    invoke-direct {v0, v1, v2, p1}, Lcom/adapty/utils/TimeInterval;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    :cond_0
    sget-object p1, Lcom/adapty/utils/TimeInterval;->INFINITE:Lcom/adapty/utils/TimeInterval;

    return-object p1
.end method

.method public final seconds(I)Lcom/adapty/utils/TimeInterval;
    .locals 3

    const v0, 0x7fffffff

    if-ge p1, v0, :cond_0

    new-instance v0, Lcom/adapty/utils/TimeInterval;

    sget-object v1, LZX;->b:LYX;

    sget-object v1, LdY;->e:LdY;

    invoke-static {p1, v1}, LY51;->T(ILdY;)J

    move-result-wide v1

    const/4 p1, 0x0

    invoke-direct {v0, v1, v2, p1}, Lcom/adapty/utils/TimeInterval;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    :cond_0
    sget-object p1, Lcom/adapty/utils/TimeInterval;->INFINITE:Lcom/adapty/utils/TimeInterval;

    return-object p1
.end method
