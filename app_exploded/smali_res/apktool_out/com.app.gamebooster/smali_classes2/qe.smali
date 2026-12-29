.class public final Lqe;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lqe;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lqe;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lqe;->a:Lqe;

    return-void
.end method


# virtual methods
.method public final a(Landroid/os/PowerManager;)Z
    .locals 0

    invoke-virtual {p1}, Landroid/os/PowerManager;->isDeviceIdleMode()Z

    move-result p1

    return p1
.end method
