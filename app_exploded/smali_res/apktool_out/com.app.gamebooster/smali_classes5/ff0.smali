.class public final Lff0;
.super Lgf0;
.source "SourceFile"


# static fields
.field public static final c:Lff0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lff0;

    sget-object v1, LGZ1;->f:LRc0;

    const-string v2, "SuspendFunction"

    invoke-direct {v0, v1, v2}, Lgf0;-><init>(LRc0;Ljava/lang/String;)V

    sput-object v0, Lff0;->c:Lff0;

    return-void
.end method
