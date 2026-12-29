.class public final Lye;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lye;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lye;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lye;->a:Lye;

    return-void
.end method


# virtual methods
.method public final a(Landroid/os/PowerManager;)Z
    .locals 1

    invoke-virtual {p1}, Landroid/os/PowerManager;->isLowPowerStandbyEnabled()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Landroid/os/PowerManager;->isDeviceLightIdleMode()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method
