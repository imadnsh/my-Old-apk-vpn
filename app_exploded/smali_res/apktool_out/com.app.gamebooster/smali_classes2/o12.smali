.class public final Lo12;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo12;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lo12;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lo12;->a:Lo12;

    return-void
.end method


# virtual methods
.method public final a(Landroid/os/StrictMode$VmPolicy$Builder;)Landroid/os/StrictMode$VmPolicy$Builder;
    .locals 0

    invoke-virtual {p1}, Landroid/os/StrictMode$VmPolicy$Builder;->permitUnsafeIntentLaunch()Landroid/os/StrictMode$VmPolicy$Builder;

    move-result-object p1

    return-object p1
.end method
