.class public abstract LXR0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/16 v0, 0x1ad

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0x1f6

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x1f7

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x1f8

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, LXR0;->a:Ljava/util/Set;

    return-void
.end method

.method public static final a(IZ)LI40;
    .locals 0

    if-eqz p1, :cond_0

    sget-object p0, LI40;->SUCCESS:LI40;

    return-object p0

    :cond_0
    const/4 p1, -0x1

    if-ne p0, p1, :cond_1

    sget-object p0, LI40;->RETRYABLE:LI40;

    return-object p0

    :cond_1
    sget-object p1, LXR0;->a:Ljava/util/Set;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {p1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    sget-object p0, LI40;->RETRYABLE:LI40;

    return-object p0

    :cond_2
    sget-object p0, LI40;->PERMANENT:LI40;

    return-object p0
.end method
