.class public final Lef0;
.super Lgf0;
.source "SourceFile"


# static fields
.field public static final c:Lef0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lef0;

    sget-object v1, LGZ1;->i:LRc0;

    const-string v2, "KSuspendFunction"

    invoke-direct {v0, v1, v2}, Lgf0;-><init>(LRc0;Ljava/lang/String;)V

    sput-object v0, Lef0;->c:Lef0;

    return-void
.end method
