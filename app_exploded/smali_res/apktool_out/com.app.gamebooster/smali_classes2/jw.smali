.class public final Ljw;
.super Lkw;
.source "SourceFile"


# static fields
.field public static final b:Ljw;

.field public static final c:Ljw;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Ljw;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lkw;-><init>(Z)V

    sput-object v0, Ljw;->b:Ljw;

    new-instance v0, Ljw;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lkw;-><init>(Z)V

    sput-object v0, Ljw;->c:Ljw;

    return-void
.end method
